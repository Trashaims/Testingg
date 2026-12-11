package black.android.os;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.os.IDeviceIdleController")
/* loaded from: classes.jar:black/android/os/IDeviceIdleController.class */
public interface IDeviceIdleController {

    @BClassName("android.os.IDeviceIdleController$Stub")
    /* loaded from: classes.jar:black/android/os/IDeviceIdleController$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
