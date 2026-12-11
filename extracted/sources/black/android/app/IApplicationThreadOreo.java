package black.android.app;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BMethod;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.app.IApplicationThread")
/* loaded from: classes.jar:black/android/app/IApplicationThreadOreo.class */
public interface IApplicationThreadOreo {

    @BClassName("android.app.IApplicationThread$Stub")
    /* loaded from: classes.jar:black/android/app/IApplicationThreadOreo$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }

    @BMethod
    void scheduleServiceArgs();
}
