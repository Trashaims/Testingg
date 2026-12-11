package com.gbox.core.system.pm.installer;

import com.gbox.core.system.pm.BPackageSettings;
import com.gbox.entity.pm.InstallOption;
/* loaded from: classes.jar:com/gbox/core/system/pm/installer/Executor.class */
public interface Executor {
    public static final String TAG = "InstallExecutor";

    int exec(BPackageSettings bPackageSettings, InstallOption installOption, int i);
}
