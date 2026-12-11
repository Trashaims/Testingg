package black.android.os;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.os.IDeviceIdentifiersPolicyService")
/* loaded from: classes.jar:black/android/os/IDeviceIdentifiersPolicyService.class */
public interface IDeviceIdentifiersPolicyService {

    @BClassName("android.os.IDeviceIdentifiersPolicyService$Stub")
    /* loaded from: classes.jar:black/android/os/IDeviceIdentifiersPolicyService$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
