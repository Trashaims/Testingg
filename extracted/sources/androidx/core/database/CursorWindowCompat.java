package androidx.core.database;

import android.database.CursorWindow;
import android.os.Build;
/* loaded from: classes.jar:androidx/core/database/CursorWindowCompat.class */
public final class CursorWindowCompat {

    /* loaded from: classes.jar:androidx/core/database/CursorWindowCompat$Api28Impl.class */
    static class Api28Impl {
        private Api28Impl() {
        }

        static CursorWindow createCursorWindow(String str, long j) {
            return new CursorWindow(str, j);
        }
    }

    private CursorWindowCompat() {
    }

    public static CursorWindow create(String str, long j) {
        return Build.VERSION.SDK_INT >= 28 ? Api28Impl.createCursorWindow(str, j) : new CursorWindow(str);
    }
}
