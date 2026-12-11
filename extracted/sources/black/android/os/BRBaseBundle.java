package black.android.os;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/os/BRBaseBundle.class */
public class BRBaseBundle {
    public static BaseBundleContext get(Object obj) {
        return (BaseBundleContext) BlackReflection.create(BaseBundleContext.class, obj, false);
    }

    public static BaseBundleStatic get() {
        return (BaseBundleStatic) BlackReflection.create(BaseBundleStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(BaseBundleContext.class);
    }

    public static BaseBundleContext getWithException(Object obj) {
        return (BaseBundleContext) BlackReflection.create(BaseBundleContext.class, obj, true);
    }

    public static BaseBundleStatic getWithException() {
        return (BaseBundleStatic) BlackReflection.create(BaseBundleStatic.class, null, true);
    }
}
