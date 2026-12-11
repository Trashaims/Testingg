package black.android.os;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.os.IVibratorManagerService")
/* loaded from: classes.jar:black/android/os/IVibratorManagerService.class */
public interface IVibratorManagerService {

    @BClassName("android.os.IVibratorManagerService$Stub")
    /* loaded from: classes.jar:black/android/os/IVibratorManagerService$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
