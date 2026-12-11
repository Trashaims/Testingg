package black.android.os;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/os/BRIVibratorManagerServiceStub.class */
public class BRIVibratorManagerServiceStub {
    public static IVibratorManagerServiceStubContext get(Object obj) {
        return (IVibratorManagerServiceStubContext) BlackReflection.create(IVibratorManagerServiceStubContext.class, obj, false);
    }

    public static IVibratorManagerServiceStubStatic get() {
        return (IVibratorManagerServiceStubStatic) BlackReflection.create(IVibratorManagerServiceStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IVibratorManagerServiceStubContext.class);
    }

    public static IVibratorManagerServiceStubContext getWithException(Object obj) {
        return (IVibratorManagerServiceStubContext) BlackReflection.create(IVibratorManagerServiceStubContext.class, obj, true);
    }

    public static IVibratorManagerServiceStubStatic getWithException() {
        return (IVibratorManagerServiceStubStatic) BlackReflection.create(IVibratorManagerServiceStubStatic.class, null, true);
    }
}
