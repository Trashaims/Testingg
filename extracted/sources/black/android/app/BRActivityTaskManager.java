package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRActivityTaskManager.class */
public class BRActivityTaskManager {
    public static ActivityTaskManagerContext get(Object obj) {
        return (ActivityTaskManagerContext) BlackReflection.create(ActivityTaskManagerContext.class, obj, false);
    }

    public static ActivityTaskManagerStatic get() {
        return (ActivityTaskManagerStatic) BlackReflection.create(ActivityTaskManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ActivityTaskManagerContext.class);
    }

    public static ActivityTaskManagerContext getWithException(Object obj) {
        return (ActivityTaskManagerContext) BlackReflection.create(ActivityTaskManagerContext.class, obj, true);
    }

    public static ActivityTaskManagerStatic getWithException() {
        return (ActivityTaskManagerStatic) BlackReflection.create(ActivityTaskManagerStatic.class, null, true);
    }
}
