package black.android.webkit;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/webkit/BRIWebViewUpdateService.class */
public class BRIWebViewUpdateService {
    public static IWebViewUpdateServiceContext get(Object obj) {
        return (IWebViewUpdateServiceContext) BlackReflection.create(IWebViewUpdateServiceContext.class, obj, false);
    }

    public static IWebViewUpdateServiceStatic get() {
        return (IWebViewUpdateServiceStatic) BlackReflection.create(IWebViewUpdateServiceStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IWebViewUpdateServiceContext.class);
    }

    public static IWebViewUpdateServiceContext getWithException(Object obj) {
        return (IWebViewUpdateServiceContext) BlackReflection.create(IWebViewUpdateServiceContext.class, obj, true);
    }

    public static IWebViewUpdateServiceStatic getWithException() {
        return (IWebViewUpdateServiceStatic) BlackReflection.create(IWebViewUpdateServiceStatic.class, null, true);
    }
}
