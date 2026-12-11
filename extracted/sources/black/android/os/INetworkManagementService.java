package black.android.os;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.os.INetworkManagementService")
/* loaded from: classes.jar:black/android/os/INetworkManagementService.class */
public interface INetworkManagementService {

    @BClassName("android.os.INetworkManagementService$Stub")
    /* loaded from: classes.jar:black/android/os/INetworkManagementService$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
