package black.android.content.pm;

import android.content.pm.PackageParser;
import java.lang.reflect.Method;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;
@BClassNameNotProcess("android.content.pm.PackageParser")
/* loaded from: classes.jar:black/android/content/pm/PackageParserPieStatic.class */
public interface PackageParserPieStatic {
    @BMethodCheckNotProcess
    Method _check_collectCertificates(PackageParser.Package r1, boolean z);

    Void collectCertificates(PackageParser.Package r1, boolean z);
}
