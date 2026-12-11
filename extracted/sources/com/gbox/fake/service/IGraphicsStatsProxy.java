package com.gbox.fake.service;

import black.android.os.BRServiceManager;
import black.android.view.BRIGraphicsStatsStub;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.utils.MethodParameterUtils;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/IGraphicsStatsProxy.class */
public class IGraphicsStatsProxy extends BinderInvocationStub {

    @ProxyMethod("requestBufferForProcess")
    /* loaded from: classes.jar:com/gbox/fake/service/IGraphicsStatsProxy$RequestBufferForProcess.class */
    public static class RequestBufferForProcess extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    public IGraphicsStatsProxy() {
        super(BRServiceManager.get().getService("graphicsstats"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRIGraphicsStatsStub.get().asInterface(BRServiceManager.get().getService("graphicsstats"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("graphicsstats");
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
