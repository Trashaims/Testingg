package com.gbox.fake.frameworks;

import android.app.job.JobInfo;
import android.os.RemoteException;
import com.gbox.app.GActivityThread;
import com.gbox.core.system.ServiceManager;
import com.gbox.core.system.am.IBJobManagerService;
import com.gbox.entity.JobRecord;
/* loaded from: classes.jar:com/gbox/fake/frameworks/BJobManager.class */
public class BJobManager extends BlackManager<IBJobManagerService> {
    private static final BJobManager sJobManager = new BJobManager();

    public static BJobManager get() {
        return sJobManager;
    }

    public int cancel(String str, int i) {
        try {
            return getService().cancel(str, i, GActivityThread.getUserId());
        } catch (RemoteException e) {
            e.printStackTrace();
            return -1;
        }
    }

    public void cancelAll(String str) {
        try {
            getService().cancelAll(str, GActivityThread.getUserId());
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.gbox.fake.frameworks.BlackManager
    protected String getServiceName() {
        return ServiceManager.JOB_MANAGER;
    }

    public JobRecord queryJobRecord(String str, int i) {
        try {
            return getService().queryJobRecord(str, i, GActivityThread.getUserId());
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    public JobInfo schedule(JobInfo jobInfo) {
        try {
            return getService().schedule(jobInfo, GActivityThread.getUserId());
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }
}
