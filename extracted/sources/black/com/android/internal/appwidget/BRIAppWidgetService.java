package black.com.android.internal.appwidget;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/com/android/internal/appwidget/BRIAppWidgetService.class */
public class BRIAppWidgetService {
    public static IAppWidgetServiceContext get(Object obj) {
        return (IAppWidgetServiceContext) BlackReflection.create(IAppWidgetServiceContext.class, obj, false);
    }

    public static IAppWidgetServiceStatic get() {
        return (IAppWidgetServiceStatic) BlackReflection.create(IAppWidgetServiceStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(IAppWidgetServiceContext.class);
    }

    public static IAppWidgetServiceContext getWithException(Object obj) {
        return (IAppWidgetServiceContext) BlackReflection.create(IAppWidgetServiceContext.class, obj, true);
    }

    public static IAppWidgetServiceStatic getWithException() {
        return (IAppWidgetServiceStatic) BlackReflection.create(IAppWidgetServiceStatic.class, null, true);
    }
}
