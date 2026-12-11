package black.android.media.session;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/media/session/BRISessionManager.class */
public class BRISessionManager {
    public static ISessionManagerContext get(Object obj) {
        return (ISessionManagerContext) BlackReflection.create(ISessionManagerContext.class, obj, false);
    }

    public static ISessionManagerStatic get() {
        return (ISessionManagerStatic) BlackReflection.create(ISessionManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ISessionManagerContext.class);
    }

    public static ISessionManagerContext getWithException(Object obj) {
        return (ISessionManagerContext) BlackReflection.create(ISessionManagerContext.class, obj, true);
    }

    public static ISessionManagerStatic getWithException() {
        return (ISessionManagerStatic) BlackReflection.create(ISessionManagerStatic.class, null, true);
    }
}
