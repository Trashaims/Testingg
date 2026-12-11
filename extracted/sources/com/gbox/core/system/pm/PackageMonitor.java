package com.gbox.core.system.pm;
/* loaded from: classes.jar:com/gbox/core/system/pm/PackageMonitor.class */
public interface PackageMonitor {
    void onPackageInstalled(String str, int i);

    void onPackageUninstalled(String str, boolean z, int i);
}
