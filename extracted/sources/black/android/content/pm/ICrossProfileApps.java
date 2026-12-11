package black.android.content.pm;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.content.pm.ICrossProfileApps")
/* loaded from: classes.jar:black/android/content/pm/ICrossProfileApps.class */
public interface ICrossProfileApps {

    @BClassName("android.content.pm.ICrossProfileApps$Stub")
    /* loaded from: classes.jar:black/android/content/pm/ICrossProfileApps$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
