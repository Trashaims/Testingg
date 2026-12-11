package black.android.app.usage;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/usage/BRStorageStats.class */
public class BRStorageStats {
    public static StorageStatsContext get(Object obj) {
        return (StorageStatsContext) BlackReflection.create(StorageStatsContext.class, obj, false);
    }

    public static StorageStatsStatic get() {
        return (StorageStatsStatic) BlackReflection.create(StorageStatsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(StorageStatsContext.class);
    }

    public static StorageStatsContext getWithException(Object obj) {
        return (StorageStatsContext) BlackReflection.create(StorageStatsContext.class, obj, true);
    }

    public static StorageStatsStatic getWithException() {
        return (StorageStatsStatic) BlackReflection.create(StorageStatsStatic.class, null, true);
    }
}
