package black.com.android.internal.telephony;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/telephony/BRISub.class */
public class BRISub {
    public static ISubContext get(Object obj) {
        return (ISubContext) BlackReflection.create(ISubContext.class, obj, false);
    }

    public static ISubStatic get() {
        return (ISubStatic) BlackReflection.create(ISubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ISubContext.class);
    }

    public static ISubContext getWithException(Object obj) {
        return (ISubContext) BlackReflection.create(ISubContext.class, obj, true);
    }

    public static ISubStatic getWithException() {
        return (ISubStatic) BlackReflection.create(ISubStatic.class, null, true);
    }
}
