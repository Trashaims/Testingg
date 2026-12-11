package com.gbox.fake.service;

import android.os.IInterface;
import black.android.os.BRServiceManager;
import black.android.view.BRIWindowManagerStub;
import black.android.view.BRWindowManagerGlobal;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/IWindowManagerProxy.class */
public class IWindowManagerProxy extends BinderInvocationStub {
    public static final String TAG = "WindowManagerStub";

    @ProxyMethod("openSession")
    /* loaded from: classes.jar:com/gbox/fake/service/IWindowManagerProxy$OpenSession.class */
    public static class OpenSession extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            IWindowSessionProxy iWindowSessionProxy = new IWindowSessionProxy((IInterface) method.invoke(obj, objArr));
            iWindowSessionProxy.injectHook();
            return iWindowSessionProxy.getProxyInvocation();
        }
    }

    public IWindowManagerProxy() {
        super(BRServiceManager.get().getService("window"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRIWindowManagerStub.get().asInterface(BRServiceManager.get().getService("window"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("window");
        BRWindowManagerGlobal.get()._set_sWindowManagerService(null);
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
