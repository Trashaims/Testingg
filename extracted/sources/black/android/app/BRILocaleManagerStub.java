package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRILocaleManagerStub.class */
public class BRILocaleManagerStub {
    public static ILocaleManagerStubContext get(Object obj) {
        return (ILocaleManagerStubContext) BlackReflection.create(ILocaleManagerStubContext.class, obj, false);
    }

    public static ILocaleManagerStubStatic get() {
        return (ILocaleManagerStubStatic) BlackReflection.create(ILocaleManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ILocaleManagerStubContext.class);
    }

    public static ILocaleManagerStubContext getWithException(Object obj) {
        return (ILocaleManagerStubContext) BlackReflection.create(ILocaleManagerStubContext.class, obj, true);
    }

    public static ILocaleManagerStubStatic getWithException() {
        return (ILocaleManagerStubStatic) BlackReflection.create(ILocaleManagerStubStatic.class, null, true);
    }
}
