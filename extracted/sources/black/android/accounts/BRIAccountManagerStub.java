package black.android.accounts;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/accounts/BRIAccountManagerStub.class */
public class BRIAccountManagerStub {
    public static IAccountManagerStubContext get(Object obj) {
        return (IAccountManagerStubContext) BlackReflection.create(IAccountManagerStubContext.class, obj, false);
    }

    public static IAccountManagerStubStatic get() {
        return (IAccountManagerStubStatic) BlackReflection.create(IAccountManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IAccountManagerStubContext.class);
    }

    public static IAccountManagerStubContext getWithException(Object obj) {
        return (IAccountManagerStubContext) BlackReflection.create(IAccountManagerStubContext.class, obj, true);
    }

    public static IAccountManagerStubStatic getWithException() {
        return (IAccountManagerStubStatic) BlackReflection.create(IAccountManagerStubStatic.class, null, true);
    }
}
