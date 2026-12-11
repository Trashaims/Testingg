package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRIAlarmManagerStub.class */
public class BRIAlarmManagerStub {
    public static IAlarmManagerStubContext get(Object obj) {
        return (IAlarmManagerStubContext) BlackReflection.create(IAlarmManagerStubContext.class, obj, false);
    }

    public static IAlarmManagerStubStatic get() {
        return (IAlarmManagerStubStatic) BlackReflection.create(IAlarmManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IAlarmManagerStubContext.class);
    }

    public static IAlarmManagerStubContext getWithException(Object obj) {
        return (IAlarmManagerStubContext) BlackReflection.create(IAlarmManagerStubContext.class, obj, true);
    }

    public static IAlarmManagerStubStatic getWithException() {
        return (IAlarmManagerStubStatic) BlackReflection.create(IAlarmManagerStubStatic.class, null, true);
    }
}
