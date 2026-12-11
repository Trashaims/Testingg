package com.gbox.core.system.notification;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import androidx.core.internal.view.SupportMenu;
import com.gbox.GBoxCore;
import com.gbox.GBoxCore$$ExternalSyntheticApiModelOutline0;
/* loaded from: classes.jar:com/gbox/core/system/notification/NotificationChannelManager.class */
public class NotificationChannelManager {
    public static NotificationChannel APP_CHANNEL;
    private static final NotificationChannelManager sManager = new NotificationChannelManager();

    public NotificationChannelManager() {
        if (Build.VERSION.SDK_INT >= 26) {
            registerAppChannel();
        }
    }

    public static NotificationChannelManager get() {
        return sManager;
    }

    private void registerAppChannel() {
        NotificationManager notificationManager = (NotificationManager) GBoxCore.getContext().getSystemService("notification");
        NotificationChannel m = GBoxCore$$ExternalSyntheticApiModelOutline0.m(GBoxCore.getContext().getPackageName(), "gbox-box-app", 4);
        APP_CHANNEL = m;
        m.enableLights(true);
        APP_CHANNEL.setLightColor(SupportMenu.CATEGORY_MASK);
        APP_CHANNEL.setShowBadge(true);
        APP_CHANNEL.setLockscreenVisibility(1);
        notificationManager.createNotificationChannel(APP_CHANNEL);
    }
}
