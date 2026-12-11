package black.android.net;

import android.net.IConnectivityManager;
import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName(IConnectivityManager.Stub.DESCRIPTOR)
/* loaded from: classes.jar:black/android/net/IConnectivityManager.class */
public interface IConnectivityManager {

    @BClassName("android.net.IConnectivityManager$Stub")
    /* loaded from: classes.jar:black/android/net/IConnectivityManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
