package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRLoadedApkServiceDispatcherInnerConnection.class */
public class BRLoadedApkServiceDispatcherInnerConnection {
    public static LoadedApkServiceDispatcherInnerConnectionContext get(Object obj) {
        return (LoadedApkServiceDispatcherInnerConnectionContext) BlackReflection.create(LoadedApkServiceDispatcherInnerConnectionContext.class, obj, false);
    }

    public static LoadedApkServiceDispatcherInnerConnectionStatic get() {
        return (LoadedApkServiceDispatcherInnerConnectionStatic) BlackReflection.create(LoadedApkServiceDispatcherInnerConnectionStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(LoadedApkServiceDispatcherInnerConnectionContext.class);
    }

    public static LoadedApkServiceDispatcherInnerConnectionContext getWithException(Object obj) {
        return (LoadedApkServiceDispatcherInnerConnectionContext) BlackReflection.create(LoadedApkServiceDispatcherInnerConnectionContext.class, obj, true);
    }

    public static LoadedApkServiceDispatcherInnerConnectionStatic getWithException() {
        return (LoadedApkServiceDispatcherInnerConnectionStatic) BlackReflection.create(LoadedApkServiceDispatcherInnerConnectionStatic.class, null, true);
    }
}
