package black.com.android.internal.net;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/net/BRVpnConfig.class */
public class BRVpnConfig {
    public static VpnConfigContext get(Object obj) {
        return (VpnConfigContext) BlackReflection.create(VpnConfigContext.class, obj, false);
    }

    public static VpnConfigStatic get() {
        return (VpnConfigStatic) BlackReflection.create(VpnConfigStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(VpnConfigContext.class);
    }

    public static VpnConfigContext getWithException(Object obj) {
        return (VpnConfigContext) BlackReflection.create(VpnConfigContext.class, obj, true);
    }

    public static VpnConfigStatic getWithException() {
        return (VpnConfigStatic) BlackReflection.create(VpnConfigStatic.class, null, true);
    }
}
