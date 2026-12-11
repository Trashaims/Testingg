package black.android.location;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/location/BRILocationListenerStub.class */
public class BRILocationListenerStub {
    public static ILocationListenerStubContext get(Object obj) {
        return (ILocationListenerStubContext) BlackReflection.create(ILocationListenerStubContext.class, obj, false);
    }

    public static ILocationListenerStubStatic get() {
        return (ILocationListenerStubStatic) BlackReflection.create(ILocationListenerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ILocationListenerStubContext.class);
    }

    public static ILocationListenerStubContext getWithException(Object obj) {
        return (ILocationListenerStubContext) BlackReflection.create(ILocationListenerStubContext.class, obj, true);
    }

    public static ILocationListenerStubStatic getWithException() {
        return (ILocationListenerStubStatic) BlackReflection.create(ILocationListenerStubStatic.class, null, true);
    }
}
