package com.gbox.proxy;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.gbox.app.GActivityThread;
import com.gbox.entity.AppConfig;
import com.gbox.utils.compat.BundleCompat;
/* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider.class */
public class ProxyContentProvider extends ContentProvider {
    static final boolean $assertionsDisabled = false;

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P0.class */
    public static class P0 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P1.class */
    public static class P1 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P10.class */
    public static class P10 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P11.class */
    public static class P11 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P12.class */
    public static class P12 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P13.class */
    public static class P13 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P14.class */
    public static class P14 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P15.class */
    public static class P15 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P16.class */
    public static class P16 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P17.class */
    public static class P17 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P18.class */
    public static class P18 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P19.class */
    public static class P19 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P2.class */
    public static class P2 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P20.class */
    public static class P20 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P21.class */
    public static class P21 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P22.class */
    public static class P22 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P23.class */
    public static class P23 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P24.class */
    public static class P24 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P25.class */
    public static class P25 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P26.class */
    public static class P26 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P27.class */
    public static class P27 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P28.class */
    public static class P28 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P29.class */
    public static class P29 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P3.class */
    public static class P3 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P30.class */
    public static class P30 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P31.class */
    public static class P31 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P32.class */
    public static class P32 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P33.class */
    public static class P33 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P34.class */
    public static class P34 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P35.class */
    public static class P35 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P36.class */
    public static class P36 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P37.class */
    public static class P37 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P38.class */
    public static class P38 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P39.class */
    public static class P39 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P4.class */
    public static class P4 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P40.class */
    public static class P40 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P41.class */
    public static class P41 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P42.class */
    public static class P42 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P43.class */
    public static class P43 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P44.class */
    public static class P44 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P45.class */
    public static class P45 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P46.class */
    public static class P46 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P47.class */
    public static class P47 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P48.class */
    public static class P48 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P49.class */
    public static class P49 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P5.class */
    public static class P5 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P6.class */
    public static class P6 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P7.class */
    public static class P7 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P8.class */
    public static class P8 extends ProxyContentProvider {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyContentProvider$P9.class */
    public static class P9 extends ProxyContentProvider {
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        if (str.equals("_Black_|_init_process_")) {
            bundle.setClassLoader(AppConfig.class.getClassLoader());
            GActivityThread.currentActivityThread().initProcess((AppConfig) bundle.getParcelable(AppConfig.KEY));
            Bundle bundle2 = new Bundle();
            BundleCompat.putBinder(bundle2, "_Black_|_client_", GActivityThread.currentActivityThread());
            return bundle2;
        }
        return super.call(str, str2, bundle);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
