package black.android.bluetooth;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.bluetooth.IBluetoothManager")
/* loaded from: classes.jar:black/android/bluetooth/IBluetoothManager.class */
public interface IBluetoothManager {

    @BClassName("android.bluetooth.IBluetoothManager$Stub")
    /* loaded from: classes.jar:black/android/bluetooth/IBluetoothManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
