package com.gbox.app;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.app.Service;
import android.app.job.JobService;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.os.StrictMode;
import android.webkit.WebView;
import black.android.app.ActivityThreadAppBindDataContext;
import black.android.app.BRActivity;
import black.android.app.BRActivityManagerNative;
import black.android.app.BRActivityThread;
import black.android.app.BRActivityThreadActivityClientRecord;
import black.android.app.BRActivityThreadAppBindData;
import black.android.app.BRActivityThreadNMR1;
import black.android.app.BRActivityThreadQ;
import black.android.app.BRContextImpl;
import black.android.app.BRLoadedApk;
import black.android.app.BRService;
import black.android.content.BRBroadcastReceiver;
import black.android.content.BRContentProviderClient;
import black.android.graphics.BRCompatibility;
import black.android.security.net.config.BRNetworkSecurityConfigProvider;
import black.com.android.internal.content.BRReferrerIntent;
import black.dalvik.system.BRVMRuntime;
import com.gbox.GBoxCore;
import com.gbox.app.configuration.AppLifecycleCallback;
import com.gbox.app.dispatcher.AppServiceDispatcher;
import com.gbox.core.CrashHandler;
import com.gbox.core.IBActivityThread;
import com.gbox.core.IOCore;
import com.gbox.core.NativeCore;
import com.gbox.core.env.VirtualRuntime;
import com.gbox.core.system.user.BUserHandle;
import com.gbox.entity.AppConfig;
import com.gbox.entity.am.ReceiverData;
import com.gbox.fake.delegate.AppInstrumentation;
import com.gbox.fake.delegate.ContentProviderDelegate;
import com.gbox.fake.hook.HookManager;
import com.gbox.fake.service.HCallbackProxy;
import com.gbox.utils.Reflector;
import com.gbox.utils.Slog;
import com.gbox.utils.compat.ActivityManagerCompat;
import com.gbox.utils.compat.BuildCompat;
import com.gbox.utils.compat.ContextCompat;
import com.gbox.utils.compat.StrictModeCompat;
import java.lang.reflect.Method;
import java.security.Security;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
/* loaded from: classes.jar:com/gbox/app/GActivityThread.class */
public class GActivityThread extends IBActivityThread.Stub {
    static final boolean $assertionsDisabled = false;
    public static final String TAG = "GActivityThread";
    private static final Object mConfigLock = new Object();
    private AppConfig mAppConfig;
    private AppBindData mBoundApplication;
    private Application mInitialApplication;
    private final List<ProviderInfo> mProviders = new ArrayList();
    private final Handler mH = GBoxCore.get().getHandler();

    /* loaded from: classes.jar:com/gbox/app/GActivityThread$AppBindData.class */
    public static class AppBindData {
        ApplicationInfo appInfo;
        Object info;
        String processName;
        List<ProviderInfo> providers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.jar:com/gbox/app/GActivityThread$SBActivityThreadHolder.class */
    public static final class SBActivityThreadHolder {
        static final GActivityThread sBActivityThread = new GActivityThread();

        private SBActivityThreadHolder() {
        }
    }

