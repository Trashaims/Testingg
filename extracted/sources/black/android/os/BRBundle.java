package black.android.os;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/os/BRBundle.class */
public class BRBundle {
    public static BundleContext get(Object obj) {
        return (BundleContext) BlackReflection.create(BundleContext.class, obj, false);
    }

    public static BundleStatic get() {
        return (BundleStatic) BlackReflection.create(BundleStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(BundleContext.class);
    }

    public static BundleContext getWithException(Object obj) {
        return (BundleContext) BlackReflection.create(BundleContext.class, obj, true);
    }

    public static BundleStatic getWithException() {
        return (BundleStatic) BlackReflection.create(BundleStatic.class, null, true);
    }
}
