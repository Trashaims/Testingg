package com.gbox;

import android.app.ActivityManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import androidx.core.internal.view.SupportMenu;
import black.android.app.BRActivityThread;
import black.android.os.BRUserHandle;
import com.gbox.app.LauncherActivity;
import com.gbox.app.configuration.AppLifecycleCallback;
import com.gbox.app.configuration.ClientConfiguration;
import com.gbox.core.GmsCore;
import com.gbox.core.env.GEnvironment;
import com.gbox.core.system.DaemonService;
import com.gbox.core.system.ServiceManager;
import com.gbox.core.system.user.BUserInfo;
import com.gbox.entity.pm.InstallOption;
import com.gbox.entity.pm.InstallResult;
import com.gbox.entity.pm.InstalledModule;
import com.gbox.fake.delegate.ContentProviderDelegate;
import com.gbox.fake.frameworks.BActivityManager;
import com.gbox.fake.frameworks.BJobManager;
import com.gbox.fake.frameworks.BPackageManager;
import com.gbox.fake.frameworks.BStorageManager;
import com.gbox.fake.frameworks.BUserManager;
import com.gbox.fake.frameworks.BXposedManager;
import com.gbox.fake.hook.HookManager;
import com.gbox.proxy.ProxyManifest;
import com.gbox.utils.FileUtils;
import com.gbox.utils.ShellUtils;
import com.gbox.utils.Slog;
import com.gbox.utils.compat.BuildCompat;
import com.gbox.utils.compat.BundleCompat;
import com.gbox.utils.compat.XposedParserCompat;
import com.gbox.utils.provider.ProviderCall;
import java.io.File;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.weishu.reflection.Reflection;
/* loaded from: classes.jar:com/gbox/GBoxCore.class */
public class GBoxCore extends ClientConfiguration {
    public static final String TAG = "GBoxCore";
    private static final GBoxCore sBlackBoxCore = new GBoxCore();
    private static Context sContext;
    private ClientConfiguration mClientConfiguration;
    private Thread.UncaughtExceptionHandler mExceptionHandler;
    private ProcessType mProcessType;
    private final Map<String, IBinder> mServices = new HashMap();
    private final List<AppLifecycleCallback> mAppLifecycleCallbacks = new ArrayList();
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final int mHostUid = Process.myUid();
    private final int mHostUserId = BRUserHandle.get().myUserId().intValue();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.jar:com/gbox/GBoxCore$ProcessType.class */
    public enum ProcessType {
        Server,
        BAppClient,
        Main
    }

    public static GBoxCore get() {
        return sBlackBoxCore;
    }

    public static BActivityManager getBActivityManager() {
        return BActivityManager.get();
    }

    public static BJobManager getBJobManager() {
        return BJobManager.get();
    }

    public static BPackageManager getBPackageManager() {
        return BPackageManager.get();
    }

    public static BStorageManager getBStorageManager() {
        return BStorageManager.get();
    }

    public static Context getContext() {
        return sContext;
    }

    public static String getHostPkg() {
        return get().getHostPackageName();
    }

    public static int getHostUid() {
        return get().mHostUid;
    }

    public static int getHostUserId() {
        return get().mHostUserId;
    }

    public static PackageManager getPackageManager() {
        return sContext.getPackageManager();
    }

