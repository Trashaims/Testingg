package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRIActivityTaskManagerStub.class */
public class BRIActivityTaskManagerStub {
    public static IActivityTaskManagerStubContext get(Object obj) {
        return (IActivityTaskManagerStubContext) BlackReflection.create(IActivityTaskManagerStubContext.class, obj, false);
    }

    public static IActivityTaskManagerStubStatic get() {
        return (IActivityTaskManagerStubStatic) BlackReflection.create(IActivityTaskManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IActivityTaskManagerStubContext.class);
    }

    public static IActivityTaskManagerStubContext getWithException(Object obj) {
        return (IActivityTaskManagerStubContext) BlackReflection.create(IActivityTaskManagerStubContext.class, obj, true);
    }

    public static IActivityTaskManagerStubStatic getWithException() {
        return (IActivityTaskManagerStubStatic) BlackReflection.create(IActivityTaskManagerStubStatic.class, null, true);
    }
}
