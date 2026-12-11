package black.com.android.internal.telephony;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/telephony/BRISmsStub.class */
public class BRISmsStub {
    public static ISmsStubContext get(Object obj) {
        return (ISmsStubContext) BlackReflection.create(ISmsStubContext.class, obj, false);
    }

    public static ISmsStubStatic get() {
        return (ISmsStubStatic) BlackReflection.create(ISmsStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ISmsStubContext.class);
    }

    public static ISmsStubContext getWithException(Object obj) {
        return (ISmsStubContext) BlackReflection.create(ISmsStubContext.class, obj, true);
    }

    public static ISmsStubStatic getWithException() {
        return (ISmsStubStatic) BlackReflection.create(ISmsStubStatic.class, null, true);
    }
}
