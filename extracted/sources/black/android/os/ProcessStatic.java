package black.android.os;

import java.lang.reflect.Method;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;
@BClassNameNotProcess("android.os.Process")
/* loaded from: classes.jar:black/android/os/ProcessStatic.class */
public interface ProcessStatic {
    @BMethodCheckNotProcess
    Method _check_setArgV0(String str);

    Void setArgV0(String str);
}
