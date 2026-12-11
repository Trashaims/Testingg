package black.android.permission;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.permission.IPermissionManager")
/* loaded from: classes.jar:black/android/permission/IPermissionManager.class */
public interface IPermissionManager {

    @BClassName("android.permission.IPermissionManager$Stub")
    /* loaded from: classes.jar:black/android/permission/IPermissionManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
