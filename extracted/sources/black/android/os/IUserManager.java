package black.android.os;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.os.IUserManager")
/* loaded from: classes.jar:black/android/os/IUserManager.class */
public interface IUserManager {

    @BClassName("android.os.IUserManager$Stub")
    /* loaded from: classes.jar:black/android/os/IUserManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
