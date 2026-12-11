package black.android.app.job;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.app.job.IJobScheduler")
/* loaded from: classes.jar:black/android/app/job/IJobScheduler.class */
public interface IJobScheduler {

    @BClassName("android.app.job.IJobScheduler$Stub")
    /* loaded from: classes.jar:black/android/app/job/IJobScheduler$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
