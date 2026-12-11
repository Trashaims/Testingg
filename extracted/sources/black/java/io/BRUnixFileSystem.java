package black.java.io;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/java/io/BRUnixFileSystem.class */
public class BRUnixFileSystem {
    public static UnixFileSystemContext get(Object obj) {
        return (UnixFileSystemContext) BlackReflection.create(UnixFileSystemContext.class, obj, false);
    }

    public static UnixFileSystemStatic get() {
        return (UnixFileSystemStatic) BlackReflection.create(UnixFileSystemStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(UnixFileSystemContext.class);
    }

    public static UnixFileSystemContext getWithException(Object obj) {
        return (UnixFileSystemContext) BlackReflection.create(UnixFileSystemContext.class, obj, true);
    }

    public static UnixFileSystemStatic getWithException() {
        return (UnixFileSystemStatic) BlackReflection.create(UnixFileSystemStatic.class, null, true);
    }
}
