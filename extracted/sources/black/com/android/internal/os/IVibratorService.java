package black.com.android.internal.os;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.os.IVibratorService")
/* loaded from: classes.jar:black/com/android/internal/os/IVibratorService.class */
public interface IVibratorService {

    @BClassName("android.os.IVibratorService$Stub")
    /* loaded from: classes.jar:black/com/android/internal/os/IVibratorService$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
