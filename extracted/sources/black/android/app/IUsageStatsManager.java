package black.android.app;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.app.usage.IUsageStatsManager")
/* loaded from: classes.jar:black/android/app/IUsageStatsManager.class */
public interface IUsageStatsManager {

    @BClassName("android.app.usage.IUsageStatsManager$Stub")
    /* loaded from: classes.jar:black/android/app/IUsageStatsManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
