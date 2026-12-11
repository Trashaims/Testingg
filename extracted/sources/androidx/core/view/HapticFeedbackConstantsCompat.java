package androidx.core.view;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
/* loaded from: classes.jar:androidx/core/view/HapticFeedbackConstantsCompat.class */
public final class HapticFeedbackConstantsCompat {
    public static final int CLOCK_TICK = 4;
    public static final int CONFIRM = 16;
    public static final int CONTEXT_CLICK = 6;
    public static final int DRAG_START = 25;
    static final int FIRST_CONSTANT_INT = 0;
    public static final int FLAG_IGNORE_VIEW_SETTING = 1;
    public static final int GESTURE_END = 13;
    public static final int GESTURE_START = 12;
    public static final int GESTURE_THRESHOLD_ACTIVATE = 23;
    public static final int GESTURE_THRESHOLD_DEACTIVATE = 24;
    public static final int KEYBOARD_PRESS = 3;
    public static final int KEYBOARD_RELEASE = 7;
    public static final int KEYBOARD_TAP = 3;
    static final int LAST_CONSTANT_INT = 27;
    public static final int LONG_PRESS = 0;
    public static final int NO_HAPTICS = -1;
    public static final int REJECT = 17;
    public static final int SEGMENT_FREQUENT_TICK = 27;
    public static final int SEGMENT_TICK = 26;
    public static final int TEXT_HANDLE_MOVE = 9;
    public static final int TOGGLE_OFF = 22;
    public static final int TOGGLE_ON = 21;
    public static final int VIRTUAL_KEY = 1;
    public static final int VIRTUAL_KEY_RELEASE = 8;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.jar:androidx/core/view/HapticFeedbackConstantsCompat$HapticFeedbackFlags.class */
    public @interface HapticFeedbackFlags {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.jar:androidx/core/view/HapticFeedbackConstantsCompat$HapticFeedbackType.class */
    public @interface HapticFeedbackType {
    }

    private HapticFeedbackConstantsCompat() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
        if (r4 != 17) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
        if (r3 != 9) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bc, code lost:
        if (r4 != 6) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getFeedbackConstantOrFallback(int r3) {
        /*
            r0 = -1
            r6 = r0
            r0 = r3
            r1 = -1
            if (r0 != r1) goto L9
            r0 = -1
            return r0
        L9:
            int r0 = android.os.Build.VERSION.SDK_INT
            r8 = r0
            r0 = 0
            r7 = r0
            r0 = 4
            r5 = r0
            r0 = r3
            r4 = r0
            r0 = r8
            r1 = 34
            if (r0 >= r1) goto L5a
            r0 = r3
            switch(r0) {
                case 21: goto L57;
                case 22: goto L52;
                case 23: goto L57;
                case 24: goto L52;
                case 25: goto L4d;
                case 26: goto L57;
                case 27: goto L52;
                default: goto L48;
            }
        L48:
            r0 = r3
            r4 = r0
            goto L5a
        L4d:
            r0 = 0
            r4 = r0
            goto L5a
        L52:
            r0 = 4
            r4 = r0
            goto L5a
        L57:
            r0 = 6
            r4 = r0
        L5a:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 >= r1) goto L8b
            r0 = r4
            r1 = 12
            if (r0 == r1) goto L86
            r0 = r4
            r1 = 13
            if (r0 == r1) goto L80
            r0 = r4
            r1 = 16
            if (r0 == r1) goto L86
            r0 = r7
            r3 = r0
            r0 = r4
            r1 = 17
            if (r0 == r1) goto L8d
            goto L8b
        L80:
            r0 = 6
            r3 = r0
            goto L8d
        L86:
            r0 = 1
            r3 = r0
            goto L8d
        L8b:
            r0 = r4
            r3 = r0
        L8d:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 27
            if (r0 >= r1) goto Lad
            r0 = r6
            r4 = r0
            r0 = r3
            r1 = 7
            if (r0 == r1) goto Laf
            r0 = r6
            r4 = r0
            r0 = r3
            r1 = 8
            if (r0 == r1) goto Laf
            r0 = r6
            r4 = r0
            r0 = r3
            r1 = 9
            if (r0 == r1) goto Laf
        Lad:
            r0 = r3
            r4 = r0
        Laf:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 23
            if (r0 >= r1) goto Lbf
            r0 = r5
            r3 = r0
            r0 = r4
            r1 = 6
            if (r0 == r1) goto Lc1
        Lbf:
            r0 = r4
            r3 = r0
        Lc1:
            r0 = r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.HapticFeedbackConstantsCompat.getFeedbackConstantOrFallback(int):int");
    }
}
