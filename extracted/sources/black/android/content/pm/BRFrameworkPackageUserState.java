package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/pm/BRFrameworkPackageUserState.class */
public class BRFrameworkPackageUserState {
    public static FrameworkPackageUserStateContext get(Object obj) {
        return (FrameworkPackageUserStateContext) BlackReflection.create(FrameworkPackageUserStateContext.class, obj, false);
    }

    public static FrameworkPackageUserStateStatic get() {
        return (FrameworkPackageUserStateStatic) BlackReflection.create(FrameworkPackageUserStateStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(FrameworkPackageUserStateContext.class);
    }

    public static FrameworkPackageUserStateContext getWithException(Object obj) {
        return (FrameworkPackageUserStateContext) BlackReflection.create(FrameworkPackageUserStateContext.class, obj, true);
    }

    public static FrameworkPackageUserStateStatic getWithException() {
        return (FrameworkPackageUserStateStatic) BlackReflection.create(FrameworkPackageUserStateStatic.class, null, true);
    }
}
