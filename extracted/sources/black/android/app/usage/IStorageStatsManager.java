package black.android.app.usage;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.app.usage.IStorageStatsManager")
/* loaded from: classes.jar:black/android/app/usage/IStorageStatsManager.class */
public interface IStorageStatsManager {

    @BClassName("android.app.usage.IStorageStatsManager$Stub")
    /* loaded from: classes.jar:black/android/app/usage/IStorageStatsManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
