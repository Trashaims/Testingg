package com.gbox.core.system.notification;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.jar:com/gbox/core/system/notification/NotificationRecord.class */
public class NotificationRecord {
    public final Map<String, NotificationChannel> mNotificationChannels = new HashMap();
    public final Map<String, NotificationChannelGroup> mNotificationChannelGroups = new HashMap();
    public final Set<Integer> mIds = new HashSet();
}
