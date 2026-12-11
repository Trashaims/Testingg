package com.gbox.core.system.pm.installer;

import com.gbox.core.env.GEnvironment;
import com.gbox.core.system.pm.BPackageSettings;
import com.gbox.entity.pm.InstallOption;
import com.gbox.utils.FileUtils;
/* loaded from: classes.jar:com/gbox/core/system/pm/installer/CreatePackageExecutor.class */
public class CreatePackageExecutor implements Executor {
    @Override // com.gbox.core.system.pm.installer.Executor
    public int exec(BPackageSettings bPackageSettings, InstallOption installOption, int i) {
        FileUtils.deleteDir(GEnvironment.getAppDir(bPackageSettings.pkg.packageName));
        FileUtils.mkdirs(GEnvironment.getAppDir(bPackageSettings.pkg.packageName));
        FileUtils.mkdirs(GEnvironment.getAppLibDir(bPackageSettings.pkg.packageName));
        return 0;
    }
}
