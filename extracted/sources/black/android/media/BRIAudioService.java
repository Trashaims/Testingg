package black.android.media;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/media/BRIAudioService.class */
public class BRIAudioService {
    public static IAudioServiceContext get(Object obj) {
        return (IAudioServiceContext) BlackReflection.create(IAudioServiceContext.class, obj, false);
    }

    public static IAudioServiceStatic get() {
        return (IAudioServiceStatic) BlackReflection.create(IAudioServiceStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IAudioServiceContext.class);
    }

    public static IAudioServiceContext getWithException(Object obj) {
        return (IAudioServiceContext) BlackReflection.create(IAudioServiceContext.class, obj, true);
    }

    public static IAudioServiceStatic getWithException() {
        return (IAudioServiceStatic) BlackReflection.create(IAudioServiceStatic.class, null, true);
    }
}
