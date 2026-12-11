package androidx.core.os;

import android.os.Build;
import android.os.Message;
/* loaded from: classes.jar:androidx/core/os/MessageCompat.class */
public final class MessageCompat {
    private static boolean sTryIsAsynchronous = true;
    private static boolean sTrySetAsynchronous = true;

    /* loaded from: classes.jar:androidx/core/os/MessageCompat$Api22Impl.class */
    static class Api22Impl {
        private Api22Impl() {
        }

        static boolean isAsynchronous(Message message) {
            return message.isAsynchronous();
        }

        static void setAsynchronous(Message message, boolean z) {
            message.setAsynchronous(z);
        }
    }

    private MessageCompat() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        androidx.core.os.MessageCompat.sTryIsAsynchronous = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isAsynchronous(android.os.Message r3) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 22
            if (r0 < r1) goto Ld
            r0 = r3
            boolean r0 = androidx.core.os.MessageCompat.Api22Impl.isAsynchronous(r0)
            return r0
        Ld:
            boolean r0 = androidx.core.os.MessageCompat.sTryIsAsynchronous
            if (r0 == 0) goto L1f
            r0 = r3
            boolean r0 = androidx.core.os.MessageCompat.Api22Impl.isAsynchronous(r0)     // Catch: java.lang.NoSuchMethodError -> L1a
            r4 = r0
            r0 = r4
            return r0
        L1a:
            r3 = move-exception
            r0 = 0
            androidx.core.os.MessageCompat.sTryIsAsynchronous = r0
        L1f:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.MessageCompat.isAsynchronous(android.os.Message):boolean");
    }

    public static void setAsynchronous(Message message, boolean z) {
        if (Build.VERSION.SDK_INT >= 22) {
            Api22Impl.setAsynchronous(message, z);
        } else if (sTrySetAsynchronous) {
            try {
                Api22Impl.setAsynchronous(message, z);
            } catch (NoSuchMethodError e) {
                sTrySetAsynchronous = false;
            }
        }
    }
}
