package com.gbox.core.system.pm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageParser;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.gbox.GBoxCore;
import com.gbox.core.GmsCore;
import com.gbox.core.env.GEnvironment;
import com.gbox.core.system.GProcessManagerService;
import com.gbox.core.system.ISystemService;
import com.gbox.core.system.ProcessRecord;
import com.gbox.core.system.pm.BPackage;
import com.gbox.core.system.pm.IBPackageManagerService;
import com.gbox.core.system.user.BUserInfo;
import com.gbox.core.system.user.BUserManagerService;
import com.gbox.entity.pm.InstallOption;
import com.gbox.entity.pm.InstallResult;
import com.gbox.entity.pm.InstalledPackage;
import com.gbox.utils.AbiUtils;
import com.gbox.utils.FileUtils;
import com.gbox.utils.Slog;
import com.gbox.utils.compat.PackageParserCompat;
import com.gbox.utils.compat.XposedParserCompat;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
/* loaded from: classes.jar:com/gbox/core/system/pm/BPackageManagerService.class */
public class BPackageManagerService extends IBPackageManagerService.Stub implements ISystemService {
    public static final String TAG = "BPackageManagerService";
    public static BPackageManagerService sService = new BPackageManagerService();
    private static final BUserManagerService sUserManager = BUserManagerService.get();
    private final ComponentResolver mComponentResolver;
    final Object mInstallLock;
    private final BroadcastReceiver mPackageChangedHandler;
    private final List<PackageMonitor> mPackageMonitors;
    final Map<String, BPackageSettings> mPackages;
    private final Settings mSettings;

