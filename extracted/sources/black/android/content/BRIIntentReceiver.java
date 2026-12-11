package black.android.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/BRIIntentReceiver.class */
public class BRIIntentReceiver {
    public static IIntentReceiverContext get(Object obj) {
        return (IIntentReceiverContext) BlackReflection.create(IIntentReceiverContext.class, obj, false);
    }

    public static IIntentReceiverStatic get() {
        return (IIntentReceiverStatic) BlackReflection.create(IIntentReceiverStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IIntentReceiverContext.class);
    }

    public static IIntentReceiverContext getWithException(Object obj) {
        return (IIntentReceiverContext) BlackReflection.create(IIntentReceiverContext.class, obj, true);
    }

    public static IIntentReceiverStatic getWithException() {
        return (IIntentReceiverStatic) BlackReflection.create(IIntentReceiverStatic.class, null, true);
    }
}
