package black.android.os.storage;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/os/storage/BRStorageVolume.class */
public class BRStorageVolume {
    public static StorageVolumeContext get(Object obj) {
        return (StorageVolumeContext) BlackReflection.create(StorageVolumeContext.class, obj, false);
    }

    public static StorageVolumeStatic get() {
        return (StorageVolumeStatic) BlackReflection.create(StorageVolumeStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(StorageVolumeContext.class);
    }

    public static StorageVolumeContext getWithException(Object obj) {
        return (StorageVolumeContext) BlackReflection.create(StorageVolumeContext.class, obj, true);
    }

    public static StorageVolumeStatic getWithException() {
        return (StorageVolumeStatic) BlackReflection.create(StorageVolumeStatic.class, null, true);
    }
}
