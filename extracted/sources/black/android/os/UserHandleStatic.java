package black.android.os;

import java.lang.reflect.Method;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;
@BClassNameNotProcess("android.os.UserHandle")
/* loaded from: classes.jar:black/android/os/UserHandleStatic.class */
public interface UserHandleStatic {
    @BMethodCheckNotProcess
    Method _check_myUserId();

    Integer myUserId();
}
