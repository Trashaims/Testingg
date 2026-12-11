package black.android.bluetooth;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/bluetooth/BRIBluetoothStub.class */
public class BRIBluetoothStub {
    public static IBluetoothStubContext get(Object obj) {
        return (IBluetoothStubContext) BlackReflection.create(IBluetoothStubContext.class, obj, false);
    }

    public static IBluetoothStubStatic get() {
        return (IBluetoothStubStatic) BlackReflection.create(IBluetoothStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IBluetoothStubContext.class);
    }

    public static IBluetoothStubContext getWithException(Object obj) {
        return (IBluetoothStubContext) BlackReflection.create(IBluetoothStubContext.class, obj, true);
    }

    public static IBluetoothStubStatic getWithException() {
        return (IBluetoothStubStatic) BlackReflection.create(IBluetoothStubStatic.class, null, true);
    }
}
