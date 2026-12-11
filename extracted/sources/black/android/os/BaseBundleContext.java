package black.android.os;

import java.lang.reflect.Field;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldSetNotProcess;
@BClassNameNotProcess("android.os.BaseBundle")
/* loaded from: classes.jar:black/android/os/BaseBundleContext.class */
public interface BaseBundleContext {
    @BFieldCheckNotProcess
    Field _check_mParcelledData();

    @BFieldSetNotProcess
    void _set_mParcelledData(Object obj);

    @BFieldNotProcess
    android.os.Parcel mParcelledData();
}
