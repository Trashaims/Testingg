package black.android.app;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.app.IAlarmManager")
/* loaded from: classes.jar:black/android/app/IAlarmManager.class */
public interface IAlarmManager {

    @BClassName("android.app.IAlarmManager$Stub")
    /* loaded from: classes.jar:black/android/app/IAlarmManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
