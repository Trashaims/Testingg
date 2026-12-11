package black.android.view;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.view.autofill.IAutoFillManager")
/* loaded from: classes.jar:black/android/view/IAutoFillManager.class */
public interface IAutoFillManager {

    @BClassName("android.view.autofill.IAutoFillManager$Stub")
    /* loaded from: classes.jar:black/android/view/IAutoFillManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
