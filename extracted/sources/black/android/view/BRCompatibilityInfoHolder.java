package black.android.view;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/view/BRCompatibilityInfoHolder.class */
public class BRCompatibilityInfoHolder {
    public static CompatibilityInfoHolderContext get(Object obj) {
        return (CompatibilityInfoHolderContext) BlackReflection.create(CompatibilityInfoHolderContext.class, obj, false);
    }

    public static CompatibilityInfoHolderStatic get() {
        return (CompatibilityInfoHolderStatic) BlackReflection.create(CompatibilityInfoHolderStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(CompatibilityInfoHolderContext.class);
    }

    public static CompatibilityInfoHolderContext getWithException(Object obj) {
        return (CompatibilityInfoHolderContext) BlackReflection.create(CompatibilityInfoHolderContext.class, obj, true);
    }

    public static CompatibilityInfoHolderStatic getWithException() {
        return (CompatibilityInfoHolderStatic) BlackReflection.create(CompatibilityInfoHolderStatic.class, null, true);
    }
}
