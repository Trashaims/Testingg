package black.android.content.pm;

import android.content.pm.PackageParser;
import java.lang.reflect.Field;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldSetNotProcess;
@BClassNameNotProcess("android.content.pm.SigningInfo")
/* loaded from: classes.jar:black/android/content/pm/SigningInfoContext.class */
public interface SigningInfoContext {
    @BFieldCheckNotProcess
    Field _check_mSigningDetails();

    @BFieldSetNotProcess
    void _set_mSigningDetails(Object obj);

    @BFieldNotProcess
    PackageParser.SigningDetails mSigningDetails();
}
