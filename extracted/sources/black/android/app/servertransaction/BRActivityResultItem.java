package black.android.app.servertransaction;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/servertransaction/BRActivityResultItem.class */
public class BRActivityResultItem {
    public static ActivityResultItemContext get(Object obj) {
        return (ActivityResultItemContext) BlackReflection.create(ActivityResultItemContext.class, obj, false);
    }

    public static ActivityResultItemStatic get() {
        return (ActivityResultItemStatic) BlackReflection.create(ActivityResultItemStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ActivityResultItemContext.class);
    }

    public static ActivityResultItemContext getWithException(Object obj) {
        return (ActivityResultItemContext) BlackReflection.create(ActivityResultItemContext.class, obj, true);
    }

    public static ActivityResultItemStatic getWithException() {
        return (ActivityResultItemStatic) BlackReflection.create(ActivityResultItemStatic.class, null, true);
    }
}
