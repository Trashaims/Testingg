package black.android.app.admin;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/admin/BRIDevicePolicyManager.class */
public class BRIDevicePolicyManager {
    public static IDevicePolicyManagerContext get(Object obj) {
        return (IDevicePolicyManagerContext) BlackReflection.create(IDevicePolicyManagerContext.class, obj, false);
    }

    public static IDevicePolicyManagerStatic get() {
        return (IDevicePolicyManagerStatic) BlackReflection.create(IDevicePolicyManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IDevicePolicyManagerContext.class);
    }

    public static IDevicePolicyManagerContext getWithException(Object obj) {
        return (IDevicePolicyManagerContext) BlackReflection.create(IDevicePolicyManagerContext.class, obj, true);
    }

    public static IDevicePolicyManagerStatic getWithException() {
        return (IDevicePolicyManagerStatic) BlackReflection.create(IDevicePolicyManagerStatic.class, null, true);
    }
}
