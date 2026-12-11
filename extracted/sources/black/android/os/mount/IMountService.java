package black.android.os.mount;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.os.storage.IMountService")
/* loaded from: classes.jar:black/android/os/mount/IMountService.class */
public interface IMountService {

    @BClassName("android.os.storage.IMountService$Stub")
    /* loaded from: classes.jar:black/android/os/mount/IMountService$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
