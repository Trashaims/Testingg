package black.android.accounts;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/accounts/BRIAccountManager.class */
public class BRIAccountManager {
    public static IAccountManagerContext get(Object obj) {
        return (IAccountManagerContext) BlackReflection.create(IAccountManagerContext.class, obj, false);
    }

    public static IAccountManagerStatic get() {
        return (IAccountManagerStatic) BlackReflection.create(IAccountManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IAccountManagerContext.class);
    }

    public static IAccountManagerContext getWithException(Object obj) {
        return (IAccountManagerContext) BlackReflection.create(IAccountManagerContext.class, obj, true);
    }

    public static IAccountManagerStatic getWithException() {
        return (IAccountManagerStatic) BlackReflection.create(IAccountManagerStatic.class, null, true);
    }
}
