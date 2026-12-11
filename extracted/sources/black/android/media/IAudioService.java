package black.android.media;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.media.IAudioService")
/* loaded from: classes.jar:black/android/media/IAudioService.class */
public interface IAudioService {

    @BClassName("android.media.IAudioService$Stub")
    /* loaded from: classes.jar:black/android/media/IAudioService$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
