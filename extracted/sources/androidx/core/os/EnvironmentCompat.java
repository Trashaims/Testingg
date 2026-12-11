package androidx.core.os;

import android.os.Environment;
import java.io.File;
/* loaded from: classes.jar:androidx/core/os/EnvironmentCompat.class */
public final class EnvironmentCompat {
    @Deprecated
    public static final String MEDIA_UNKNOWN = "unknown";

    /* loaded from: classes.jar:androidx/core/os/EnvironmentCompat$Api21Impl.class */
    static class Api21Impl {
        private Api21Impl() {
        }

        static String getExternalStorageState(File file) {
            return Environment.getExternalStorageState(file);
        }
    }

    private EnvironmentCompat() {
    }

    public static String getStorageState(File file) {
        return Api21Impl.getExternalStorageState(file);
    }
}
