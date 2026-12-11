package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/pm/BRPackageUserState.class */
public class BRPackageUserState {
    public static PackageUserStateContext get(Object obj) {
        return (PackageUserStateContext) BlackReflection.create(PackageUserStateContext.class, obj, false);
    }

    public static PackageUserStateStatic get() {
        return (PackageUserStateStatic) BlackReflection.create(PackageUserStateStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(PackageUserStateContext.class);
    }

    public static PackageUserStateContext getWithException(Object obj) {
        return (PackageUserStateContext) BlackReflection.create(PackageUserStateContext.class, obj, true);
    }

    public static PackageUserStateStatic getWithException() {
        return (PackageUserStateStatic) BlackReflection.create(PackageUserStateStatic.class, null, true);
    }
}
