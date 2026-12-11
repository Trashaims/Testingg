package black.android.app.backup;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.app.backup.IBackupManager")
/* loaded from: classes.jar:black/android/app/backup/IBackupManager.class */
public interface IBackupManager {

    @BClassName("android.app.backup.IBackupManager$Stub")
    /* loaded from: classes.jar:black/android/app/backup/IBackupManager$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
