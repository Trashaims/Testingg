package com.gbox.fake.service.context.providers;

import android.os.IInterface;
import black.android.content.BRAttributionSource;
import com.gbox.app.GActivityThread;
import com.gbox.fake.hook.ClassInvocationStub;
import com.gbox.utils.compat.ContextCompat;
import java.lang.reflect.Method;
import java.util.Objects;
/* loaded from: classes.jar:com/gbox/fake/service/context/providers/ContentProviderStub.class */
public class ContentProviderStub extends ClassInvocationStub implements BContentProvider {
    public static final String TAG = "ContentProviderStub";
    private String mAppPkg;
    private IInterface mBase;

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return this.mBase;
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if ("asBinder".equals(method.getName())) {
            return method.invoke(this.mBase, objArr);
        }
        if (objArr != null && objArr.length > 0) {
            Object obj2 = objArr[0];
            if (obj2 instanceof String) {
                objArr[0] = this.mAppPkg;
            } else if (obj2.getClass().getName().equals(BRAttributionSource.getRealClass().getName())) {
                ContextCompat.fixAttributionSourceState(obj2, GActivityThread.getBUid());
            }
        }
        try {
            return method.invoke(this.mBase, objArr);
        } catch (Throwable th) {
            throw ((Throwable) Objects.requireNonNull(th.getCause()));
        }
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gbox.fake.hook.ClassInvocationStub
    public void onBindMethod() {
    }

    @Override // com.gbox.fake.service.context.providers.BContentProvider
    public IInterface wrapper(IInterface iInterface, String str) {
        this.mBase = iInterface;
        this.mAppPkg = str;
        injectHook();
        return (IInterface) getProxyInvocation();
    }
}
