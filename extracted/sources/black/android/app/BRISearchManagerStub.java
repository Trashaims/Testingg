package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRISearchManagerStub.class */
public class BRISearchManagerStub {
    public static ISearchManagerStubContext get(Object obj) {
        return (ISearchManagerStubContext) BlackReflection.create(ISearchManagerStubContext.class, obj, false);
    }

    public static ISearchManagerStubStatic get() {
        return (ISearchManagerStubStatic) BlackReflection.create(ISearchManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ISearchManagerStubContext.class);
    }

    public static ISearchManagerStubContext getWithException(Object obj) {
        return (ISearchManagerStubContext) BlackReflection.create(ISearchManagerStubContext.class, obj, true);
    }

    public static ISearchManagerStubStatic getWithException() {
        return (ISearchManagerStubStatic) BlackReflection.create(ISearchManagerStubStatic.class, null, true);
    }
}
