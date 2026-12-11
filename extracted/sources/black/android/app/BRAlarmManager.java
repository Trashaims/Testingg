package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRAlarmManager.class */
public class BRAlarmManager {
    public static AlarmManagerContext get(Object obj) {
        return (AlarmManagerContext) BlackReflection.create(AlarmManagerContext.class, obj, false);
    }

    public static AlarmManagerStatic get() {
        return (AlarmManagerStatic) BlackReflection.create(AlarmManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(AlarmManagerContext.class);
    }

    public static AlarmManagerContext getWithException(Object obj) {
        return (AlarmManagerContext) BlackReflection.create(AlarmManagerContext.class, obj, true);
    }

    public static AlarmManagerStatic getWithException() {
        return (AlarmManagerStatic) BlackReflection.create(AlarmManagerStatic.class, null, true);
    }
}
