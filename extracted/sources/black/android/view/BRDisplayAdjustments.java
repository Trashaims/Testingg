package black.android.view;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/view/BRDisplayAdjustments.class */
public class BRDisplayAdjustments {
    public static DisplayAdjustmentsContext get(Object obj) {
        return (DisplayAdjustmentsContext) BlackReflection.create(DisplayAdjustmentsContext.class, obj, false);
    }

    public static DisplayAdjustmentsStatic get() {
        return (DisplayAdjustmentsStatic) BlackReflection.create(DisplayAdjustmentsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(DisplayAdjustmentsContext.class);
    }

    public static DisplayAdjustmentsContext getWithException(Object obj) {
        return (DisplayAdjustmentsContext) BlackReflection.create(DisplayAdjustmentsContext.class, obj, true);
    }

    public static DisplayAdjustmentsStatic getWithException() {
        return (DisplayAdjustmentsStatic) BlackReflection.create(DisplayAdjustmentsStatic.class, null, true);
    }
}
