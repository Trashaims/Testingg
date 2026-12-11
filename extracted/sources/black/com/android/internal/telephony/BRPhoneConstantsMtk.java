package black.com.android.internal.telephony;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/telephony/BRPhoneConstantsMtk.class */
public class BRPhoneConstantsMtk {
    public static PhoneConstantsMtkContext get(Object obj) {
        return (PhoneConstantsMtkContext) BlackReflection.create(PhoneConstantsMtkContext.class, obj, false);
    }

    public static PhoneConstantsMtkStatic get() {
        return (PhoneConstantsMtkStatic) BlackReflection.create(PhoneConstantsMtkStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(PhoneConstantsMtkContext.class);
    }

    public static PhoneConstantsMtkContext getWithException(Object obj) {
        return (PhoneConstantsMtkContext) BlackReflection.create(PhoneConstantsMtkContext.class, obj, true);
    }

    public static PhoneConstantsMtkStatic getWithException() {
        return (PhoneConstantsMtkStatic) BlackReflection.create(PhoneConstantsMtkStatic.class, null, true);
    }
}
