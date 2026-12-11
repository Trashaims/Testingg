package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRActivityManagerNative.class */
public class BRActivityManagerNative {
    public static ActivityManagerNativeContext get(Object obj) {
        return (ActivityManagerNativeContext) BlackReflection.create(ActivityManagerNativeContext.class, obj, false);
    }

    public static ActivityManagerNativeStatic get() {
        return (ActivityManagerNativeStatic) BlackReflection.create(ActivityManagerNativeStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ActivityManagerNativeContext.class);
    }

    public static ActivityManagerNativeContext getWithException(Object obj) {
        return (ActivityManagerNativeContext) BlackReflection.create(ActivityManagerNativeContext.class, obj, true);
    }

    public static ActivityManagerNativeStatic getWithException() {
        return (ActivityManagerNativeStatic) BlackReflection.create(ActivityManagerNativeStatic.class, null, true);
    }
}
