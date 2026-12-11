package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRActivityManagerOreo.class */
public class BRActivityManagerOreo {
    public static ActivityManagerOreoContext get(Object obj) {
        return (ActivityManagerOreoContext) BlackReflection.create(ActivityManagerOreoContext.class, obj, false);
    }

    public static ActivityManagerOreoStatic get() {
        return (ActivityManagerOreoStatic) BlackReflection.create(ActivityManagerOreoStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ActivityManagerOreoContext.class);
    }

    public static ActivityManagerOreoContext getWithException(Object obj) {
        return (ActivityManagerOreoContext) BlackReflection.create(ActivityManagerOreoContext.class, obj, true);
    }

    public static ActivityManagerOreoStatic getWithException() {
        return (ActivityManagerOreoStatic) BlackReflection.create(ActivityManagerOreoStatic.class, null, true);
    }
}
