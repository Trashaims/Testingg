package black.android.media.session;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.media.session.ISessionManager")
/* loaded from: classes.jar:black/android/media/session/ISessionManager.class */
public interface ISessionManager {

    @BClassName("android.media.session.ISessionManager$Stub")
    /* loaded from: classes.jar:black/android/media/session/ISessionManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
