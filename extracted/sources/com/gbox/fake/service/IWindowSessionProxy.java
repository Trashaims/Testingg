package com.gbox.fake.service;

import android.os.IInterface;
import android.view.WindowManager;
import com.gbox.GBoxCore;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/IWindowSessionProxy.class */
public class IWindowSessionProxy extends BinderInvocationStub {
    public static final String TAG = "WindowSessionStub";
    private final IInterface mSession;

    @ProxyMethod("addToDisplay")
    /* loaded from: classes.jar:com/gbox/fake/service/IWindowSessionProxy$AddToDisplay.class */
    public static class AddToDisplay extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            for (Object obj2 : objArr) {
                if (obj2 != null && (obj2 instanceof WindowManager.LayoutParams)) {
                    ((WindowManager.LayoutParams) obj2).packageName = GBoxCore.getHostPkg();
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("addToDisplayAsUser")
    /* loaded from: classes.jar:com/gbox/fake/service/IWindowSessionProxy$AddToDisplayAsUser.class */
    public static class AddToDisplayAsUser extends AddToDisplay {
    }

    public IWindowSessionProxy(IInterface iInterface) {
        super(iInterface.asBinder());
        this.mSession = iInterface;
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    public Object getProxyInvocation() {
        return super.getProxyInvocation();
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return this.mSession;
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
