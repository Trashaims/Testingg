package black.android.app.role;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/role/BRIRoleManager.class */
public class BRIRoleManager {
    public static IRoleManagerContext get(Object obj) {
        return (IRoleManagerContext) BlackReflection.create(IRoleManagerContext.class, obj, false);
    }

    public static IRoleManagerStatic get() {
        return (IRoleManagerStatic) BlackReflection.create(IRoleManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IRoleManagerContext.class);
    }

    public static IRoleManagerContext getWithException(Object obj) {
        return (IRoleManagerContext) BlackReflection.create(IRoleManagerContext.class, obj, true);
    }

    public static IRoleManagerStatic getWithException() {
        return (IRoleManagerStatic) BlackReflection.create(IRoleManagerStatic.class, null, true);
    }
}
