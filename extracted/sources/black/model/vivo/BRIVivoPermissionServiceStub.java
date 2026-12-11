package black.model.vivo;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/model/vivo/BRIVivoPermissionServiceStub.class */
public class BRIVivoPermissionServiceStub {
    public static IVivoPermissionServiceStubContext get(Object obj) {
        return (IVivoPermissionServiceStubContext) BlackReflection.create(IVivoPermissionServiceStubContext.class, obj, false);
    }

    public static IVivoPermissionServiceStubStatic get() {
        return (IVivoPermissionServiceStubStatic) BlackReflection.create(IVivoPermissionServiceStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IVivoPermissionServiceStubContext.class);
    }

    public static IVivoPermissionServiceStubContext getWithException(Object obj) {
        return (IVivoPermissionServiceStubContext) BlackReflection.create(IVivoPermissionServiceStubContext.class, obj, true);
    }

    public static IVivoPermissionServiceStubStatic getWithException() {
        return (IVivoPermissionServiceStubStatic) BlackReflection.create(IVivoPermissionServiceStubStatic.class, null, true);
    }
}
