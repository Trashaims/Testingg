package com.gbox.fake.service;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import black.android.app.BRActivityThread;
import black.android.app.BRContextImpl;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.core.env.AppSystemEnv;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.fake.service.base.PkgMethodProxy;
import com.gbox.fake.service.base.ValueMethodProxy;
import com.gbox.utils.MethodParameterUtils;
import com.gbox.utils.Reflector;
import com.gbox.utils.Slog;
import com.gbox.utils.compat.BuildCompat;
import com.gbox.utils.compat.ParceledListSliceCompat;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy.class */
public class IPackageManagerProxy extends BinderInvocationStub {
    public static final String TAG = "PackageManagerProxy";

    @ProxyMethod("canRequestPackageInstalls")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$CanRequestPackageInstalls.class */
    public static class CanRequestPackageInstalls extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getActivityInfo")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$GetActivityInfo.class */
    public static class GetActivityInfo extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            ComponentName componentName = (ComponentName) objArr[0];
            ActivityInfo activityInfo = GBoxCore.getBPackageManager().getActivityInfo(componentName, IPackageManagerProxy.getFlags(objArr[1]), GActivityThread.getUserId());
            if (activityInfo != null) {
                return activityInfo;
            }
            if (AppSystemEnv.isOpenPackage(componentName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getApplicationInfo")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$GetApplicationInfo.class */
    public static class GetApplicationInfo extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            String str = (String) objArr[0];
            ApplicationInfo applicationInfo = GBoxCore.getBPackageManager().getApplicationInfo(str, IPackageManagerProxy.getFlags(objArr[1]), GActivityThread.getUserId());
            if (applicationInfo != null) {
                return applicationInfo;
            }
            if (AppSystemEnv.isOpenPackage(str)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getComponentEnabledSetting")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$GetComponentEnabledSetting.class */
    public static class GetComponentEnabledSetting extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    @ProxyMethod("getInstalledApplications")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$GetInstalledApplications.class */
    public static class GetInstalledApplications extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return ParceledListSliceCompat.create(GBoxCore.getBPackageManager().getInstalledApplications(IPackageManagerProxy.getFlags(objArr[0]), GActivityThread.getUserId()));
        }
    }

    @ProxyMethod("getInstalledPackages")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$GetInstalledPackages.class */
    public static class GetInstalledPackages extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return ParceledListSliceCompat.create(GBoxCore.getBPackageManager().getInstalledPackages(IPackageManagerProxy.getFlags(objArr[0]), GActivityThread.getUserId()));
        }
    }

    @ProxyMethod("getInstallerPackageName")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$GetInstallerPackageName.class */
    public static class GetInstallerPackageName extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return "com.android.vending";
        }
    }

    @ProxyMethod("getPackageInfo")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$GetPackageInfo.class */
    public static class GetPackageInfo extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            String str = (String) objArr[0];
            PackageInfo packageInfo = GBoxCore.getBPackageManager().getPackageInfo(str, IPackageManagerProxy.getFlags(objArr[1]), GActivityThread.getUserId());
            if (packageInfo != null) {
                return packageInfo;
            }
            if (AppSystemEnv.isOpenPackage(str)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getPackageUid")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$GetPackageUid.class */
    public static class GetPackageUid extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getPackagesForUid")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$GetPackagesForUid.class */
    public static class GetPackagesForUid extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            int intValue = ((Integer) objArr[0]).intValue();
            int i = intValue;
            if (intValue == GBoxCore.getHostUid()) {
                Integer valueOf = Integer.valueOf(GActivityThread.getBUid());
                objArr[0] = valueOf;
                i = valueOf.intValue();
            }
            String[] packagesForUid = GBoxCore.getBPackageManager().getPackagesForUid(i);
            Slog.d(IPackageManagerProxy.TAG, objArr[0] + " , " + GActivityThread.getAppProcessName() + " GetPackagesForUid: " + Arrays.toString(packagesForUid));
            return packagesForUid;
        }
    }

    @ProxyMethod("getProviderInfo")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$GetProviderInfo.class */
    public static class GetProviderInfo extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            ComponentName componentName = (ComponentName) objArr[0];
            ProviderInfo providerInfo = GBoxCore.getBPackageManager().getProviderInfo(componentName, IPackageManagerProxy.getFlags(objArr[1]), GActivityThread.getUserId());
            if (providerInfo != null) {
                return providerInfo;
            }
            if (AppSystemEnv.isOpenPackage(componentName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getReceiverInfo")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$GetReceiverInfo.class */
    public static class GetReceiverInfo extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            ComponentName componentName = (ComponentName) objArr[0];
            ActivityInfo receiverInfo = GBoxCore.getBPackageManager().getReceiverInfo(componentName, IPackageManagerProxy.getFlags(objArr[1]), GActivityThread.getUserId());
            if (receiverInfo != null) {
                return receiverInfo;
            }
            if (AppSystemEnv.isOpenPackage(componentName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getServiceInfo")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$GetServiceInfo.class */
    public static class GetServiceInfo extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            ComponentName componentName = (ComponentName) objArr[0];
            ServiceInfo serviceInfo = GBoxCore.getBPackageManager().getServiceInfo(componentName, IPackageManagerProxy.getFlags(objArr[1]), GActivityThread.getUserId());
            if (serviceInfo != null) {
                return serviceInfo;
            }
            if (AppSystemEnv.isOpenPackage(componentName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getSharedLibraries")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$GetSharedLibraries.class */
    public static class GetSharedLibraries extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return ParceledListSliceCompat.create(new ArrayList());
        }
    }

    @ProxyMethod("queryIntentReceivers")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$QueryBroadcastReceivers.class */
    public static class QueryBroadcastReceivers extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            List<ResolveInfo> queryBroadcastReceivers = GBoxCore.getBPackageManager().queryBroadcastReceivers((Intent) MethodParameterUtils.getFirstParam(objArr, Intent.class), ((Integer) MethodParameterUtils.getFirstParam(objArr, Integer.class)).intValue(), (String) MethodParameterUtils.getFirstParam(objArr, String.class), GActivityThread.getUserId());
            Slog.d(IPackageManagerProxy.TAG, "queryIntentReceivers: " + queryBroadcastReceivers);
            Object obj2 = queryBroadcastReceivers;
            if (BuildCompat.isN()) {
                obj2 = ParceledListSliceCompat.create(queryBroadcastReceivers);
            }
            return obj2;
        }
    }

    @ProxyMethod("queryContentProviders")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$QueryContentProviders.class */
    public static class QueryContentProviders extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return ParceledListSliceCompat.create(GBoxCore.getBPackageManager().queryContentProviders(GActivityThread.getAppProcessName(), GActivityThread.getBUid(), IPackageManagerProxy.getFlags(objArr[2]), GActivityThread.getUserId()));
        }
    }

    @ProxyMethod("queryIntentActivities")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$QueryIntentActivities.class */
    public static class QueryIntentActivities extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            Intent intent = (Intent) objArr[0];
            String str = (String) objArr[1];
            return ParceledListSliceCompat.create(GBoxCore.getBPackageManager().queryIntentActivities(intent, IPackageManagerProxy.getFlags(objArr[2]), str, GActivityThread.getUserId()));
        }
    }

    @ProxyMethod("resolveContentProvider")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$ResolveContentProvider.class */
    public static class ResolveContentProvider extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            ProviderInfo resolveContentProvider = GBoxCore.getBPackageManager().resolveContentProvider((String) objArr[0], IPackageManagerProxy.getFlags(objArr[1]), GActivityThread.getUserId());
            return resolveContentProvider == null ? method.invoke(obj, objArr) : resolveContentProvider;
        }
    }

    @ProxyMethod("resolveIntent")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$ResolveIntent.class */
    public static class ResolveIntent extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            ResolveInfo resolveIntent = GBoxCore.getBPackageManager().resolveIntent((Intent) objArr[0], (String) objArr[1], IPackageManagerProxy.getFlags(objArr[2]), GActivityThread.getUserId());
            return resolveIntent != null ? resolveIntent : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("resolveService")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$ResolveService.class */
    public static class ResolveService extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            ResolveInfo resolveService = GBoxCore.getBPackageManager().resolveService((Intent) objArr[0], IPackageManagerProxy.getFlags(objArr[2]), (String) objArr[1], GActivityThread.getUserId());
            return resolveService != null ? resolveService : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setComponentEnabledSetting")
    /* loaded from: classes.jar:com/gbox/fake/service/IPackageManagerProxy$SetComponentEnabledSetting.class */
    public static class SetComponentEnabledSetting extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    public IPackageManagerProxy() {
        super(BRActivityThread.get().sPackageManager().asBinder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getFlags(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        return 0;
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRActivityThread.get().sPackageManager();
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        BRActivityThread.get()._set_sPackageManager(obj2);
        replaceSystemService("package");
        PackageManager mPackageManager = BRContextImpl.get(BRActivityThread.get(GBoxCore.mainThread()).getSystemContext()).mPackageManager();
        if (mPackageManager != null) {
            try {
                Reflector.on("android.app.ApplicationPackageManager").field("mPM").set(mPackageManager, obj2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gbox.fake.hook.BinderInvocationStub, com.gbox.fake.hook.ClassInvocationStub
    public void onBindMethod() {
        super.onBindMethod();
        addMethodHook(new ValueMethodProxy("addOnPermissionsChangeListener", 0));
        addMethodHook(new ValueMethodProxy("removeOnPermissionsChangeListener", 0));
        addMethodHook(new PkgMethodProxy("shouldShowRequestPermissionRationale"));
        if (BuildCompat.isT()) {
            return;
        }
        addMethodHook(new PkgMethodProxy("clearPackagePreferredActivities"));
    }
}
