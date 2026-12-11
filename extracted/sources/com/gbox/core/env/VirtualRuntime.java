package com.gbox.core.env;

import android.content.pm.ApplicationInfo;
import black.android.ddm.BRDdmHandleAppName;
import black.android.os.BRProcess;
/* loaded from: classes.jar:com/gbox/core/env/VirtualRuntime.class */
public class VirtualRuntime {
    private static String sInitialPackageName;
    private static String sProcessName;

    public static String getInitialPackageName() {
        return sInitialPackageName;
    }

    public static String getProcessName() {
        return sProcessName;
    }

    public static void setupRuntime(String str, ApplicationInfo applicationInfo) {
        if (sProcessName != null) {
            return;
        }
        sInitialPackageName = applicationInfo.packageName;
        sProcessName = str;
        BRProcess.get().setArgV0(str);
        BRDdmHandleAppName.get().setAppName(str, 0);
    }
}
