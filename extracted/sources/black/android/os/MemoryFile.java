package black.android.os;

import java.io.FileDescriptor;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BMethod;
@BClassName("android.os.MemoryFile")
/* loaded from: classes.jar:black/android/os/MemoryFile.class */
public interface MemoryFile {
    @BMethod
    FileDescriptor getFileDescriptor();
}
