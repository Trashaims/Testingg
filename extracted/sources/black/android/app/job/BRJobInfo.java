package black.android.app.job;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/job/BRJobInfo.class */
public class BRJobInfo {
    public static JobInfoContext get(Object obj) {
        return (JobInfoContext) BlackReflection.create(JobInfoContext.class, obj, false);
    }

    public static JobInfoStatic get() {
        return (JobInfoStatic) BlackReflection.create(JobInfoStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(JobInfoContext.class);
    }

    public static JobInfoContext getWithException(Object obj) {
        return (JobInfoContext) BlackReflection.create(JobInfoContext.class, obj, true);
    }

    public static JobInfoStatic getWithException() {
        return (JobInfoStatic) BlackReflection.create(JobInfoStatic.class, null, true);
    }
}
