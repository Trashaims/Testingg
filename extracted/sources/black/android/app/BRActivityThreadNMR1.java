package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRActivityThreadNMR1.class */
public class BRActivityThreadNMR1 {
    public static ActivityThreadNMR1Context get(Object obj) {
        return (ActivityThreadNMR1Context) BlackReflection.create(ActivityThreadNMR1Context.class, obj, false);
    }

    public static ActivityThreadNMR1Static get() {
        return (ActivityThreadNMR1Static) BlackReflection.create(ActivityThreadNMR1Static.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ActivityThreadNMR1Context.class);
    }

    public static ActivityThreadNMR1Context getWithException(Object obj) {
        return (ActivityThreadNMR1Context) BlackReflection.create(ActivityThreadNMR1Context.class, obj, true);
    }

    public static ActivityThreadNMR1Static getWithException() {
        return (ActivityThreadNMR1Static) BlackReflection.create(ActivityThreadNMR1Static.class, null, true);
    }
}