    private static String getProcessName(Context context) {
        String str;
        int myPid = Process.myPid();
        Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses().iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (next.pid == myPid) {
                str = next.processName;
                break;
            }
        }
        if (str != null) {
            return str;
        }
        throw new RuntimeException("processName = null");
    }

    private void initNotificationManager() {
        NotificationManager notificationManager = (NotificationManager) getContext().getSystemService("notification");
        String str = getContext().getPackageName() + ".gbox_core";
        if (BuildCompat.isOreo()) {
            NotificationChannel m = GBoxCore$$ExternalSyntheticApiModelOutline0.m(str, "gbox_core", 4);
            m.enableLights(true);
            m.setLightColor(SupportMenu.CATEGORY_MASK);
            m.setShowBadge(true);
            m.setLockscreenVisibility(1);
            notificationManager.createNotificationChannel(m);
        }
    }

    public static boolean isBit() {
        boolean is64Bit;
        if (BuildCompat.isM()) {
            is64Bit = Process.is64Bit();
            return is64Bit;
        }
        return Build.CPU_ABI.equals("arm64-v8a");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$startLogcat$0() {
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
        File file = new File(externalStoragePublicDirectory, getContext().getPackageName() + "_logcat.txt");
        FileUtils.deleteDir(file);
        ShellUtils.execCommand("logcat -c", false);
        ShellUtils.execCommand("logcat -f " + file.getAbsolutePath(), false);
    }

    public static Object mainThread() {
        return BRActivityThread.get().currentActivityThread();
    }

    private void startLogcat() {
        new Thread(new Runnable() { // from class: com.gbox.GBoxCore$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                GBoxCore.lambda$startLogcat$0();
            }
        }).start();
    }

    public void addAppLifecycleCallback(AppLifecycleCallback appLifecycleCallback) {
        this.mAppLifecycleCallbacks.add(appLifecycleCallback);
    }

    public void clearPackage(String str, int i) {
        BPackageManager.get().clearPackage(str, i);
    }

    public BUserInfo createUser(int i) {
        return BUserManager.get().createUser(i);
    }

    public void deleteUser(int i) {
        BUserManager.get().deleteUser(i);
    }

    public void doAttachBaseContext(Context context, ClientConfiguration clientConfiguration) {
        if (clientConfiguration == null) {
            throw new IllegalArgumentException("ClientConfiguration is null!");
        }
        Reflection.unseal(context);
        sContext = context;
        this.mClientConfiguration = clientConfiguration;
        initNotificationManager();
        String processName = getProcessName(getContext());
        if (processName.equals(getHostPkg())) {
            this.mProcessType = ProcessType.Main;
            startLogcat();
        } else if (processName.endsWith(getContext().getString(R.string.gbox_service_name))) {
            this.mProcessType = ProcessType.Server;
        } else {
            this.mProcessType = ProcessType.BAppClient;
        }
        if (get().isBlackProcess()) {
            GEnvironment.load();
        }
        if (isServerProcess() && clientConfiguration.isEnableDaemonService()) {
            Intent intent = new Intent(getContext(), DaemonService.class);
            if (BuildCompat.isU()) {
                getContext().startForegroundService(intent);
            } else if (BuildCompat.isOreo()) {
                getContext().startForegroundService(intent);
            } else {
                getContext().startService(intent);
            }
        }
        HookManager.get().init();
    }

    public void doCreate() {
        if (isBlackProcess()) {
            ContentProviderDelegate.init();
        }
        if (isServerProcess()) {
            return;
        }
        ServiceManager.initBlackManager();
    }

    public List<AppLifecycleCallback> getAppLifecycleCallbacks() {
        return this.mAppLifecycleCallbacks;
    }

    public Thread.UncaughtExceptionHandler getExceptionHandler() {
        return this.mExceptionHandler;
    }

    public Handler getHandler() {
        return this.mHandler;
    }

    @Override // com.gbox.app.configuration.ClientConfiguration
    public String getHostPackageName() {
        return this.mClientConfiguration.getHostPackageName();
    }

    public List<ApplicationInfo> getInstalledApplications(int i, int i2) {
        return getBPackageManager().getInstalledApplications(i, i2);
    }

    public List<PackageInfo> getInstalledPackages(int i, int i2) {
        return getBPackageManager().getInstalledPackages(i, i2);
    }

    public List<InstalledModule> getInstalledXPModules() {
        return BXposedManager.get().getInstalledModules();
    }

    public IBinder getService(String str) {
        IBinder iBinder = this.mServices.get(str);
        if (iBinder == null || !iBinder.isBinderAlive()) {
            Bundle bundle = new Bundle();
            bundle.putString("_B_|_server_name_", str);
            IBinder binder = BundleCompat.getBinder(ProviderCall.callSafely(ProxyManifest.getBindProvider(), "VM", null, bundle), "_B_|_server_");
            Slog.d(TAG, "getService: " + str + ", " + binder);
            this.mServices.put(str, binder);
            return binder;
        }
        return iBinder;
    }

    public List<BUserInfo> getUsers() {
        return BUserManager.get().getUsers();
    }

    public InstallResult installGms(int i) {
        return GmsCore.installGApps(i);
    }

    public InstallResult installPackageAsUser(Uri uri, int i) {
        return getBPackageManager().installPackageAsUser(uri.toString(), InstallOption.installByStorage().makeUriFile(), i);
    }

    public InstallResult installPackageAsUser(File file, int i) {
        return getBPackageManager().installPackageAsUser(file.getAbsolutePath(), InstallOption.installByStorage(), i);
    }

    public InstallResult installPackageAsUser(String str, int i) {
        try {
            return getBPackageManager().installPackageAsUser(getPackageManager().getPackageInfo(str, 0).applicationInfo.sourceDir, InstallOption.installBySystem(), i);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return new InstallResult().installError(e.getMessage());
        }
    }

    public InstallResult installXPModule(Uri uri) {
        return getBPackageManager().installPackageAsUser(uri.toString(), InstallOption.installByStorage().makeXposed().makeUriFile(), -4);
    }

    public InstallResult installXPModule(File file) {
        return getBPackageManager().installPackageAsUser(file.getAbsolutePath(), InstallOption.installByStorage().makeXposed(), -4);
    }

    public InstallResult installXPModule(String str) {
        try {
            return getBPackageManager().installPackageAsUser(getPackageManager().getPackageInfo(str, 0).applicationInfo.sourceDir, InstallOption.installBySystem().makeXposed(), -4);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return new InstallResult().installError(e.getMessage());
        }
    }

    public boolean isBlackProcess() {
        return this.mProcessType == ProcessType.BAppClient;
    }

    @Override // com.gbox.app.configuration.ClientConfiguration
    public boolean isHideRoot() {
        return this.mClientConfiguration.isHideRoot();
    }

    @Override // com.gbox.app.configuration.ClientConfiguration
    public boolean isHideXposed() {
        return this.mClientConfiguration.isHideXposed();
    }

    public boolean isInstallGms(int i) {
        return GmsCore.isInstalledGoogleService(i);
    }

    public boolean isInstalled(String str, int i) {
        return getBPackageManager().isInstalled(str, i);
    }

    public boolean isInstalledXposedModule(String str) {
        return isInstalled(str, -4);
    }

    public boolean isMainProcess() {
        return this.mProcessType == ProcessType.Main;
    }

    public boolean isModuleEnable(String str) {
        return BXposedManager.get().isModuleEnable(str);
    }

    public boolean isServerProcess() {
        return this.mProcessType == ProcessType.Server;
    }

    public boolean isSupportGms() {
        return GmsCore.isSupportGms();
    }

    public boolean isXPEnable() {
        return BXposedManager.get().isXPEnable();
    }

    public boolean isXposedModule(File file) {
        return XposedParserCompat.isXPModule(file.getAbsolutePath());
    }

    public boolean launchApk(String str, int i) {
        Intent launchIntentForPackage = getBPackageManager().getLaunchIntentForPackage(str, i);
        if (launchIntentForPackage == null) {
            return false;
        }
        startActivity(launchIntentForPackage, i);
        return true;
    }

    public void removeAppLifecycleCallback(AppLifecycleCallback appLifecycleCallback) {
        this.mAppLifecycleCallbacks.remove(appLifecycleCallback);
    }

    @Override // com.gbox.app.configuration.ClientConfiguration
    public boolean requestInstallPackage(File file) {
        return this.mClientConfiguration.requestInstallPackage(file);
    }

    public void setExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.mExceptionHandler = uncaughtExceptionHandler;
    }

    public void setModuleEnable(String str, boolean z) {
        BXposedManager.get().setModuleEnable(str, z);
    }

    public void setXPEnable(boolean z) {
        BXposedManager.get().setXPEnable(z);
    }

    public void startActivity(Intent intent, int i) {
        if (this.mClientConfiguration.isEnableLauncherActivity()) {
            LauncherActivity.launch(intent, i);
        } else {
            getBActivityManager().startActivity(intent, i);
        }
    }

    public void stopPackage(String str, int i) {
        BPackageManager.get().stopPackage(str, i);
    }

    public boolean uninstallGms(int i) {
        GmsCore.uninstallGApps(i);
        return !GmsCore.isInstalledGoogleService(i);
    }

    public void uninstallPackage(String str) {
        getBPackageManager().uninstallPackage(str);
    }

    public void uninstallPackageAsUser(String str, int i) {
        getBPackageManager().uninstallPackageAsUser(str, i);
    }

    public void uninstallXPModule(String str) {
        uninstallPackage(str);
    }
}
