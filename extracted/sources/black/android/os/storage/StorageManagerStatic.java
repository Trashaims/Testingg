package black.android.os.storage;

import java.lang.reflect.Method;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;
@BClassNameNotProcess("android.os.storage.StorageManager")
/* loaded from: classes.jar:black/android/os/storage/StorageManagerStatic.class */
public interface StorageManagerStatic {
    @BMethodCheckNotProcess
    Method _check_getVolumeList(int i, int i2);

    android.os.storage.StorageVolume[] getVolumeList(int i, int i2);
}
