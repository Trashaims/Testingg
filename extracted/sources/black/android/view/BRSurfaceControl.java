package black.android.view;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/view/BRSurfaceControl.class */
public class BRSurfaceControl {
    public static SurfaceControlContext get(Object obj) {
        return (SurfaceControlContext) BlackReflection.create(SurfaceControlContext.class, obj, false);
    }

    public static SurfaceControlStatic get() {
        return (SurfaceControlStatic) BlackReflection.create(SurfaceControlStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(SurfaceControlContext.class);
    }

    public static SurfaceControlContext getWithException(Object obj) {
        return (SurfaceControlContext) BlackReflection.create(SurfaceControlContext.class, obj, true);
    }

    public static SurfaceControlStatic getWithException() {
        return (SurfaceControlStatic) BlackReflection.create(SurfaceControlStatic.class, null, true);
    }
}
