package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/pm/BRICrossProfileAppsStub.class */
public class BRICrossProfileAppsStub {
    public static ICrossProfileAppsStubContext get(Object obj) {
        return (ICrossProfileAppsStubContext) BlackReflection.create(ICrossProfileAppsStubContext.class, obj, false);
    }

    public static ICrossProfileAppsStubStatic get() {
        return (ICrossProfileAppsStubStatic) BlackReflection.create(ICrossProfileAppsStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ICrossProfileAppsStubContext.class);
    }

    public static ICrossProfileAppsStubContext getWithException(Object obj) {
        return (ICrossProfileAppsStubContext) BlackReflection.create(ICrossProfileAppsStubContext.class, obj, true);
    }

    public static ICrossProfileAppsStubStatic getWithException() {
        return (ICrossProfileAppsStubStatic) BlackReflection.create(ICrossProfileAppsStubStatic.class, null, true);
    }
}
