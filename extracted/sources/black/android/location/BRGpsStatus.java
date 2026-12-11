package black.android.location;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/location/BRGpsStatus.class */
public class BRGpsStatus {
    public static GpsStatusContext get(Object obj) {
        return (GpsStatusContext) BlackReflection.create(GpsStatusContext.class, obj, false);
    }

    public static GpsStatusStatic get() {
        return (GpsStatusStatic) BlackReflection.create(GpsStatusStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(GpsStatusContext.class);
    }

    public static GpsStatusContext getWithException(Object obj) {
        return (GpsStatusContext) BlackReflection.create(GpsStatusContext.class, obj, true);
    }

    public static GpsStatusStatic getWithException() {
        return (GpsStatusStatic) BlackReflection.create(GpsStatusStatic.class, null, true);
    }
}
