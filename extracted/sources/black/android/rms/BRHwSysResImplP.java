package black.android.rms;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/rms/BRHwSysResImplP.class */
public class BRHwSysResImplP {
    public static HwSysResImplPContext get(Object obj) {
        return (HwSysResImplPContext) BlackReflection.create(HwSysResImplPContext.class, obj, false);
    }

    public static HwSysResImplPStatic get() {
        return (HwSysResImplPStatic) BlackReflection.create(HwSysResImplPStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(HwSysResImplPContext.class);
    }

    public static HwSysResImplPContext getWithException(Object obj) {
        return (HwSysResImplPContext) BlackReflection.create(HwSysResImplPContext.class, obj, true);
    }

    public static HwSysResImplPStatic getWithException() {
        return (HwSysResImplPStatic) BlackReflection.create(HwSysResImplPStatic.class, null, true);
    }
}
