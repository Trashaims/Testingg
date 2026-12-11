package com.gbox.fake.service;

import android.content.ComponentName;
import black.android.app.admin.BRIDevicePolicyManagerStub;
import black.android.os.BRServiceManager;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.utils.MethodParameterUtils;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/IDevicePolicyManagerProxy.class */
public class IDevicePolicyManagerProxy extends BinderInvocationStub {

    @ProxyMethod("getDeviceOwnerComponent")
    /* loaded from: classes.jar:com/gbox/fake/service/IDevicePolicyManagerProxy$GetDeviceOwnerComponent.class */
    public static class GetDeviceOwnerComponent extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return new ComponentName("", "");
        }
    }

    @ProxyMethod("getStorageEncryptionStatus")
    /* loaded from: classes.jar:com/gbox/fake/service/IDevicePolicyManagerProxy$GetStorageEncryptionStatus.class */
    public static class GetStorageEncryptionStatus extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getDeviceOwnerName")
    /* loaded from: classes.jar:com/gbox/fake/service/IDevicePolicyManagerProxy$getDeviceOwnerName.class */
    public static class getDeviceOwnerName extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return "GBox";
        }
    }

    @ProxyMethod("getProfileOwnerName")
    /* loaded from: classes.jar:com/gbox/fake/service/IDevicePolicyManagerProxy$getProfileOwnerName.class */
    public static class getProfileOwnerName extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return "GBox";
        }
    }

    @ProxyMethod("isDeviceProvisioned")
    /* loaded from: classes.jar:com/gbox/fake/service/IDevicePolicyManagerProxy$isDeviceProvisioned.class */
    public static class isDeviceProvisioned extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return true;
        }
    }

    public IDevicePolicyManagerProxy() {
        super(BRServiceManager.get().getService("device_policy"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRIDevicePolicyManagerStub.get().asInterface(BRServiceManager.get().getService("device_policy"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("device_policy");
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
