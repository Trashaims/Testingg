package com.gbox.core.system.am;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.RemoteException;
import android.text.TextUtils;
import black.android.app.job.BRJobInfo;
import com.gbox.GBoxCore;
import com.gbox.core.system.GProcessManagerService;
import com.gbox.core.system.ISystemService;
import com.gbox.core.system.ProcessRecord;
import com.gbox.core.system.am.IBJobManagerService;
import com.gbox.core.system.pm.BPackageManagerService;
import com.gbox.entity.JobRecord;
import com.gbox.proxy.ProxyManifest;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.jar:com/gbox/core/system/am/BJobManagerService.class */
public class BJobManagerService extends IBJobManagerService.Stub implements ISystemService {
    private static final BJobManagerService sService = new BJobManagerService();
    private final Map<String, JobRecord> mJobRecords = new HashMap();

    private String formatKey(String str, int i) {
        return str + "_" + i;
    }

    public static BJobManagerService get() {
        return sService;
    }

    @Override // com.gbox.core.system.am.IBJobManagerService
    public int cancel(String str, int i, int i2) {
        return i;
    }

    @Override // com.gbox.core.system.am.IBJobManagerService
    public void cancelAll(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : this.mJobRecords.keySet()) {
            if (str2.startsWith(str + "_")) {
                this.mJobRecords.get(str2);
            }
        }
    }

    @Override // com.gbox.core.system.am.IBJobManagerService
    public JobRecord queryJobRecord(String str, int i, int i2) {
        return this.mJobRecords.get(formatKey(str, i));
    }

    @Override // com.gbox.core.system.am.IBJobManagerService
    public JobInfo schedule(JobInfo jobInfo, int i) throws RemoteException {
        ComponentName service = jobInfo.getService();
        Intent intent = new Intent();
        intent.setComponent(service);
        ResolveInfo resolveService = BPackageManagerService.get().resolveService(intent, 128, null, i);
        if (resolveService == null) {
            return jobInfo;
        }
        ServiceInfo serviceInfo = resolveService.serviceInfo;
        ProcessRecord findProcessRecord = GProcessManagerService.get().findProcessRecord(serviceInfo.packageName, serviceInfo.processName, i);
        ProcessRecord processRecord = findProcessRecord;
        if (findProcessRecord == null) {
            processRecord = GProcessManagerService.get().startProcessLocked(serviceInfo.packageName, serviceInfo.processName, i, -1, Binder.getCallingPid());
            if (processRecord == null) {
                throw new RuntimeException("Unable to create Process " + serviceInfo.processName);
            }
        }
        return scheduleJob(processRecord, jobInfo, serviceInfo);
    }

    public JobInfo scheduleJob(ProcessRecord processRecord, JobInfo jobInfo, ServiceInfo serviceInfo) {
        JobRecord jobRecord = new JobRecord();
        jobRecord.mJobInfo = jobInfo;
        jobRecord.mServiceInfo = serviceInfo;
        this.mJobRecords.put(formatKey(processRecord.processName, jobInfo.getId()), jobRecord);
        BRJobInfo.get(jobInfo)._set_service(new ComponentName(GBoxCore.getHostPkg(), ProxyManifest.getProxyJobService(processRecord.bpid)));
        return jobInfo;
    }

    @Override // com.gbox.core.system.ISystemService
    public void systemReady() {
    }
}
