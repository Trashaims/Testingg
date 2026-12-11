package com.gbox.fake.service;

import black.android.hardware.display.BRDisplayManagerGlobal;
import com.gbox.fake.hook.ClassInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.utils.MethodParameterUtils;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/IDisplayManagerProxy.class */
public class IDisplayManagerProxy extends ClassInvocationStub {

    @ProxyMethod("createVirtualDisplay")
    /* loaded from: classes.jar:com/gbox/fake/service/IDisplayManagerProxy$CreateVirtualDisplay.class */
    public static class CreateVirtualDisplay extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public String getMethodName() {
            return "createVirtualDisplay";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRDisplayManagerGlobal.get(BRDisplayManagerGlobal.get().getInstance()).mDm();
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        BRDisplayManagerGlobal.get(BRDisplayManagerGlobal.get().getInstance())._set_mDm(getProxyInvocation());
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return BRDisplayManagerGlobal.get(BRDisplayManagerGlobal.get().getInstance()).mDm() != getProxyInvocation();
    }
}
