package black.com.android.internal.policy;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/policy/BRPhoneWindow.class */
public class BRPhoneWindow {
    public static PhoneWindowContext get(Object obj) {
        return (PhoneWindowContext) BlackReflection.create(PhoneWindowContext.class, obj, false);
    }

    public static PhoneWindowStatic get() {
        return (PhoneWindowStatic) BlackReflection.create(PhoneWindowStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(PhoneWindowContext.class);
    }

    public static PhoneWindowContext getWithException(Object obj) {
        return (PhoneWindowContext) BlackReflection.create(PhoneWindowContext.class, obj, true);
    }

    public static PhoneWindowStatic getWithException() {
        return (PhoneWindowStatic) BlackReflection.create(PhoneWindowStatic.class, null, true);
    }
}
