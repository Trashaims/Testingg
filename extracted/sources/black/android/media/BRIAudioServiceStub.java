package black.android.media;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/media/BRIAudioServiceStub.class */
public class BRIAudioServiceStub {
    public static IAudioServiceStubContext get(Object obj) {
        return (IAudioServiceStubContext) BlackReflection.create(IAudioServiceStubContext.class, obj, false);
    }

    public static IAudioServiceStubStatic get() {
        return (IAudioServiceStubStatic) BlackReflection.create(IAudioServiceStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IAudioServiceStubContext.class);
    }

    public static IAudioServiceStubContext getWithException(Object obj) {
        return (IAudioServiceStubContext) BlackReflection.create(IAudioServiceStubContext.class, obj, true);
    }

    public static IAudioServiceStubStatic getWithException() {
        return (IAudioServiceStubStatic) BlackReflection.create(IAudioServiceStubStatic.class, null, true);
    }
}
