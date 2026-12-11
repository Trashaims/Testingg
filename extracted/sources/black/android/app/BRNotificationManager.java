package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRNotificationManager.class */
public class BRNotificationManager {
    public static NotificationManagerContext get(Object obj) {
        return (NotificationManagerContext) BlackReflection.create(NotificationManagerContext.class, obj, false);
    }

    public static NotificationManagerStatic get() {
        return (NotificationManagerStatic) BlackReflection.create(NotificationManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(NotificationManagerContext.class);
    }

    public static NotificationManagerContext getWithException(Object obj) {
        return (NotificationManagerContext) BlackReflection.create(NotificationManagerContext.class, obj, true);
    }

    public static NotificationManagerStatic getWithException() {
        return (NotificationManagerStatic) BlackReflection.create(NotificationManagerStatic.class, null, true);
    }
}
