package black.android.app.job;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/job/BRJobWorkItem.class */
public class BRJobWorkItem {
    public static JobWorkItemContext get(Object obj) {
        return (JobWorkItemContext) BlackReflection.create(JobWorkItemContext.class, obj, false);
    }

    public static JobWorkItemStatic get() {
        return (JobWorkItemStatic) BlackReflection.create(JobWorkItemStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(JobWorkItemContext.class);
    }

    public static JobWorkItemContext getWithException(Object obj) {
        return (JobWorkItemContext) BlackReflection.create(JobWorkItemContext.class, obj, true);
    }

    public static JobWorkItemStatic getWithException() {
        return (JobWorkItemStatic) BlackReflection.create(JobWorkItemStatic.class, null, true);
    }
}
