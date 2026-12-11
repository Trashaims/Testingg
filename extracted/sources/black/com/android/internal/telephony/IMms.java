package black.com.android.internal.telephony;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("com.android.internal.telephony.IMms")
/* loaded from: classes.jar:black/com/android/internal/telephony/IMms.class */
public interface IMms {

    @BClassName("com.android.internal.telephony.IMms$Stub")
    /* loaded from: classes.jar:black/com/android/internal/telephony/IMms$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
