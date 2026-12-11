package black.android.content;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.content.IRestrictionsManager")
/* loaded from: classes.jar:black/android/content/IRestrictionsManager.class */
public interface IRestrictionsManager {

    @BClassName("android.content.IRestrictionsManager$Stub")
    /* loaded from: classes.jar:black/android/content/IRestrictionsManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
