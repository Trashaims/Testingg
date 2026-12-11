package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRWallpaperManager.class */
public class BRWallpaperManager {
    public static WallpaperManagerContext get(Object obj) {
        return (WallpaperManagerContext) BlackReflection.create(WallpaperManagerContext.class, obj, false);
    }

    public static WallpaperManagerStatic get() {
        return (WallpaperManagerStatic) BlackReflection.create(WallpaperManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(WallpaperManagerContext.class);
    }

    public static WallpaperManagerContext getWithException(Object obj) {
        return (WallpaperManagerContext) BlackReflection.create(WallpaperManagerContext.class, obj, true);
    }

    public static WallpaperManagerStatic getWithException() {
        return (WallpaperManagerStatic) BlackReflection.create(WallpaperManagerStatic.class, null, true);
    }
}
