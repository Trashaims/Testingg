package com.gbox.core.system.pm;

import com.gbox.core.system.ISystemService;
import com.gbox.core.system.pm.IBPackageInstallerService;
import com.gbox.core.system.pm.installer.CopyExecutor;
import com.gbox.core.system.pm.installer.CreatePackageExecutor;
import com.gbox.core.system.pm.installer.CreateUserExecutor;
import com.gbox.core.system.pm.installer.Executor;
import com.gbox.core.system.pm.installer.RemoveAppExecutor;
import com.gbox.core.system.pm.installer.RemoveUserExecutor;
import com.gbox.entity.pm.InstallOption;
import com.gbox.utils.Slog;
import java.util.ArrayList;
/* loaded from: classes.jar:com/gbox/core/system/pm/BPackageInstallerService.class */
public class BPackageInstallerService extends IBPackageInstallerService.Stub implements ISystemService {
    public static final String TAG = "BPackageInstallerService";
    private static final BPackageInstallerService sService = new BPackageInstallerService();

    public static BPackageInstallerService get() {
        return sService;
    }

    @Override // com.gbox.core.system.pm.IBPackageInstallerService
    public int clearPackage(BPackageSettings bPackageSettings, int i) {
        ArrayList<Executor> arrayList = new ArrayList();
        arrayList.add(new RemoveUserExecutor());
        arrayList.add(new CreateUserExecutor());
        InstallOption installOption = bPackageSettings.installOption;
        for (Executor executor : arrayList) {
            int exec = executor.exec(bPackageSettings, installOption, i);
            Slog.d(TAG, "uninstallPackageAsUser: " + executor.getClass().getSimpleName() + " exec: " + exec);
            if (exec != 0) {
                return exec;
            }
        }
        return 0;
    }

    @Override // com.gbox.core.system.pm.IBPackageInstallerService
    public int installPackageAsUser(BPackageSettings bPackageSettings, int i) {
        ArrayList<Executor> arrayList = new ArrayList();
        arrayList.add(new CreateUserExecutor());
        arrayList.add(new CreatePackageExecutor());
        arrayList.add(new CopyExecutor());
        InstallOption installOption = bPackageSettings.installOption;
        for (Executor executor : arrayList) {
            int exec = executor.exec(bPackageSettings, installOption, i);
            Slog.d(TAG, "installPackageAsUser: " + executor.getClass().getSimpleName() + " exec: " + exec);
            if (exec != 0) {
                return exec;
            }
        }
        return 0;
    }

    @Override // com.gbox.core.system.ISystemService
    public void systemReady() {
    }

    @Override // com.gbox.core.system.pm.IBPackageInstallerService
    public int uninstallPackageAsUser(BPackageSettings bPackageSettings, boolean z, int i) {
        ArrayList<Executor> arrayList = new ArrayList();
        if (z) {
            arrayList.add(new RemoveAppExecutor());
        }
        arrayList.add(new RemoveUserExecutor());
        InstallOption installOption = bPackageSettings.installOption;
        for (Executor executor : arrayList) {
            int exec = executor.exec(bPackageSettings, installOption, i);
            Slog.d(TAG, "uninstallPackageAsUser: " + executor.getClass().getSimpleName() + " exec: " + exec);
            if (exec != 0) {
                return exec;
            }
        }
        return 0;
    }

    @Override // com.gbox.core.system.pm.IBPackageInstallerService
    public int updatePackage(BPackageSettings bPackageSettings) {
        ArrayList<Executor> arrayList = new ArrayList();
        arrayList.add(new CreatePackageExecutor());
        arrayList.add(new CopyExecutor());
        InstallOption installOption = bPackageSettings.installOption;
        for (Executor executor : arrayList) {
            int exec = executor.exec(bPackageSettings, installOption, -1);
            if (exec != 0) {
                return exec;
            }
        }
        return 0;
    }
}
