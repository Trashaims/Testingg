package com.gbox.fake.service;

import android.app.ActivityManager;
import android.app.IServiceConnection;
import android.content.ComponentName;
import android.content.IIntentReceiver;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import black.android.app.BRActivityManagerNative;
import black.android.app.BRActivityManagerOreo;
import black.android.app.BRLoadedApkReceiverDispatcher;
import black.android.app.BRLoadedApkReceiverDispatcherInnerReceiver;
import black.android.app.BRLoadedApkServiceDispatcher;
import black.android.app.BRLoadedApkServiceDispatcherInnerConnection;
import black.android.content.BRContentProviderNative;
import black.android.content.pm.BRUserInfo;
import black.android.util.BRSingleton;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.core.env.AppSystemEnv;
import com.gbox.entity.AppConfig;
import com.gbox.entity.am.RunningAppProcessInfo;
import com.gbox.entity.am.RunningServiceInfo;
import com.gbox.fake.delegate.ContentProviderDelegate;
import com.gbox.fake.delegate.InnerReceiverDelegate;
import com.gbox.fake.delegate.ServiceConnectionDelegate;
import com.gbox.fake.frameworks.BActivityManager;
import com.gbox.fake.frameworks.BPackageManager;
import com.gbox.fake.hook.ClassInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.fake.hook.ScanClass;
import com.gbox.fake.service.base.PkgMethodProxy;
import com.gbox.fake.service.context.providers.ContentProviderStub;
import com.gbox.proxy.ProxyManifest;
import com.gbox.proxy.record.ProxyBroadcastRecord;
import com.gbox.proxy.record.ProxyPendingRecord;
import com.gbox.utils.MethodParameterUtils;
import com.gbox.utils.Reflector;
import com.gbox.utils.compat.BuildCompat;
import com.gbox.utils.compat.ParceledListSliceCompat;
import com.gbox.utils.compat.TaskDescriptionCompat;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.lsposed.lsparanoid.Deobfuscator$GameLoaderEsp$GCore;
@ScanClass({ActivityManagerCommonProxy.class})
/* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy.class */
public class IActivityManagerProxy extends ClassInvocationStub {
    public static final String TAG = Deobfuscator$GameLoaderEsp$GCore.getString(-10077975904887L);

    @ProxyMethod("bindIsolatedService")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$BindIsolatedService.class */
    public static class BindIsolatedService extends BindService {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object beforeHook(Object obj, Method method, Object[] objArr) throws Throwable {
            objArr[6] = null;
            return super.beforeHook(obj, method, objArr);
        }
    }

    @ProxyMethod("bindService")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$BindService.class */
    public static class BindService extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            Intent intent = (Intent) objArr[2];
            String str = (String) objArr[3];
            IServiceConnection iServiceConnection = (IServiceConnection) objArr[4];
            int intExtra = intent.getIntExtra(Deobfuscator$GameLoaderEsp$GCore.getString(-8995644146295L), -1);
            int i = intExtra;
            if (intExtra == -1) {
                i = GActivityThread.getUserId();
            }
            ResolveInfo resolveService = GBoxCore.getBPackageManager().resolveService(intent, 0, str, i);
            if (resolveService != null || AppSystemEnv.isOpenPackage(intent.getComponent())) {
                Intent bindService = GBoxCore.getBActivityManager().bindService(intent, iServiceConnection == null ? null : iServiceConnection.asBinder(), str, i);
                if (iServiceConnection != null) {
                    if (intent.getComponent() == null && resolveService != null) {
                        intent.setComponent(new ComponentName(resolveService.serviceInfo.packageName, resolveService.serviceInfo.name));
                    }
                    IServiceConnection createProxy = ServiceConnectionDelegate.createProxy(iServiceConnection, intent);
                    objArr[4] = createProxy;
                    WeakReference<?> mDispatcher = BRLoadedApkServiceDispatcherInnerConnection.get(iServiceConnection).mDispatcher();
                    if (mDispatcher != null) {
                        BRLoadedApkServiceDispatcher.get(mDispatcher.get())._set_mConnection(createProxy);
                    }
                }
                if (bindService != null) {
                    objArr[2] = bindService;
                    return method.invoke(obj, objArr);
                }
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public boolean isEnable() {
            return GBoxCore.get().isBlackProcess() || GBoxCore.get().isServerProcess();
        }
    }

    @ProxyMethod("bindServiceInstance")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$BindServiceInstance.class */
    public static class BindServiceInstance extends BindIsolatedService {
    }

