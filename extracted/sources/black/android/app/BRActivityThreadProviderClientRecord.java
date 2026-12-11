package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRActivityThreadProviderClientRecord.class */
public class BRActivityThreadProviderClientRecord {
    public static ActivityThreadProviderClientRecordContext get(Object obj) {
        return (ActivityThreadProviderClientRecordContext) BlackReflection.create(ActivityThreadProviderClientRecordContext.class, obj, false);
    }

    public static ActivityThreadProviderClientRecordStatic get() {
        return (ActivityThreadProviderClientRecordStatic) BlackReflection.create(ActivityThreadProviderClientRecordStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ActivityThreadProviderClientRecordContext.class);
    }

    public static ActivityThreadProviderClientRecordContext getWithException(Object obj) {
        return (ActivityThreadProviderClientRecordContext) BlackReflection.create(ActivityThreadProviderClientRecordContext.class, obj, true);
    }

    public static ActivityThreadProviderClientRecordStatic getWithException() {
        return (ActivityThreadProviderClientRecordStatic) BlackReflection.create(ActivityThreadProviderClientRecordStatic.class, null, true);
    }
}
