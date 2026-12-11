package black.android.net;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/net/BRIVpnManagerStub.class */
public class BRIVpnManagerStub {
    public static IVpnManagerStubContext get(Object obj) {
        return (IVpnManagerStubContext) BlackReflection.create(IVpnManagerStubContext.class, obj, false);
    }

    public static IVpnManagerStubStatic get() {
        return (IVpnManagerStubStatic) BlackReflection.create(IVpnManagerStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IVpnManagerStubContext.class);
    }

    public static IVpnManagerStubContext getWithException(Object obj) {
        return (IVpnManagerStubContext) BlackReflection.create(IVpnManagerStubContext.class, obj, true);
    }

    public static IVpnManagerStubStatic getWithException() {
        return (IVpnManagerStubStatic) BlackReflection.create(IVpnManagerStubStatic.class, null, true);
    }
}
