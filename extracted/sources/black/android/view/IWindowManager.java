package black.android.view;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.view.IWindowManager")
/* loaded from: classes.jar:black/android/view/IWindowManager.class */
public interface IWindowManager {

    @BClassName("android.view.IWindowManager$Stub")
    /* loaded from: classes.jar:black/android/view/IWindowManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
