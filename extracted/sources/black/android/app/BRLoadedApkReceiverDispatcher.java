package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRLoadedApkReceiverDispatcher.class */
public class BRLoadedApkReceiverDispatcher {
    public static LoadedApkReceiverDispatcherContext get(Object obj) {
        return (LoadedApkReceiverDispatcherContext) BlackReflection.create(LoadedApkReceiverDispatcherContext.class, obj, false);
    }

    public static LoadedApkReceiverDispatcherStatic get() {
        return (LoadedApkReceiverDispatcherStatic) BlackReflection.create(LoadedApkReceiverDispatcherStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(LoadedApkReceiverDispatcherContext.class);
    }

    public static LoadedApkReceiverDispatcherContext getWithException(Object obj) {
        return (LoadedApkReceiverDispatcherContext) BlackReflection.create(LoadedApkReceiverDispatcherContext.class, obj, true);
    }

    public static LoadedApkReceiverDispatcherStatic getWithException() {
        return (LoadedApkReceiverDispatcherStatic) BlackReflection.create(LoadedApkReceiverDispatcherStatic.class, null, true);
    }
}
