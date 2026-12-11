package black.android.app;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.app.ISearchManager")
/* loaded from: classes.jar:black/android/app/ISearchManager.class */
public interface ISearchManager {

    @BClassName("android.app.ISearchManager$Stub")
    /* loaded from: classes.jar:black/android/app/ISearchManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
