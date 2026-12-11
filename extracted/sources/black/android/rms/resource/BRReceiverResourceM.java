package black.android.rms.resource;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/rms/resource/BRReceiverResourceM.class */
public class BRReceiverResourceM {
    public static ReceiverResourceMContext get(Object obj) {
        return (ReceiverResourceMContext) BlackReflection.create(ReceiverResourceMContext.class, obj, false);
    }

    public static ReceiverResourceMStatic get() {
        return (ReceiverResourceMStatic) BlackReflection.create(ReceiverResourceMStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ReceiverResourceMContext.class);
    }

    public static ReceiverResourceMContext getWithException(Object obj) {
        return (ReceiverResourceMContext) BlackReflection.create(ReceiverResourceMContext.class, obj, true);
    }

    public static ReceiverResourceMStatic getWithException() {
        return (ReceiverResourceMStatic) BlackReflection.create(ReceiverResourceMStatic.class, null, true);
    }
}
