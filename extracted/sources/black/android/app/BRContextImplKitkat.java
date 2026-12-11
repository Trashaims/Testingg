package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRContextImplKitkat.class */
public class BRContextImplKitkat {
    public static ContextImplKitkatContext get(Object obj) {
        return (ContextImplKitkatContext) BlackReflection.create(ContextImplKitkatContext.class, obj, false);
    }

    public static ContextImplKitkatStatic get() {
        return (ContextImplKitkatStatic) BlackReflection.create(ContextImplKitkatStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ContextImplKitkatContext.class);
    }

    public static ContextImplKitkatContext getWithException(Object obj) {
        return (ContextImplKitkatContext) BlackReflection.create(ContextImplKitkatContext.class, obj, true);
    }

    public static ContextImplKitkatStatic getWithException() {
        return (ContextImplKitkatStatic) BlackReflection.create(ContextImplKitkatStatic.class, null, true);
    }
}
