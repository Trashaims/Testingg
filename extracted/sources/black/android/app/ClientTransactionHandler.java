package black.android.app;

import android.os.IBinder;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BMethod;
@BClassName("android.app.ClientTransactionHandler")
/* loaded from: classes.jar:black/android/app/ClientTransactionHandler.class */
public interface ClientTransactionHandler {
    @BMethod
    Object getActivityClient(IBinder iBinder);
}
