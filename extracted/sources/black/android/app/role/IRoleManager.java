package black.android.app.role;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.app.role.IRoleManager")
/* loaded from: classes.jar:black/android/app/role/IRoleManager.class */
public interface IRoleManager {

    @BClassName("android.app.role.IRoleManager$Stub")
    /* loaded from: classes.jar:black/android/app/role/IRoleManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
