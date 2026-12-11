package com.gbox.proxy;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.gbox.GBoxCore;
import com.gbox.app.dispatcher.AppServiceDispatcher;
import com.gbox.utils.compat.BuildCompat;
/* loaded from: classes.jar:com/gbox/proxy/ProxyService.class */
public class ProxyService extends Service {
    public static final String TAG = "StubService";

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P0.class */
    public static class P0 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P1.class */
    public static class P1 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P10.class */
    public static class P10 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P11.class */
    public static class P11 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P12.class */
    public static class P12 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P13.class */
    public static class P13 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P14.class */
    public static class P14 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P15.class */
    public static class P15 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P16.class */
    public static class P16 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P17.class */
    public static class P17 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P18.class */
    public static class P18 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P19.class */
    public static class P19 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P2.class */
    public static class P2 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P20.class */
    public static class P20 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P21.class */
    public static class P21 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P22.class */
    public static class P22 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P23.class */
    public static class P23 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P24.class */
    public static class P24 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P25.class */
    public static class P25 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P26.class */
    public static class P26 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P27.class */
    public static class P27 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P28.class */
    public static class P28 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P29.class */
    public static class P29 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P3.class */
    public static class P3 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P30.class */
    public static class P30 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P31.class */
    public static class P31 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P32.class */
    public static class P32 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P33.class */
    public static class P33 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P34.class */
    public static class P34 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P35.class */
    public static class P35 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P36.class */
    public static class P36 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P37.class */
    public static class P37 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P38.class */
    public static class P38 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P39.class */
    public static class P39 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P4.class */
    public static class P4 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P40.class */
    public static class P40 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P41.class */
    public static class P41 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P42.class */
    public static class P42 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P43.class */
    public static class P43 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P44.class */
    public static class P44 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P45.class */
    public static class P45 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P46.class */
    public static class P46 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P47.class */
    public static class P47 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P48.class */
    public static class P48 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P49.class */
    public static class P49 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P5.class */
    public static class P5 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P6.class */
    public static class P6 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P7.class */
    public static class P7 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P8.class */
    public static class P8 extends ProxyService {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyService$P9.class */
    public static class P9 extends ProxyService {
    }

    private void showNotification() {
        Context applicationContext = getApplicationContext();
        NotificationCompat.Builder priority = new NotificationCompat.Builder(applicationContext, getPackageName() + ".gbox_proxy").setPriority(2);
        if (BuildCompat.isOreo()) {
            startForeground(GBoxCore.getHostPkg().hashCode(), priority.build());
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return AppServiceDispatcher.get().onBind(intent);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AppServiceDispatcher.get().onConfigurationChanged(configuration);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        AppServiceDispatcher.get().onDestroy();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        AppServiceDispatcher.get().onLowMemory();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        AppServiceDispatcher.get().onStartCommand(intent, i, i2);
        return 2;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        AppServiceDispatcher.get().onTrimMemory(i);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        AppServiceDispatcher.get().onUnbind(intent);
        return false;
    }
}
