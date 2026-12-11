package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRNotificationChannelGroup.class */
public class BRNotificationChannelGroup {
    public static NotificationChannelGroupContext get(Object obj) {
        return (NotificationChannelGroupContext) BlackReflection.create(NotificationChannelGroupContext.class, obj, false);
    }

    public static NotificationChannelGroupStatic get() {
        return (NotificationChannelGroupStatic) BlackReflection.create(NotificationChannelGroupStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(NotificationChannelGroupContext.class);
    }

    public static NotificationChannelGroupContext getWithException(Object obj) {
        return (NotificationChannelGroupContext) BlackReflection.create(NotificationChannelGroupContext.class, obj, true);
    }

    public static NotificationChannelGroupStatic getWithException() {
        return (NotificationChannelGroupStatic) BlackReflection.create(NotificationChannelGroupStatic.class, null, true);
    }
}
