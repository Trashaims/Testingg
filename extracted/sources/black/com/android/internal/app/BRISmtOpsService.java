package black.com.android.internal.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/app/BRISmtOpsService.class */
public class BRISmtOpsService {
    public static ISmtOpsServiceContext get(Object obj) {
        return (ISmtOpsServiceContext) BlackReflection.create(ISmtOpsServiceContext.class, obj, false);
    }

    public static ISmtOpsServiceStatic get() {
        return (ISmtOpsServiceStatic) BlackReflection.create(ISmtOpsServiceStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ISmtOpsServiceContext.class);
    }

    public static ISmtOpsServiceContext getWithException(Object obj) {
        return (ISmtOpsServiceContext) BlackReflection.create(ISmtOpsServiceContext.class, obj, true);
    }

    public static ISmtOpsServiceStatic getWithException() {
        return (ISmtOpsServiceStatic) BlackReflection.create(ISmtOpsServiceStatic.class, null, true);
    }
}
