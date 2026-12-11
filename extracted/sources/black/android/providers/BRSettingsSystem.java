package black.android.providers;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/providers/BRSettingsSystem.class */
public class BRSettingsSystem {
    public static SettingsSystemContext get(Object obj) {
        return (SettingsSystemContext) BlackReflection.create(SettingsSystemContext.class, obj, false);
    }

    public static SettingsSystemStatic get() {
        return (SettingsSystemStatic) BlackReflection.create(SettingsSystemStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(SettingsSystemContext.class);
    }

    public static SettingsSystemContext getWithException(Object obj) {
        return (SettingsSystemContext) BlackReflection.create(SettingsSystemContext.class, obj, true);
    }

    public static SettingsSystemStatic getWithException() {
        return (SettingsSystemStatic) BlackReflection.create(SettingsSystemStatic.class, null, true);
    }
}
