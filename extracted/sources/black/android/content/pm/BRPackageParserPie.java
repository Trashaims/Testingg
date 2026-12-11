package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/pm/BRPackageParserPie.class */
public class BRPackageParserPie {
    public static PackageParserPieContext get(Object obj) {
        return (PackageParserPieContext) BlackReflection.create(PackageParserPieContext.class, obj, false);
    }

    public static PackageParserPieStatic get() {
        return (PackageParserPieStatic) BlackReflection.create(PackageParserPieStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(PackageParserPieContext.class);
    }

    public static PackageParserPieContext getWithException(Object obj) {
        return (PackageParserPieContext) BlackReflection.create(PackageParserPieContext.class, obj, true);
    }

    public static PackageParserPieStatic getWithException() {
        return (PackageParserPieStatic) BlackReflection.create(PackageParserPieStatic.class, null, true);
    }
}