    public BPackageManagerService() {
        Settings settings = new Settings();
        this.mSettings = settings;
        this.mPackageMonitors = new ArrayList();
        this.mPackages = settings.mPackages;
        this.mInstallLock = new Object();
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver(this) { // from class: com.gbox.core.system.pm.BPackageManagerService.1
            final BPackageManagerService this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if ("android.intent.action.PACKAGE_ADDED".equals(action) || "android.intent.action.PACKAGE_REMOVED".equals(action)) {
                    this.this$0.mSettings.scanPackage();
                }
            }
        };
        this.mPackageChangedHandler = broadcastReceiver;
        this.mComponentResolver = new ComponentResolver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        GBoxCore.getContext().registerReceiver(broadcastReceiver, intentFilter);
    }

    private ResolveInfo chooseBestActivity(Intent intent, String str, int i, List<ResolveInfo> list) {
        if (list != null) {
            int size = list.size();
            if (size == 1) {
                return list.get(0);
            }
            if (size > 1) {
                ResolveInfo resolveInfo = list.get(0);
                ResolveInfo resolveInfo2 = list.get(1);
                if (resolveInfo.priority == resolveInfo2.priority && resolveInfo.preferredOrder == resolveInfo2.preferredOrder && resolveInfo.isDefault == resolveInfo2.isDefault) {
                    return null;
                }
                return list.get(0);
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String fixProcessName(String str, String str2) {
        return str2 == null ? str : str2;
    }

    public static BPackageManagerService get() {
        return sService;
    }

    private ActivityInfo getActivity(ComponentName componentName, int i, int i2) {
        int updateFlags = updateFlags(i, i2);
        synchronized (this.mPackages) {
            BPackage.Activity activity = this.mComponentResolver.getActivity(componentName);
            if (activity != null) {
                BPackageSettings bPackageSettings = this.mSettings.mPackages.get(componentName.getPackageName());
                if (bPackageSettings == null) {
                    return null;
                }
                return PackageManagerCompat.generateActivityInfo(activity, updateFlags, bPackageSettings.readUserState(i2), i2);
            }
            return null;
        }
    }

    private List<ApplicationInfo> getInstalledApplicationsListInternal(int i, int i2, int i3) {
        ArrayList arrayList;
        ApplicationInfo generateApplicationInfo;
        if (sUserManager.exists(i2)) {
            synchronized (this.mPackages) {
                arrayList = new ArrayList(this.mPackages.size());
                for (BPackageSettings bPackageSettings : this.mPackages.values()) {
                    if (!GmsCore.isGoogleAppOrService(bPackageSettings.pkg.packageName) && (generateApplicationInfo = PackageManagerCompat.generateApplicationInfo(bPackageSettings.pkg, i, bPackageSettings.readUserState(i2), i2)) != null) {
                        arrayList.add(generateApplicationInfo);
                    }
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    /* JADX WARN: Finally extract failed */
    private InstallResult installPackageAsUserLocked(String str, InstallOption installOption, int i) {
        File file;
        StringBuilder sb;
        InstallResult installResult;
        long currentTimeMillis = System.currentTimeMillis();
        InstallResult installResult2 = new InstallResult();
        File file2 = null;
        try {
            BUserManagerService bUserManagerService = sUserManager;
            if (!bUserManagerService.exists(i)) {
                bUserManagerService.createUser(i);
            }
            if (installOption.isFlag(8)) {
                File cacheDir = GEnvironment.getCacheDir();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(UUID.randomUUID().toString());
                sb2.append(".apk");
                File file3 = new File(cacheDir, sb2.toString());
                try {
                    FileUtils.copyFile(GBoxCore.getContext().getContentResolver().openInputStream(Uri.parse(str)), file3);
                    file = file3;
                } catch (Throwable th) {
                    th = th;
                    file2 = file3;
                    try {
                        th.printStackTrace();
                        if (file2 != null && installOption.isFlag(8)) {
                            FileUtils.deleteDir(file2);
                        }
                        Slog.d(TAG, "install finish: " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
                        return installResult2;
                    } catch (Throwable th2) {
                        if (file2 != null && installOption.isFlag(8)) {
                            FileUtils.deleteDir(file2);
                        }
                        Slog.d(TAG, "install finish: " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
                        throw th2;
                    }
                }
            } else {
                file = new File(str);
            }
            File file4 = file;
            if (!installOption.isFlag(4) || i == -4) {
                if (installOption.isFlag(4)) {
                    File file5 = file;
                    if (!XposedParserCompat.isXPModule(file.getAbsolutePath())) {
                        File file6 = file;
                        File file7 = file;
                        File file8 = file;
                        InstallResult installError = new InstallResult().installError("not a XP module");
                        if (installOption.isFlag(8)) {
                            FileUtils.deleteDir(file);
                        }
                        sb = new StringBuilder("install finish: ");
                        installResult = installError;
                    }
                }
                PackageInfo packageArchiveInfo = GBoxCore.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0);
                if (packageArchiveInfo == null) {
                    InstallResult installError2 = installResult2.installError("getPackageArchiveInfo error.Please check whether APK is normal.");
                    if (installOption.isFlag(8)) {
                        FileUtils.deleteDir(file);
                    }
                    sb = new StringBuilder("install finish: ");
                    installResult = installError2;
                } else if (AbiUtils.isSupport(file)) {
                    PackageParser.Package parserApk = parserApk(file.getAbsolutePath());
                    if (parserApk == null) {
                        InstallResult installError3 = installResult2.installError("parser apk error.");
                        if (installOption.isFlag(8)) {
                            FileUtils.deleteDir(file);
                        }
                        sb = new StringBuilder("install finish: ");
                        installResult = installError3;
                    } else {
                        installResult2.packageName = parserApk.packageName;
                        File file9 = file;
                        if (installOption.isFlag(1)) {
                            File file10 = file;
                            parserApk.applicationInfo = GBoxCore.getPackageManager().getPackageInfo(parserApk.packageName, 0).applicationInfo;
                        }
                        File file11 = file;
                        BPackageSettings packageLPw = this.mSettings.getPackageLPw(parserApk.packageName, parserApk, installOption);
                        File file12 = file;
                        GProcessManagerService.get().killPackageAsUser(parserApk.packageName, i);
                        File file13 = file;
                        if (BPackageInstallerService.get().installPackageAsUser(packageLPw, i) >= 0) {
                            File file14 = file;
                            synchronized (this.mPackages) {
                                packageLPw.setInstalled(true, i);
                                packageLPw.save();
                            }
                            File file15 = file;
                            this.mComponentResolver.removeAllComponents(packageLPw.pkg);
                            File file16 = file;
                            this.mComponentResolver.addAllComponents(packageLPw.pkg);
                            File file17 = file;
                            this.mSettings.scanPackage(parserApk.packageName);
                            File file18 = file;
                            onPackageInstalled(packageLPw.pkg.packageName, i);
                            if (installOption.isFlag(8)) {
                                FileUtils.deleteDir(file);
                            }
                            Slog.d(TAG, "install finish: " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
                            return installResult2;
                        }
                        File file19 = file;
                        InstallResult installError4 = installResult2.installError("install apk error.");
                        if (installOption.isFlag(8)) {
                            FileUtils.deleteDir(file);
                        }
                        sb = new StringBuilder("install finish: ");
                        installResult = installError4;
                    }
                } else {
                    File file20 = file;
                    File file21 = file;
                    StringBuilder sb3 = new StringBuilder();
                    File file22 = file;
                    sb3.append((Object) packageArchiveInfo.applicationInfo.loadLabel(GBoxCore.getPackageManager()));
                    File file23 = file;
                    sb3.append("(");
                    File file24 = file;
                    sb3.append(packageArchiveInfo.packageName);
                    File file25 = file;
                    sb3.append(")");
                    File file26 = file;
                    String sb4 = sb3.toString();
                    File file27 = file;
                    String str2 = packageArchiveInfo.packageName;
                    File file28 = file;
                    File file29 = file;
                    StringBuilder sb5 = new StringBuilder();
                    File file30 = file;
                    sb5.append(sb4);
                    File file31 = file;
                    sb5.append(GBoxCore.isBit() ? " Not Support 32Bit" : "Not Support 64Bit");
                    File file32 = file;
                    InstallResult installError5 = installResult2.installError(str2, sb5.toString());
                    if (installOption.isFlag(8)) {
                        FileUtils.deleteDir(file);
                    }
                    sb = new StringBuilder("install finish: ");
                    installResult = installError5;
                }
            } else {
                File file33 = file;
                File file34 = file;
                InstallResult installError6 = new InstallResult().installError("Please install the XP module in XP module management");
                if (installOption.isFlag(8)) {
                    FileUtils.deleteDir(file);
                }
                sb = new StringBuilder("install finish: ");
                installResult = installError6;
            }
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            sb.append("ms");
            Slog.d(TAG, sb.toString());
            return installResult;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private PackageParser.Package parserApk(String str) {
        try {
            PackageParser createParser = PackageParserCompat.createParser(new File(str));
            PackageParser.Package parsePackage = PackageParserCompat.parsePackage(createParser, new File(str), 0);
            PackageParserCompat.collectCertificates(createParser, parsePackage, 0);
            return parsePackage;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private List<ResolveInfo> queryIntentActivities(Intent intent, String str, int i, int i2) {
        List<ResolveInfo> queryActivities;
        ComponentName component = intent.getComponent();
        ComponentName componentName = component;
        Intent intent2 = intent;
        if (component == null) {
            componentName = component;
            intent2 = intent;
            if (intent.getSelector() != null) {
                intent2 = intent.getSelector();
                componentName = intent2.getComponent();
            }
        }
        if (componentName != null) {
            ArrayList arrayList = new ArrayList(1);
            ActivityInfo activity = getActivity(componentName, i, i2);
            if (activity != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.activityInfo = activity;
                arrayList.add(resolveInfo);
                return arrayList;
            }
        }
        synchronized (this.mPackages) {
            queryActivities = this.mComponentResolver.queryActivities(intent2, str, i, i2);
        }
        return queryActivities;
    }

    private List<ResolveInfo> queryIntentServicesInternal(Intent intent, String str, int i, int i2) {
        ComponentName component = intent.getComponent();
        ComponentName componentName = component;
        Intent intent2 = intent;
        if (component == null) {
            componentName = component;
            intent2 = intent;
            if (intent.getSelector() != null) {
                intent2 = intent.getSelector();
                componentName = intent2.getComponent();
            }
        }
        if (componentName != null) {
            ArrayList arrayList = new ArrayList(1);
            ServiceInfo serviceInfo = getServiceInfo(componentName, i, i2);
            if (serviceInfo != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.serviceInfo = serviceInfo;
                arrayList.add(resolveInfo);
            }
            return arrayList;
        }
        synchronized (this.mPackages) {
            String str2 = intent2.getPackage();
            if (str2 == null) {
                return this.mComponentResolver.queryServices(intent2, str, i, i2);
            }
            BPackageSettings bPackageSettings = this.mPackages.get(str2);
            if (bPackageSettings == null) {
                return Collections.emptyList();
            }
            return this.mComponentResolver.queryServices(intent2, str, i, bPackageSettings.pkg.services, i2);
        }
    }

    private int updateFlags(int i, int i2) {
        if ((i & 786432) == 0) {
            i |= 786432;
        }
        return i;
    }

    public void addPackageMonitor(PackageMonitor packageMonitor) {
        this.mPackageMonitors.add(packageMonitor);
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public void clearPackage(String str, int i) {
        if (isInstalled(str, i)) {
            GProcessManagerService.get().killPackageAsUser(str, i);
            BPackageSettings bPackageSettings = this.mPackages.get(str);
            if (bPackageSettings == null) {
                return;
            }
            BPackageInstallerService.get().clearPackage(bPackageSettings, i);
        }
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public void deleteUser(int i) throws RemoteException {
        synchronized (this.mPackages) {
            for (BPackageSettings bPackageSettings : this.mPackages.values()) {
                uninstallPackageAsUser(bPackageSettings.pkg.packageName, i);
            }
        }
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public ActivityInfo getActivityInfo(ComponentName componentName, int i, int i2) {
        if (sUserManager.exists(i2)) {
            synchronized (this.mPackages) {
                BPackage.Activity activity = this.mComponentResolver.getActivity(componentName);
                if (activity != null) {
                    BPackageSettings bPackageSettings = this.mPackages.get(componentName.getPackageName());
                    if (bPackageSettings == null) {
                        return null;
                    }
                    return PackageManagerCompat.generateActivityInfo(activity, i, bPackageSettings.readUserState(i2), i2);
                }
                return null;
            }
        }
        return null;
    }

    public int getAppId(String str) {
        BPackageSettings bPackageSettings = this.mPackages.get(str);
        if (bPackageSettings != null) {
            return bPackageSettings.appId;
        }
        return -1;
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public ApplicationInfo getApplicationInfo(String str, int i, int i2) {
        if (sUserManager.exists(i2)) {
            if (Objects.equals(str, GBoxCore.getHostPkg())) {
                try {
                    return GBoxCore.getPackageManager().getApplicationInfo(str, i);
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                    return null;
                }
            }
            int updateFlags = updateFlags(i, i2);
            synchronized (this.mPackages) {
                BPackageSettings bPackageSettings = this.mPackages.get(str);
                if (bPackageSettings != null) {
                    return PackageManagerCompat.generateApplicationInfo(bPackageSettings.pkg, updateFlags, bPackageSettings.readUserState(i2), i2);
                }
                return null;
            }
        }
        return null;
    }

    public BPackageSettings getBPackageSetting(String str) {
        return this.mPackages.get(str);
    }

    public List<BPackageSettings> getBPackageSettings() {
        return new ArrayList(this.mPackages.values());
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public List<ApplicationInfo> getInstalledApplications(int i, int i2) {
        return getInstalledApplicationsListInternal(i, i2, Binder.getCallingUid());
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public List<PackageInfo> getInstalledPackages(int i, int i2) {
        ArrayList arrayList;
        Binder.getCallingUid();
        if (sUserManager.exists(i2)) {
            synchronized (this.mPackages) {
                ArrayList arrayList2 = new ArrayList(this.mPackages.size());
                for (BPackageSettings bPackageSettings : this.mPackages.values()) {
                    PackageInfo packageInfo = getPackageInfo(bPackageSettings.pkg.packageName, i, i2);
                    if (packageInfo != null) {
                        arrayList2.add(packageInfo);
                    }
                }
                arrayList = new ArrayList(arrayList2);
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public List<InstalledPackage> getInstalledPackagesAsUser(int i) {
        ArrayList arrayList;
        if (sUserManager.exists(i)) {
            synchronized (this.mPackages) {
                arrayList = new ArrayList();
                for (BPackageSettings bPackageSettings : this.mPackages.values()) {
                    if (bPackageSettings.getInstalled(i) && !GmsCore.isGoogleAppOrService(bPackageSettings.pkg.packageName)) {
                        InstalledPackage installedPackage = new InstalledPackage();
                        installedPackage.userId = i;
                        installedPackage.packageName = bPackageSettings.pkg.packageName;
                        arrayList.add(installedPackage);
                    }
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public PackageInfo getPackageInfo(String str, int i, int i2) {
        BPackageSettings bPackageSettings;
        if (sUserManager.exists(i2)) {
            if (Objects.equals(str, GBoxCore.getHostPkg())) {
                try {
                    return GBoxCore.getPackageManager().getPackageInfo(str, i);
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                    return null;
                }
            }
            int updateFlags = updateFlags(i, i2);
            synchronized (this.mPackages) {
                bPackageSettings = this.mPackages.get(str);
            }
            if (bPackageSettings != null) {
                return PackageManagerCompat.generatePackageInfo(bPackageSettings, updateFlags, bPackageSettings.readUserState(i2), i2);
            }
            return null;
        }
        return null;
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public String[] getPackagesForUid(int i, int i2) {
        String[] strArr;
        ProcessRecord findProcessByPid;
        if (sUserManager.exists(i2)) {
            synchronized (this.mPackages) {
                ArrayList arrayList = new ArrayList();
                for (BPackageSettings bPackageSettings : this.mPackages.values()) {
                    String str = bPackageSettings.pkg.packageName;
                    if (bPackageSettings.getInstalled(i2) && getAppId(str) == i) {
                        arrayList.add(str);
                    }
                }
                if (arrayList.isEmpty() && (findProcessByPid = GProcessManagerService.get().findProcessByPid(getCallingPid())) != null) {
                    arrayList.add(findProcessByPid.getPackageName());
                }
                strArr = (String[]) arrayList.toArray(new String[0]);
            }
            return strArr;
        }
        return new String[0];
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public ProviderInfo getProviderInfo(ComponentName componentName, int i, int i2) {
        if (sUserManager.exists(i2)) {
            synchronized (this.mPackages) {
                BPackage.Provider provider = this.mComponentResolver.getProvider(componentName);
                if (provider != null) {
                    BPackageSettings bPackageSettings = this.mPackages.get(componentName.getPackageName());
                    if (bPackageSettings == null) {
                        return null;
                    }
                    return PackageManagerCompat.generateProviderInfo(provider, i, bPackageSettings.readUserState(i2), i2);
                }
                return null;
            }
        }
        return null;
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public ActivityInfo getReceiverInfo(ComponentName componentName, int i, int i2) {
        if (sUserManager.exists(i2)) {
            synchronized (this.mPackages) {
                BPackage.Activity receiver = this.mComponentResolver.getReceiver(componentName);
                if (receiver != null) {
                    BPackageSettings bPackageSettings = this.mPackages.get(componentName.getPackageName());
                    if (bPackageSettings == null) {
                        return null;
                    }
                    return PackageManagerCompat.generateActivityInfo(receiver, i, bPackageSettings.readUserState(i2), i2);
                }
                return null;
            }
        }
        return null;
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public ServiceInfo getServiceInfo(ComponentName componentName, int i, int i2) {
        if (sUserManager.exists(i2)) {
            synchronized (this.mPackages) {
                BPackage.Service service = this.mComponentResolver.getService(componentName);
                if (service != null) {
                    BPackageSettings bPackageSettings = this.mPackages.get(componentName.getPackageName());
                    if (bPackageSettings == null) {
                        return null;
                    }
                    return PackageManagerCompat.generateServiceInfo(service, i, bPackageSettings.readUserState(i2), i2);
                }
                return null;
            }
        }
        return null;
    }

    Settings getSettings() {
        return this.mSettings;
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public InstallResult installPackageAsUser(String str, InstallOption installOption, int i) {
        InstallResult installPackageAsUserLocked;
        synchronized (this.mInstallLock) {
            installPackageAsUserLocked = installPackageAsUserLocked(str, installOption, i);
        }
        return installPackageAsUserLocked;
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public boolean isInstalled(String str, int i) {
        if (sUserManager.exists(i)) {
            synchronized (this.mPackages) {
                BPackageSettings bPackageSettings = this.mPackages.get(str);
                if (bPackageSettings == null) {
                    return false;
                }
                return bPackageSettings.getInstalled(i);
            }
        }
        return false;
    }

    void onPackageInstalled(String str, int i) {
        for (PackageMonitor packageMonitor : this.mPackageMonitors) {
            packageMonitor.onPackageInstalled(str, i);
        }
        Slog.d(TAG, "onPackageInstalled: " + str + ", userId: " + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onPackageUninstalled(String str, boolean z, int i) {
        for (PackageMonitor packageMonitor : this.mPackageMonitors) {
            packageMonitor.onPackageUninstalled(str, z, i);
        }
        Slog.d(TAG, "onPackageUninstalled: " + str + ", userId: " + i);
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public List<ResolveInfo> queryBroadcastReceivers(Intent intent, int i, String str, int i2) {
        if (sUserManager.exists(i2)) {
            ComponentName component = intent.getComponent();
            ComponentName componentName = component;
            Intent intent2 = intent;
            if (component == null) {
                componentName = component;
                intent2 = intent;
                if (intent.getSelector() != null) {
                    intent2 = intent.getSelector();
                    componentName = intent2.getComponent();
                }
            }
            if (componentName != null) {
                ArrayList arrayList = new ArrayList(1);
                ActivityInfo receiverInfo = getReceiverInfo(componentName, i, i2);
                if (receiverInfo != null) {
                    ResolveInfo resolveInfo = new ResolveInfo();
                    resolveInfo.activityInfo = receiverInfo;
                    arrayList.add(resolveInfo);
                }
                return arrayList;
            }
            synchronized (this.mPackages) {
                BPackageSettings bPackageSettings = this.mPackages.get(intent2.getPackage());
                if (bPackageSettings == null) {
                    return this.mComponentResolver.queryReceivers(intent2, str, i, i2);
                }
                return this.mComponentResolver.queryReceivers(intent2, str, i, bPackageSettings.pkg.receivers, i2);
            }
        }
        return Collections.emptyList();
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public List<ProviderInfo> queryContentProviders(String str, int i, int i2, int i3) {
        if (sUserManager.exists(i3)) {
            ArrayList arrayList = new ArrayList();
            if (TextUtils.isEmpty(str)) {
                return arrayList;
            }
            arrayList.addAll(this.mComponentResolver.queryProviders(str, (String) null, i2, i3));
            return arrayList;
        }
        return Collections.emptyList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c1, code lost:
        if (r8.size() == 0) goto L35;
     */
    @Override // com.gbox.core.system.pm.IBPackageManagerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<android.content.pm.ResolveInfo> queryIntentActivities(android.content.Intent r8, int r9, java.lang.String r10, int r11) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gbox.core.system.pm.BPackageManagerService.queryIntentActivities(android.content.Intent, int, java.lang.String, int):java.util.List");
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public List<ResolveInfo> queryIntentServices(Intent intent, int i, int i2) {
        return queryIntentServicesInternal(intent, intent.resolveTypeIfNeeded(GBoxCore.getContext().getContentResolver()), i, i2);
    }

    public void removePackageMonitor(PackageMonitor packageMonitor) {
        this.mPackageMonitors.remove(packageMonitor);
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public ResolveInfo resolveActivity(Intent intent, int i, String str, int i2) {
        if (sUserManager.exists(i2)) {
            return chooseBestActivity(intent, str, i, queryIntentActivities(intent, str, i, i2));
        }
        return null;
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public ProviderInfo resolveContentProvider(String str, int i, int i2) {
        if (sUserManager.exists(i2)) {
            return this.mComponentResolver.queryProvider(str, i, i2);
        }
        return null;
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public ResolveInfo resolveIntent(Intent intent, String str, int i, int i2) {
        if (sUserManager.exists(i2)) {
            return chooseBestActivity(intent, str, i, queryIntentActivities(intent, str, i, i2));
        }
        return null;
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public ResolveInfo resolveService(Intent intent, int i, String str, int i2) {
        List<ResolveInfo> queryIntentServicesInternal;
        if (sUserManager.exists(i2) && (queryIntentServicesInternal = queryIntentServicesInternal(intent, str, i, i2)) != null && queryIntentServicesInternal.size() >= 1) {
            return queryIntentServicesInternal.get(0);
        }
        return null;
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public void stopPackage(String str, int i) {
        GProcessManagerService.get().killPackageAsUser(str, i);
    }

    @Override // com.gbox.core.system.ISystemService
    public void systemReady() {
        this.mSettings.scanPackage();
        for (BPackageSettings bPackageSettings : this.mPackages.values()) {
            this.mComponentResolver.removeAllComponents(bPackageSettings.pkg);
            this.mComponentResolver.addAllComponents(bPackageSettings.pkg);
        }
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public void uninstallPackage(String str) {
        synchronized (this.mInstallLock) {
            synchronized (this.mPackages) {
                BPackageSettings bPackageSettings = this.mPackages.get(str);
                if (bPackageSettings == null) {
                    return;
                }
                GProcessManagerService.get().killAllByPackageName(str);
                if (bPackageSettings.installOption.isFlag(4)) {
                    for (BUserInfo bUserInfo : BUserManagerService.get().getAllUsers()) {
                        if (BPackageInstallerService.get().uninstallPackageAsUser(bPackageSettings, true, bUserInfo.id) >= 0) {
                            onPackageUninstalled(str, true, bUserInfo.id);
                        }
                    }
                } else {
                    for (Integer num : bPackageSettings.getUserIds()) {
                        if (BPackageInstallerService.get().uninstallPackageAsUser(bPackageSettings, true, num.intValue()) >= 0) {
                            onPackageUninstalled(str, true, num.intValue());
                        }
                    }
                }
                this.mSettings.removePackage(str);
                this.mComponentResolver.removeAllComponents(bPackageSettings.pkg);
            }
        }
    }

    @Override // com.gbox.core.system.pm.IBPackageManagerService
    public void uninstallPackageAsUser(String str, int i) throws RemoteException {
        synchronized (this.mInstallLock) {
            synchronized (this.mPackages) {
                BPackageSettings bPackageSettings = this.mPackages.get(str);
                if (bPackageSettings == null) {
                    return;
                }
                if (!bPackageSettings.installOption.isFlag(4) || i == -4) {
                    if (isInstalled(str, i)) {
                        boolean z = true;
                        if (bPackageSettings.getUserState().size() > 1) {
                            z = false;
                        }
                        GProcessManagerService.get().killPackageAsUser(str, i);
                        BPackageInstallerService.get().uninstallPackageAsUser(bPackageSettings, z, i);
                        if (z) {
                            this.mSettings.removePackage(str);
                            this.mComponentResolver.removeAllComponents(bPackageSettings.pkg);
                        } else {
                            bPackageSettings.removeUser(i);
                            bPackageSettings.save();
                        }
                        onPackageUninstalled(str, z, i);
                    }
                }
            }
        }
    }
}