    @ProxyMethod("broadcastIntent")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$BroadcastIntent.class */
    public static class BroadcastIntent extends MethodHook {
        int getIntentIndex(Object[] objArr) {
            for (int i = 0; i < objArr.length; i++) {
                if (objArr[i] instanceof Intent) {
                    return i;
                }
            }
            return 1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            int intentIndex = getIntentIndex(objArr);
            Intent intent = (Intent) objArr[intentIndex];
            Intent sendBroadcast = GBoxCore.getBActivityManager().sendBroadcast(intent, (String) objArr[intentIndex + 1], GActivityThread.getUserId());
            if (sendBroadcast != null) {
                sendBroadcast.setExtrasClassLoader(GActivityThread.getApplication().getClassLoader());
                ProxyBroadcastRecord.saveStub(sendBroadcast, intent, GActivityThread.getUserId());
                objArr[intentIndex] = sendBroadcast;
            }
            for (int i = 0; i < objArr.length; i++) {
                if (objArr[i] instanceof String[]) {
                    objArr[i] = null;
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("broadcastIntentWithFeature")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$BroadcastIntentWithFeature.class */
    public static class BroadcastIntentWithFeature extends BroadcastIntent {
    }

    @ProxyMethod("getContentProvider")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$GetContentProvider.class */
    public static class GetContentProvider extends MethodHook {
        private int getAuthIndex() {
            return BuildCompat.isQ() ? 2 : 1;
        }

        private int getUserIndex() {
            return getAuthIndex() + 1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            IBinder iBinder;
            int authIndex = getAuthIndex();
            Object obj2 = objArr[authIndex];
            if (obj2 instanceof String) {
                String str = (String) obj2;
                if (ProxyManifest.isProxy(str)) {
                    return method.invoke(obj, objArr);
                }
                if (BuildCompat.isQ()) {
                    objArr[1] = GBoxCore.getHostPkg();
                }
                if (obj2.equals(Deobfuscator$GameLoaderEsp$GCore.getString(-9317766693495L)) || obj2.equals(Deobfuscator$GameLoaderEsp$GCore.getString(-9356421399159L)) || obj2.equals(Deobfuscator$GameLoaderEsp$GCore.getString(-9382191202935L))) {
                    Object invoke = method.invoke(obj, objArr);
                    ContentProviderDelegate.update(invoke, str);
                    return invoke;
                }
                Log.d(Deobfuscator$GameLoaderEsp$GCore.getString(-9425140875895L), Deobfuscator$GameLoaderEsp$GCore.getString(-9511040221815L) + obj2);
                ProviderInfo resolveContentProvider = GBoxCore.getBPackageManager().resolveContentProvider(str, 128, GActivityThread.getUserId());
                if (resolveContentProvider == null) {
                    return null;
                }
                Log.d(Deobfuscator$GameLoaderEsp$GCore.getString(-9622709371511L), Deobfuscator$GameLoaderEsp$GCore.getString(-9708608717431L) + obj2);
                if (GActivityThread.getAppPid() != -1) {
                    AppConfig initProcess = GBoxCore.getBActivityManager().initProcess(resolveContentProvider.packageName, resolveContentProvider.processName, GActivityThread.getUserId());
                    iBinder = initProcess.bpid != GActivityThread.getAppPid() ? GBoxCore.getBActivityManager().acquireContentProviderClient(resolveContentProvider) : null;
                    objArr[authIndex] = ProxyManifest.getProxyAuthorities(initProcess.bpid);
                    objArr[getUserIndex()] = Integer.valueOf(GBoxCore.getHostUserId());
                } else {
                    iBinder = null;
                }
                if (iBinder == null) {
                    return null;
                }
                Object invoke2 = method.invoke(obj, objArr);
                Reflector.with(invoke2).field(Deobfuscator$GameLoaderEsp$GCore.getString(-9755853357687L)).set(resolveContentProvider);
                Reflector.with(invoke2).field(Deobfuscator$GameLoaderEsp$GCore.getString(-9777328194167L)).set(new ContentProviderStub().wrapper(BRContentProviderNative.get().asInterface(iBinder), GActivityThread.getAppPackageName()));
                return invoke2;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getIntentSender")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$GetIntentSender.class */
    public static class GetIntentSender extends MethodHook {
        private int getIntentsIndex(Object[] objArr) {
            for (int i = 0; i < objArr.length; i++) {
                if (objArr[i] instanceof Intent[]) {
                    return i;
                }
            }
            return BuildCompat.isR() ? 6 : 5;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            int intValue = ((Integer) objArr[0]).intValue();
            Intent[] intentArr = (Intent[]) objArr[getIntentsIndex(objArr)];
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            for (int i = 0; i < intentArr.length; i++) {
                Intent intent = intentArr[i];
                if (intValue == 2) {
                    Intent intent2 = new Intent();
                    intent2.setComponent(new ComponentName(GBoxCore.getHostPkg(), ProxyManifest.getProxyPendingActivity(GActivityThread.getAppPid())));
                    ProxyPendingRecord.saveStub(intent2, intent, GActivityThread.getUserId());
                    intentArr[i] = intent2;
                }
            }
            IInterface iInterface = (IInterface) method.invoke(obj, objArr);
            if (iInterface != null) {
                String[] packagesForUid = BPackageManager.get().getPackagesForUid(GActivityThread.getCallingBUid());
                String[] strArr = packagesForUid;
                if (packagesForUid.length < 1) {
                    strArr = new String[]{GBoxCore.getHostPkg()};
                }
                GBoxCore.getBActivityManager().getIntentSender(iInterface.asBinder(), strArr[0], GActivityThread.getCallingBUid());
            }
            return iInterface;
        }
    }

    @ProxyMethod("getIntentSenderWithFeature")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$GetIntentSenderWithFeature.class */
    public static class GetIntentSenderWithFeature extends GetIntentSender {
    }

    @ProxyMethod("getIntentSenderWithSourceToken")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$GetIntentSenderWithSourceToken.class */
    public static class GetIntentSenderWithSourceToken extends GetIntentSender {
    }

    @ProxyMethod("getRunningAppProcesses")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$GetRunningAppProcesses.class */
    public static class GetRunningAppProcesses extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            RunningAppProcessInfo runningAppProcesses = BActivityManager.get().getRunningAppProcesses(GActivityThread.getAppPackageName(), GActivityThread.getUserId());
            return runningAppProcesses == null ? new ArrayList() : runningAppProcesses.mAppProcessInfoList;
        }
    }

    @ProxyMethod("getServices")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$GetServices.class */
    public static class GetServices extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            RunningServiceInfo runningServices = BActivityManager.get().getRunningServices(GActivityThread.getAppPackageName(), GActivityThread.getUserId());
            return runningServices == null ? new ArrayList() : runningServices.mRunningServiceInfoList;
        }
    }

    @ProxyMethod("grantUriPermission")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$GrantUriPermission.class */
    public static class GrantUriPermission extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            MethodParameterUtils.replaceLastUid(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("peekService")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$PeekService.class */
    public static class PeekService extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            MethodParameterUtils.replaceLastAppPkg(objArr);
            return GBoxCore.getBActivityManager().peekService((Intent) objArr[0], (String) objArr[1], GActivityThread.getUserId());
        }
    }

    @ProxyMethod("publishService")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$PublishService.class */
    public static class PublishService extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("registerReceiver")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$RegisterReceiver.class */
    public static class RegisterReceiver extends MethodHook {
        public int getPermissionIndex() {
            if (BuildCompat.isS()) {
                return 6;
            }
            return BuildCompat.isR() ? 5 : 4;
        }

        public int getReceiverIndex() {
            if (BuildCompat.isS()) {
                return 4;
            }
            return BuildCompat.isR() ? 3 : 2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            int receiverIndex = getReceiverIndex();
            Object obj2 = objArr[receiverIndex];
            if (obj2 != null) {
                IIntentReceiver iIntentReceiver = (IIntentReceiver) obj2;
                IIntentReceiver createProxy = InnerReceiverDelegate.createProxy(iIntentReceiver);
                WeakReference<?> mDispatcher = BRLoadedApkReceiverDispatcherInnerReceiver.get(iIntentReceiver).mDispatcher();
                if (mDispatcher != null) {
                    BRLoadedApkReceiverDispatcher.get(mDispatcher.get())._set_mIIntentReceiver(createProxy);
                }
                objArr[receiverIndex] = createProxy;
            }
            if (objArr[getPermissionIndex()] != null) {
                objArr[getPermissionIndex()] = null;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("registerReceiverWithFeature")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$RegisterReceiverWithFeature.class */
    public static class RegisterReceiverWithFeature extends RegisterReceiver {
    }

    @ProxyMethod("sendIntentSender")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$SendIntentSender.class */
    public static class SendIntentSender extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    @ProxyMethod("setTaskDescription")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$SetTaskDescription.class */
    public static class SetTaskDescription extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            objArr[1] = TaskDescriptionCompat.fix((ActivityManager.TaskDescription) objArr[1]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("startService")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$StartService.class */
    public static class StartService extends MethodHook {
        public int getRequireForeground() {
            return BuildCompat.isOreo() ? 3 : -1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            Intent intent = (Intent) objArr[1];
            String str = (String) objArr[2];
            boolean z = false;
            if (GBoxCore.getBPackageManager().resolveService(intent, 0, str, GActivityThread.getUserId()) == null) {
                return method.invoke(obj, objArr);
            }
            int requireForeground = getRequireForeground();
            if (requireForeground != -1) {
                z = ((Boolean) objArr[requireForeground]).booleanValue();
            }
            return GBoxCore.getBActivityManager().startService(intent, str, z, GActivityThread.getUserId());
        }
    }

    @ProxyMethod("stopService")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$StopService.class */
    public static class StopService extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return Integer.valueOf(GBoxCore.getBActivityManager().stopService((Intent) objArr[1], (String) objArr[2], GActivityThread.getUserId()));
        }
    }

    @ProxyMethod("stopServiceToken")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$StopServiceToken.class */
    public static class StopServiceToken extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            GBoxCore.getBActivityManager().stopServiceToken((ComponentName) objArr[0], (IBinder) objArr[1], GActivityThread.getUserId());
            return true;
        }
    }

    @ProxyMethod("unbindService")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$UnbindService.class */
    public static class UnbindService extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            IServiceConnection iServiceConnection = (IServiceConnection) objArr[0];
            if (iServiceConnection == null) {
                return method.invoke(obj, objArr);
            }
            GBoxCore.getBActivityManager().unbindService(iServiceConnection.asBinder(), GActivityThread.getUserId());
            ServiceConnectionDelegate delegate = ServiceConnectionDelegate.getDelegate(iServiceConnection.asBinder());
            if (delegate != null) {
                objArr[0] = delegate;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("checkPermission")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$checkPermission.class */
    public static class checkPermission extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            MethodParameterUtils.replaceLastUid(objArr);
            String str = (String) objArr[0];
            if (str.equals(Deobfuscator$GameLoaderEsp$GCore.getString(-9047183753847L)) || str.equals(Deobfuscator$GameLoaderEsp$GCore.getString(-9197507609207L))) {
                return 0;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("checkUriPermission")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$checkUriPermission.class */
    public static class checkUriPermission extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    @ProxyMethod("finishReceiver")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$finishReceiver.class */
    public static class finishReceiver extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getCurrentUser")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$getCurrentUser.class */
    public static class getCurrentUser extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return BRUserInfo.get()._new(GActivityThread.getUserId(), Deobfuscator$GameLoaderEsp$GCore.getString(-9815982899831L), BRUserInfo.get().FLAG_PRIMARY().intValue());
        }
    }

    @ProxyMethod("getHistoricalProcessExitReasons")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$getHistoricalProcessExitReasons.class */
    public static class getHistoricalProcessExitReasons extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return ParceledListSliceCompat.create(new ArrayList());
        }
    }

