package black.android.os;

import android.os.Handler;
import java.lang.reflect.Field;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldSetNotProcess;
@BClassNameNotProcess("android.os.Handler")
/* loaded from: classes.jar:black/android/os/HandlerContext.class */
public interface HandlerContext {
    @BFieldCheckNotProcess
    Field _check_mCallback();

    @BFieldSetNotProcess
    void _set_mCallback(Object obj);

    @BFieldNotProcess
    Handler.Callback mCallback();
}
