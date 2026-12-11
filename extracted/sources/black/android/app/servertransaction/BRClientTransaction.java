package black.android.app.servertransaction;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/servertransaction/BRClientTransaction.class */
public class BRClientTransaction {
    public static ClientTransactionContext get(Object obj) {
        return (ClientTransactionContext) BlackReflection.create(ClientTransactionContext.class, obj, false);
    }

    public static ClientTransactionStatic get() {
        return (ClientTransactionStatic) BlackReflection.create(ClientTransactionStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ClientTransactionContext.class);
    }

    public static ClientTransactionContext getWithException(Object obj) {
        return (ClientTransactionContext) BlackReflection.create(ClientTransactionContext.class, obj, true);
    }

    public static ClientTransactionStatic getWithException() {
        return (ClientTransactionStatic) BlackReflection.create(ClientTransactionStatic.class, null, true);
    }
}