    @ProxyMethod("getPackageForIntentSender")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$getPackageForIntentSender.class */
    public static class getPackageForIntentSender extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return GBoxCore.getBActivityManager().getPackageForIntentSender(((IInterface) objArr[0]).asBinder());
        }
    }

    @ProxyMethod("getUidForIntentSender")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$getUidForIntentSender.class */
    public static class getUidForIntentSender extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return Integer.valueOf(GBoxCore.getBActivityManager().getUidForIntentSender(((IInterface) objArr[0]).asBinder()));
        }
    }

    @ProxyMethod("registerUidObserver")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$registerUidObserver.class */
    public static class registerUidObserver extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    @ProxyMethod("setRequestedOrientation")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$setRequestedOrientation.class */
    public static class setRequestedOrientation extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return method.invoke(obj, objArr);
            } catch (Throwable th) {
                th.printStackTrace();
                return 0;
            }
        }
    }

    @ProxyMethod("setServiceForeground")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$setServiceForeground.class */
    public static class setServiceForeground extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    @ProxyMethod("unregisterReceiver")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$unregisterReceiver.class */
    public static class unregisterReceiver extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("unregisterUidObserver")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$unregisterUidObserver.class */
    public static class unregisterUidObserver extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    @ProxyMethod("updateConfiguration")
    /* loaded from: classes.jar:com/gbox/fake/service/IActivityManagerProxy$updateConfiguration.class */
    public static class updateConfiguration extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRSingleton.get(BuildCompat.isOreo() ? BRActivityManagerOreo.get().IActivityManagerSingleton() : BuildCompat.isL() ? BRActivityManagerNative.get().gDefault() : null).get();
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        BRSingleton.get(BuildCompat.isOreo() ? BRActivityManagerOreo.get().IActivityManagerSingleton() : BuildCompat.isL() ? BRActivityManagerNative.get().gDefault() : null)._set_mInstance(obj2);
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return getProxyInvocation() != getWho();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gbox.fake.hook.ClassInvocationStub
    public void onBindMethod() {
        super.onBindMethod();
        addMethodHook(new PkgMethodProxy(Deobfuscator$GameLoaderEsp$GCore.getString(-9837457736311L)));
        addMethodHook(new PkgMethodProxy(Deobfuscator$GameLoaderEsp$GCore.getString(-9906177213047L)));
        addMethodHook(new PkgMethodProxy(Deobfuscator$GameLoaderEsp$GCore.getString(-10000666493559L)));
    }
}
