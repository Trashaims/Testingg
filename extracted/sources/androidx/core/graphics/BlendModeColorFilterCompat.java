package androidx.core.graphics;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.core.graphics.BlendModeUtils;
/* loaded from: classes.jar:androidx/core/graphics/BlendModeColorFilterCompat.class */
public class BlendModeColorFilterCompat {

    /* loaded from: classes.jar:androidx/core/graphics/BlendModeColorFilterCompat$Api29Impl.class */
    static class Api29Impl {
        private Api29Impl() {
        }

        static ColorFilter createBlendModeColorFilter(int i, Object obj) {
            return new BlendModeColorFilter(i, (BlendMode) obj);
        }
    }

    private BlendModeColorFilterCompat() {
    }

    public static ColorFilter createBlendModeColorFilterCompat(int i, BlendModeCompat blendModeCompat) {
        if (Build.VERSION.SDK_INT >= 29) {
            Object obtainBlendModeFromCompat = BlendModeUtils.Api29Impl.obtainBlendModeFromCompat(blendModeCompat);
            ColorFilter colorFilter = null;
            if (obtainBlendModeFromCompat != null) {
                colorFilter = Api29Impl.createBlendModeColorFilter(i, obtainBlendModeFromCompat);
            }
            return colorFilter;
        }
        PorterDuff.Mode obtainPorterDuffFromCompat = BlendModeUtils.obtainPorterDuffFromCompat(blendModeCompat);
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (obtainPorterDuffFromCompat != null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, obtainPorterDuffFromCompat);
        }
        return porterDuffColorFilter;
    }
}