    public static Context createPackageContext(ApplicationInfo applicationInfo) {
        try {
            return GBoxCore.getContext().createPackageContext(applicationInfo.packageName, 3);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static GActivityThread currentActivityThread() {
        return SBActivityThreadHolder.sBActivityThread;
    }

    public static Activity getActivityByToken(IBinder iBinder) {
        return BRActivityThreadActivityClientRecord.get(BRActivityThread.get(GBoxCore.mainThread()).mActivities().get(iBinder)).activity();
    }

    public static AppConfig getAppConfig() {
        AppConfig appConfig;
        synchronized (mConfigLock) {
            appConfig = currentActivityThread().mAppConfig;
        }
        return appConfig;
    }

    public static String getAppPackageName() {
        if (getAppConfig() != null) {
            return getAppConfig().packageName;
        }
        if (currentActivityThread().mInitialApplication != null) {
            return currentActivityThread().mInitialApplication.getPackageName();
        }
        return null;
    }

    public static int getAppPid() {
        return getAppConfig() == null ? -1 : getAppConfig().bpid;
    }

    public static String getAppProcessName() {
        if (getAppConfig() != null) {
            return getAppConfig().processName;
        }
        if (currentActivityThread().mBoundApplication != null) {
            return currentActivityThread().mBoundApplication.processName;
        }
        return null;
    }

    public static Application getApplication() {
        return currentActivityThread().mInitialApplication;
    }

    public static int getBAppId() {
        return BUserHandle.getAppId(getBUid());
    }

    public static int getBUid() {
        return getAppConfig() == null ? 10000 : getAppConfig().buid;
    }

    public static int getCallingBUid() {
        return getAppConfig() == null ? GBoxCore.getHostUid() : getAppConfig().callingBUid;
    }

    public static List<ProviderInfo> getProviders() {
        return currentActivityThread().mProviders;
    }

    public static int getUid() {
        return getAppConfig() == null ? -1 : getAppConfig().uid;
    }

    public static int getUserId() {
        return getAppConfig() == null ? 0 : getAppConfig().userId;
    }

    public static void installProvider(Object obj, Context context, ProviderInfo providerInfo, Object obj2) throws Throwable {
        Method findMethodByFirstName = Reflector.findMethodByFirstName(obj.getClass(), "installProvider");
        if (findMethodByFirstName != null) {
            findMethodByFirstName.setAccessible(true);
            findMethodByFirstName.invoke(obj, context, obj2, providerInfo, false, true, true);
        }
    }

    private void installProviders(Context context, String str, List<ProviderInfo> list) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            for (ProviderInfo providerInfo : list) {
                try {
                    if (str.equals(providerInfo.processName) || providerInfo.processName.equals(context.getPackageName()) || providerInfo.multiprocess) {
                        installProvider(GBoxCore.mainThread(), context, providerInfo, null);
                    }
                } catch (Throwable th) {
                }
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            ContentProviderDelegate.init();
        }
    }

    public static boolean isThreadInit() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$finishActivity$1(IBinder iBinder) {
        Map<IBinder, Object> mActivities = BRActivityThread.get(GBoxCore.mainThread()).mActivities();
        if (mActivities.isEmpty() || mActivities.get(iBinder) == null) {
            return;
        }
        Activity activityByToken = getActivityByToken(iBinder);
        while (true) {
            Activity activity = activityByToken;
            if (activity.getParent() == null) {
                ActivityManagerCompat.finishActivity(iBinder, BRActivity.get(activity).mResultCode().intValue(), BRActivity.get(activity).mResultData());
                BRActivity.get(activity)._set_mFinished(true);
                return;
            }
            activityByToken = activity.getParent();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$handleNewIntent$2(Intent intent, IBinder iBinder) {
        Intent intent2 = intent;
        if (Build.VERSION.SDK_INT >= 22) {
            intent2 = BRReferrerIntent.get()._new(intent, GBoxCore.getHostPkg());
        }
        Object mainThread = GBoxCore.mainThread();
        if (BRActivityThread.get(GBoxCore.mainThread())._check_performNewIntents(null, null) != null) {
            BRActivityThread.get(mainThread).performNewIntents(iBinder, Collections.singletonList(intent2));
        } else if (BRActivityThreadNMR1.get(mainThread)._check_performNewIntents(null, null, false) != null) {
            BRActivityThreadNMR1.get(mainThread).performNewIntents(iBinder, Collections.singletonList(intent2), true);
        } else if (BRActivityThreadQ.get(mainThread)._check_handleNewIntent(null, null) != null) {
            BRActivityThreadQ.get(mainThread).handleNewIntent(iBinder, Collections.singletonList(intent2));
        }
    }

    private void onAfterApplicationOnCreate(String str, String str2, Application application) {
        for (AppLifecycleCallback appLifecycleCallback : GBoxCore.get().getAppLifecycleCallbacks()) {
            appLifecycleCallback.afterApplicationOnCreate(str, str2, application, getUserId());
        }
    }

    private void onBeforeApplicationOnCreate(String str, String str2, Application application) {
        for (AppLifecycleCallback appLifecycleCallback : GBoxCore.get().getAppLifecycleCallbacks()) {
            appLifecycleCallback.beforeApplicationOnCreate(str, str2, application, getUserId());
        }
    }

    private void onBeforeCreateApplication(String str, String str2, Context context) {
        for (AppLifecycleCallback appLifecycleCallback : GBoxCore.get().getAppLifecycleCallbacks()) {
            appLifecycleCallback.beforeCreateApplication(str, str2, context, getUserId());
        }
    }

    @Override // com.gbox.core.IBActivityThread
    public IBinder acquireContentProviderClient(ProviderInfo providerInfo) {
        if (!isInit()) {
            bindApplication(getAppConfig().packageName, getAppConfig().processName);
        }
        for (String str : providerInfo.authority.split(";")) {
            IInterface mContentProvider = BRContentProviderClient.get(GBoxCore.getContext().getContentResolver().acquireContentProviderClient(str)).mContentProvider();
            if (mContentProvider != null) {
                return mContentProvider.asBinder();
            }
        }
        return null;
    }

    @Override // com.gbox.core.IBActivityThread
    public void bindApplication() {
        if (isInit()) {
            return;
        }
        bindApplication(getAppPackageName(), getAppProcessName());
    }

    public void bindApplication(final String str, final String str2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            handleBindApplication(str, str2);
            return;
        }
        final ConditionVariable conditionVariable = new ConditionVariable();
        GBoxCore.get().getHandler().post(new Runnable(this, str, str2, conditionVariable) { // from class: com.gbox.app.GActivityThread$$ExternalSyntheticLambda4
            public final GActivityThread f$0;
            public final String f$1;
            public final String f$2;
            public final ConditionVariable f$3;

            {
                this.f$0 = this;
                this.f$1 = str;
                this.f$2 = str2;
                this.f$3 = conditionVariable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m823lambda$bindApplication$0$comgboxappGActivityThread(this.f$1, this.f$2, this.f$3);
            }
        });
        conditionVariable.block();
    }

    public JobService createJobService(ServiceInfo serviceInfo) {
        if (!currentActivityThread().isInit()) {
            currentActivityThread().bindApplication(serviceInfo.packageName, serviceInfo.processName);
        }
        try {
            JobService jobService = (JobService) BRLoadedApk.get(this.mBoundApplication.info).getClassLoader().loadClass(serviceInfo.name).newInstance();
            try {
                Context createPackageContext = GBoxCore.getContext().createPackageContext(serviceInfo.packageName, 3);
                BRContextImpl.get(createPackageContext).setOuterContext(jobService);
                BRService.get(jobService).attach(createPackageContext, GBoxCore.mainThread(), serviceInfo.name, currentActivityThread().getActivityThread(), this.mInitialApplication, BRActivityManagerNative.get().getDefault());
                ContextCompat.fix(createPackageContext);
                jobService.onCreate();
                jobService.onBind(null);
                return jobService;
            } catch (Exception e) {
                throw new RuntimeException("Unable to create JobService " + serviceInfo.name + ": " + e, e);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            Slog.e(TAG, "Unable to create JobService " + serviceInfo.name + ": " + e2);
            return null;
        }
    }

    public Service createService(ServiceInfo serviceInfo, IBinder iBinder) {
        if (!currentActivityThread().isInit()) {
            currentActivityThread().bindApplication(serviceInfo.packageName, serviceInfo.processName);
        }
        try {
            Service service = (Service) BRLoadedApk.get(this.mBoundApplication.info).getClassLoader().loadClass(serviceInfo.name).newInstance();
            try {
                Context createPackageContext = GBoxCore.getContext().createPackageContext(serviceInfo.packageName, 3);
                BRContextImpl.get(createPackageContext).setOuterContext(service);
                BRService.get(service).attach(createPackageContext, GBoxCore.mainThread(), serviceInfo.name, iBinder, this.mInitialApplication, BRActivityManagerNative.get().getDefault());
                ContextCompat.fix(createPackageContext);
                service.onCreate();
                return service;
            } catch (Exception e) {
                throw new RuntimeException("Unable to create service " + serviceInfo.name + ": " + e, e);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            Slog.e(TAG, "Unable to instantiate service " + serviceInfo.name + ": " + e2);
            return null;
        }
    }

    @Override // com.gbox.core.IBActivityThread
    public void finishActivity(final IBinder iBinder) {
        this.mH.post(new Runnable(iBinder) { // from class: com.gbox.app.GActivityThread$$ExternalSyntheticLambda1
            public final IBinder f$0;

            {
                this.f$0 = iBinder;
            }

            @Override // java.lang.Runnable
            public final void run() {
                GActivityThread.lambda$finishActivity$1(this.f$0);
            }
        });
    }

    @Override // com.gbox.core.IBActivityThread
    public IBinder getActivityThread() {
        return BRActivityThread.get(GBoxCore.mainThread()).getApplicationThread();
    }

    public Object getPackageInfo() {
        return this.mBoundApplication.info;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0268 -> B:10:0x0013). Please submit an issue!!! */
    public void handleBindApplication(String str, String str2) {
        synchronized (this) {
            if (isInit()) {
                return;
            }
            try {
                CrashHandler.create();
            } catch (Throwable th) {
            }
            PackageInfo packageInfo = GBoxCore.getBPackageManager().getPackageInfo(str, 8, getUserId());
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (packageInfo.providers == null) {
                packageInfo.providers = new ProviderInfo[0];
            }
            this.mProviders.addAll(Arrays.asList(packageInfo.providers));
            Object mBoundApplication = BRActivityThread.get(GBoxCore.mainThread()).mBoundApplication();
            Context createPackageContext = createPackageContext(applicationInfo);
            Object mPackageInfo = BRContextImpl.get(createPackageContext).mPackageInfo();
            BRLoadedApk.get(mPackageInfo)._set_mSecurityViolation(false);
            BRLoadedApk.get(mPackageInfo)._set_mApplicationInfo(applicationInfo);
            int i = applicationInfo.targetSdkVersion;
            if (i < 9) {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitNetwork().build());
            }
            if (Build.VERSION.SDK_INT >= 24 && i < 24) {
                StrictModeCompat.disableDeathOnFileUriExposure();
            }
            if (Build.VERSION.SDK_INT >= 28) {
                WebView.setDataDirectorySuffix(getUserId() + ":" + str + ":" + str2);
            }
            VirtualRuntime.setupRuntime(str2, applicationInfo);
            BRVMRuntime.get(BRVMRuntime.get().getRuntime()).setTargetSdkVersion(applicationInfo.targetSdkVersion);
            if (BuildCompat.isS()) {
                BRCompatibility.get().setTargetSdkVersion(applicationInfo.targetSdkVersion);
            }
            NativeCore.init(Build.VERSION.SDK_INT);
            IOCore.get().enableRedirect(createPackageContext);
            AppBindData appBindData = new AppBindData();
            appBindData.appInfo = applicationInfo;
            appBindData.processName = str2;
            appBindData.info = mPackageInfo;
            appBindData.providers = this.mProviders;
            ActivityThreadAppBindDataContext activityThreadAppBindDataContext = BRActivityThreadAppBindData.get(mBoundApplication);
            activityThreadAppBindDataContext._set_instrumentationName(new ComponentName(appBindData.appInfo.packageName, Instrumentation.class.getName()));
            activityThreadAppBindDataContext._set_appInfo(appBindData.appInfo);
            activityThreadAppBindDataContext._set_info(appBindData.info);
            activityThreadAppBindDataContext._set_processName(appBindData.processName);
            activityThreadAppBindDataContext._set_providers(appBindData.providers);
            this.mBoundApplication = appBindData;
            if (BRNetworkSecurityConfigProvider.getRealClass() != null) {
                Security.removeProvider("AndroidNSSP");
                BRNetworkSecurityConfigProvider.get().install(createPackageContext);
            }
            try {
                onBeforeCreateApplication(str, str2, createPackageContext);
                Application makeApplication = BRLoadedApk.get(mPackageInfo).makeApplication(false, null);
                this.mInitialApplication = makeApplication;
                BRActivityThread.get(GBoxCore.mainThread())._set_mInitialApplication(this.mInitialApplication);
                ContextCompat.fix((Context) BRActivityThread.get(GBoxCore.mainThread()).getSystemContext());
                ContextCompat.fix(this.mInitialApplication);
                installProviders(this.mInitialApplication, appBindData.processName, appBindData.providers);
                onBeforeApplicationOnCreate(str, str2, makeApplication);
                AppInstrumentation.get().callApplicationOnCreate(makeApplication);
                onAfterApplicationOnCreate(str, str2, makeApplication);
                HookManager.get().checkEnv(HCallbackProxy.class);
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("Unable to makeApplication", e);
            }
        }
    }

    @Override // com.gbox.core.IBActivityThread
    public void handleNewIntent(final IBinder iBinder, final Intent intent) {
        this.mH.post(new Runnable(intent, iBinder) { // from class: com.gbox.app.GActivityThread$$ExternalSyntheticLambda3
            public final Intent f$0;
            public final IBinder f$1;

            {
                this.f$0 = intent;
                this.f$1 = iBinder;
            }

            @Override // java.lang.Runnable
            public final void run() {
                GActivityThread.lambda$handleNewIntent$2(this.f$0, this.f$1);
            }
        });
    }

    public void initProcess(AppConfig appConfig) {
        synchronized (mConfigLock) {
            AppConfig appConfig2 = this.mAppConfig;
            if (appConfig2 != null && !appConfig2.packageName.equals(appConfig.packageName)) {
                throw new RuntimeException("reject init process: " + appConfig.processName + ", this process is : " + this.mAppConfig.processName);
            }
            this.mAppConfig = appConfig;
            IBinder asBinder = asBinder();
            try {
                asBinder.linkToDeath(new IBinder.DeathRecipient(this, asBinder) { // from class: com.gbox.app.GActivityThread.1
                    final GActivityThread this$0;
                    final IBinder val$iBinder;

                    {
                        this.this$0 = this;
                        this.val$iBinder = asBinder;
                    }

                    @Override // android.os.IBinder.DeathRecipient
                    public void binderDied() {
                        synchronized (GActivityThread.mConfigLock) {
                            try {
                                this.val$iBinder.linkToDeath(this, 0);
                            } catch (RemoteException e) {
                            }
                            this.this$0.mAppConfig = null;
                        }
                    }
                }, 0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean isInit() {
        return this.mBoundApplication != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$bindApplication$0$com-gbox-app-GActivityThread  reason: not valid java name */
    public /* synthetic */ void m823lambda$bindApplication$0$comgboxappGActivityThread(String str, String str2, ConditionVariable conditionVariable) {
        handleBindApplication(str, str2);
        conditionVariable.open();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$scheduleReceiver$3$com-gbox-app-GActivityThread  reason: not valid java name */
    public /* synthetic */ void m824lambda$scheduleReceiver$3$comgboxappGActivityThread(ReceiverData receiverData) {
        Intent intent = receiverData.intent;
        ActivityInfo activityInfo = receiverData.activityInfo;
        BroadcastReceiver.PendingResult build = receiverData.data.build();
        BroadcastReceiver broadcastReceiver = null;
        try {
            Context baseContext = this.mInitialApplication.getBaseContext();
            ClassLoader classLoader = baseContext.getClassLoader();
            intent.setExtrasClassLoader(classLoader);
            BroadcastReceiver broadcastReceiver2 = (BroadcastReceiver) classLoader.loadClass(activityInfo.name).newInstance();
            try {
                BRBroadcastReceiver.get(broadcastReceiver2).setPendingResult(build);
                broadcastReceiver2.onReceive(baseContext, intent);
                BroadcastReceiver.PendingResult pendingResult = BRBroadcastReceiver.get(broadcastReceiver2).getPendingResult();
                if (pendingResult != null) {
                    pendingResult.finish();
                }
                GBoxCore.getBActivityManager().finishBroadcast(receiverData.data);
            } catch (Throwable th) {
                th = th;
                broadcastReceiver = broadcastReceiver2;
                th.printStackTrace();
                Slog.e(TAG, "Error receiving broadcast " + intent + " in " + broadcastReceiver);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.gbox.core.IBActivityThread
    public IBinder peekService(Intent intent) {
        return AppServiceDispatcher.get().peekService(intent);
    }

    @Override // com.gbox.core.IBActivityThread
    public void restartJobService(String str) {
    }

    @Override // com.gbox.core.IBActivityThread
    public void scheduleReceiver(final ReceiverData receiverData) {
        if (!isInit()) {
            bindApplication();
        }
        this.mH.post(new Runnable(this, receiverData) { // from class: com.gbox.app.GActivityThread$$ExternalSyntheticLambda2
            public final GActivityThread f$0;
            public final ReceiverData f$1;

            {
                this.f$0 = this;
                this.f$1 = receiverData;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m824lambda$scheduleReceiver$3$comgboxappGActivityThread(this.f$1);
            }
        });
    }

    @Override // com.gbox.core.IBActivityThread
    public void stopService(Intent intent) {
        AppServiceDispatcher.get().stopService(intent);
    }
}
