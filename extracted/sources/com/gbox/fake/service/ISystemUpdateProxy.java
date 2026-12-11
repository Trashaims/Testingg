package com.gbox.fake.service;

import black.android.os.BRServiceManager;
import black.android.view.BRIAutoFillManagerStub;
import com.gbox.fake.hook.BinderInvocationStub;
/* loaded from: classes.jar:com/gbox/fake/service/ISystemUpdateProxy.class */
public class ISystemUpdateProxy extends BinderInvocationStub {
    public ISystemUpdateProxy() {
        super(BRServiceManager.get().getService("system_update"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRIAutoFillManagerStub.get().asInterface(BRServiceManager.get().getService("system_update"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("system_update");
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
