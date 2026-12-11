package com.gbox.fake.service.context;

import black.android.content.BRIContentServiceStub;
import black.android.os.BRServiceManager;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/context/ContentServiceProxy.class */
public class ContentServiceProxy extends BinderInvocationStub {

    @ProxyMethod("notifyChange")
    /* loaded from: classes.jar:com/gbox/fake/service/context/ContentServiceProxy$NotifyChange.class */
    public static class NotifyChange extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    @ProxyMethod("registerContentObserver")
    /* loaded from: classes.jar:com/gbox/fake/service/context/ContentServiceProxy$RegisterContentObserver.class */
    public static class RegisterContentObserver extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    public ContentServiceProxy() {
        super(BRServiceManager.get().getService("content"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRIContentServiceStub.get().asInterface(BRServiceManager.get().getService("content"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("content");
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
