package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRActivityThreadProviderClientRecordP.class */
public class BRActivityThreadProviderClientRecordP {
    public static ActivityThreadProviderClientRecordPContext get(Object obj) {
        return (ActivityThreadProviderClientRecordPContext) BlackReflection.create(ActivityThreadProviderClientRecordPContext.class, obj, false);
    }

    public static ActivityThreadProviderClientRecordPStatic get() {
        return (ActivityThreadProviderClientRecordPStatic) BlackReflection.create(ActivityThreadProviderClientRecordPStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(ActivityThreadProviderClientRecordPContext.class);
    }

    public static ActivityThreadProviderClientRecordPContext getWithException(Object obj) {
        return (ActivityThreadProviderClientRecordPContext) BlackReflection.create(ActivityThreadProviderClientRecordPContext.class, obj, true);
    }

    public static ActivityThreadProviderClientRecordPStatic getWithException() {
        return (ActivityThreadProviderClientRecordPStatic) BlackReflection.create(ActivityThreadProviderClientRecordPStatic.class, null, true);
    }
}
