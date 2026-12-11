package black.libcore.io;

import java.lang.reflect.Field;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldSetNotProcess;
@BClassNameNotProcess("libcore.io.ForwardingOs")
/* loaded from: classes.jar:black/libcore/io/ForwardingOsContext.class */
public interface ForwardingOsContext {
    @BFieldCheckNotProcess
    Field _check_os();

    @BFieldSetNotProcess
    void _set_os(Object obj);

    @BFieldNotProcess
    Object os();
}
