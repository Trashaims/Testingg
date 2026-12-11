package com.gbox.fake.service;

import android.app.ActivityManager;
import android.os.IBinder;
import black.android.app.BRActivityClient;
import black.android.util.BRSingleton;
import com.gbox.fake.frameworks.BActivityManager;
import com.gbox.fake.hook.ClassInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.utils.compat.TaskDescriptionCompat;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/IActivityClientProxy.class */
public class IActivityClientProxy extends ClassInvocationStub {
    public static final String TAG = "IActivityClientProxy";
    private final Object who;

    @ProxyMethod("activityDestroyed")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityClientProxy$ActivityDestroyed.class */
    public static class ActivityDestroyed extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            BActivityManager.get().onActivityDestroyed((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("activityResumed")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityClientProxy$ActivityResumed.class */
    public static class ActivityResumed extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            BActivityManager.get().onActivityResumed((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("finishActivity")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityClientProxy$FinishActivity.class */
    public static class FinishActivity extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            BActivityManager.get().onFinishActivity((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setTaskDescription")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityClientProxy$SetTaskDescription.class */
    public static class SetTaskDescription extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            objArr[1] = TaskDescriptionCompat.fix((ActivityManager.TaskDescription) objArr[1]);
            return method.invoke(obj, objArr);
        }
    }

    public IActivityClientProxy(Object obj) {
        this.who = obj;
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    public Object getProxyInvocation() {
        return super.getProxyInvocation();
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        Object obj = this.who;
        return obj != null ? obj : BRSingleton.get(BRActivityClient.get(BRActivityClient.get().getInstance()).INTERFACE_SINGLETON()).get();
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        BRSingleton.get(BRActivityClient.get(BRActivityClient.get().getInstance()).INTERFACE_SINGLETON())._set_mInstance(obj2);
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    public void onlyProxy(boolean z) {
        super.onlyProxy(z);
    }
}
