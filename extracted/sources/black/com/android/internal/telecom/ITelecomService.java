package black.com.android.internal.telecom;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("com.android.internal.telecom.ITelecomService")
/* loaded from: classes.jar:black/com/android/internal/telecom/ITelecomService.class */
public interface ITelecomService {

    @BClassName("com.android.internal.telecom.ITelecomService$Stub")
    /* loaded from: classes.jar:black/com/android/internal/telecom/ITelecomService$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
