package black.android.os.storage;

import java.io.File;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
@BClassName("android.os.storage.StorageVolume")
/* loaded from: classes.jar:black/android/os/storage/StorageVolume.class */
public interface StorageVolume {
    @BField
    File mInternalPath();

    @BField
    File mPath();
}
