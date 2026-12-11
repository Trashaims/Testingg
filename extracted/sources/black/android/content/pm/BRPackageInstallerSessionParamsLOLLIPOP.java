package black.android.content.pm;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/pm/BRPackageInstallerSessionParamsLOLLIPOP.class */
public class BRPackageInstallerSessionParamsLOLLIPOP {
    public static PackageInstallerSessionParamsLOLLIPOPContext get(Object obj) {
        return (PackageInstallerSessionParamsLOLLIPOPContext) BlackReflection.create(PackageInstallerSessionParamsLOLLIPOPContext.class, obj, false);
    }

    public static PackageInstallerSessionParamsLOLLIPOPStatic get() {
        return (PackageInstallerSessionParamsLOLLIPOPStatic) BlackReflection.create(PackageInstallerSessionParamsLOLLIPOPStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(PackageInstallerSessionParamsLOLLIPOPContext.class);
    }

    public static PackageInstallerSessionParamsLOLLIPOPContext getWithException(Object obj) {
        return (PackageInstallerSessionParamsLOLLIPOPContext) BlackReflection.create(PackageInstallerSessionParamsLOLLIPOPContext.class, obj, true);
    }

    public static PackageInstallerSessionParamsLOLLIPOPStatic getWithException() {
        return (PackageInstallerSessionParamsLOLLIPOPStatic) BlackReflection.create(PackageInstallerSessionParamsLOLLIPOPStatic.class, null, true);
    }
}
