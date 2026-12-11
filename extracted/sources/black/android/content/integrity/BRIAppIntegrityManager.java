package black.android.content.integrity;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/integrity/BRIAppIntegrityManager.class */
public class BRIAppIntegrityManager {
    public static IAppIntegrityManagerContext get(Object obj) {
        return (IAppIntegrityManagerContext) BlackReflection.create(IAppIntegrityManagerContext.class, obj, false);
    }

    public static IAppIntegrityManagerStatic get() {
        return (IAppIntegrityManagerStatic) BlackReflection.create(IAppIntegrityManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IAppIntegrityManagerContext.class);
    }

    public static IAppIntegrityManagerContext getWithException(Object obj) {
        return (IAppIntegrityManagerContext) BlackReflection.create(IAppIntegrityManagerContext.class, obj, true);
    }

    public static IAppIntegrityManagerStatic getWithException() {
        return (IAppIntegrityManagerStatic) BlackReflection.create(IAppIntegrityManagerStatic.class, null, true);
    }
}
