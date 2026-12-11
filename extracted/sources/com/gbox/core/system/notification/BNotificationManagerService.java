package com.gbox.core.system.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.os.Binder;
import black.android.app.BRNotificationChannel;
import black.android.app.BRNotificationChannelGroup;
import black.android.app.BRNotificationO;
import black.android.app.NotificationChannelContext;
import black.android.app.NotificationChannelGroupContext;
import black.android.app.NotificationOContext;
import com.gbox.GBoxCore;
import com.gbox.GBoxCore$$ExternalSyntheticApiModelOutline0;
import com.gbox.core.system.GProcessManagerService;
import com.gbox.core.system.ISystemService;
import com.gbox.core.system.ProcessRecord;
import com.gbox.core.system.notification.IBNotificationManagerService;
import com.gbox.utils.compat.BuildCompat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.jar:com/gbox/core/system/notification/BNotificationManagerService.class */
public class BNotificationManagerService extends IBNotificationManagerService.Stub implements ISystemService {
    public static final String CHANNEL_BLACK = "@black-";
    public static final String GROUP_BLACK = "@black-group-";
    private static final BNotificationManagerService sService = new BNotificationManagerService();
    private NotificationChannelManager mNotificationChannelManager;
    private final Map<String, NotificationRecord> mNotificationRecords = new HashMap();
    private final NotificationManager mRealNotificationManager = (NotificationManager) GBoxCore.getContext().getSystemService("notification");

    public static BNotificationManagerService get() {
        return sService;
    }

    private String getBlackChannelId(String str, int i) {
        String str2 = str;
        if (str != null) {
            if (str.contains(CHANNEL_BLACK)) {
                str2 = str;
            } else {
                str2 = str + CHANNEL_BLACK + i;
            }
        }
        return str2;
    }

    private String getBlackGroupId(String str, int i) {
        String str2 = str;
        if (str != null) {
            if (str.contains(GROUP_BLACK)) {
                str2 = str;
            } else {
                str2 = str + GROUP_BLACK + i;
            }
        }
        return str2;
    }

    public static int getNotificationId(int i, int i2, String str) {
        return (str + i + i2).hashCode();
    }

    private NotificationRecord getNotificationRecord(String str, int i) {
        NotificationRecord notificationRecord;
        String str2 = str + "-" + i;
        synchronized (this.mNotificationRecords) {
            NotificationRecord notificationRecord2 = this.mNotificationRecords.get(str2);
            notificationRecord = notificationRecord2;
            if (notificationRecord2 == null) {
                notificationRecord = new NotificationRecord();
                this.mNotificationRecords.put(str2, notificationRecord);
            }
        }
        return notificationRecord;
    }

    private String getRealChannelId(String str) {
        String str2 = str;
        if (str != null) {
            str2 = !str.contains(CHANNEL_BLACK) ? str : str.split(CHANNEL_BLACK)[0];
        }
        return str2;
    }

    private String getRealGroupId(String str) {
        String str2 = str;
        if (str != null) {
            str2 = !str.contains(GROUP_BLACK) ? str : str.split(GROUP_BLACK)[0];
        }
        return str2;
    }

    private void handleNotificationChannel(NotificationChannel notificationChannel, int i) {
        String group;
        NotificationChannelContext notificationChannelContext = BRNotificationChannel.get(notificationChannel);
        notificationChannelContext._set_mId(getBlackChannelId(notificationChannelContext.mId(), i));
        group = notificationChannel.getGroup();
        notificationChannel.setGroup(getBlackGroupId(group, i));
    }

    private void handleNotificationGroup(NotificationChannelGroup notificationChannelGroup, int i) {
        NotificationChannelGroupContext notificationChannelGroupContext = BRNotificationChannelGroup.get(notificationChannelGroup);
        notificationChannelGroupContext._set_mId(getBlackGroupId(notificationChannelGroupContext.mId(), i));
        List<NotificationChannel> mChannels = notificationChannelGroupContext.mChannels();
        if (mChannels != null) {
            for (NotificationChannel notificationChannel : mChannels) {
                createNotificationChannel(GBoxCore$$ExternalSyntheticApiModelOutline0.m((Object) notificationChannel), i);
            }
        }
    }

    private void removeNotificationRecord(String str, int i) {
        String str2 = str + "-" + i;
        synchronized (this.mNotificationRecords) {
            this.mNotificationRecords.remove(str2);
        }
    }

