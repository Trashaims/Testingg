package black.android.content.pm;

import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BMethod;
@BClassName("android.content.pm.ApplicationInfo")
/* loaded from: classes.jar:black/android/content/pm/ApplicationInfoP.class */
public interface ApplicationInfoP {
    @BMethod
    void setHiddenApiEnforcementPolicy(int i);

    @BField
    String[] splitClassLoaderNames();
}
