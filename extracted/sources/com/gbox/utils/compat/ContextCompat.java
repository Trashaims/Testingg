package com.gbox.utils.compat;

import android.content.Context;
import android.content.ContextWrapper;
import black.android.app.BRContextImpl;
import black.android.app.BRContextImplKitkat;
import black.android.content.AttributionSourceStateContext;
import black.android.content.BRAttributionSource;
import black.android.content.BRAttributionSourceState;
import black.android.content.BRContentResolver;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
/* loaded from: classes.jar:com/gbox/utils/compat/ContextCompat.class */
public class ContextCompat {
    public static final String TAG = "ContextCompat";

    public static void fix(Context context) {
        int i;
        int i2 = 0;
        do {
            try {
                if (!(context instanceof ContextWrapper)) {
                    BRContextImpl.get(context)._set_mPackageManager(null);
                    context.getPackageManager();
                    BRContextImpl.get(context)._set_mBasePackageName(GBoxCore.getHostPkg());
                    BRContextImplKitkat.get(context)._set_mOpPackageName(GBoxCore.getHostPkg());
                    BRContentResolver.get(context.getContentResolver())._set_mPackageName(GBoxCore.getHostPkg());
                    if (BuildCompat.isS()) {
                        fixAttributionSourceState(BRContextImpl.get(context).getAttributionSource(), GActivityThread.getBUid());
                        return;
                    }
                    return;
                }
                context = ((ContextWrapper) context).getBaseContext();
                i = i2 + 1;
                i2 = i;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        } while (i < 10);
    }

    public static void fixAttributionSourceState(Object obj, int i) {
        if (obj == null || BRAttributionSource.get(obj)._check_mAttributionSourceState() == null) {
            return;
        }
        AttributionSourceStateContext attributionSourceStateContext = BRAttributionSourceState.get(BRAttributionSource.get(obj).mAttributionSourceState());
        attributionSourceStateContext._set_packageName(GBoxCore.getHostPkg());
        attributionSourceStateContext._set_uid(Integer.valueOf(i));
        fixAttributionSourceState(BRAttributionSource.get(obj).getNext(), i);
    }
}
