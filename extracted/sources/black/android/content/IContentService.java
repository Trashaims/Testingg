package black.android.content;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.content.IContentService")
/* loaded from: classes.jar:black/android/content/IContentService.class */
public interface IContentService {

    @BClassName("android.content.IContentService$Stub")
    /* loaded from: classes.jar:black/android/content/IContentService$Stub.class */
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
