package black.android.media;

import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BStaticField;
@BClassName("android.media.MediaRouter")
/* loaded from: classes.jar:black/android/media/MediaRouter.class */
public interface MediaRouter {

    @BClassName("android.media.MediaRouter$Static")
    /* loaded from: classes.jar:black/android/media/MediaRouter$Static.class */
    public interface Static {
        @BField
        IInterface mAudioService();
    }

    @BClassName("android.media.MediaRouter$Static")
    /* loaded from: classes.jar:black/android/media/MediaRouter$StaticKitkat.class */
    public interface StaticKitkat {
        @BField
        IInterface mMediaRouterService();
    }

    @BStaticField
    Object sStatic();
}
