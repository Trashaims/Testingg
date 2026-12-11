package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRIActivityTaskManager.class */
public class BRIActivityTaskManager {
    public static IActivityTaskManagerContext get(Object obj) {
        return (IActivityTaskManagerContext) BlackReflection.create(IActivityTaskManagerContext.class, obj, false);
    }

    public static IActivityTaskManagerStatic get() {
        return (IActivityTaskManagerStatic) BlackReflection.create(IActivityTaskManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IActivityTaskManagerContext.class);
    }

    public static IActivityTaskManagerContext getWithException(Object obj) {
        return (IActivityTaskManagerContext) BlackReflection.create(IActivityTaskManagerContext.class, obj, true);
    }

    public static IActivityTaskManagerStatic getWithException() {
        return (IActivityTaskManagerStatic) BlackReflection.create(IActivityTaskManagerStatic.class, null, true);
    }
}
