package black.com.android.internal.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/app/BRISmtOpsServiceStub.class */
public class BRISmtOpsServiceStub {
    public static ISmtOpsServiceStubContext get(Object obj) {
        return (ISmtOpsServiceStubContext) BlackReflection.create(ISmtOpsServiceStubContext.class, obj, false);
    }

    public static ISmtOpsServiceStubStatic get() {
        return (ISmtOpsServiceStubStatic) BlackReflection.create(ISmtOpsServiceStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ISmtOpsServiceStubContext.class);
    }

    public static ISmtOpsServiceStubContext getWithException(Object obj) {
        return (ISmtOpsServiceStubContext) BlackReflection.create(ISmtOpsServiceStubContext.class, obj, true);
    }

    public static ISmtOpsServiceStubStatic getWithException() {
        return (ISmtOpsServiceStubStatic) BlackReflection.create(ISmtOpsServiceStubStatic.class, null, true);
    }
}
