package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/pm/BRILauncherAppsStub.class */
public class BRILauncherAppsStub {
    public static ILauncherAppsStubContext get(Object obj) {
        return (ILauncherAppsStubContext) BlackReflection.create(ILauncherAppsStubContext.class, obj, false);
    }

    public static ILauncherAppsStubStatic get() {
        return (ILauncherAppsStubStatic) BlackReflection.create(ILauncherAppsStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ILauncherAppsStubContext.class);
    }

    public static ILauncherAppsStubContext getWithException(Object obj) {
        return (ILauncherAppsStubContext) BlackReflection.create(ILauncherAppsStubContext.class, obj, true);
    }

    public static ILauncherAppsStubStatic getWithException() {
        return (ILauncherAppsStubStatic) BlackReflection.create(ILauncherAppsStubStatic.class, null, true);
    }
}
