package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRServiceStartArgs.class */
public class BRServiceStartArgs {
    public static ServiceStartArgsContext get(Object obj) {
        return (ServiceStartArgsContext) BlackReflection.create(ServiceStartArgsContext.class, obj, false);
    }

    public static ServiceStartArgsStatic get() {
        return (ServiceStartArgsStatic) BlackReflection.create(ServiceStartArgsStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ServiceStartArgsContext.class);
    }

    public static ServiceStartArgsContext getWithException(Object obj) {
        return (ServiceStartArgsContext) BlackReflection.create(ServiceStartArgsContext.class, obj, true);
    }

    public static ServiceStartArgsStatic getWithException() {
        return (ServiceStartArgsStatic) BlackReflection.create(ServiceStartArgsStatic.class, null, true);
    }
}
