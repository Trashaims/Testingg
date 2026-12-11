package black.libcore.io;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/libcore/io/BRForwardingOs.class */
public class BRForwardingOs {
    public static ForwardingOsContext get(Object obj) {
        return (ForwardingOsContext) BlackReflection.create(ForwardingOsContext.class, obj, false);
    }

    public static ForwardingOsStatic get() {
        return (ForwardingOsStatic) BlackReflection.create(ForwardingOsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ForwardingOsContext.class);
    }

    public static ForwardingOsContext getWithException(Object obj) {
        return (ForwardingOsContext) BlackReflection.create(ForwardingOsContext.class, obj, true);
    }

    public static ForwardingOsStatic getWithException() {
        return (ForwardingOsStatic) BlackReflection.create(ForwardingOsStatic.class, null, true);
    }
}
