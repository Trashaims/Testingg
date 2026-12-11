package black.android.os;

import android.os.Handler;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
@BClassName("android.os.Handler")
/* loaded from: classes.jar:black/android/os/Handler.class */
public interface Handler {
    @BField
    Handler.Callback mCallback();
}
