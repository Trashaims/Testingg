package black.com.android.internal.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/app/BRIBatteryStats.class */
public class BRIBatteryStats {
    public static IBatteryStatsContext get(Object obj) {
        return (IBatteryStatsContext) BlackReflection.create(IBatteryStatsContext.class, obj, false);
    }

    public static IBatteryStatsStatic get() {
        return (IBatteryStatsStatic) BlackReflection.create(IBatteryStatsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IBatteryStatsContext.class);
    }

    public static IBatteryStatsContext getWithException(Object obj) {
        return (IBatteryStatsContext) BlackReflection.create(IBatteryStatsContext.class, obj, true);
    }

    public static IBatteryStatsStatic getWithException() {
        return (IBatteryStatsStatic) BlackReflection.create(IBatteryStatsStatic.class, null, true);
    }
}
