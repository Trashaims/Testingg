package com.gbox.core.system;

import android.content.pm.PackageManager;
import com.gbox.GBoxCore;
import com.gbox.core.env.AppSystemEnv;
import com.gbox.core.env.GEnvironment;
import com.gbox.core.system.accounts.BAccountManagerService;
import com.gbox.core.system.am.BActivityManagerService;
import com.gbox.core.system.am.BJobManagerService;
import com.gbox.core.system.location.BLocationManagerService;
import com.gbox.core.system.notification.BNotificationManagerService;
import com.gbox.core.system.os.BStorageManagerService;
import com.gbox.core.system.pm.BPackageInstallerService;
import com.gbox.core.system.pm.BPackageManagerService;
import com.gbox.core.system.pm.BXposedManagerService;
import com.gbox.core.system.user.BUserManagerService;
import com.gbox.entity.pm.InstallOption;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.jar:com/gbox/core/system/GBoxSystem.class */
public class GBoxSystem {
    private static final AtomicBoolean isStartup = new AtomicBoolean(false);
    private final List<ISystemService> mServices = new ArrayList();

    /* loaded from: classes.jar:com/gbox/core/system/GBoxSystem$GBoxSystemHolder.class */
    private static final class GBoxSystemHolder {
        static final GBoxSystem gBoxSystem = new GBoxSystem();

        private GBoxSystemHolder() {
        }
    }

    public static GBoxSystem getSystem() {
        return GBoxSystemHolder.gBoxSystem;
    }

    public void startup() {
        if (isStartup.getAndSet(true)) {
            return;
        }
        GEnvironment.load();
        this.mServices.add(BPackageManagerService.get());
        this.mServices.add(BUserManagerService.get());
        this.mServices.add(BActivityManagerService.get());
        this.mServices.add(BJobManagerService.get());
        this.mServices.add(BStorageManagerService.get());
        this.mServices.add(BPackageInstallerService.get());
        this.mServices.add(BXposedManagerService.get());
        this.mServices.add(GProcessManagerService.get());
        this.mServices.add(BAccountManagerService.get());
        this.mServices.add(BLocationManagerService.get());
        this.mServices.add(BNotificationManagerService.get());
        for (ISystemService iSystemService : this.mServices) {
            iSystemService.systemReady();
        }
        for (String str : AppSystemEnv.getPreInstallPackages()) {
            try {
                if (!BPackageManagerService.get().isInstalled(str, -1)) {
                    BPackageManagerService.get().installPackageAsUser(GBoxCore.getPackageManager().getPackageInfo(str, 0).applicationInfo.sourceDir, InstallOption.installBySystem(), -1);
                }
            } catch (PackageManager.NameNotFoundException e) {
            }
        }
    }
}
