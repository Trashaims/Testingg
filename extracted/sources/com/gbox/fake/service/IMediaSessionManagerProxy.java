package com.gbox.fake.service;

import black.android.media.session.BRISessionManagerStub;
import black.android.os.BRServiceManager;
import com.gbox.GBoxCore;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/IMediaSessionManagerProxy.class */
public class IMediaSessionManagerProxy extends BinderInvocationStub {

    @ProxyMethod("createSession")
    /* loaded from: classes.jar:com/gbox/fake/service/IMediaSessionManagerProxy$CreateSession.class */
    public static class CreateSession extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            if (objArr != null && objArr.length > 0 && (objArr[0] instanceof String)) {
                objArr[0] = GBoxCore.getHostPkg();
            }
            return method.invoke(obj, objArr);
        }
    }

    public IMediaSessionManagerProxy() {
        super(BRServiceManager.get().getService("media_session"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRISessionManagerStub.get().asInterface(BRServiceManager.get().getService("media_session"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("media_session");
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
