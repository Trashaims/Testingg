package black.android.bluetooth;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/bluetooth/BRIBluetooth.class */
public class BRIBluetooth {
    public static IBluetoothContext get(Object obj) {
        return (IBluetoothContext) BlackReflection.create(IBluetoothContext.class, obj, false);
    }

    public static IBluetoothStatic get() {
        return (IBluetoothStatic) BlackReflection.create(IBluetoothStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IBluetoothContext.class);
    }

    public static IBluetoothContext getWithException(Object obj) {
        return (IBluetoothContext) BlackReflection.create(IBluetoothContext.class, obj, true);
    }

    public static IBluetoothStatic getWithException() {
        return (IBluetoothStatic) BlackReflection.create(IBluetoothStatic.class, null, true);
    }
}
