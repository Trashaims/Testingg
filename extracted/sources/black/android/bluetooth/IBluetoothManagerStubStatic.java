package black.android.bluetooth;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Method;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;
@BClassNameNotProcess("android.bluetooth.IBluetoothManager$Stub")
/* loaded from: classes.jar:black/android/bluetooth/IBluetoothManagerStubStatic.class */
public interface IBluetoothManagerStubStatic {
    @BMethodCheckNotProcess
    Method _check_asInterface(IBinder iBinder);

    IInterface asInterface(IBinder iBinder);
}
