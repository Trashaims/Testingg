package com.gbox.core.system;

import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.gbox.GBoxCore;
import com.gbox.utils.compat.BuildCompat;
/* loaded from: classes.jar:com/gbox/core/system/DaemonService.class */
public class DaemonService extends Service {
    private static final int NOTIFY_ID = GBoxCore.getHostPkg().hashCode();
    public static final String TAG = "DaemonService";

    /* loaded from: classes.jar:com/gbox/core/system/DaemonService$DaemonInnerService.class */
    public static class DaemonInnerService extends Service {
        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return null;
        }

        @Override // android.app.Service
        public void onCreate() {
            Log.i(DaemonService.TAG, "DaemonInnerService -> onCreate");
            super.onCreate();
        }

        @Override // android.app.Service
        public void onDestroy() {
            Log.i(DaemonService.TAG, "DaemonInnerService -> onDestroy");
            super.onDestroy();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            Log.i(DaemonService.TAG, "DaemonInnerService -> onStartCommand");
            ((NotificationManager) getSystemService("notification")).cancel(DaemonService.NOTIFY_ID);
            stopSelf();
            return super.onStartCommand(intent, i, i2);
        }
    }

    private void showNotification() {
        Context applicationContext = getApplicationContext();
        startForeground(NOTIFY_ID, new NotificationCompat.Builder(applicationContext, getPackageName() + ".gbox_core").setPriority(2).build());
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        startService(new Intent(this, DaemonInnerService.class));
        if (BuildCompat.isOreo()) {
            showNotification();
            return 1;
        }
        return 1;
    }
}
