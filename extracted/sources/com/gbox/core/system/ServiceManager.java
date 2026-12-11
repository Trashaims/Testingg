package com.gbox.core.system;

import android.os.IBinder;
import com.gbox.GBoxCore;
import com.gbox.core.system.accounts.BAccountManagerService;
import com.gbox.core.system.am.BActivityManagerService;
import com.gbox.core.system.am.BJobManagerService;
import com.gbox.core.system.location.BLocationManagerService;
import com.gbox.core.system.notification.BNotificationManagerService;
import com.gbox.core.system.os.BStorageManagerService;
import com.gbox.core.system.pm.BPackageManagerService;
import com.gbox.core.system.pm.BXposedManagerService;
import com.gbox.core.system.user.BUserManagerService;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.jar:com/gbox/core/system/ServiceManager.class */
public class ServiceManager {
    public static final String ACCOUNT_MANAGER = "account_manager";
    public static final String ACTIVITY_MANAGER = "activity_manager";
    public static final String JOB_MANAGER = "job_manager";
    public static final String LOCATION_MANAGER = "location_manager";
    public static final String NOTIFICATION_MANAGER = "notification_manager";
    public static final String PACKAGE_MANAGER = "package_manager";
    public static final String STORAGE_MANAGER = "storage_manager";
    public static final String USER_MANAGER = "user_manager";
    public static final String XPOSED_MANAGER = "xposed_manager";
    private final Map<String, IBinder> mCaches;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.jar:com/gbox/core/system/ServiceManager$SServiceManagerHolder.class */
    public static final class SServiceManagerHolder {
        static final ServiceManager sServiceManager = new ServiceManager();

        private SServiceManagerHolder() {
        }
    }

    private ServiceManager() {
        HashMap hashMap = new HashMap();
        this.mCaches = hashMap;
        hashMap.put(ACTIVITY_MANAGER, BActivityManagerService.get());
        hashMap.put(JOB_MANAGER, BJobManagerService.get());
        hashMap.put(PACKAGE_MANAGER, BPackageManagerService.get());
        hashMap.put(STORAGE_MANAGER, BStorageManagerService.get());
        hashMap.put(USER_MANAGER, BUserManagerService.get());
        hashMap.put(XPOSED_MANAGER, BXposedManagerService.get());
        hashMap.put(ACCOUNT_MANAGER, BAccountManagerService.get());
        hashMap.put(LOCATION_MANAGER, BLocationManagerService.get());
        hashMap.put(NOTIFICATION_MANAGER, BNotificationManagerService.get());
    }

    public static ServiceManager get() {
        return SServiceManagerHolder.sServiceManager;
    }

    public static IBinder getService(String str) {
        return get().getServiceInternal(str);
    }

    public static void initBlackManager() {
        GBoxCore.get().getService(ACTIVITY_MANAGER);
        GBoxCore.get().getService(JOB_MANAGER);
        GBoxCore.get().getService(PACKAGE_MANAGER);
        GBoxCore.get().getService(STORAGE_MANAGER);
        GBoxCore.get().getService(USER_MANAGER);
        GBoxCore.get().getService(XPOSED_MANAGER);
        GBoxCore.get().getService(ACCOUNT_MANAGER);
        GBoxCore.get().getService(LOCATION_MANAGER);
        GBoxCore.get().getService(NOTIFICATION_MANAGER);
    }

    public IBinder getServiceInternal(String str) {
        return this.mCaches.get(str);
    }
}
