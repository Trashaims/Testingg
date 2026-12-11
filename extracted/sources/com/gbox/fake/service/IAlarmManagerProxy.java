package com.gbox.fake.service;

import androidx.core.app.NotificationCompat;
import black.android.app.BRIAlarmManagerStub;
import black.android.os.BRServiceManager;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/IAlarmManagerProxy.class */
public class IAlarmManagerProxy extends BinderInvocationStub {

    @ProxyMethod("set")
    /* loaded from: classes.jar:com/gbox/fake/service/IAlarmManagerProxy$Set.class */
    public static class Set extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    public IAlarmManagerProxy() {
        super(BRServiceManager.get().getService(NotificationCompat.CATEGORY_ALARM));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRIAlarmManagerStub.get().asInterface(BRServiceManager.get().getService(NotificationCompat.CATEGORY_ALARM));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService(NotificationCompat.CATEGORY_ALARM);
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
