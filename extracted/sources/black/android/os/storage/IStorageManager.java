package black.android.os.storage;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.os.storage.IStorageManager")
/* loaded from: classes.jar:black/android/os/storage/IStorageManager.class */
public interface IStorageManager {

    @BClassName("android.os.storage.IStorageManager$Stub")
    /* loaded from: classes.jar:black/android/os/storage/IStorageManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
