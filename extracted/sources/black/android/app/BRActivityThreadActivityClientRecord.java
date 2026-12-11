package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRActivityThreadActivityClientRecord.class */
public class BRActivityThreadActivityClientRecord {
    public static ActivityThreadActivityClientRecordContext get(Object obj) {
        return (ActivityThreadActivityClientRecordContext) BlackReflection.create(ActivityThreadActivityClientRecordContext.class, obj, false);
    }

    public static ActivityThreadActivityClientRecordStatic get() {
        return (ActivityThreadActivityClientRecordStatic) BlackReflection.create(ActivityThreadActivityClientRecordStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ActivityThreadActivityClientRecordContext.class);
    }

    public static ActivityThreadActivityClientRecordContext getWithException(Object obj) {
        return (ActivityThreadActivityClientRecordContext) BlackReflection.create(ActivityThreadActivityClientRecordContext.class, obj, true);
    }

    public static ActivityThreadActivityClientRecordStatic getWithException() {
        return (ActivityThreadActivityClientRecordStatic) BlackReflection.create(ActivityThreadActivityClientRecordStatic.class, null, true);
    }
}
