package black.android.view.accessibility;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.view.accessibility.IAccessibilityManager")
/* loaded from: classes.jar:black/android/view/accessibility/IAccessibilityManager.class */
public interface IAccessibilityManager {

    @BClassName("android.view.accessibility.IAccessibilityManager$Stub")
    /* loaded from: classes.jar:black/android/view/accessibility/IAccessibilityManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
