package black.com.android.internal.telecom;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/telecom/BRITelecomServiceStub.class */
public class BRITelecomServiceStub {
    public static ITelecomServiceStubContext get(Object obj) {
        return (ITelecomServiceStubContext) BlackReflection.create(ITelecomServiceStubContext.class, obj, false);
    }

    public static ITelecomServiceStubStatic get() {
        return (ITelecomServiceStubStatic) BlackReflection.create(ITelecomServiceStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ITelecomServiceStubContext.class);
    }

    public static ITelecomServiceStubContext getWithException(Object obj) {
        return (ITelecomServiceStubContext) BlackReflection.create(ITelecomServiceStubContext.class, obj, true);
    }

    public static ITelecomServiceStubStatic getWithException() {
        return (ITelecomServiceStubStatic) BlackReflection.create(ITelecomServiceStubStatic.class, null, true);
    }
}
