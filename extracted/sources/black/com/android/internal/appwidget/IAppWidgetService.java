package black.com.android.internal.appwidget;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("com.android.internal.appwidget.IAppWidgetService")
/* loaded from: classes.jar:black/com/android/internal/appwidget/IAppWidgetService.class */
public interface IAppWidgetService {

    @BClassName("com.android.internal.appwidget.IAppWidgetService$Stub")
    /* loaded from: classes.jar:black/com/android/internal/appwidget/IAppWidgetService$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
