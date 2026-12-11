package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRLoadedApk.class */
public class BRLoadedApk {
    public static LoadedApkContext get(Object obj) {
        return (LoadedApkContext) BlackReflection.create(LoadedApkContext.class, obj, false);
    }

    public static LoadedApkStatic get() {
        return (LoadedApkStatic) BlackReflection.create(LoadedApkStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(LoadedApkContext.class);
    }

    public static LoadedApkContext getWithException(Object obj) {
        return (LoadedApkContext) BlackReflection.create(LoadedApkContext.class, obj, true);
    }

    public static LoadedApkStatic getWithException() {
        return (LoadedApkStatic) BlackReflection.create(LoadedApkStatic.class, null, true);
    }
}
