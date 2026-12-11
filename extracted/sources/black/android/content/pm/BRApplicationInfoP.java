package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/pm/BRApplicationInfoP.class */
public class BRApplicationInfoP {
    public static ApplicationInfoPContext get(Object obj) {
        return (ApplicationInfoPContext) BlackReflection.create(ApplicationInfoPContext.class, obj, false);
    }

    public static ApplicationInfoPStatic get() {
        return (ApplicationInfoPStatic) BlackReflection.create(ApplicationInfoPStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ApplicationInfoPContext.class);
    }

    public static ApplicationInfoPContext getWithException(Object obj) {
        return (ApplicationInfoPContext) BlackReflection.create(ApplicationInfoPContext.class, obj, true);
    }

    public static ApplicationInfoPStatic getWithException() {
        return (ApplicationInfoPStatic) BlackReflection.create(ApplicationInfoPStatic.class, null, true);
    }
}
