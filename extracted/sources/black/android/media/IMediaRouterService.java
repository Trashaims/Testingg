package black.android.media;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.media.IMediaRouterService")
/* loaded from: classes.jar:black/android/media/IMediaRouterService.class */
public interface IMediaRouterService {

    @BClassName("android.media.IMediaRouterService$Stub")
    /* loaded from: classes.jar:black/android/media/IMediaRouterService$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
