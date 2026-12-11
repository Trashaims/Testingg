package androidx.core.text.method;

import android.text.method.LinkMovementMethod;
/* loaded from: classes.jar:androidx/core/text/method/LinkMovementMethodCompat.class */
public class LinkMovementMethodCompat extends LinkMovementMethod {
    private static LinkMovementMethodCompat sInstance;

    private LinkMovementMethodCompat() {
    }

    public static LinkMovementMethodCompat getInstance() {
        if (sInstance == null) {
            sInstance = new LinkMovementMethodCompat();
        }
        return sInstance;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0086, code lost:
        if (r0 <= r0.getLineRight(r0)) goto L18;
     */
    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.widget.TextView r6, android.text.Spannable r7, android.view.MotionEvent r8) {
        /*
            r5 = this;
            boolean r0 = androidx.core.os.BuildCompat.isAtLeastV()
            if (r0 != 0) goto L94
            r0 = r8
            int r0 = r0.getAction()
            r10 = r0
            r0 = r10
            r1 = 1
            if (r0 == r1) goto L17
            r0 = r10
            if (r0 != 0) goto L94
        L17:
            r0 = r8
            float r0 = r0.getX()
            int r0 = (int) r0
            r12 = r0
            r0 = r8
            float r0 = r0.getY()
            int r0 = (int) r0
            r13 = r0
            r0 = r6
            int r0 = r0.getTotalPaddingLeft()
            r10 = r0
            r0 = r6
            int r0 = r0.getTotalPaddingTop()
            r14 = r0
            r0 = r6
            int r0 = r0.getScrollX()
            r11 = r0
            r0 = r13
            r1 = r14
            int r0 = r0 - r1
            r1 = r6
            int r1 = r1.getScrollY()
            int r0 = r0 + r1
            r13 = r0
            r0 = r6
            android.text.Layout r0 = r0.getLayout()
            r15 = r0
            r0 = r13
            if (r0 < 0) goto L89
            r0 = r13
            r1 = r15
            int r1 = r1.getHeight()
            if (r0 <= r1) goto L5b
            goto L89
        L5b:
            r0 = r15
            r1 = r13
            int r0 = r0.getLineForVertical(r1)
            r13 = r0
            r0 = r12
            r1 = r10
            int r0 = r0 - r1
            r1 = r11
            int r0 = r0 + r1
            float r0 = (float) r0
            r9 = r0
            r0 = r9
            r1 = r15
            r2 = r13
            float r1 = r1.getLineLeft(r2)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L89
            r0 = r9
            r1 = r15
            r2 = r13
            float r1 = r1.getLineRight(r2)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L94
        L89:
            r0 = r7
            android.text.Selection.removeSelection(r0)
            r0 = r6
            r1 = r7
            r2 = r8
            boolean r0 = android.text.method.Touch.onTouchEvent(r0, r1, r2)
            return r0
        L94:
            r0 = r5
            r1 = r6
            r2 = r7
            r3 = r8
            boolean r0 = super.onTouchEvent(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.method.LinkMovementMethodCompat.onTouchEvent(android.widget.TextView, android.text.Spannable, android.view.MotionEvent):boolean");
    }
}
