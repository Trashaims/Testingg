package black.com.android.internal;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/BRRlayout.class */
public class BRRlayout {
    public static RlayoutContext get(Object obj) {
        return (RlayoutContext) BlackReflection.create(RlayoutContext.class, obj, false);
    }

    public static RlayoutStatic get() {
        return (RlayoutStatic) BlackReflection.create(RlayoutStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(RlayoutContext.class);
    }

    public static RlayoutContext getWithException(Object obj) {
        return (RlayoutContext) BlackReflection.create(RlayoutContext.class, obj, true);
    }

    public static RlayoutStatic getWithException() {
        return (RlayoutStatic) BlackReflection.create(RlayoutStatic.class, null, true);
    }
}
