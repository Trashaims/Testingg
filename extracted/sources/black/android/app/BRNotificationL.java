package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRNotificationL.class */
public class BRNotificationL {
    public static NotificationLContext get(Object obj) {
        return (NotificationLContext) BlackReflection.create(NotificationLContext.class, obj, false);
    }

    public static NotificationLStatic get() {
        return (NotificationLStatic) BlackReflection.create(NotificationLStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(NotificationLContext.class);
    }

    public static NotificationLContext getWithException(Object obj) {
        return (NotificationLContext) BlackReflection.create(NotificationLContext.class, obj, true);
    }

    public static NotificationLStatic getWithException() {
        return (NotificationLStatic) BlackReflection.create(NotificationLStatic.class, null, true);
    }
}
