package black.android.location;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/location/BRLocationManager.class */
public class BRLocationManager {
    public static LocationManagerContext get(Object obj) {
        return (LocationManagerContext) BlackReflection.create(LocationManagerContext.class, obj, false);
    }

    public static LocationManagerStatic get() {
        return (LocationManagerStatic) BlackReflection.create(LocationManagerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(LocationManagerContext.class);
    }

    public static LocationManagerContext getWithException(Object obj) {
        return (LocationManagerContext) BlackReflection.create(LocationManagerContext.class, obj, true);
    }

    public static LocationManagerStatic getWithException() {
        return (LocationManagerStatic) BlackReflection.create(LocationManagerStatic.class, null, true);
    }
}
