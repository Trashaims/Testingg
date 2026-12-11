package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRPendingIntentO.class */
public class BRPendingIntentO {
    public static PendingIntentOContext get(Object obj) {
        return (PendingIntentOContext) BlackReflection.create(PendingIntentOContext.class, obj, false);
    }

    public static PendingIntentOStatic get() {
        return (PendingIntentOStatic) BlackReflection.create(PendingIntentOStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(PendingIntentOContext.class);
    }

    public static PendingIntentOContext getWithException(Object obj) {
        return (PendingIntentOContext) BlackReflection.create(PendingIntentOContext.class, obj, true);
    }

    public static PendingIntentOStatic getWithException() {
        return (PendingIntentOStatic) BlackReflection.create(PendingIntentOStatic.class, null, true);
    }
}
