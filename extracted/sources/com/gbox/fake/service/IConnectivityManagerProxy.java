package com.gbox.fake.service;

import black.android.net.BRIConnectivityManagerStub;
import black.android.os.BRServiceManager;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.ScanClass;
@ScanClass({VpnCommonProxy.class})
/* loaded from: classes.jar:com/gbox/fake/service/IConnectivityManagerProxy.class */
public class IConnectivityManagerProxy extends BinderInvocationStub {
    public static final String TAG = "IConnectivityManagerProxy";

    public IConnectivityManagerProxy() {
        super(BRServiceManager.get().getService("connectivity"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRIConnectivityManagerStub.get().asInterface(BRServiceManager.get().getService("connectivity"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("connectivity");
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
