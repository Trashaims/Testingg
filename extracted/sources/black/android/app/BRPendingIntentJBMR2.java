package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRPendingIntentJBMR2.class */
public class BRPendingIntentJBMR2 {
    public static PendingIntentJBMR2Context get(Object obj) {
        return (PendingIntentJBMR2Context) BlackReflection.create(PendingIntentJBMR2Context.class, obj, false);
    }

    public static PendingIntentJBMR2Static get() {
        return (PendingIntentJBMR2Static) BlackReflection.create(PendingIntentJBMR2Static.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(PendingIntentJBMR2Context.class);
    }

    public static PendingIntentJBMR2Context getWithException(Object obj) {
        return (PendingIntentJBMR2Context) BlackReflection.create(PendingIntentJBMR2Context.class, obj, true);
    }

    public static PendingIntentJBMR2Static getWithException() {
        return (PendingIntentJBMR2Static) BlackReflection.create(PendingIntentJBMR2Static.class, null, true);
    }
}
