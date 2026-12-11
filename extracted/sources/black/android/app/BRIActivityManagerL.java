package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRIActivityManagerL.class */
public class BRIActivityManagerL {
    public static IActivityManagerLContext get(Object obj) {
        return (IActivityManagerLContext) BlackReflection.create(IActivityManagerLContext.class, obj, false);
    }

    public static IActivityManagerLStatic get() {
        return (IActivityManagerLStatic) BlackReflection.create(IActivityManagerLStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IActivityManagerLContext.class);
    }

    public static IActivityManagerLContext getWithException(Object obj) {
        return (IActivityManagerLContext) BlackReflection.create(IActivityManagerLContext.class, obj, true);
    }

    public static IActivityManagerLStatic getWithException() {
        return (IActivityManagerLStatic) BlackReflection.create(IActivityManagerLStatic.class, null, true);
    }
}
