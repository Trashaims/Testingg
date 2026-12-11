package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRILocaleManager.class */
public class BRILocaleManager {
    public static ILocaleManagerContext get(Object obj) {
        return (ILocaleManagerContext) BlackReflection.create(ILocaleManagerContext.class, obj, false);
    }

    public static ILocaleManagerStatic get() {
        return (ILocaleManagerStatic) BlackReflection.create(ILocaleManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ILocaleManagerContext.class);
    }

    public static ILocaleManagerContext getWithException(Object obj) {
        return (ILocaleManagerContext) BlackReflection.create(ILocaleManagerContext.class, obj, true);
    }

    public static ILocaleManagerStatic getWithException() {
        return (ILocaleManagerStatic) BlackReflection.create(ILocaleManagerStatic.class, null, true);
    }
}
