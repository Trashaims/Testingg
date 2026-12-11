package black.android.content.pm;

import android.content.pm.PackageParser;
import java.io.File;
import java.lang.reflect.Method;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;
@BClassNameNotProcess("android.content.pm.PackageParser")
/* loaded from: classes.jar:black/android/content/pm/PackageParserTiramisuContext.class */
public interface PackageParserTiramisuContext {
    @BMethodCheckNotProcess
    Method _check_parsePackage(File file, int i);

    PackageParser.Package parsePackage(File file, int i);
}
