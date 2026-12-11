package black.com.android.internal.view;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/view/BRIInputMethodManagerStub.class */
public class BRIInputMethodManagerStub {
    public static IInputMethodManagerStubContext get(Object obj) {
        return (IInputMethodManagerStubContext) BlackReflection.create(IInputMethodManagerStubContext.class, obj, false);
    }

    public static IInputMethodManagerStubStatic get() {
        return (IInputMethodManagerStubStatic) BlackReflection.create(IInputMethodManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IInputMethodManagerStubContext.class);
    }

    public static IInputMethodManagerStubContext getWithException(Object obj) {
        return (IInputMethodManagerStubContext) BlackReflection.create(IInputMethodManagerStubContext.class, obj, true);
    }

    public static IInputMethodManagerStubStatic getWithException() {
        return (IInputMethodManagerStubStatic) BlackReflection.create(IInputMethodManagerStubStatic.class, null, true);
    }
}
