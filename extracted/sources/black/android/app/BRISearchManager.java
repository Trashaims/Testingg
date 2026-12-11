package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRISearchManager.class */
public class BRISearchManager {
    public static ISearchManagerContext get(Object obj) {
        return (ISearchManagerContext) BlackReflection.create(ISearchManagerContext.class, obj, false);
    }

    public static ISearchManagerStatic get() {
        return (ISearchManagerStatic) BlackReflection.create(ISearchManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ISearchManagerContext.class);
    }

    public static ISearchManagerContext getWithException(Object obj) {
        return (ISearchManagerContext) BlackReflection.create(ISearchManagerContext.class, obj, true);
    }

    public static ISearchManagerStatic getWithException() {
        return (ISearchManagerStatic) BlackReflection.create(ISearchManagerStatic.class, null, true);
    }
}
