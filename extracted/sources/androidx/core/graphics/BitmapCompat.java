package androidx.core.graphics;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
/* loaded from: classes.jar:androidx/core/graphics/BitmapCompat.class */
public final class BitmapCompat {

    /* loaded from: classes.jar:androidx/core/graphics/BitmapCompat$Api27Impl.class */
    static class Api27Impl {
        private Api27Impl() {
        }

        static Bitmap copyBitmapIfHardware(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                if (Build.VERSION.SDK_INT >= 31) {
                    config = Api31Impl.getHardwareBitmapConfig(bitmap);
                }
                bitmap2 = bitmap.copy(config, true);
            }
            return bitmap2;
        }

        static Bitmap createBitmapWithSourceColorspace(int i, int i2, Bitmap bitmap, boolean z) {
            Bitmap.Config config = bitmap.getConfig();
            ColorSpace colorSpace = bitmap.getColorSpace();
            ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
            if (!z || bitmap.getColorSpace().equals(colorSpace2)) {
                colorSpace2 = colorSpace;
                if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                    config = Bitmap.Config.ARGB_8888;
                    colorSpace2 = colorSpace;
                    if (Build.VERSION.SDK_INT >= 31) {
                        config = Api31Impl.getHardwareBitmapConfig(bitmap);
                        colorSpace2 = colorSpace;
                    }
                }
            } else {
                config = Bitmap.Config.RGBA_F16;
            }
            return Bitmap.createBitmap(i, i2, config, bitmap.hasAlpha(), colorSpace2);
        }

        static boolean isAlreadyF16AndLinear(Bitmap bitmap) {
            return bitmap.getConfig() == Bitmap.Config.RGBA_F16 && bitmap.getColorSpace().equals(ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB));
        }
    }

    /* loaded from: classes.jar:androidx/core/graphics/BitmapCompat$Api29Impl.class */
    static class Api29Impl {
        private Api29Impl() {
        }

        static void setPaintBlendMode(Paint paint) {
            paint.setBlendMode(BlendMode.SRC);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.jar:androidx/core/graphics/BitmapCompat$Api31Impl.class */
    public static class Api31Impl {
        private Api31Impl() {
        }

        static Bitmap.Config getHardwareBitmapConfig(Bitmap bitmap) {
            return bitmap.getHardwareBuffer().getFormat() == 22 ? Bitmap.Config.RGBA_F16 : Bitmap.Config.ARGB_8888;
        }
    }

    private BitmapCompat() {
    }

    public static Bitmap createScaledBitmap(Bitmap bitmap, int i, int i2, Rect rect, boolean z) {
        Bitmap bitmap2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("dstW and dstH must be > 0!");
        }
        if (rect == null || (!rect.isEmpty() && rect.left >= 0 && rect.right <= bitmap.getWidth() && rect.top >= 0 && rect.bottom <= bitmap.getHeight())) {
            Bitmap copyBitmapIfHardware = Build.VERSION.SDK_INT >= 27 ? Api27Impl.copyBitmapIfHardware(bitmap) : bitmap;
            int width = rect != null ? rect.width() : bitmap.getWidth();
            int height = rect != null ? rect.height() : bitmap.getHeight();
            float f = i / width;
            float f2 = i2 / height;
            int i7 = rect != null ? rect.left : 0;
            int i8 = rect != null ? rect.top : 0;
            if (i7 == 0 && i8 == 0 && i == bitmap.getWidth() && i2 == bitmap.getHeight()) {
                return (bitmap.isMutable() && bitmap == copyBitmapIfHardware) ? bitmap.copy(bitmap.getConfig(), true) : copyBitmapIfHardware;
            }
            Paint paint = new Paint(1);
            paint.setFilterBitmap(true);
            if (Build.VERSION.SDK_INT >= 29) {
                Api29Impl.setPaintBlendMode(paint);
            } else {
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
            }
            if (width == i && height == i2) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, copyBitmapIfHardware.getConfig());
                new Canvas(createBitmap).drawBitmap(copyBitmapIfHardware, -i7, -i8, paint);
                return createBitmap;
            }
            double log = Math.log(2.0d);
            int ceil = (int) (f > 1.0f ? Math.ceil(Math.log(f) / log) : Math.floor(Math.log(f) / log));
            int ceil2 = (int) (f2 > 1.0f ? Math.ceil(Math.log(f2) / log) : Math.floor(Math.log(f2) / log));
            if (!z || Build.VERSION.SDK_INT < 27 || Api27Impl.isAlreadyF16AndLinear(bitmap)) {
                bitmap2 = null;
                i3 = i7;
                i4 = 0;
            } else {
                Bitmap createBitmapWithSourceColorspace = Api27Impl.createBitmapWithSourceColorspace(ceil > 0 ? sizeAtStep(width, i, 1, ceil) : width, ceil2 > 0 ? sizeAtStep(height, i2, 1, ceil2) : height, bitmap, true);
                new Canvas(createBitmapWithSourceColorspace).drawBitmap(copyBitmapIfHardware, -i7, -i8, paint);
                i8 = 0;
                i3 = 0;
                i4 = 1;
                bitmap2 = copyBitmapIfHardware;
                copyBitmapIfHardware = createBitmapWithSourceColorspace;
            }
            Rect rect2 = new Rect(i3, i8, width, height);
            Rect rect3 = new Rect();
            int i9 = ceil;
            int i10 = ceil2;
            while (true) {
                if (i9 == 0 && i10 == 0) {
                    break;
                }
                if (i9 < 0) {
                    i5 = i9 + 1;
                } else {
                    i5 = i9;
                    if (i9 > 0) {
                        i5 = i9 - 1;
                    }
                }
                if (i10 < 0) {
                    i6 = i10 + 1;
                } else {
                    i6 = i10;
                    if (i10 > 0) {
                        i6 = i10 - 1;
                    }
                }
                rect3.set(0, 0, sizeAtStep(width, i, i5, ceil), sizeAtStep(height, i2, i6, ceil2));
                boolean z2 = i5 == 0 && i6 == 0;
                boolean z3 = bitmap2 != null && bitmap2.getWidth() == i && bitmap2.getHeight() == i2;
                if (bitmap2 == null || bitmap2 == bitmap || ((z && Build.VERSION.SDK_INT >= 27 && !Api27Impl.isAlreadyF16AndLinear(bitmap2)) || (z2 && (!z3 || i4 != 0)))) {
                    if (bitmap2 != bitmap && bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    int sizeAtStep = sizeAtStep(width, i, i5 > 0 ? i4 : i5, ceil);
                    int sizeAtStep2 = sizeAtStep(height, i2, i6 > 0 ? i4 : i6, ceil2);
                    if (Build.VERSION.SDK_INT >= 27) {
                        bitmap2 = Api27Impl.createBitmapWithSourceColorspace(sizeAtStep, sizeAtStep2, bitmap, z && !z2);
                    } else {
                        bitmap2 = Bitmap.createBitmap(sizeAtStep, sizeAtStep2, copyBitmapIfHardware.getConfig());
                    }
                }
                new Canvas(bitmap2).drawBitmap(copyBitmapIfHardware, rect2, rect3, paint);
                rect2.set(rect3);
                i10 = i6;
                Bitmap bitmap3 = copyBitmapIfHardware;
                copyBitmapIfHardware = bitmap2;
                bitmap2 = bitmap3;
                i9 = i5;
                rect2 = rect2;
            }
            if (bitmap2 != bitmap && bitmap2 != null) {
                bitmap2.recycle();
            }
            return copyBitmapIfHardware;
        }
        throw new IllegalArgumentException("srcRect must be contained by srcBm!");
    }

    public static int getAllocationByteCount(Bitmap bitmap) {
        return bitmap.getAllocationByteCount();
    }

    public static boolean hasMipMap(Bitmap bitmap) {
        return bitmap.hasMipMap();
    }

    public static void setHasMipMap(Bitmap bitmap, boolean z) {
        bitmap.setHasMipMap(z);
    }

    static int sizeAtStep(int i, int i2, int i3, int i4) {
        return i3 == 0 ? i2 : i3 > 0 ? i * (1 << (i4 - i3)) : i2 << ((-i3) - 1);
    }
}
