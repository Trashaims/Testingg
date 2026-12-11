package black.android.service.persistentdata;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.service.persistentdata.IPersistentDataBlockService")
/* loaded from: classes.jar:black/android/service/persistentdata/IPersistentDataBlockService.class */
public interface IPersistentDataBlockService {

    @BClassName("android.service.persistentdata.IPersistentDataBlockService$Stub")
    /* loaded from: classes.jar:black/android/service/persistentdata/IPersistentDataBlockService$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
