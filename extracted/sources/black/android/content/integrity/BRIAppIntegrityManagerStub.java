package black.android.content.integrity;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/integrity/BRIAppIntegrityManagerStub.class */
public class BRIAppIntegrityManagerStub {
    public static IAppIntegrityManagerStubContext get(Object obj) {
        return (IAppIntegrityManagerStubContext) BlackReflection.create(IAppIntegrityManagerStubContext.class, obj, false);
    }

    public static IAppIntegrityManagerStubStatic get() {
        return (IAppIntegrityManagerStubStatic) BlackReflection.create(IAppIntegrityManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IAppIntegrityManagerStubContext.class);
    }

    public static IAppIntegrityManagerStubContext getWithException(Object obj) {
        return (IAppIntegrityManagerStubContext) BlackReflection.create(IAppIntegrityManagerStubContext.class, obj, true);
    }

    public static IAppIntegrityManagerStubStatic getWithException() {
        return (IAppIntegrityManagerStubStatic) BlackReflection.create(IAppIntegrityManagerStubStatic.class, null, true);
    }
}