    private void resetNotificationChannel(NotificationChannel notificationChannel) {
        NotificationChannelContext notificationChannelContext = BRNotificationChannel.get(notificationChannel);
        notificationChannelContext._set_mId(getRealChannelId(notificationChannelContext.mId()));
    }

    private void resetNotificationGroup(NotificationChannelGroup notificationChannelGroup) {
        NotificationChannelGroupContext notificationChannelGroupContext = BRNotificationChannelGroup.get(notificationChannelGroup);
        notificationChannelGroupContext._set_mId(getRealGroupId(notificationChannelGroupContext.mId()));
        List<NotificationChannel> mChannels = notificationChannelGroupContext.mChannels();
        if (mChannels != null) {
            for (NotificationChannel notificationChannel : mChannels) {
                resetNotificationChannel(GBoxCore$$ExternalSyntheticApiModelOutline0.m((Object) notificationChannel));
            }
        }
    }

    @Override // com.gbox.core.system.notification.IBNotificationManagerService
    public void cancelNotificationWithTag(int i, String str, int i2) {
        ProcessRecord findProcessByPid = GProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (findProcessByPid == null) {
            return;
        }
        int notificationId = getNotificationId(i2, i, findProcessByPid.getPackageName());
        this.mRealNotificationManager.cancel(notificationId);
        NotificationRecord notificationRecord = getNotificationRecord(findProcessByPid.getPackageName(), i2);
        synchronized (notificationRecord.mIds) {
            notificationRecord.mIds.remove(Integer.valueOf(notificationId));
        }
    }

    @Override // com.gbox.core.system.notification.IBNotificationManagerService
    public void createNotificationChannel(NotificationChannel notificationChannel, int i) {
        String id;
        ProcessRecord findProcessByPid = GProcessManagerService.get().findProcessByPid(getCallingPid());
        if (findProcessByPid == null) {
            return;
        }
        handleNotificationChannel(notificationChannel, i);
        this.mRealNotificationManager.createNotificationChannel(notificationChannel);
        resetNotificationChannel(notificationChannel);
        NotificationRecord notificationRecord = getNotificationRecord(findProcessByPid.getPackageName(), i);
        synchronized (notificationRecord.mNotificationChannels) {
            Map<String, NotificationChannel> map = notificationRecord.mNotificationChannels;
            id = notificationChannel.getId();
            map.put(id, notificationChannel);
        }
    }

