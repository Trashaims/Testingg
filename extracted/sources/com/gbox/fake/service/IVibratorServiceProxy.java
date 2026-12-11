package com.gbox.fake.service;

import android.os.IBinder;
import black.android.os.BRIVibratorManagerServiceStub;
import black.android.os.BRServiceManager;
import black.com.android.internal.os.BRIVibratorServiceStub;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.utils.MethodParameterUtils;
import com.gbox.utils.compat.BuildCompat;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/IVibratorServiceProxy.class */
public class IVibratorServiceProxy extends BinderInvocationStub {
    private static final String NAME;

    static {
        if (BuildCompat.isS()) {
            NAME = "vibrator_manager";
        } else {
            NAME = "vibrator";
        }
    }

    public IVibratorServiceProxy() {
        super(BRServiceManager.get().getService(NAME));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        IBinder service = BRServiceManager.get().getService(NAME);
        return BuildCompat.isS() ? BRIVibratorManagerServiceStub.get().asInterface(service) : BRIVibratorServiceStub.get().asInterface(service);
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService(NAME);
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        MethodParameterUtils.replaceFirstUid(objArr);
        MethodParameterUtils.replaceFirstAppPkg(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
