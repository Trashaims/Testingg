package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/pm/BRPackageParserTiramisu.class */
public class BRPackageParserTiramisu {
    public static PackageParserTiramisuContext get(Object obj) {
        return (PackageParserTiramisuContext) BlackReflection.create(PackageParserTiramisuContext.class, obj, false);
    }

    public static PackageParserTiramisuStatic get() {
        return (PackageParserTiramisuStatic) BlackReflection.create(PackageParserTiramisuStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(PackageParserTiramisuContext.class);
    }

    public static PackageParserTiramisuContext getWithException(Object obj) {
        return (PackageParserTiramisuContext) BlackReflection.create(PackageParserTiramisuContext.class, obj, true);
    }

    public static PackageParserTiramisuStatic getWithException() {
        return (PackageParserTiramisuStatic) BlackReflection.create(PackageParserTiramisuStatic.class, null, true);
    }
}
