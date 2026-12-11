package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/pm/BRICrossProfileApps.class */
public class BRICrossProfileApps {
    public static ICrossProfileAppsContext get(Object obj) {
        return (ICrossProfileAppsContext) BlackReflection.create(ICrossProfileAppsContext.class, obj, false);
    }

    public static ICrossProfileAppsStatic get() {
        return (ICrossProfileAppsStatic) BlackReflection.create(ICrossProfileAppsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ICrossProfileAppsContext.class);
    }

    public static ICrossProfileAppsContext getWithException(Object obj) {
        return (ICrossProfileAppsContext) BlackReflection.create(ICrossProfileAppsContext.class, obj, true);
    }

    public static ICrossProfileAppsStatic getWithException() {
        return (ICrossProfileAppsStatic) BlackReflection.create(ICrossProfileAppsStatic.class, null, true);
    }
}
