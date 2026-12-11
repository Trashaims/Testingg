package black.android.content.pm;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("mirror.android.content.pm.ILauncherApps")
/* loaded from: classes.jar:black/android/content/pm/ILauncherApps.class */
public interface ILauncherApps {

    @BClassName("android.content.pm.ILauncherApps$Stub")
    /* loaded from: classes.jar:black/android/content/pm/ILauncherApps$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
