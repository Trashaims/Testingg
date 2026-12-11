package black.android.os;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/os/BRIDeviceIdleController.class */
public class BRIDeviceIdleController {
    public static IDeviceIdleControllerContext get(Object obj) {
        return (IDeviceIdleControllerContext) BlackReflection.create(IDeviceIdleControllerContext.class, obj, false);
    }

    public static IDeviceIdleControllerStatic get() {
        return (IDeviceIdleControllerStatic) BlackReflection.create(IDeviceIdleControllerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IDeviceIdleControllerContext.class);
    }

    public static IDeviceIdleControllerContext getWithException(Object obj) {
        return (IDeviceIdleControllerContext) BlackReflection.create(IDeviceIdleControllerContext.class, obj, true);
    }

    public static IDeviceIdleControllerStatic getWithException() {
        return (IDeviceIdleControllerStatic) BlackReflection.create(IDeviceIdleControllerStatic.class, null, true);
    }
}
