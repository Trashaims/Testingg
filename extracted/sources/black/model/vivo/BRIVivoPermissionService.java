package black.model.vivo;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/model/vivo/BRIVivoPermissionService.class */
public class BRIVivoPermissionService {
    public static IVivoPermissionServiceContext get(Object obj) {
        return (IVivoPermissionServiceContext) BlackReflection.create(IVivoPermissionServiceContext.class, obj, false);
    }

    public static IVivoPermissionServiceStatic get() {
        return (IVivoPermissionServiceStatic) BlackReflection.create(IVivoPermissionServiceStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IVivoPermissionServiceContext.class);
    }

    public static IVivoPermissionServiceContext getWithException(Object obj) {
        return (IVivoPermissionServiceContext) BlackReflection.create(IVivoPermissionServiceContext.class, obj, true);
    }

    public static IVivoPermissionServiceStatic getWithException() {
        return (IVivoPermissionServiceStatic) BlackReflection.create(IVivoPermissionServiceStatic.class, null, true);
    }
}
