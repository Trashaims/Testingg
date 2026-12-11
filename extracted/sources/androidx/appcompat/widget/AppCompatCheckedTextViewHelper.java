package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.CheckedTextViewCompat;
/* loaded from: classes.jar:androidx/appcompat/widget/AppCompatCheckedTextViewHelper.class */
class AppCompatCheckedTextViewHelper {
    private ColorStateList mCheckMarkTintList = null;
    private PorterDuff.Mode mCheckMarkTintMode = null;
    private boolean mHasCheckMarkTint = false;
    private boolean mHasCheckMarkTintMode = false;
    private boolean mSkipNextApply;
    private final CheckedTextView mView;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatCheckedTextViewHelper(CheckedTextView checkedTextView) {
        this.mView = checkedTextView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void applyCheckMarkTint() {
        Drawable checkMarkDrawable = CheckedTextViewCompat.getCheckMarkDrawable(this.mView);
        if (checkMarkDrawable != null) {
            if (this.mHasCheckMarkTint || this.mHasCheckMarkTintMode) {
                Drawable mutate = DrawableCompat.wrap(checkMarkDrawable).mutate();
                if (this.mHasCheckMarkTint) {
                    DrawableCompat.setTintList(mutate, this.mCheckMarkTintList);
                }
                if (this.mHasCheckMarkTintMode) {
                    DrawableCompat.setTintMode(mutate, this.mCheckMarkTintMode);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.mView.getDrawableState());
                }
                this.mView.setCheckMarkDrawable(mutate);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList getSupportCheckMarkTintList() {
        return this.mCheckMarkTintList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        return this.mCheckMarkTintMode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0088 A[Catch: all -> 0x00b8, TryCatch #0 {all -> 0x00b8, blocks: (B:3:0x002b, B:5:0x0035, B:7:0x0042, B:14:0x007f, B:16:0x0088, B:18:0x0097, B:20:0x00a0, B:8:0x0056, B:10:0x0060, B:12:0x006d), top: B:29:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a0 A[Catch: all -> 0x00b8, TryCatch #0 {all -> 0x00b8, blocks: (B:3:0x002b, B:5:0x0035, B:7:0x0042, B:14:0x007f, B:16:0x0088, B:18:0x0097, B:20:0x00a0, B:8:0x0056, B:10:0x0060, B:12:0x006d), top: B:29:0x002b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void loadFromAttributes(android.util.AttributeSet r9, int r10) {
        /*
            r8 = this;
            r0 = r8
            android.widget.CheckedTextView r0 = r0.mView
            android.content.Context r0 = r0.getContext()
            r1 = r9
            int[] r2 = androidx.appcompat.R.styleable.CheckedTextView
            r3 = r10
            r4 = 0
            androidx.appcompat.widget.TintTypedArray r0 = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(r0, r1, r2, r3, r4)
            r11 = r0
            r0 = r8
            android.widget.CheckedTextView r0 = r0.mView
            r12 = r0
            r0 = r12
            r1 = r12
            android.content.Context r1 = r1.getContext()
            int[] r2 = androidx.appcompat.R.styleable.CheckedTextView
            r3 = r9
            r4 = r11
            android.content.res.TypedArray r4 = r4.getWrappedTypeArray()
            r5 = r10
            r6 = 0
            androidx.core.view.ViewCompat.saveAttributeDataForStyleable(r0, r1, r2, r3, r4, r5, r6)
            r0 = r11
            int r1 = androidx.appcompat.R.styleable.CheckedTextView_checkMarkCompat     // Catch: java.lang.Throwable -> Lb8
            boolean r0 = r0.hasValue(r1)     // Catch: java.lang.Throwable -> Lb8
            if (r0 == 0) goto L56
            r0 = r11
            int r1 = androidx.appcompat.R.styleable.CheckedTextView_checkMarkCompat     // Catch: java.lang.Throwable -> Lb8
            r2 = 0
            int r0 = r0.getResourceId(r1, r2)     // Catch: java.lang.Throwable -> Lb8
            r10 = r0
            r0 = r10
            if (r0 == 0) goto L56
            r0 = r8
            android.widget.CheckedTextView r0 = r0.mView     // Catch: java.lang.Throwable -> Lb8 android.content.res.Resources.NotFoundException -> Lbf
            r9 = r0
            r0 = r9
            r1 = r9
            android.content.Context r1 = r1.getContext()     // Catch: java.lang.Throwable -> Lb8 android.content.res.Resources.NotFoundException -> Lbf
            r2 = r10
            android.graphics.drawable.Drawable r1 = androidx.appcompat.content.res.AppCompatResources.getDrawable(r1, r2)     // Catch: java.lang.Throwable -> Lb8 android.content.res.Resources.NotFoundException -> Lbf
            r0.setCheckMarkDrawable(r1)     // Catch: java.lang.Throwable -> Lb8 android.content.res.Resources.NotFoundException -> Lbf
            goto L7e
        L56:
            r0 = r11
            int r1 = androidx.appcompat.R.styleable.CheckedTextView_android_checkMark     // Catch: java.lang.Throwable -> Lb8
            boolean r0 = r0.hasValue(r1)     // Catch: java.lang.Throwable -> Lb8
            if (r0 == 0) goto L7e
            r0 = r11
            int r1 = androidx.appcompat.R.styleable.CheckedTextView_android_checkMark     // Catch: java.lang.Throwable -> Lb8
            r2 = 0
            int r0 = r0.getResourceId(r1, r2)     // Catch: java.lang.Throwable -> Lb8
            r10 = r0
            r0 = r10
            if (r0 == 0) goto L7e
            r0 = r8
            android.widget.CheckedTextView r0 = r0.mView     // Catch: java.lang.Throwable -> Lb8
            r9 = r0
            r0 = r9
            r1 = r9
            android.content.Context r1 = r1.getContext()     // Catch: java.lang.Throwable -> Lb8
            r2 = r10
            android.graphics.drawable.Drawable r1 = androidx.appcompat.content.res.AppCompatResources.getDrawable(r1, r2)     // Catch: java.lang.Throwable -> Lb8
            r0.setCheckMarkDrawable(r1)     // Catch: java.lang.Throwable -> Lb8
        L7e:
            r0 = r11
            int r1 = androidx.appcompat.R.styleable.CheckedTextView_checkMarkTint     // Catch: java.lang.Throwable -> Lb8
            boolean r0 = r0.hasValue(r1)     // Catch: java.lang.Throwable -> Lb8
            if (r0 == 0) goto L96
            r0 = r8
            android.widget.CheckedTextView r0 = r0.mView     // Catch: java.lang.Throwable -> Lb8
            r1 = r11
            int r2 = androidx.appcompat.R.styleable.CheckedTextView_checkMarkTint     // Catch: java.lang.Throwable -> Lb8
            android.content.res.ColorStateList r1 = r1.getColorStateList(r2)     // Catch: java.lang.Throwable -> Lb8
            androidx.core.widget.CheckedTextViewCompat.setCheckMarkTintList(r0, r1)     // Catch: java.lang.Throwable -> Lb8
        L96:
            r0 = r11
            int r1 = androidx.appcompat.R.styleable.CheckedTextView_checkMarkTintMode     // Catch: java.lang.Throwable -> Lb8
            boolean r0 = r0.hasValue(r1)     // Catch: java.lang.Throwable -> Lb8
            if (r0 == 0) goto Lb3
            r0 = r8
            android.widget.CheckedTextView r0 = r0.mView     // Catch: java.lang.Throwable -> Lb8
            r1 = r11
            int r2 = androidx.appcompat.R.styleable.CheckedTextView_checkMarkTintMode     // Catch: java.lang.Throwable -> Lb8
            r3 = -1
            int r1 = r1.getInt(r2, r3)     // Catch: java.lang.Throwable -> Lb8
            r2 = 0
            android.graphics.PorterDuff$Mode r1 = androidx.appcompat.widget.DrawableUtils.parseTintMode(r1, r2)     // Catch: java.lang.Throwable -> Lb8
            androidx.core.widget.CheckedTextViewCompat.setCheckMarkTintMode(r0, r1)     // Catch: java.lang.Throwable -> Lb8
        Lb3:
            r0 = r11
            r0.recycle()
            return
        Lb8:
            r9 = move-exception
            r0 = r11
            r0.recycle()
            r0 = r9
            throw r0
        Lbf:
            r9 = move-exception
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatCheckedTextViewHelper.loadFromAttributes(android.util.AttributeSet, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onSetCheckMarkDrawable() {
        if (this.mSkipNextApply) {
            this.mSkipNextApply = false;
            return;
        }
        this.mSkipNextApply = true;
        applyCheckMarkTint();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        this.mCheckMarkTintList = colorStateList;
        this.mHasCheckMarkTint = true;
        applyCheckMarkTint();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        this.mCheckMarkTintMode = mode;
        this.mHasCheckMarkTintMode = true;
        applyCheckMarkTint();
    }
}
