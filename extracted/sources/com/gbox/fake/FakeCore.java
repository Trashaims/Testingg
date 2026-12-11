package com.gbox.fake;

import android.app.ActivityThread;
import com.jnihook.ReflectCore;
/* loaded from: classes.jar:com/gbox/fake/FakeCore.class */
public class FakeCore {
    public static void init() {
        ReflectCore.set(ActivityThread.class);
    }
}
