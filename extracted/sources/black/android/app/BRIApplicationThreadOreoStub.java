package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRIApplicationThreadOreoStub.class */
public class BRIApplicationThreadOreoStub {
    public static IApplicationThreadOreoStubContext get(Object obj) {
        return (IApplicationThreadOreoStubContext) BlackReflection.create(IApplicationThreadOreoStubContext.class, obj, false);
    }

    public static IApplicationThreadOreoStubStatic get() {
        return (IApplicationThreadOreoStubStatic) BlackReflection.create(IApplicationThreadOreoStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IApplicationThreadOreoStubContext.class);
    }

    public static IApplicationThreadOreoStubContext getWithException(Object obj) {
        return (IApplicationThreadOreoStubContext) BlackReflection.create(IApplicationThreadOreoStubContext.class, obj, true);
    }

    public static IApplicationThreadOreoStubStatic getWithException() {
        return (IApplicationThreadOreoStubStatic) BlackReflection.create(IApplicationThreadOreoStubStatic.class, null, true);
    }
}
