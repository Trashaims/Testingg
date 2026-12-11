package com.gbox.fake.service;

import android.util.Log;
import black.android.os.BRServiceManager;
import black.com.android.internal.telephony.BRITelephonyStub;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.fake.frameworks.BLocationManager;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.utils.Md5Utils;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/ITelephonyManagerProxy.class */
public class ITelephonyManagerProxy extends BinderInvocationStub {
    public static final String TAG = "ITelephonyManagerProxy";

    @ProxyMethod("getAllCellInfo")
    /* loaded from: classes.jar:com/gbox/fake/service/ITelephonyManagerProxy$GetAllCellInfo.class */
    public static class GetAllCellInfo extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            if (BLocationManager.isFakeLocationEnable()) {
                return BLocationManager.get().getAllCell(GActivityThread.getUserId(), GActivityThread.getAppPackageName());
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Throwable th) {
                return null;
            }
        }
    }

    @ProxyMethod("getCellLocation")
    /* loaded from: classes.jar:com/gbox/fake/service/ITelephonyManagerProxy$GetCellLocation.class */
    public static class GetCellLocation extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            Log.d(ITelephonyManagerProxy.TAG, "getCellLocation");
            if (!BLocationManager.isFakeLocationEnable() || BLocationManager.get().getCell(GActivityThread.getUserId(), GActivityThread.getAppPackageName()) == null) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getDeviceId")
    /* loaded from: classes.jar:com/gbox/fake/service/ITelephonyManagerProxy$GetDeviceId.class */
    public static class GetDeviceId extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return Md5Utils.md5(GBoxCore.getHostPkg());
        }
    }

    @ProxyMethod("getDeviceIdWithFeature")
    /* loaded from: classes.jar:com/gbox/fake/service/ITelephonyManagerProxy$GetDeviceIdWithFeature.class */
    public static class GetDeviceIdWithFeature extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return Md5Utils.md5(GBoxCore.getHostPkg());
        }
    }

    @ProxyMethod("getMeidForSlot")
    /* loaded from: classes.jar:com/gbox/fake/service/ITelephonyManagerProxy$GetMeidForSlot.class */
    public static class GetMeidForSlot extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return Md5Utils.md5(GBoxCore.getHostPkg());
        }
    }

    @ProxyMethod("getNeighboringCellInfo")
    /* loaded from: classes.jar:com/gbox/fake/service/ITelephonyManagerProxy$GetNeighboringCellInfo.class */
    public static class GetNeighboringCellInfo extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            Log.d(ITelephonyManagerProxy.TAG, "getNeighboringCellInfo");
            if (BLocationManager.isFakeLocationEnable()) {
                BLocationManager.get().getNeighboringCell(GActivityThread.getUserId(), GActivityThread.getAppPackageName());
                return null;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getNetworkOperator")
    /* loaded from: classes.jar:com/gbox/fake/service/ITelephonyManagerProxy$GetNetworkOperator.class */
    public static class GetNetworkOperator extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            Log.d(ITelephonyManagerProxy.TAG, "getNetworkOperator");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getNetworkTypeForSubscriber")
    /* loaded from: classes.jar:com/gbox/fake/service/ITelephonyManagerProxy$GetNetworkTypeForSubscriber.class */
    public static class GetNetworkTypeForSubscriber extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return method.invoke(obj, objArr);
            } catch (Throwable th) {
                return 0;
            }
        }
    }

    @ProxyMethod("getSubscriberId")
    /* loaded from: classes.jar:com/gbox/fake/service/ITelephonyManagerProxy$GetSubscriberId.class */
    public static class GetSubscriberId extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return Md5Utils.md5(GBoxCore.getHostPkg());
        }
    }

    @ProxyMethod("isUserDataEnabled")
    /* loaded from: classes.jar:com/gbox/fake/service/ITelephonyManagerProxy$IsUserDataEnabled.class */
    public static class IsUserDataEnabled extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return true;
        }
    }

    @ProxyMethod("getImeiForSlot")
    /* loaded from: classes.jar:com/gbox/fake/service/ITelephonyManagerProxy$getImeiForSlot.class */
    public static class getImeiForSlot extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return Md5Utils.md5(GBoxCore.getHostPkg());
        }
    }

    @ProxyMethod("getLine1NumberForDisplay")
    /* loaded from: classes.jar:com/gbox/fake/service/ITelephonyManagerProxy$getLine1NumberForDisplay.class */
    public static class getLine1NumberForDisplay extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return null;
        }
    }

    public ITelephonyManagerProxy() {
        super(BRServiceManager.get().getService("phone"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRITelephonyStub.get().asInterface(BRServiceManager.get().getService("phone"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("phone");
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
