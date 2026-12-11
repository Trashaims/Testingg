package black.android.accounts;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.accounts.IAccountManager")
/* loaded from: classes.jar:black/android/accounts/IAccountManager.class */
public interface IAccountManager {

    @BClassName("android.accounts.IAccountManager$Stub")
    /* loaded from: classes.jar:black/android/accounts/IAccountManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
