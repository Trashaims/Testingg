package black.android.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/BRClipboardManager.class */
public class BRClipboardManager {
    public static ClipboardManagerContext get(Object obj) {
        return (ClipboardManagerContext) BlackReflection.create(ClipboardManagerContext.class, obj, false);
    }

    public static ClipboardManagerStatic get() {
        return (ClipboardManagerStatic) BlackReflection.create(ClipboardManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ClipboardManagerContext.class);
    }

    public static ClipboardManagerContext getWithException(Object obj) {
        return (ClipboardManagerContext) BlackReflection.create(ClipboardManagerContext.class, obj, true);
    }

    public static ClipboardManagerStatic getWithException() {
        return (ClipboardManagerStatic) BlackReflection.create(ClipboardManagerStatic.class, null, true);
    }
}
