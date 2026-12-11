package black.com.android.internal.os;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.os.UserManager")
/* loaded from: classes.jar:black/com/android/internal/os/UserManager.class */
public interface UserManager {

    @BClassName("android.os.IUserManager$Stub")
    /* loaded from: classes.jar:black/com/android/internal/os/UserManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
