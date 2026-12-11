package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRIUsageStatsManager.class */
public class BRIUsageStatsManager {
    public static IUsageStatsManagerContext get(Object obj) {
        return (IUsageStatsManagerContext) BlackReflection.create(IUsageStatsManagerContext.class, obj, false);
    }

    public static IUsageStatsManagerStatic get() {
        return (IUsageStatsManagerStatic) BlackReflection.create(IUsageStatsManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IUsageStatsManagerContext.class);
    }

    public static IUsageStatsManagerContext getWithException(Object obj) {
        return (IUsageStatsManagerContext) BlackReflection.create(IUsageStatsManagerContext.class, obj, true);
    }

    public static IUsageStatsManagerStatic getWithException() {
        return (IUsageStatsManagerStatic) BlackReflection.create(IUsageStatsManagerStatic.class, null, true);
    }
}
