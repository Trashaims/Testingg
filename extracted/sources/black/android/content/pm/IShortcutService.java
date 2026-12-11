package black.android.content.pm;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.content.pm.IShortcutService")
/* loaded from: classes.jar:black/android/content/pm/IShortcutService.class */
public interface IShortcutService {

    @BClassName("android.content.pm.IShortcutService$Stub")
    /* loaded from: classes.jar:black/android/content/pm/IShortcutService$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