    @Override // com.gbox.core.system.notification.IBNotificationManagerService
    public void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup, int i) {
        String id;
        ProcessRecord findProcessByPid = GProcessManagerService.get().findProcessByPid(getCallingPid());
        if (findProcessByPid == null) {
            return;
        }
        handleNotificationGroup(notificationChannelGroup, i);
        this.mRealNotificationManager.createNotificationChannelGroup(notificationChannelGroup);
        resetNotificationGroup(notificationChannelGroup);
        NotificationRecord notificationRecord = getNotificationRecord(findProcessByPid.getPackageName(), i);
        synchronized (notificationRecord.mNotificationChannelGroups) {
            Map<String, NotificationChannelGroup> map = notificationRecord.mNotificationChannelGroups;
            id = notificationChannelGroup.getId();
            map.put(id, notificationChannelGroup);
        }
    }

    @Override // com.gbox.core.system.notification.IBNotificationManagerService
    public void deleteNotificationChannel(String str, int i) {
        String id;
        ProcessRecord findProcessByPid = GProcessManagerService.get().findProcessByPid(getCallingPid());
        if (findProcessByPid == null) {
            return;
        }
        NotificationRecord notificationRecord = getNotificationRecord(findProcessByPid.getPackageName(), i);
        synchronized (notificationRecord.mNotificationChannels) {
            NotificationChannel m = GBoxCore$$ExternalSyntheticApiModelOutline0.m((Object) notificationRecord.mNotificationChannels.remove(str));
            if (m != null) {
                id = m.getId();
                this.mRealNotificationManager.deleteNotificationChannel(getBlackChannelId(id, i));
            }
        }
    }

    @Override // com.gbox.core.system.notification.IBNotificationManagerService
    public void deleteNotificationChannelGroup(String str, int i) {
        String id;
        ProcessRecord findProcessByPid = GProcessManagerService.get().findProcessByPid(getCallingPid());
        if (findProcessByPid == null) {
            return;
        }
        NotificationRecord notificationRecord = getNotificationRecord(findProcessByPid.getPackageName(), i);
        synchronized (notificationRecord.mNotificationChannelGroups) {
            NotificationChannelGroup m816m = GBoxCore$$ExternalSyntheticApiModelOutline0.m816m((Object) notificationRecord.mNotificationChannelGroups.remove(str));
            if (m816m != null) {
                id = m816m.getId();
                this.mRealNotificationManager.deleteNotificationChannelGroup(getBlackGroupId(id, i));
            }
        }
    }

    public void deletePackageNotification(String str, int i) {
        String id;
        String id2;
        NotificationRecord notificationRecord = getNotificationRecord(str, i);
        if (BuildCompat.isOreo()) {
            for (NotificationChannelGroup notificationChannelGroup : notificationRecord.mNotificationChannelGroups.values()) {
                id2 = GBoxCore$$ExternalSyntheticApiModelOutline0.m816m((Object) notificationChannelGroup).getId();
                this.mRealNotificationManager.deleteNotificationChannelGroup(getBlackGroupId(id2, i));
            }
            for (NotificationChannel notificationChannel : notificationRecord.mNotificationChannels.values()) {
                id = GBoxCore$$ExternalSyntheticApiModelOutline0.m((Object) notificationChannel).getId();
                this.mRealNotificationManager.deleteNotificationChannel(getBlackChannelId(id, i));
            }
        }
        for (Integer num : notificationRecord.mIds) {
            this.mRealNotificationManager.cancel(num.intValue());
        }
        removeNotificationRecord(str, i);
    }

    @Override // com.gbox.core.system.notification.IBNotificationManagerService
    public void enqueueNotificationWithTag(int i, String str, Notification notification, int i2) {
        ProcessRecord findProcessByPid = GProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (findProcessByPid == null) {
            return;
        }
        int notificationId = getNotificationId(i2, i, findProcessByPid.getPackageName());
        if (BuildCompat.isOreo()) {
            NotificationOContext notificationOContext = BRNotificationO.get(notification);
            if (notificationOContext._check_mChannelId() != null) {
                notificationOContext._set_mChannelId(getBlackChannelId(notificationOContext.mChannelId(), i2));
            }
            if (notificationOContext._check_mGroupKey() != null) {
                notificationOContext._set_mGroupKey(getBlackGroupId(notificationOContext.mGroupKey(), i2));
            }
        }
        NotificationRecord notificationRecord = getNotificationRecord(findProcessByPid.getPackageName(), i2);
        synchronized (notificationRecord.mIds) {
            notificationRecord.mIds.add(Integer.valueOf(notificationId));
        }
        this.mRealNotificationManager.notify(notificationId, notification);
    }

    @Override // com.gbox.core.system.notification.IBNotificationManagerService
    public NotificationChannel getNotificationChannel(String str, int i) {
        NotificationChannel m;
        ProcessRecord findProcessByPid = GProcessManagerService.get().findProcessByPid(getCallingPid());
        if (findProcessByPid == null) {
            return null;
        }
        NotificationRecord notificationRecord = getNotificationRecord(findProcessByPid.getPackageName(), i);
        synchronized (notificationRecord.mNotificationChannels) {
            m = GBoxCore$$ExternalSyntheticApiModelOutline0.m((Object) notificationRecord.mNotificationChannels.get(str));
        }
        return m;
    }

    @Override // com.gbox.core.system.notification.IBNotificationManagerService
    public List<NotificationChannelGroup> getNotificationChannelGroups(String str, int i) {
        ArrayList arrayList;
        NotificationRecord notificationRecord = getNotificationRecord(str, i);
        synchronized (notificationRecord.mNotificationChannelGroups) {
            arrayList = new ArrayList(notificationRecord.mNotificationChannelGroups.values());
        }
        return arrayList;
    }

    @Override // com.gbox.core.system.notification.IBNotificationManagerService
    public List<NotificationChannel> getNotificationChannels(String str, int i) {
        ArrayList arrayList;
        NotificationRecord notificationRecord = getNotificationRecord(str, i);
        synchronized (notificationRecord.mNotificationChannels) {
            arrayList = new ArrayList(notificationRecord.mNotificationChannels.values());
        }
        return arrayList;
    }

    @Override // com.gbox.core.system.ISystemService
    public void systemReady() {
        this.mNotificationChannelManager = NotificationChannelManager.get();
    }
}
