package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRIWallpaperManagerStub.class */
public class BRIWallpaperManagerStub {
    public static IWallpaperManagerStubContext get(Object obj) {
        return (IWallpaperManagerStubContext) BlackReflection.create(IWallpaperManagerStubContext.class, obj, false);
    }

    public static IWallpaperManagerStubStatic get() {
        return (IWallpaperManagerStubStatic) BlackReflection.create(IWallpaperManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IWallpaperManagerStubContext.class);
    }

    public static IWallpaperManagerStubContext getWithException(Object obj) {
        return (IWallpaperManagerStubContext) BlackReflection.create(IWallpaperManagerStubContext.class, obj, true);
    }

    public static IWallpaperManagerStubStatic getWithException() {
        return (IWallpaperManagerStubStatic) BlackReflection.create(IWallpaperManagerStubStatic.class, null, true);
    }
}
