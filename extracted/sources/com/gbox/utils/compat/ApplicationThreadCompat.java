package com.gbox.utils.compat;

import android.os.IBinder;
import android.os.IInterface;
import black.android.app.BRApplicationThreadNative;
import black.android.app.BRIApplicationThreadOreoStub;
/* loaded from: classes.jar:com/gbox/utils/compat/ApplicationThreadCompat.class */
public class ApplicationThreadCompat {
    public static IInterface asInterface(IBinder iBinder) {
        return BuildCompat.isOreo() ? BRIApplicationThreadOreoStub.get().asInterface(iBinder) : BRApplicationThreadNative.get().asInterface(iBinder);
    }
}
