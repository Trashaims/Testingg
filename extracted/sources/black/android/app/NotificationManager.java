package black.android.app;

import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticField;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.app.NotificationManager")
/* loaded from: classes.jar:black/android/app/NotificationManager.class */
public interface NotificationManager {
    @BStaticMethod
    IInterface getService();

    @BStaticField
    IInterface sService();
}
