package androidx.core.app;

import android.os.Bundle;
import android.os.IBinder;
@Deprecated
/* loaded from: classes.jar:androidx/core/app/BundleCompat.class */
public final class BundleCompat {
    private BundleCompat() {
    }

    public static IBinder getBinder(Bundle bundle, String str) {
        return bundle.getBinder(str);
    }

    public static void putBinder(Bundle bundle, String str, IBinder iBinder) {
        bundle.putBinder(str, iBinder);
    }
}
