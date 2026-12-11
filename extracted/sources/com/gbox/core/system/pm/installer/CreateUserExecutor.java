package com.gbox.core.system.pm.installer;

import com.gbox.core.env.GEnvironment;
import com.gbox.core.system.pm.BPackageSettings;
import com.gbox.entity.pm.InstallOption;
import com.gbox.utils.FileUtils;
/* loaded from: classes.jar:com/gbox/core/system/pm/installer/CreateUserExecutor.class */
public class CreateUserExecutor implements Executor {
    @Override // com.gbox.core.system.pm.installer.Executor
    public int exec(BPackageSettings bPackageSettings, InstallOption installOption, int i) {
        String str = bPackageSettings.pkg.packageName;
        FileUtils.mkdirs(GEnvironment.getDataDir(str, i));
        FileUtils.mkdirs(GEnvironment.getDeDataDir(str, i));
        FileUtils.mkdirs(GEnvironment.getDataCacheDir(str, i));
        FileUtils.mkdirs(GEnvironment.getDataDatabasesDir(str, i));
        FileUtils.mkdirs(GEnvironment.getDataFilesDir(str, i));
        FileUtils.mkdirs(GEnvironment.getExternalDataCacheDir(str));
        FileUtils.mkdirs(GEnvironment.getExternalDataFilesDir(str));
        return 0;
    }
}
