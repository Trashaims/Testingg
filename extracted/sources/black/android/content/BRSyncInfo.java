package black.android.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/BRSyncInfo.class */
public class BRSyncInfo {
    public static SyncInfoContext get(Object obj) {
        return (SyncInfoContext) BlackReflection.create(SyncInfoContext.class, obj, false);
    }

    public static SyncInfoStatic get() {
        return (SyncInfoStatic) BlackReflection.create(SyncInfoStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(SyncInfoContext.class);
    }

    public static SyncInfoContext getWithException(Object obj) {
        return (SyncInfoContext) BlackReflection.create(SyncInfoContext.class, obj, true);
    }

    public static SyncInfoStatic getWithException() {
        return (SyncInfoStatic) BlackReflection.create(SyncInfoStatic.class, null, true);
    }
}
