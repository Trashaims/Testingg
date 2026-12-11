package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/pm/BRPackageParserPackage.class */
public class BRPackageParserPackage {
    public static PackageParserPackageContext get(Object obj) {
        return (PackageParserPackageContext) BlackReflection.create(PackageParserPackageContext.class, obj, false);
    }

    public static PackageParserPackageStatic get() {
        return (PackageParserPackageStatic) BlackReflection.create(PackageParserPackageStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(PackageParserPackageContext.class);
    }

    public static PackageParserPackageContext getWithException(Object obj) {
        return (PackageParserPackageContext) BlackReflection.create(PackageParserPackageContext.class, obj, true);
    }

    public static PackageParserPackageStatic getWithException() {
        return (PackageParserPackageStatic) BlackReflection.create(PackageParserPackageStatic.class, null, true);
    }
}
