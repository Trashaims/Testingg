package black.com.android.internal.view;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/view/BRIInputMethodManager.class */
public class BRIInputMethodManager {
    public static IInputMethodManagerContext get(Object obj) {
        return (IInputMethodManagerContext) BlackReflection.create(IInputMethodManagerContext.class, obj, false);
    }

    public static IInputMethodManagerStatic get() {
        return (IInputMethodManagerStatic) BlackReflection.create(IInputMethodManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IInputMethodManagerContext.class);
    }

    public static IInputMethodManagerContext getWithException(Object obj) {
        return (IInputMethodManagerContext) BlackReflection.create(IInputMethodManagerContext.class, obj, true);
    }

    public static IInputMethodManagerStatic getWithException() {
        return (IInputMethodManagerStatic) BlackReflection.create(IInputMethodManagerStatic.class, null, true);
    }
}
