package black.android.media;

import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticField;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.media.AudioManager")
/* loaded from: classes.jar:black/android/media/AudioManager.class */
public interface AudioManager {
    @BStaticMethod
    void getService();

    @BStaticField
    IInterface sService();
}
