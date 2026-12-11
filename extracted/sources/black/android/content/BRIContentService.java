package black.android.content;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/content/BRIContentService.class */
public class BRIContentService {
    public static IContentServiceContext get(Object obj) {
        return (IContentServiceContext) BlackReflection.create(IContentServiceContext.class, obj, false);
    }

    public static IContentServiceStatic get() {
        return (IContentServiceStatic) BlackReflection.create(IContentServiceStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IContentServiceContext.class);
    }

    public static IContentServiceContext getWithException(Object obj) {
        return (IContentServiceContext) BlackReflection.create(IContentServiceContext.class, obj, true);
    }

    public static IContentServiceStatic getWithException() {
        return (IContentServiceStatic) BlackReflection.create(IContentServiceStatic.class, null, true);
    }
}
