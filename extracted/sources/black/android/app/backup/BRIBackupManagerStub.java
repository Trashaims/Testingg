package black.android.app.backup;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/backup/BRIBackupManagerStub.class */
public class BRIBackupManagerStub {
    public static IBackupManagerStubContext get(Object obj) {
        return (IBackupManagerStubContext) BlackReflection.create(IBackupManagerStubContext.class, obj, false);
    }

    public static IBackupManagerStubStatic get() {
        return (IBackupManagerStubStatic) BlackReflection.create(IBackupManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IBackupManagerStubContext.class);
    }

    public static IBackupManagerStubContext getWithException(Object obj) {
        return (IBackupManagerStubContext) BlackReflection.create(IBackupManagerStubContext.class, obj, true);
    }

    public static IBackupManagerStubStatic getWithException() {
        return (IBackupManagerStubStatic) BlackReflection.create(IBackupManagerStubStatic.class, null, true);
    }
}
