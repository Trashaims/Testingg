package com.gbox.core;

import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import java.io.File;
import org.lsposed.lsparanoid.Deobfuscator$GameLoaderEsp$GCore;
/* loaded from: classes.jar:com/gbox/core/NativeCore.class */
public class NativeCore {
    public static final String TAG = Deobfuscator$GameLoaderEsp$GCore.getString(-8682111533687L);

    static {
        System.loadLibrary(Deobfuscator$GameLoaderEsp$GCore.getString(-8729356173943L));
    }

    public static native void addIORule(String str, String str2);

    public static native void enableIO();

    public static int getCallingUid(int i) {
        if ((i <= 0 || i >= 10000) && i <= 19999) {
            int i2 = i;
            if (i == GBoxCore.getHostUid()) {
                i2 = GActivityThread.getCallingBUid();
            }
            return i2;
        }
        return i;
    }

    public static native void hideXposed();

    public static native void init(int i);

    public static File redirectPath(File file) {
        return IOCore.get().redirectPath(file);
    }

    public static String redirectPath(String str) {
        return IOCore.get().redirectPath(str);
    }
}
