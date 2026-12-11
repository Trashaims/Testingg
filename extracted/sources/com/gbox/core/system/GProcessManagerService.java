package com.gbox.core.system;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import com.gbox.GBoxCore;
import com.gbox.core.IBActivityThread;
import com.gbox.core.env.GEnvironment;
import com.gbox.core.system.notification.BNotificationManagerService;
import com.gbox.core.system.pm.BPackageManagerService;
import com.gbox.core.system.user.BUserHandle;
import com.gbox.entity.AppConfig;
import com.gbox.proxy.ProxyManifest;
import com.gbox.utils.FileUtils;
import com.gbox.utils.Slog;
import com.gbox.utils.compat.ApplicationThreadCompat;
import com.gbox.utils.compat.BundleCompat;
import com.gbox.utils.provider.ProviderCall;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.jar:com/gbox/core/system/GProcessManagerService.class */
public class GProcessManagerService implements ISystemService {
    public static final String TAG = "GProcessManager";
    public static GProcessManagerService gProcessManagerService = new GProcessManagerService();
    private final Map<Integer, Map<String, ProcessRecord>> mProcessMap = new HashMap();
    private final List<ProcessRecord> mPidsSelfLocked = new ArrayList();
    private final Object mProcessLock = new Object();

    private void attachClientL(ProcessRecord processRecord, IBinder iBinder) {
        IBActivityThread asInterface = IBActivityThread.Stub.asInterface(iBinder);
        if (asInterface == null) {
            processRecord.kill();
            return;
        }
        try {
            iBinder.linkToDeath(new IBinder.DeathRecipient(this, processRecord, iBinder) { // from class: com.gbox.core.system.GProcessManagerService.1
                final GProcessManagerService this$0;
                final ProcessRecord val$app;
                final IBinder val$appThread;

                {
                    this.this$0 = this;
                    this.val$app = processRecord;
                    this.val$appThread = iBinder;
                }

                @Override // android.os.IBinder.DeathRecipient
                public void binderDied() {
                    Log.d(GProcessManagerService.TAG, "App Died: " + this.val$app.processName);
                    this.val$appThread.unlinkToDeath(this, 0);
                    this.this$0.onProcessDie(this.val$app);
                }
            }, 0);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        processRecord.bActivityThread = asInterface;
        try {
            processRecord.appThread = ApplicationThreadCompat.asInterface(asInterface.getActivityThread());
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
        processRecord.initLock.open();
    }

    private static void createProc(ProcessRecord processRecord) {
        try {
            FileUtils.writeToFile(processRecord.processName.getBytes(), new File(GEnvironment.getProcDir(processRecord.bpid), "cmdline"));
        } catch (IOException e) {
        }
    }

    public static GProcessManagerService get() {
        return gProcessManagerService;
    }

    public static int getPid(Context context, String str) {
        ActivityManager.RunningAppProcessInfo next;
        try {
            Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses().iterator();
            do {
                if (!it.hasNext()) {
                    return -1;
                }
                next = it.next();
            } while (!next.processName.equals(str));
            return next.pid;
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    private static String getProcessName(Context context, int i) {
        String str;
        Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses().iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (next.pid == i) {
                str = next.processName;
                break;
            }
        }
        if (str != null) {
            return str;
        }
        throw new RuntimeException("processName = null");
    }

    private int getUsingBPidL() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) GBoxCore.getContext().getSystemService("activity")).getRunningAppProcesses();
        HashSet hashSet = new HashSet();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            hashSet.add(Integer.valueOf(parseBPid(runningAppProcessInfo.processName)));
        }
        for (int i = 0; i < 50; i++) {
            if (!hashSet.contains(Integer.valueOf(i))) {
                return i;
            }
        }
        return -1;
    }

    private boolean initAppProcessL(ProcessRecord processRecord) {
        Log.d(TAG, "initProcess: " + processRecord.processName);
        AppConfig clientConfig = processRecord.getClientConfig();
        Bundle bundle = new Bundle();
        bundle.putParcelable(AppConfig.KEY, clientConfig);
        IBinder binder = BundleCompat.getBinder(ProviderCall.callSafely(processRecord.getProviderAuthority(), "_Black_|_init_process_", null, bundle), "_Black_|_client_");
        if (binder == null || !binder.isBinderAlive()) {
            return false;
        }
        attachClientL(processRecord, binder);
        createProc(processRecord);
        return true;
    }

    private int parseBPid(String str) {
        if (str == null) {
            return -1;
        }
        String str2 = GBoxCore.getHostPkg() + ":p";
        if (str.startsWith(str2)) {
            try {
                return Integer.parseInt(str.substring(str2.length()));
            } catch (NumberFormatException e) {
                return -1;
            }
        }
        return -1;
    }

    private static void removeProc(ProcessRecord processRecord) {
        FileUtils.deleteDir(GEnvironment.getProcDir(processRecord.bpid));
    }

    public ProcessRecord findProcessByPid(int i) {
        ProcessRecord next;
        synchronized (this.mPidsSelfLocked) {
            Iterator<ProcessRecord> it = this.mPidsSelfLocked.iterator();
            do {
                if (!it.hasNext()) {
                    return null;
                }
                next = it.next();
            } while (next.pid != i);
            return next;
        }
    }

    public ProcessRecord findProcessRecord(String str, String str2, int i) {
        synchronized (this.mProcessLock) {
            Map<String, ProcessRecord> map = this.mProcessMap.get(Integer.valueOf(BUserHandle.getUid(i, BPackageManagerService.get().getAppId(str))));
            if (map == null) {
                return null;
            }
            return map.get(str2);
        }
    }

    public int getBUidByPidOrPackageName(int i, String str) {
        synchronized (this.mProcessLock) {
            ProcessRecord findProcessByPid = get().findProcessByPid(i);
            if (findProcessByPid == null) {
                return BPackageManagerService.get().getAppId(str);
            }
            return BUserHandle.getAppId(findProcessByPid.buid);
        }
    }

    public List<ProcessRecord> getPackageProcessAsUser(String str, int i) {
        synchronized (this.mProcessLock) {
            Map<String, ProcessRecord> map = this.mProcessMap.get(Integer.valueOf(BUserHandle.getUid(i, BPackageManagerService.get().getAppId(str))));
            if (map == null) {
                return new ArrayList();
            }
            return new ArrayList(map.values());
        }
    }

    public int getUserIdByCallingPid(int i) {
        synchronized (this.mProcessLock) {
            ProcessRecord findProcessByPid = get().findProcessByPid(i);
            if (findProcessByPid == null) {
                return 0;
            }
            return findProcessByPid.userId;
        }
    }

    public void killAllByPackageName(String str) {
        synchronized (this.mProcessLock) {
            synchronized (this.mPidsSelfLocked) {
                ArrayList arrayList = new ArrayList(this.mPidsSelfLocked);
                int appId = BPackageManagerService.get().getAppId(str);
                for (ProcessRecord processRecord : this.mPidsSelfLocked) {
                    if (appId == BUserHandle.getAppId(processRecord.buid)) {
                        this.mProcessMap.remove(Integer.valueOf(processRecord.buid));
                        arrayList.remove(processRecord);
                        processRecord.kill();
                    }
                }
                this.mPidsSelfLocked.clear();
                this.mPidsSelfLocked.addAll(arrayList);
            }
        }
    }

    public void killPackageAsUser(String str, int i) {
        synchronized (this.mProcessLock) {
            int uid = BUserHandle.getUid(i, BPackageManagerService.get().getAppId(str));
            Map<String, ProcessRecord> map = this.mProcessMap.get(Integer.valueOf(uid));
            if (map == null) {
                return;
            }
            for (ProcessRecord processRecord : map.values()) {
                processRecord.kill();
                this.mPidsSelfLocked.remove(processRecord);
            }
            this.mProcessMap.remove(Integer.valueOf(uid));
        }
    }

    public void onProcessDie(ProcessRecord processRecord) {
        synchronized (this.mProcessLock) {
            processRecord.kill();
            Map<String, ProcessRecord> map = this.mProcessMap.get(Integer.valueOf(processRecord.buid));
            if (map != null) {
                map.remove(processRecord.processName);
                if (map.isEmpty()) {
                    this.mProcessMap.remove(Integer.valueOf(processRecord.buid));
                }
            }
            this.mPidsSelfLocked.remove(processRecord);
            removeProc(processRecord);
            BNotificationManagerService.get().deletePackageNotification(processRecord.getPackageName(), processRecord.userId);
        }
    }

    public void restartAppProcess(String str, String str2, int i) {
        ProcessRecord findProcessByPid;
        synchronized (this.mProcessLock) {
            Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            synchronized (this.mProcessLock) {
                findProcessByPid = findProcessByPid(callingPid);
            }
            if (findProcessByPid == null) {
                startProcessLocked(str, str2, i, parseBPid(getProcessName(GBoxCore.getContext(), callingPid)), callingPid);
            }
        }
    }

    public ProcessRecord startProcessLocked(String str, String str2, int i, int i2, int i3) {
        ProcessRecord processRecord;
        ApplicationInfo applicationInfo = BPackageManagerService.get().getApplicationInfo(str, 0, i);
        if (applicationInfo == null) {
            return null;
        }
        int uid = BUserHandle.getUid(i, BPackageManagerService.get().getAppId(str));
        synchronized (this.mProcessLock) {
            Map<String, ProcessRecord> map = this.mProcessMap.get(Integer.valueOf(uid));
            Map<String, ProcessRecord> map2 = map;
            if (map == null) {
                map2 = new HashMap<>();
            }
            int i4 = i2;
            if (i2 == -1) {
                ProcessRecord processRecord2 = map2.get(str2);
                if (processRecord2 != null) {
                    if (processRecord2.initLock != null) {
                        processRecord2.initLock.block();
                    }
                    if (processRecord2.bActivityThread != null) {
                        return processRecord2;
                    }
                }
                i4 = getUsingBPidL();
                Slog.d(TAG, "init bUid = " + uid + ", bPid = " + i4);
            }
            if (i4 != -1) {
                ProcessRecord processRecord3 = new ProcessRecord(applicationInfo, str2);
                processRecord3.uid = Process.myUid();
                processRecord3.bpid = i4;
                processRecord3.buid = BPackageManagerService.get().getAppId(str);
                processRecord3.callingBUid = getBUidByPidOrPackageName(i3, str);
                processRecord3.userId = i;
                map2.put(str2, processRecord3);
                this.mPidsSelfLocked.add(processRecord3);
                this.mProcessMap.put(Integer.valueOf(uid), map2);
                if (initAppProcessL(processRecord3)) {
                    processRecord3.pid = getPid(GBoxCore.getContext(), ProxyManifest.getProcessName(processRecord3.bpid));
                    processRecord = processRecord3;
                } else {
                    map2.remove(str2);
                    this.mPidsSelfLocked.remove(processRecord3);
                    processRecord = null;
                }
                return processRecord;
            }
            throw new RuntimeException("No processes available");
        }
    }

    @Override // com.gbox.core.system.ISystemService
    public void systemReady() {
        FileUtils.deleteDir(GEnvironment.getProcDir());
    }
}
