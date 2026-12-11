package black.android.view;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/view/BRIAutoFillManager.class */
public class BRIAutoFillManager {
    public static IAutoFillManagerContext get(Object obj) {
        return (IAutoFillManagerContext) BlackReflection.create(IAutoFillManagerContext.class, obj, false);
    }

    public static IAutoFillManagerStatic get() {
        return (IAutoFillManagerStatic) BlackReflection.create(IAutoFillManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IAutoFillManagerContext.class);
    }

    public static IAutoFillManagerContext getWithException(Object obj) {
        return (IAutoFillManagerContext) BlackReflection.create(IAutoFillManagerContext.class, obj, true);
    }

    public static IAutoFillManagerStatic getWithException() {
        return (IAutoFillManagerStatic) BlackReflection.create(IAutoFillManagerStatic.class, null, true);
    }
}
