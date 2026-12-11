package com.gbox.fake.service;

import android.app.ActivityManager;
import black.android.app.BRActivityTaskManager;
import black.android.app.BRIActivityTaskManagerStub;
import black.android.os.BRServiceManager;
import black.android.util.BRSingleton;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.fake.hook.ScanClass;
import com.gbox.utils.compat.TaskDescriptionCompat;
import java.lang.reflect.Method;
@ScanClass({ActivityManagerCommonProxy.class})
/* loaded from: classes.jar:com/gbox/fake/service/IActivityTaskManagerProxy.class */
public class IActivityTaskManagerProxy extends BinderInvocationStub {
    public static final String TAG = "ActivityTaskManager";

    @ProxyMethod("setTaskDescription")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityTaskManagerProxy$SetTaskDescription.class */
    public static class SetTaskDescription extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            objArr[1] = TaskDescriptionCompat.fix((ActivityManager.TaskDescription) objArr[1]);
            return method.invoke(obj, objArr);
        }
    }

    public IActivityTaskManagerProxy() {
        super(BRServiceManager.get().getService("activity_task"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRIActivityTaskManagerStub.get().asInterface(BRServiceManager.get().getService("activity_task"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("activity_task");
        BRActivityTaskManager.get().getService();
        BRSingleton.get(BRActivityTaskManager.get().IActivityTaskManagerSingleton())._set_mInstance(BRIActivityTaskManagerStub.get().asInterface(this));
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
