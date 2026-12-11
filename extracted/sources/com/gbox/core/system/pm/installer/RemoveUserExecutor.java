package com.gbox.core.system.pm.installer;

import com.gbox.core.env.GEnvironment;
import com.gbox.core.system.pm.BPackageSettings;
import com.gbox.entity.pm.InstallOption;
import com.gbox.utils.FileUtils;
/* loaded from: classes.jar:com/gbox/core/system/pm/installer/RemoveUserExecutor.class */
public class RemoveUserExecutor implements Executor {
    @Override // com.gbox.core.system.pm.installer.Executor
    public int exec(BPackageSettings bPackageSettings, InstallOption installOption, int i) {
        String str = bPackageSettings.pkg.packageName;
        FileUtils.deleteDir(GEnvironment.getDataDir(str, i));
        FileUtils.deleteDir(GEnvironment.getDeDataDir(str, i));
        FileUtils.deleteDir(GEnvironment.getExternalDataDir(str));
        FileUtils.deleteDir(GEnvironment.getExternalObbDir(str));
        return 0;
    }
}
