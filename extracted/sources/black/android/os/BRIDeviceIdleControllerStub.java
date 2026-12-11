package black.android.os;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/os/BRIDeviceIdleControllerStub.class */
public class BRIDeviceIdleControllerStub {
    public static IDeviceIdleControllerStubContext get(Object obj) {
        return (IDeviceIdleControllerStubContext) BlackReflection.create(IDeviceIdleControllerStubContext.class, obj, false);
    }

    public static IDeviceIdleControllerStubStatic get() {
        return (IDeviceIdleControllerStubStatic) BlackReflection.create(IDeviceIdleControllerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IDeviceIdleControllerStubContext.class);
    }

    public static IDeviceIdleControllerStubContext getWithException(Object obj) {
        return (IDeviceIdleControllerStubContext) BlackReflection.create(IDeviceIdleControllerStubContext.class, obj, true);
    }

    public static IDeviceIdleControllerStubStatic getWithException() {
        return (IDeviceIdleControllerStubStatic) BlackReflection.create(IDeviceIdleControllerStubStatic.class, null, true);
    }
}
