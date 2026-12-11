package androidx.appcompat.widget;

import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.core.graphics.drawable.DrawableCompat;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes.jar:androidx/appcompat/widget/DrawableUtils.class */
public class DrawableUtils {
    private static final int[] CHECKED_STATE_SET = {16842912};
    private static final int[] EMPTY_STATE_SET = new int[0];
    public static final Rect INSETS_NONE = new Rect();

    /* loaded from: classes.jar:androidx/appcompat/widget/DrawableUtils$Api18Impl.class */
    static class Api18Impl {
        private static final Field sBottom;
        private static final Method sGetOpticalInsets;
        private static final Field sLeft;
        private static final boolean sReflectionSuccessful;
        private static final Field sRight;
        private static final Field sTop;

        /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
        static {
            /*
                java.lang.String r0 = "android.graphics.Insets"
                java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.NoSuchFieldException -> L5a java.lang.ClassNotFoundException -> L62 java.lang.NoSuchMethodException -> L6a
                r9 = r0
                java.lang.Class<android.graphics.drawable.Drawable> r0 = android.graphics.drawable.Drawable.class
                java.lang.String r1 = "getOpticalInsets"
                r2 = 0
                java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch: java.lang.NoSuchFieldException -> L5a java.lang.ClassNotFoundException -> L62 java.lang.NoSuchMethodException -> L6a
                r5 = r0
                r0 = r9
                java.lang.String r1 = "left"
                java.lang.reflect.Field r0 = r0.getField(r1)     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.ClassNotFoundException -> L52 java.lang.NoSuchMethodException -> L56
                r6 = r0
                r0 = r9
                java.lang.String r1 = "top"
                java.lang.reflect.Field r0 = r0.getField(r1)     // Catch: java.lang.NoSuchFieldException -> L42 java.lang.ClassNotFoundException -> L46 java.lang.NoSuchMethodException -> L4a
                r8 = r0
                r0 = r9
                java.lang.String r1 = "right"
                java.lang.reflect.Field r0 = r0.getField(r1)     // Catch: java.lang.Throwable -> L3c
                r7 = r0
                r0 = r9
                java.lang.String r1 = "bottom"
                java.lang.reflect.Field r0 = r0.getField(r1)     // Catch: java.lang.Throwable -> L37
                r9 = r0
                r0 = 1
                r4 = r0
                goto L79
            L37:
                r9 = move-exception
                goto L74
            L3c:
                r7 = move-exception
                r0 = 0
                r7 = r0
                goto L74
            L42:
                r7 = move-exception
                goto L6f
            L46:
                r7 = move-exception
                goto L6f
            L4a:
                r7 = move-exception
                goto L6f
            L4e:
                r6 = move-exception
                goto L5d
            L52:
                r6 = move-exception
                goto L65
            L56:
                r6 = move-exception
                goto L6d
            L5a:
                r5 = move-exception
                r0 = 0
                r5 = r0
            L5d:
                r0 = 0
                r6 = r0
                goto L6f
            L62:
                r5 = move-exception
                r0 = 0
                r5 = r0
            L65:
                r0 = 0
                r6 = r0
                goto L6f
            L6a:
                r5 = move-exception
                r0 = 0
                r5 = r0
            L6d:
                r0 = 0
                r6 = r0
            L6f:
                r0 = 0
                r8 = r0
                r0 = 0
                r7 = r0
            L74:
                r0 = 0
                r9 = r0
                r0 = 0
                r4 = r0
            L79:
                r0 = r4
                if (r0 == 0) goto L9a
                r0 = r5
                androidx.appcompat.widget.DrawableUtils.Api18Impl.sGetOpticalInsets = r0
                r0 = r6
                androidx.appcompat.widget.DrawableUtils.Api18Impl.sLeft = r0
                r0 = r8
                androidx.appcompat.widget.DrawableUtils.Api18Impl.sTop = r0
                r0 = r7
                androidx.appcompat.widget.DrawableUtils.Api18Impl.sRight = r0
                r0 = r9
                androidx.appcompat.widget.DrawableUtils.Api18Impl.sBottom = r0
                r0 = 1
                androidx.appcompat.widget.DrawableUtils.Api18Impl.sReflectionSuccessful = r0
                goto Lb2
            L9a:
                r0 = 0
                androidx.appcompat.widget.DrawableUtils.Api18Impl.sGetOpticalInsets = r0
                r0 = 0
                androidx.appcompat.widget.DrawableUtils.Api18Impl.sLeft = r0
                r0 = 0
                androidx.appcompat.widget.DrawableUtils.Api18Impl.sTop = r0
                r0 = 0
                androidx.appcompat.widget.DrawableUtils.Api18Impl.sRight = r0
                r0 = 0
                androidx.appcompat.widget.DrawableUtils.Api18Impl.sBottom = r0
                r0 = 0
                androidx.appcompat.widget.DrawableUtils.Api18Impl.sReflectionSuccessful = r0
            Lb2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.DrawableUtils.Api18Impl.m101clinit():void");
        }

        private Api18Impl() {
        }

        static Rect getOpticalInsets(Drawable drawable) {
            if (Build.VERSION.SDK_INT < 29 && sReflectionSuccessful) {
                try {
                    Object invoke = sGetOpticalInsets.invoke(drawable, null);
                    if (invoke != null) {
                        return new Rect(sLeft.getInt(invoke), sTop.getInt(invoke), sRight.getInt(invoke), sBottom.getInt(invoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException e) {
                }
            }
            return DrawableUtils.INSETS_NONE;
        }
    }

    /* loaded from: classes.jar:androidx/appcompat/widget/DrawableUtils$Api29Impl.class */
    static class Api29Impl {
        private Api29Impl() {
        }

        static Insets getOpticalInsets(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    private DrawableUtils() {
    }

    @Deprecated
    public static boolean canSafelyMutateDrawable(Drawable drawable) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void fixDrawable(Drawable drawable) {
        String name = drawable.getClass().getName();
        if (Build.VERSION.SDK_INT == 21 && "android.graphics.drawable.VectorDrawable".equals(name)) {
            forceDrawableStateChange(drawable);
        } else if (Build.VERSION.SDK_INT < 29 || Build.VERSION.SDK_INT >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
        } else {
            forceDrawableStateChange(drawable);
        }
    }

    private static void forceDrawableStateChange(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(CHECKED_STATE_SET);
        } else {
            drawable.setState(EMPTY_STATE_SET);
        }
        drawable.setState(state);
    }

    public static Rect getOpticalBounds(Drawable drawable) {
        int i;
        int i2;
        int i3;
        int i4;
        if (Build.VERSION.SDK_INT >= 29) {
            Insets opticalInsets = Api29Impl.getOpticalInsets(drawable);
            i = opticalInsets.left;
            i2 = opticalInsets.top;
            i3 = opticalInsets.right;
            i4 = opticalInsets.bottom;
            return new Rect(i, i2, i3, i4);
        }
        return Api18Impl.getOpticalInsets(DrawableCompat.unwrap(drawable));
    }

    public static PorterDuff.Mode parseTintMode(int i, PorterDuff.Mode mode) {
        if (i != 3) {
            if (i != 5) {
                if (i != 9) {
                    switch (i) {
                        case 14:
                            return PorterDuff.Mode.MULTIPLY;
                        case 15:
                            return PorterDuff.Mode.SCREEN;
                        case 16:
                            return PorterDuff.Mode.ADD;
                        default:
                            return mode;
                    }
                }
                return PorterDuff.Mode.SRC_ATOP;
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }
}
