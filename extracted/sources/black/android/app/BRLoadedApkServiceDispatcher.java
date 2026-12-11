package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRLoadedApkServiceDispatcher.class */
public class BRLoadedApkServiceDispatcher {
    public static LoadedApkServiceDispatcherContext get(Object obj) {
        return (LoadedApkServiceDispatcherContext) BlackReflection.create(LoadedApkServiceDispatcherContext.class, obj, false);
    }

    public static LoadedApkServiceDispatcherStatic get() {
        return (LoadedApkServiceDispatcherStatic) BlackReflection.create(LoadedApkServiceDispatcherStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(LoadedApkServiceDispatcherContext.class);
    }

    public static LoadedApkServiceDispatcherContext getWithException(Object obj) {
        return (LoadedApkServiceDispatcherContext) BlackReflection.create(LoadedApkServiceDispatcherContext.class, obj, true);
    }

    public static LoadedApkServiceDispatcherStatic getWithException() {
        return (LoadedApkServiceDispatcherStatic) BlackReflection.create(LoadedApkServiceDispatcherStatic.class, null, true);
    }
}
