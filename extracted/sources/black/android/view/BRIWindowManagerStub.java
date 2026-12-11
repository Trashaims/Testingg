package black.android.view;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/view/BRIWindowManagerStub.class */
public class BRIWindowManagerStub {
    public static IWindowManagerStubContext get(Object obj) {
        return (IWindowManagerStubContext) BlackReflection.create(IWindowManagerStubContext.class, obj, false);
    }

    public static IWindowManagerStubStatic get() {
        return (IWindowManagerStubStatic) BlackReflection.create(IWindowManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IWindowManagerStubContext.class);
    }

    public static IWindowManagerStubContext getWithException(Object obj) {
        return (IWindowManagerStubContext) BlackReflection.create(IWindowManagerStubContext.class, obj, true);
    }

    public static IWindowManagerStubStatic getWithException() {
        return (IWindowManagerStubStatic) BlackReflection.create(IWindowManagerStubStatic.class, null, true);
    }
}
