package com.gbox.app.dispatcher;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.res.Configuration;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.entity.JobRecord;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.jar:com/gbox/app/dispatcher/AppJobServiceDispatcher.class */
public class AppJobServiceDispatcher {
    private static final AppJobServiceDispatcher sServiceDispatcher = new AppJobServiceDispatcher();
    private final Map<Integer, JobRecord> mJobRecords = new HashMap();

    public static AppJobServiceDispatcher get() {
        return sServiceDispatcher;
    }

    JobService getJobService(int i) {
        synchronized (this.mJobRecords) {
            JobRecord jobRecord = this.mJobRecords.get(Integer.valueOf(i));
            if (jobRecord != null && jobRecord.mJobService != null) {
                return jobRecord.mJobService;
            }
            JobRecord queryJobRecord = GBoxCore.getBJobManager().queryJobRecord(GActivityThread.getAppProcessName(), i);
            queryJobRecord.mJobService = GActivityThread.currentActivityThread().createJobService(queryJobRecord.mServiceInfo);
            if (queryJobRecord.mJobService == null) {
                return null;
            }
            this.mJobRecords.put(Integer.valueOf(i), queryJobRecord);
            return queryJobRecord.mJobService;
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        for (JobRecord jobRecord : this.mJobRecords.values()) {
            if (jobRecord.mJobService != null) {
                jobRecord.mJobService.onConfigurationChanged(configuration);
            }
        }
    }

    public void onDestroy() {
    }

    public void onLowMemory() {
        for (JobRecord jobRecord : this.mJobRecords.values()) {
            if (jobRecord.mJobService != null) {
                jobRecord.mJobService.onLowMemory();
            }
        }
    }

    public boolean onStartJob(JobParameters jobParameters) {
        try {
            JobService jobService = getJobService(jobParameters.getJobId());
            if (jobService == null) {
                return false;
            }
            return jobService.onStartJob(jobParameters);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean onStopJob(JobParameters jobParameters) {
        JobService jobService = getJobService(jobParameters.getJobId());
        if (jobService == null) {
            return false;
        }
        boolean onStopJob = jobService.onStopJob(jobParameters);
        jobService.onDestroy();
        synchronized (this.mJobRecords) {
            this.mJobRecords.remove(Integer.valueOf(jobParameters.getJobId()));
        }
        return onStopJob;
    }

    public void onTrimMemory(int i) {
        for (JobRecord jobRecord : this.mJobRecords.values()) {
            if (jobRecord.mJobService != null) {
                jobRecord.mJobService.onTrimMemory(i);
            }
        }
    }
}
