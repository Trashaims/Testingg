package black.android.media;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/media/BRIMediaRouterServiceStub.class */
public class BRIMediaRouterServiceStub {
    public static IMediaRouterServiceStubContext get(Object obj) {
        return (IMediaRouterServiceStubContext) BlackReflection.create(IMediaRouterServiceStubContext.class, obj, false);
    }

    public static IMediaRouterServiceStubStatic get() {
        return (IMediaRouterServiceStubStatic) BlackReflection.create(IMediaRouterServiceStubStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IMediaRouterServiceStubContext.class);
    }

    public static IMediaRouterServiceStubContext getWithException(Object obj) {
        return (IMediaRouterServiceStubContext) BlackReflection.create(IMediaRouterServiceStubContext.class, obj, true);
    }

    public static IMediaRouterServiceStubStatic getWithException() {
        return (IMediaRouterServiceStubStatic) BlackReflection.create(IMediaRouterServiceStubStatic.class, null, true);
    }
}
