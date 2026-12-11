package black.com.android.internal.app;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("com.android.internal.app.ISmtOpsService")
/* loaded from: classes.jar:black/com/android/internal/app/ISmtOpsService.class */
public interface ISmtOpsService {

    @BClassName("com.android.internal.app.ISmtOpsService$Stub")
    /* loaded from: classes.jar:black/com/android/internal/app/ISmtOpsService$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
