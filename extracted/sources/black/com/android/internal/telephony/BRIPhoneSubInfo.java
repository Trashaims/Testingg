package black.com.android.internal.telephony;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/telephony/BRIPhoneSubInfo.class */
public class BRIPhoneSubInfo {
    public static IPhoneSubInfoContext get(Object obj) {
        return (IPhoneSubInfoContext) BlackReflection.create(IPhoneSubInfoContext.class, obj, false);
    }

    public static IPhoneSubInfoStatic get() {
        return (IPhoneSubInfoStatic) BlackReflection.create(IPhoneSubInfoStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IPhoneSubInfoContext.class);
    }

    public static IPhoneSubInfoContext getWithException(Object obj) {
        return (IPhoneSubInfoContext) BlackReflection.create(IPhoneSubInfoContext.class, obj, true);
    }

    public static IPhoneSubInfoStatic getWithException() {
        return (IPhoneSubInfoStatic) BlackReflection.create(IPhoneSubInfoStatic.class, null, true);
    }
}
