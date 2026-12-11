package com.gbox.core.system.pm.installer;

import com.gbox.core.env.GEnvironment;
import com.gbox.core.system.pm.BPackageSettings;
import com.gbox.entity.pm.InstallOption;
import com.gbox.utils.FileUtils;
import com.gbox.utils.NativeUtils;
import java.io.File;
import java.io.IOException;
/* loaded from: classes.jar:com/gbox/core/system/pm/installer/CopyExecutor.class */
public class CopyExecutor implements Executor {
    @Override // com.gbox.core.system.pm.installer.Executor
    public int exec(BPackageSettings bPackageSettings, InstallOption installOption, int i) {
        try {
            if (!installOption.isFlag(1)) {
                NativeUtils.copyNativeLib(new File(bPackageSettings.pkg.baseCodePath), GEnvironment.getAppLibDir(bPackageSettings.pkg.packageName));
            }
            if (!installOption.isFlag(2)) {
                installOption.isFlag(1);
                return 0;
            }
            File file = new File(bPackageSettings.pkg.baseCodePath);
            File baseApkDir = GEnvironment.getBaseApkDir(bPackageSettings.pkg.packageName);
            try {
                if (!installOption.isFlag(8)) {
                    FileUtils.copyFile(file, baseApkDir);
                } else if (!FileUtils.renameTo(file, baseApkDir)) {
                    FileUtils.copyFile(file, baseApkDir);
                }
                bPackageSettings.pkg.baseCodePath = baseApkDir.getAbsolutePath();
                return 0;
            } catch (IOException e) {
                e.printStackTrace();
                return -1;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }
}
