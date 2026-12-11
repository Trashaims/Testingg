package black.android.location;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.location.ILocationManager")
/* loaded from: classes.jar:black/android/location/ILocationManager.class */
public interface ILocationManager {

    @BClassName("android.location.ILocationManager$Stub")
    /* loaded from: classes.jar:black/android/location/ILocationManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
