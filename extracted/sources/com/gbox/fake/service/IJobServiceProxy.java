package com.gbox.fake.service;

import android.app.job.JobInfo;
import black.android.app.job.BRIJobSchedulerStub;
import black.android.os.BRServiceManager;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/IJobServiceProxy.class */
public class IJobServiceProxy extends BinderInvocationStub {
    public static final String TAG = "JobServiceStub";

    @ProxyMethod("cancel")
    /* loaded from: classes.jar:com/gbox/fake/service/IJobServiceProxy$Cancel.class */
    public static class Cancel extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            objArr[0] = Integer.valueOf(GBoxCore.getBJobManager().cancel(GActivityThread.getAppConfig().processName, ((Integer) objArr[0]).intValue()));
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("cancelAll")
    /* loaded from: classes.jar:com/gbox/fake/service/IJobServiceProxy$CancelAll.class */
    public static class CancelAll extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            GBoxCore.getBJobManager().cancelAll(GActivityThread.getAppConfig().processName);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("enqueue")
    /* loaded from: classes.jar:com/gbox/fake/service/IJobServiceProxy$Enqueue.class */
    public static class Enqueue extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            objArr[0] = GBoxCore.getBJobManager().schedule((JobInfo) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("schedule")
    /* loaded from: classes.jar:com/gbox/fake/service/IJobServiceProxy$Schedule.class */
    public static class Schedule extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            objArr[0] = GBoxCore.getBJobManager().schedule((JobInfo) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    public IJobServiceProxy() {
        super(BRServiceManager.get().getService("jobscheduler"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRIJobSchedulerStub.get().asInterface(BRServiceManager.get().getService("jobscheduler"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("jobscheduler");
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
