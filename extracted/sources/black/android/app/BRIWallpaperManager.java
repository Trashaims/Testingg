package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRIWallpaperManager.class */
public class BRIWallpaperManager {
    public static IWallpaperManagerContext get(Object obj) {
        return (IWallpaperManagerContext) BlackReflection.create(IWallpaperManagerContext.class, obj, false);
    }

    public static IWallpaperManagerStatic get() {
        return (IWallpaperManagerStatic) BlackReflection.create(IWallpaperManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IWallpaperManagerContext.class);
    }

    public static IWallpaperManagerContext getWithException(Object obj) {
        return (IWallpaperManagerContext) BlackReflection.create(IWallpaperManagerContext.class, obj, true);
    }

    public static IWallpaperManagerStatic getWithException() {
        return (IWallpaperManagerStatic) BlackReflection.create(IWallpaperManagerStatic.class, null, true);
    }
}
