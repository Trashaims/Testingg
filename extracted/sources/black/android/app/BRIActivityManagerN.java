package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRIActivityManagerN.class */
public class BRIActivityManagerN {
    public static IActivityManagerNContext get(Object obj) {
        return (IActivityManagerNContext) BlackReflection.create(IActivityManagerNContext.class, obj, false);
    }

    public static IActivityManagerNStatic get() {
        return (IActivityManagerNStatic) BlackReflection.create(IActivityManagerNStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IActivityManagerNContext.class);
    }

    public static IActivityManagerNContext getWithException(Object obj) {
        return (IActivityManagerNContext) BlackReflection.create(IActivityManagerNContext.class, obj, true);
    }

    public static IActivityManagerNStatic getWithException() {
        return (IActivityManagerNStatic) BlackReflection.create(IActivityManagerNStatic.class, null, true);
    }
}
