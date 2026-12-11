package com.gbox.fake.service;

import black.android.content.pm.BRUserInfo;
import black.android.os.BRIUserManagerStub;
import black.android.os.BRServiceManager;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import java.util.ArrayList;
/* loaded from: classes.jar:com/gbox/fake/service/IUserManagerProxy.class */
public class IUserManagerProxy extends BinderInvocationStub {

    @ProxyMethod("getApplicationRestrictions")
    /* loaded from: classes.jar:com/gbox/fake/service/IUserManagerProxy$GetApplicationRestrictions.class */
    public static class GetApplicationRestrictions extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            objArr[0] = GBoxCore.getHostPkg();
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getProfileParent")
    /* loaded from: classes.jar:com/gbox/fake/service/IUserManagerProxy$GetProfileParent.class */
    public static class GetProfileParent extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return BRUserInfo.get()._new(GActivityThread.getUserId(), "GBox", BRUserInfo.get().FLAG_PRIMARY().intValue());
        }
    }

    @ProxyMethod("getUsers")
    /* loaded from: classes.jar:com/gbox/fake/service/IUserManagerProxy$getUsers.class */
    public static class getUsers extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return new ArrayList();
        }
    }

    public IUserManagerProxy() {
        super(BRServiceManager.get().getService("user"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRIUserManagerStub.get().asInterface(BRServiceManager.get().getService("user"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("user");
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
