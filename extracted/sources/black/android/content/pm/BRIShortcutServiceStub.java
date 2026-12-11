package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/pm/BRIShortcutServiceStub.class */
public class BRIShortcutServiceStub {
    public static IShortcutServiceStubContext get(Object obj) {
        return (IShortcutServiceStubContext) BlackReflection.create(IShortcutServiceStubContext.class, obj, false);
    }

    public static IShortcutServiceStubStatic get() {
        return (IShortcutServiceStubStatic) BlackReflection.create(IShortcutServiceStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IShortcutServiceStubContext.class);
    }

    public static IShortcutServiceStubContext getWithException(Object obj) {
        return (IShortcutServiceStubContext) BlackReflection.create(IShortcutServiceStubContext.class, obj, true);
    }

    public static IShortcutServiceStubStatic getWithException() {
        return (IShortcutServiceStubStatic) BlackReflection.create(IShortcutServiceStubStatic.class, null, true);
    }
}
