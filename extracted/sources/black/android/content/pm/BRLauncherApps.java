package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/pm/BRLauncherApps.class */
public class BRLauncherApps {
    public static LauncherAppsContext get(Object obj) {
        return (LauncherAppsContext) BlackReflection.create(LauncherAppsContext.class, obj, false);
    }

    public static LauncherAppsStatic get() {
        return (LauncherAppsStatic) BlackReflection.create(LauncherAppsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(LauncherAppsContext.class);
    }

    public static LauncherAppsContext getWithException(Object obj) {
        return (LauncherAppsContext) BlackReflection.create(LauncherAppsContext.class, obj, true);
    }

    public static LauncherAppsStatic getWithException() {
        return (LauncherAppsStatic) BlackReflection.create(LauncherAppsStatic.class, null, true);
    }
}
