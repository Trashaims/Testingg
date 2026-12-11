package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.CompoundButtonCompat;
/* loaded from: classes.jar:androidx/appcompat/widget/AppCompatCompoundButtonHelper.class */
class AppCompatCompoundButtonHelper {
    private ColorStateList mButtonTintList = null;
    private PorterDuff.Mode mButtonTintMode = null;
    private boolean mHasButtonTint = false;
    private boolean mHasButtonTintMode = false;
    private boolean mSkipNextApply;
    private final CompoundButton mView;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatCompoundButtonHelper(CompoundButton compoundButton) {
        this.mView = compoundButton;
    }

    void applyButtonTint() {
        Drawable buttonDrawable = CompoundButtonCompat.getButtonDrawable(this.mView);
        if (buttonDrawable != null) {
            if (this.mHasButtonTint || this.mHasButtonTintMode) {
                Drawable mutate = DrawableCompat.wrap(buttonDrawable).mutate();
                if (this.mHasButtonTint) {
                    DrawableCompat.setTintList(mutate, this.mButtonTintList);
                }
                if (this.mHasButtonTintMode) {
                    DrawableCompat.setTintMode(mutate, this.mButtonTintMode);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.mView.getDrawableState());
                }
                this.mView.setButtonDrawable(mutate);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList getSupportButtonTintList() {
        return this.mButtonTintList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode getSupportButtonTintMode() {
        return this.mButtonTintMode;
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
            android.widget.CompoundButton r0 = r0.mView
            android.content.Context r0 = r0.getContext()
            r1 = r9
            int[] r2 = androidx.appcompat.R.styleable.CompoundButton
            r3 = r10
            r4 = 0
            androidx.appcompat.widget.TintTypedArray r0 = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(r0, r1, r2, r3, r4)
            r11 = r0
            r0 = r8
            android.widget.CompoundButton r0 = r0.mView
            r12 = r0
            r0 = r12
            r1 = r12
            android.content.Context r1 = r1.getContext()
            int[] r2 = androidx.appcompat.R.styleable.CompoundButton
            r3 = r9
            r4 = r11
            android.content.res.TypedArray r4 = r4.getWrappedTypeArray()
            r5 = r10
            r6 = 0
            androidx.core.view.ViewCompat.saveAttributeDataForStyleable(r0, r1, r2, r3, r4, r5, r6)
            r0 = r11
            int r1 = androidx.appcompat.R.styleable.CompoundButton_buttonCompat     // Catch: java.lang.Throwable -> Lb8
            boolean r0 = r0.hasValue(r1)     // Catch: java.lang.Throwable -> Lb8
            if (r0 == 0) goto L56
            r0 = r11
            int r1 = androidx.appcompat.R.styleable.CompoundButton_buttonCompat     // Catch: java.lang.Throwable -> Lb8
            r2 = 0
            int r0 = r0.getResourceId(r1, r2)     // Catch: java.lang.Throwable -> Lb8
            r10 = r0
            r0 = r10
            if (r0 == 0) goto L56
            r0 = r8
            android.widget.CompoundButton r0 = r0.mView     // Catch: java.lang.Throwable -> Lb8 android.content.res.Resources.NotFoundException -> Lbf
            r9 = r0
            r0 = r9
            r1 = r9
            android.content.Context r1 = r1.getContext()     // Catch: java.lang.Throwable -> Lb8 android.content.res.Resources.NotFoundException -> Lbf
            r2 = r10
            android.graphics.drawable.Drawable r1 = androidx.appcompat.content.res.AppCompatResources.getDrawable(r1, r2)     // Catch: java.lang.Throwable -> Lb8 android.content.res.Resources.NotFoundException -> Lbf
            r0.setButtonDrawable(r1)     // Catch: java.lang.Throwable -> Lb8 android.content.res.Resources.NotFoundException -> Lbf
            goto L7e
        L56:
            r0 = r11
            int r1 = androidx.appcompat.R.styleable.CompoundButton_android_button     // Catch: java.lang.Throwable -> Lb8
            boolean r0 = r0.hasValue(r1)     // Catch: java.lang.Throwable -> Lb8
            if (r0 == 0) goto L7e
            r0 = r11
            int r1 = androidx.appcompat.R.styleable.CompoundButton_android_button     // Catch: java.lang.Throwable -> Lb8
            r2 = 0
            int r0 = r0.getResourceId(r1, r2)     // Catch: java.lang.Throwable -> Lb8
            r10 = r0
            r0 = r10
            if (r0 == 0) goto L7e
            r0 = r8
            android.widget.CompoundButton r0 = r0.mView     // Catch: java.lang.Throwable -> Lb8
            r9 = r0
            r0 = r9
            r1 = r9
            android.content.Context r1 = r1.getContext()     // Catch: java.lang.Throwable -> Lb8
            r2 = r10
            android.graphics.drawable.Drawable r1 = androidx.appcompat.content.res.AppCompatResources.getDrawable(r1, r2)     // Catch: java.lang.Throwable -> Lb8
            r0.setButtonDrawable(r1)     // Catch: java.lang.Throwable -> Lb8
        L7e:
            r0 = r11
            int r1 = androidx.appcompat.R.styleable.CompoundButton_buttonTint     // Catch: java.lang.Throwable -> Lb8
            boolean r0 = r0.hasValue(r1)     // Catch: java.lang.Throwable -> Lb8
            if (r0 == 0) goto L96
            r0 = r8
            android.widget.CompoundButton r0 = r0.mView     // Catch: java.lang.Throwable -> Lb8
            r1 = r11
            int r2 = androidx.appcompat.R.styleable.CompoundButton_buttonTint     // Catch: java.lang.Throwable -> Lb8
            android.content.res.ColorStateList r1 = r1.getColorStateList(r2)     // Catch: java.lang.Throwable -> Lb8
            androidx.core.widget.CompoundButtonCompat.setButtonTintList(r0, r1)     // Catch: java.lang.Throwable -> Lb8
        L96:
            r0 = r11
            int r1 = androidx.appcompat.R.styleable.CompoundButton_buttonTintMode     // Catch: java.lang.Throwable -> Lb8
            boolean r0 = r0.hasValue(r1)     // Catch: java.lang.Throwable -> Lb8
            if (r0 == 0) goto Lb3
            r0 = r8
            android.widget.CompoundButton r0 = r0.mView     // Catch: java.lang.Throwable -> Lb8
            r1 = r11
            int r2 = androidx.appcompat.R.styleable.CompoundButton_buttonTintMode     // Catch: java.lang.Throwable -> Lb8
            r3 = -1
            int r1 = r1.getInt(r2, r3)     // Catch: java.lang.Throwable -> Lb8
            r2 = 0
            android.graphics.PorterDuff$Mode r1 = androidx.appcompat.widget.DrawableUtils.parseTintMode(r1, r2)     // Catch: java.lang.Throwable -> Lb8
            androidx.core.widget.CompoundButtonCompat.setButtonTintMode(r0, r1)     // Catch: java.lang.Throwable -> Lb8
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatCompoundButtonHelper.loadFromAttributes(android.util.AttributeSet, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onSetButtonDrawable() {
        if (this.mSkipNextApply) {
            this.mSkipNextApply = false;
            return;
        }
        this.mSkipNextApply = true;
        applyButtonTint();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        this.mButtonTintList = colorStateList;
        this.mHasButtonTint = true;
        applyButtonTint();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        this.mButtonTintMode = mode;
        this.mHasButtonTintMode = true;
        applyButtonTint();
    }
}
