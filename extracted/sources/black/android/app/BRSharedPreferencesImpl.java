package black.android.app;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/app/BRSharedPreferencesImpl.class */
public class BRSharedPreferencesImpl {
    public static SharedPreferencesImplContext get(Object obj) {
        return (SharedPreferencesImplContext) BlackReflection.create(SharedPreferencesImplContext.class, obj, false);
    }

    public static SharedPreferencesImplStatic get() {
        return (SharedPreferencesImplStatic) BlackReflection.create(SharedPreferencesImplStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(SharedPreferencesImplContext.class);
    }

    public static SharedPreferencesImplContext getWithException(Object obj) {
        return (SharedPreferencesImplContext) BlackReflection.create(SharedPreferencesImplContext.class, obj, true);
    }

    public static SharedPreferencesImplStatic getWithException() {
        return (SharedPreferencesImplStatic) BlackReflection.create(SharedPreferencesImplStatic.class, null, true);
    }
}
