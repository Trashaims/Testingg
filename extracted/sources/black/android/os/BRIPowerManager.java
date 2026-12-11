package black.android.os;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/os/BRIPowerManager.class */
public class BRIPowerManager {
    public static IPowerManagerContext get(Object obj) {
        return (IPowerManagerContext) BlackReflection.create(IPowerManagerContext.class, obj, false);
    }

    public static IPowerManagerStatic get() {
        return (IPowerManagerStatic) BlackReflection.create(IPowerManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IPowerManagerContext.class);
    }

    public static IPowerManagerContext getWithException(Object obj) {
        return (IPowerManagerContext) BlackReflection.create(IPowerManagerContext.class, obj, true);
    }

    public static IPowerManagerStatic getWithException() {
        return (IPowerManagerStatic) BlackReflection.create(IPowerManagerStatic.class, null, true);
    }
}
