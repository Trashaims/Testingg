package black.android.content;

import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BStaticField;
@BClassName("android.content.ContentResolver")
/* loaded from: classes.jar:black/android/content/ContentResolver.class */
public interface ContentResolver {
    @BField
    String mPackageName();

    @BStaticField
    IInterface sContentService();
}
