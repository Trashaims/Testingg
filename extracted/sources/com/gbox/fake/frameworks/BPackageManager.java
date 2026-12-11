package com.gbox.fake.frameworks;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.RemoteException;
import com.gbox.app.GActivityThread;
import com.gbox.core.system.ServiceManager;
import com.gbox.core.system.pm.IBPackageManagerService;
import com.gbox.entity.pm.InstallOption;
import com.gbox.entity.pm.InstallResult;
import com.gbox.entity.pm.InstalledPackage;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.jar:com/gbox/fake/frameworks/BPackageManager.class */
public class BPackageManager extends BlackManager<IBPackageManagerService> {
    private static final BPackageManager sPackageManager = new BPackageManager();

    private void crash(Throwable th) {
        th.printStackTrace();
    }

    public static BPackageManager get() {
        return sPackageManager;
    }

    public void clearPackage(String str, int i) {
        try {
            getService().clearPackage(str, i);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public ActivityInfo getActivityInfo(ComponentName componentName, int i, int i2) {
        try {
            return getService().getActivityInfo(componentName, i, i2);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    public ApplicationInfo getApplicationInfo(String str, int i, int i2) {
        try {
            return getService().getApplicationInfo(str, i, i2);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    public List<ApplicationInfo> getInstalledApplications(int i, int i2) {
        try {
            return getService().getInstalledApplications(i, i2);
        } catch (RemoteException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public List<PackageInfo> getInstalledPackages(int i, int i2) {
        try {
            return getService().getInstalledPackages(i, i2);
        } catch (RemoteException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public List<InstalledPackage> getInstalledPackagesAsUser(int i) {
        try {
            return getService().getInstalledPackagesAsUser(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x003e, code lost:
        if (r0.size() <= 0) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.content.Intent getLaunchIntentForPackage(java.lang.String r7, int r8) {
        /*
            r6 = this;
            android.content.Intent r0 = new android.content.Intent
            r1 = r0
            java.lang.String r2 = "android.intent.action.MAIN"
            r1.<init>(r2)
            r11 = r0
            r0 = r11
            java.lang.String r1 = "android.intent.category.INFO"
            android.content.Intent r0 = r0.addCategory(r1)
            r0 = r11
            r1 = r7
            android.content.Intent r0 = r0.setPackage(r1)
            r0 = r6
            r1 = r11
            r2 = 0
            r3 = r11
            android.content.Context r4 = com.gbox.GBoxCore.getContext()
            android.content.ContentResolver r4 = r4.getContentResolver()
            java.lang.String r3 = r3.resolveTypeIfNeeded(r4)
            r4 = r8
            java.util.List r0 = r0.queryIntentActivities(r1, r2, r3, r4)
            r10 = r0
            r0 = r10
            if (r0 == 0) goto L41
            r0 = r10
            r9 = r0
            r0 = r10
            int r0 = r0.size()
            if (r0 > 0) goto L6b
        L41:
            r0 = r11
            java.lang.String r1 = "android.intent.category.INFO"
            r0.removeCategory(r1)
            r0 = r11
            java.lang.String r1 = "android.intent.category.LAUNCHER"
            android.content.Intent r0 = r0.addCategory(r1)
            r0 = r11
            r1 = r7
            android.content.Intent r0 = r0.setPackage(r1)
            r0 = r6
            r1 = r11
            r2 = 0
            r3 = r11
            android.content.Context r4 = com.gbox.GBoxCore.getContext()
            android.content.ContentResolver r4 = r4.getContentResolver()
            java.lang.String r3 = r3.resolveTypeIfNeeded(r4)
            r4 = r8
            java.util.List r0 = r0.queryIntentActivities(r1, r2, r3, r4)
            r9 = r0
        L6b:
            r0 = r9
            if (r0 == 0) goto Lb3
            r0 = r9
            int r0 = r0.size()
            if (r0 > 0) goto L7b
            goto Lb3
        L7b:
            android.content.Intent r0 = new android.content.Intent
            r1 = r0
            r2 = r11
            r1.<init>(r2)
            r7 = r0
            r0 = r7
            r1 = 268435456(0x10000000, float:2.5243549E-29)
            android.content.Intent r0 = r0.setFlags(r1)
            r0 = r7
            r1 = r9
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            android.content.pm.ResolveInfo r1 = (android.content.pm.ResolveInfo) r1
            android.content.pm.ActivityInfo r1 = r1.activityInfo
            java.lang.String r1 = r1.packageName
            r2 = r9
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            android.content.pm.ResolveInfo r2 = (android.content.pm.ResolveInfo) r2
            android.content.pm.ActivityInfo r2 = r2.activityInfo
            java.lang.String r2 = r2.name
            android.content.Intent r0 = r0.setClassName(r1, r2)
            r0 = r7
            return r0
        Lb3:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gbox.fake.frameworks.BPackageManager.getLaunchIntentForPackage(java.lang.String, int):android.content.Intent");
    }

    public PackageInfo getPackageInfo(String str, int i, int i2) {
        try {
            return getService().getPackageInfo(str, i, i2);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    public String[] getPackagesForUid(int i) {
        try {
            return getService().getPackagesForUid(i, GActivityThread.getUserId());
        } catch (RemoteException e) {
            e.printStackTrace();
            return new String[0];
        }
    }

    public ProviderInfo getProviderInfo(ComponentName componentName, int i, int i2) {
        try {
            return getService().getProviderInfo(componentName, i, i2);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    public ActivityInfo getReceiverInfo(ComponentName componentName, int i, int i2) {
        try {
            return getService().getReceiverInfo(componentName, i, i2);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    public ServiceInfo getServiceInfo(ComponentName componentName, int i, int i2) {
        try {
            return getService().getServiceInfo(componentName, i, i2);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    @Override // com.gbox.fake.frameworks.BlackManager
    protected String getServiceName() {
        return ServiceManager.PACKAGE_MANAGER;
    }

    public InstallResult installPackageAsUser(String str, InstallOption installOption, int i) {
        try {
            return getService().installPackageAsUser(str, installOption, i);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    public boolean isInstalled(String str, int i) {
        try {
            return getService().isInstalled(str, i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<ResolveInfo> queryBroadcastReceivers(Intent intent, int i, String str, int i2) {
        try {
            return getService().queryBroadcastReceivers(intent, i, str, i2);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    public List<ProviderInfo> queryContentProviders(String str, int i, int i2, int i3) {
        try {
            return getService().queryContentProviders(str, i, i2, i3);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    public List<ResolveInfo> queryIntentActivities(Intent intent, int i, String str, int i2) {
        try {
            return getService().queryIntentActivities(intent, i, str, i2);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    public ResolveInfo resolveActivity(Intent intent, int i, String str, int i2) {
        try {
            return getService().resolveActivity(intent, i, str, i2);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    public ProviderInfo resolveContentProvider(String str, int i, int i2) {
        try {
            return getService().resolveContentProvider(str, i, i2);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    public ResolveInfo resolveIntent(Intent intent, String str, int i, int i2) {
        try {
            return getService().resolveIntent(intent, str, i, i2);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    public ResolveInfo resolveService(Intent intent, int i, String str, int i2) {
        try {
            return getService().resolveService(intent, i, str, i2);
        } catch (RemoteException e) {
            crash(e);
            return null;
        }
    }

    public void stopPackage(String str, int i) {
        try {
            getService().stopPackage(str, i);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void uninstallPackage(String str) {
        try {
            getService().uninstallPackage(str);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void uninstallPackageAsUser(String str, int i) {
        try {
            getService().uninstallPackageAsUser(str, i);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
