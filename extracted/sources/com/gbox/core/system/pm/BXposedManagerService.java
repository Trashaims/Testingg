package com.gbox.core.system.pm;

import android.content.pm.ApplicationInfo;
import android.os.Parcel;
import androidx.core.util.AtomicFile;
import com.gbox.core.env.GEnvironment;
import com.gbox.core.system.ISystemService;
import com.gbox.core.system.pm.IBXposedManagerService;
import com.gbox.entity.pm.InstalledModule;
import com.gbox.entity.pm.XposedConfig;
import com.gbox.utils.CloseUtils;
import com.gbox.utils.FileUtils;
import com.gbox.utils.compat.XposedParserCompat;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.jar:com/gbox/core/system/pm/BXposedManagerService.class */
public class BXposedManagerService extends IBXposedManagerService.Stub implements ISystemService, PackageMonitor {
    private static final BXposedManagerService sService = new BXposedManagerService();
    private BPackageManagerService mPms;
    private XposedConfig mXposedConfig;
    private final Object mLock = new Object();
    private final Map<String, InstalledModule> mCacheModule = new HashMap();

    public static BXposedManagerService get() {
        return sService;
    }

    private void loadModuleStateLr() {
        Parcel readToParcel;
        File xPModuleConf = GEnvironment.getXPModuleConf();
        if (!xPModuleConf.exists()) {
            this.mXposedConfig = new XposedConfig();
            saveModuleStateLw();
            return;
        }
        Parcel parcel = null;
        Parcel parcel2 = null;
        try {
            try {
                readToParcel = FileUtils.readToParcel(xPModuleConf);
                parcel2 = readToParcel;
                parcel = readToParcel;
                this.mXposedConfig = new XposedConfig(readToParcel);
            } catch (Exception e) {
                parcel2 = parcel;
                e.printStackTrace();
                if (parcel == null) {
                    return;
                }
            }
            if (readToParcel != null) {
                parcel = readToParcel;
                parcel.recycle();
            }
        } catch (Throwable th) {
            if (parcel2 != null) {
                parcel2.recycle();
            }
            throw th;
        }
    }

    private void saveModuleStateLw() {
        Parcel obtain = Parcel.obtain();
        AtomicFile atomicFile = new AtomicFile(GEnvironment.getXPModuleConf());
        FileOutputStream fileOutputStream = null;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                this.mXposedConfig.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                FileOutputStream startWrite = atomicFile.startWrite();
                FileUtils.writeParcelToOutput(obtain, startWrite);
                fileOutputStream = startWrite;
                fileOutputStream2 = startWrite;
                atomicFile.finishWrite(startWrite);
                obtain.recycle();
                CloseUtils.close(startWrite);
            } catch (Exception e) {
                fileOutputStream = fileOutputStream2;
                atomicFile.failWrite(fileOutputStream2);
                obtain.recycle();
                CloseUtils.close(fileOutputStream2);
            }
        } catch (Throwable th) {
            obtain.recycle();
            CloseUtils.close(fileOutputStream);
            throw th;
        }
    }

    @Override // com.gbox.core.system.pm.IBXposedManagerService
    public List<InstalledModule> getInstalledModules() {
        ArrayList arrayList;
        InstalledModule parseModule;
        List<ApplicationInfo> installedApplications = this.mPms.getInstalledApplications(128, -4);
        synchronized (this.mCacheModule) {
            for (ApplicationInfo applicationInfo : installedApplications) {
                if (!this.mCacheModule.containsKey(applicationInfo.packageName) && (parseModule = XposedParserCompat.parseModule(applicationInfo)) != null) {
                    this.mCacheModule.put(applicationInfo.packageName, parseModule);
                }
            }
            arrayList = new ArrayList(this.mCacheModule.values());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InstalledModule installedModule = (InstalledModule) it.next();
                installedModule.enable = isModuleEnable(installedModule.packageName);
            }
        }
        return arrayList;
    }

    @Override // com.gbox.core.system.pm.IBXposedManagerService
    public boolean isModuleEnable(String str) {
        boolean z;
        synchronized (this.mLock) {
            Boolean bool = this.mXposedConfig.moduleState.get(str);
            z = bool != null && bool.booleanValue();
        }
        return z;
    }

    @Override // com.gbox.core.system.pm.IBXposedManagerService
    public boolean isXPEnable() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mXposedConfig.enable;
        }
        return z;
    }

    @Override // com.gbox.core.system.pm.PackageMonitor
    public void onPackageInstalled(String str, int i) {
        if (i == -4 || i == -1) {
            synchronized (this.mCacheModule) {
                this.mCacheModule.remove(str);
            }
            synchronized (this.mLock) {
                this.mXposedConfig.moduleState.put(str, false);
                saveModuleStateLw();
            }
        }
    }

    @Override // com.gbox.core.system.pm.PackageMonitor
    public void onPackageUninstalled(String str, boolean z, int i) {
        if (i == -4 || i == -1) {
            synchronized (this.mCacheModule) {
                this.mCacheModule.remove(str);
            }
            synchronized (this.mLock) {
                this.mXposedConfig.moduleState.remove(str);
                saveModuleStateLw();
            }
        }
    }

    @Override // com.gbox.core.system.pm.IBXposedManagerService
    public void setModuleEnable(String str, boolean z) {
        synchronized (this.mLock) {
            if (this.mPms.isInstalled(str, -4)) {
                this.mXposedConfig.moduleState.put(str, Boolean.valueOf(z));
                saveModuleStateLw();
            }
        }
    }

    @Override // com.gbox.core.system.pm.IBXposedManagerService
    public void setXPEnable(boolean z) {
        synchronized (this.mLock) {
            this.mXposedConfig.enable = z;
            saveModuleStateLw();
        }
    }

    @Override // com.gbox.core.system.ISystemService
    public void systemReady() {
        loadModuleStateLr();
        BPackageManagerService bPackageManagerService = BPackageManagerService.get();
        this.mPms = bPackageManagerService;
        bPackageManagerService.addPackageMonitor(this);
    }
}
