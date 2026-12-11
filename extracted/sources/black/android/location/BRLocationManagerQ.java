package black.android.location;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/location/BRLocationManagerQ.class */
public class BRLocationManagerQ {
    public static LocationManagerQContext get(Object obj) {
        return (LocationManagerQContext) BlackReflection.create(LocationManagerQContext.class, obj, false);
    }

    public static LocationManagerQStatic get() {
        return (LocationManagerQStatic) BlackReflection.create(LocationManagerQStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(LocationManagerQContext.class);
    }

    public static LocationManagerQContext getWithException(Object obj) {
        return (LocationManagerQContext) BlackReflection.create(LocationManagerQContext.class, obj, true);
    }

    public static LocationManagerQStatic getWithException() {
        return (LocationManagerQStatic) BlackReflection.create(LocationManagerQStatic.class, null, true);
    }
}
