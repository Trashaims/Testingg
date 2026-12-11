package black.android.app;

import android.os.IBinder;
import java.util.List;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BMethod;
@BClassName("android.app.ActivityThread")
/* loaded from: classes.jar:black/android/app/ActivityThreadQ.class */
public interface ActivityThreadQ {
    @BMethod
    void handleNewIntent(IBinder iBinder, List list);
}
