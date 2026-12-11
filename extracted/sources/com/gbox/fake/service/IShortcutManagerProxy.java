package com.gbox.fake.service;

import android.content.Intent;
import black.android.content.pm.BRIShortcutServiceStub;
import black.android.os.BRServiceManager;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.fake.service.base.PkgMethodProxy;
import com.gbox.utils.MethodParameterUtils;
import com.gbox.utils.compat.ParceledListSliceCompat;
import java.lang.reflect.Method;
import java.util.ArrayList;
/* loaded from: classes.jar:com/gbox/fake/service/IShortcutManagerProxy.class */
public class IShortcutManagerProxy extends BinderInvocationStub {

    @ProxyMethod("addDynamicShortcuts")
    /* loaded from: classes.jar:com/gbox/fake/service/IShortcutManagerProxy$AddDynamicShortcuts.class */
    public static class AddDynamicShortcuts extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return true;
        }
    }

    @ProxyMethod("createShortcutResultIntent")
    /* loaded from: classes.jar:com/gbox/fake/service/IShortcutManagerProxy$CreateShortcutResultIntent.class */
    public static class CreateShortcutResultIntent extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return new Intent();
        }
    }

    @ProxyMethod("requestPinShortcut")
    /* loaded from: classes.jar:com/gbox/fake/service/IShortcutManagerProxy$RequestPinShortcut.class */
    public static class RequestPinShortcut extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return true;
        }
    }

    @ProxyMethod("setDynamicShortcuts")
    /* loaded from: classes.jar:com/gbox/fake/service/IShortcutManagerProxy$SetDynamicShortcuts.class */
    public static class SetDynamicShortcuts extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return true;
        }
    }

    @ProxyMethod("pushDynamicShortcut")
    /* loaded from: classes.jar:com/gbox/fake/service/IShortcutManagerProxy$pushDynamicShortcut.class */
    public static class pushDynamicShortcut extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    public IShortcutManagerProxy() {
        super(BRServiceManager.get().getService("shortcut"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRIShortcutServiceStub.get().asInterface(BRServiceManager.get().getService("shortcut"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("shortcut");
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        MethodParameterUtils.replaceAllAppPkg(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gbox.fake.hook.BinderInvocationStub, com.gbox.fake.hook.ClassInvocationStub
    public void onBindMethod() {
        super.onBindMethod();
        addMethodHook(new PkgMethodProxy("getShortcuts"));
        addMethodHook(new PkgMethodProxy("disableShortcuts"));
        addMethodHook(new PkgMethodProxy("enableShortcuts"));
        addMethodHook(new PkgMethodProxy("getRemainingCallCount"));
        addMethodHook(new PkgMethodProxy("getRateLimitResetTime"));
        addMethodHook(new PkgMethodProxy("getIconMaxDimensions"));
        addMethodHook(new PkgMethodProxy("getMaxShortcutCountPerActivity"));
        addMethodHook(new PkgMethodProxy("reportShortcutUsed"));
        addMethodHook(new PkgMethodProxy("onApplicationActive"));
        addMethodHook(new PkgMethodProxy("hasShortcutHostPermission"));
        addMethodHook(new PkgMethodProxy("removeAllDynamicShortcuts"));
        addMethodHook(new PkgMethodProxy("removeDynamicShortcuts"));
        addMethodHook(new PkgMethodProxy("removeLongLivedShortcuts"));
        addMethodHook(new PkgMethodProxy(this, "getManifestShortcuts") { // from class: com.gbox.fake.service.IShortcutManagerProxy.1
            final IShortcutManagerProxy this$0;

            {
                this.this$0 = this;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.gbox.fake.service.base.PkgMethodProxy, com.gbox.fake.hook.MethodHook
            public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
                return ParceledListSliceCompat.create(new ArrayList());
            }
        });
    }
}
