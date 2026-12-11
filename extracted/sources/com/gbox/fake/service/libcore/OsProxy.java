package com.gbox.fake.service.libcore;

import black.libcore.io.BRLibcore;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.core.IOCore;
import com.gbox.fake.hook.ClassInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.utils.Reflector;
import java.lang.reflect.Method;
import java.util.Objects;
/* loaded from: classes.jar:com/gbox/fake/service/libcore/OsProxy.class */
public class OsProxy extends ClassInvocationStub {
    public static final String TAG = "OsProxy";
    private final Object mBase = BRLibcore.get().os();

    @ProxyMethod("getuid")
    /* loaded from: classes.jar:com/gbox/fake/service/libcore/OsProxy$getuid.class */
    public static class getuid extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return Integer.valueOf(OsProxy.getFakeUid(((Integer) method.invoke(obj, objArr)).intValue()));
        }
    }

    @ProxyMethod("stat")
    /* loaded from: classes.jar:com/gbox/fake/service/libcore/OsProxy$stat.class */
    public static class stat extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                Object invoke = method.invoke(obj, objArr);
                Reflector.with(invoke).field("st_uid").set(Integer.valueOf(OsProxy.getFakeUid(-1)));
                return invoke;
            } catch (Throwable th) {
                throw ((Throwable) Objects.requireNonNull(th.getCause()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getFakeUid(int i) {
        return (i <= 0 || i > 10000) ? (GActivityThread.isThreadInit() && GActivityThread.currentActivityThread().isInit()) ? GActivityThread.getBAppId() : GBoxCore.getHostUid() : i;
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return this.mBase;
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        BRLibcore.get()._set_os(obj2);
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (objArr != null) {
            for (int i = 0; i < objArr.length; i++) {
                Object obj2 = objArr[i];
                if (obj2 != null && (obj2 instanceof String) && ((String) obj2).startsWith("/")) {
                    objArr[i] = IOCore.get().redirectPath((String) objArr[i]);
                }
            }
        }
        return super.invoke(obj, method, objArr);
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return BRLibcore.get().os() != getProxyInvocation();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gbox.fake.hook.ClassInvocationStub
    public void onBindMethod() {
    }
}
