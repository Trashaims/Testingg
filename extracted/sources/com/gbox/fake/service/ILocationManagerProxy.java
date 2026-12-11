package com.gbox.fake.service;

import android.os.IInterface;
import black.android.location.BRILocationManagerStub;
import black.android.location.provider.BRProviderProperties;
import black.android.os.BRServiceManager;
import com.gbox.app.GActivityThread;
import com.gbox.fake.frameworks.BLocationManager;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.utils.MethodParameterUtils;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Objects;
/* loaded from: classes.jar:com/gbox/fake/service/ILocationManagerProxy.class */
public class ILocationManagerProxy extends BinderInvocationStub {
    public static final String TAG = "ILocationManagerProxy";

    @ProxyMethod("getAllProviders")
    /* loaded from: classes.jar:com/gbox/fake/service/ILocationManagerProxy$GetAllProviders.class */
    public static class GetAllProviders extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return Arrays.asList("gps", "network");
        }
    }

    @ProxyMethod("getBestProvider")
    /* loaded from: classes.jar:com/gbox/fake/service/ILocationManagerProxy$GetBestProvider.class */
    public static class GetBestProvider extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return BLocationManager.isFakeLocationEnable() ? "gps" : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getLastKnownLocation")
    /* loaded from: classes.jar:com/gbox/fake/service/ILocationManagerProxy$GetLastKnownLocation.class */
    public static class GetLastKnownLocation extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return BLocationManager.isFakeLocationEnable() ? BLocationManager.get().getLocation(GActivityThread.getUserId(), GActivityThread.getAppPackageName()).convert2SystemLocation() : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getLastLocation")
    /* loaded from: classes.jar:com/gbox/fake/service/ILocationManagerProxy$GetLastLocation.class */
    public static class GetLastLocation extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return BLocationManager.isFakeLocationEnable() ? BLocationManager.get().getLocation(GActivityThread.getUserId(), GActivityThread.getAppPackageName()).convert2SystemLocation() : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getProviderProperties")
    /* loaded from: classes.jar:com/gbox/fake/service/ILocationManagerProxy$GetProviderProperties.class */
    public static class GetProviderProperties extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            Object invoke = method.invoke(obj, objArr);
            if (BLocationManager.isFakeLocationEnable()) {
                BRProviderProperties.get(invoke)._set_mHasNetworkRequirement(false);
                if (BLocationManager.get().getCell(GActivityThread.getUserId(), GActivityThread.getAppPackageName()) == null) {
                    BRProviderProperties.get(invoke)._set_mHasCellRequirement(false);
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("registerGnssStatusCallback")
    /* loaded from: classes.jar:com/gbox/fake/service/ILocationManagerProxy$RegisterGnssStatusCallback.class */
    public static class RegisterGnssStatusCallback extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return true;
        }
    }

    @ProxyMethod("removeGpsStatusListener")
    /* loaded from: classes.jar:com/gbox/fake/service/ILocationManagerProxy$RemoveGpsStatusListener.class */
    public static class RemoveGpsStatusListener extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    @ProxyMethod("removeUpdates")
    /* loaded from: classes.jar:com/gbox/fake/service/ILocationManagerProxy$RemoveUpdates.class */
    public static class RemoveUpdates extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2 = objArr[0];
            if (obj2 instanceof IInterface) {
                BLocationManager.get().removeUpdates(((IInterface) obj2).asBinder());
                return 0;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("requestLocationUpdates")
    /* loaded from: classes.jar:com/gbox/fake/service/ILocationManagerProxy$RequestLocationUpdates.class */
    public static class RequestLocationUpdates extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            if (BLocationManager.isFakeLocationEnable()) {
                Object obj2 = objArr[1];
                if (obj2 instanceof IInterface) {
                    BLocationManager.get().requestLocationUpdates(((IInterface) obj2).asBinder());
                    return 0;
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("isProviderEnabledForUser")
    /* loaded from: classes.jar:com/gbox/fake/service/ILocationManagerProxy$isProviderEnabledForUser.class */
    public static class isProviderEnabledForUser extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return Boolean.valueOf(Objects.equals((String) objArr[0], "gps"));
        }
    }

    @ProxyMethod("setExtraLocationControllerPackageEnabled")
    /* loaded from: classes.jar:com/gbox/fake/service/ILocationManagerProxy$setExtraLocationControllerPackageEnabled.class */
    public static class setExtraLocationControllerPackageEnabled extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    public ILocationManagerProxy() {
        super(BRServiceManager.get().getService("location"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRILocationManagerStub.get().asInterface(BRServiceManager.get().getService("location"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("location");
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        MethodParameterUtils.replaceFirstAppPkg(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
