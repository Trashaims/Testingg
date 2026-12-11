package black.android.os.health;

import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
@BClassName("android.os.health.SystemHealthManager")
/* loaded from: classes.jar:black/android/os/health/SystemHealthManager.class */
public interface SystemHealthManager {
    @BField
    IInterface mBatteryStats();
}
