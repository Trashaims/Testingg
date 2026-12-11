package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRInstrumentation.class */
public class BRInstrumentation {
    public static InstrumentationContext get(Object obj) {
        return (InstrumentationContext) BlackReflection.create(InstrumentationContext.class, obj, false);
    }

    public static InstrumentationStatic get() {
        return (InstrumentationStatic) BlackReflection.create(InstrumentationStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(InstrumentationContext.class);
    }

    public static InstrumentationContext getWithException(Object obj) {
        return (InstrumentationContext) BlackReflection.create(InstrumentationContext.class, obj, true);
    }

    public static InstrumentationStatic getWithException() {
        return (InstrumentationStatic) BlackReflection.create(InstrumentationStatic.class, null, true);
    }
}
