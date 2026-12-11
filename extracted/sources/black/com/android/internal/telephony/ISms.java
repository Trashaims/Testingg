package black.com.android.internal.telephony;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("com.android.internal.telephony.ISms")
/* loaded from: classes.jar:black/com/android/internal/telephony/ISms.class */
public interface ISms {

    @BClassName("com.android.internal.telephony.ISms$Stub")
    /* loaded from: classes.jar:black/com/android/internal/telephony/ISms$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
