package black.libcore.io;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/libcore/io/BROs.class */
public class BROs {
    public static OsContext get(Object obj) {
        return (OsContext) BlackReflection.create(OsContext.class, obj, false);
    }

    public static OsStatic get() {
        return (OsStatic) BlackReflection.create(OsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(OsContext.class);
    }

    public static OsContext getWithException(Object obj) {
        return (OsContext) BlackReflection.create(OsContext.class, obj, true);
    }

    public static OsStatic getWithException() {
        return (OsStatic) BlackReflection.create(OsStatic.class, null, true);
    }
}
