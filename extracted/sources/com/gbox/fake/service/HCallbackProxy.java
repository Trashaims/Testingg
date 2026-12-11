package com.gbox.fake.service;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.os.IBinder;
import black.android.app.ActivityThreadActivityClientRecordContext;
import black.android.app.BRActivityClient;
import black.android.app.BRActivityClientActivityClientControllerSingleton;
import black.android.app.BRActivityManagerNative;
import black.android.app.BRActivityThread;
import black.android.app.BRActivityThreadActivityClientRecord;
import black.android.app.BRActivityThreadCreateServiceData;
import black.android.app.BRIActivityManager;
import black.android.app.servertransaction.BRClientTransaction;
import black.android.app.servertransaction.BRLaunchActivityItem;
import black.android.app.servertransaction.LaunchActivityItemContext;
import black.android.os.BRHandler;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.fake.hook.IInjectHook;
import com.gbox.proxy.ProxyManifest;
import com.gbox.proxy.record.ProxyActivityRecord;
import com.gbox.utils.Slog;
import com.gbox.utils.compat.BuildCompat;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.lsposed.lsparanoid.Deobfuscator$GameLoaderEsp$GCore;
/* loaded from: classes.jar:com/gbox/fake/service/HCallbackProxy.class */
public class HCallbackProxy implements IInjectHook, Handler.Callback {
    static final boolean $assertionsDisabled = false;
    public static final String TAG = Deobfuscator$GameLoaderEsp$GCore.getString(-8935514604151L);
    private final AtomicBoolean mBeing = new AtomicBoolean(false);
    private Handler.Callback mOtherCallback;

    private void checkActivityClient() {
        try {
            Object activityClientController = BRActivityClient.get().getActivityClientController();
            if (activityClientController instanceof Proxy) {
                return;
            }
            IActivityClientProxy iActivityClientProxy = new IActivityClientProxy(activityClientController);
            iActivityClientProxy.onlyProxy(true);
            iActivityClientProxy.injectHook();
            BRActivityClientActivityClientControllerSingleton.get(BRActivityClient.get(BRActivityClient.get().getInstance()).INTERFACE_SINGLETON())._set_mKnownInstance(iActivityClientProxy.getProxyInvocation());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private Handler getH() {
        return BRActivityThread.get(GBoxCore.mainThread()).mH();
    }

    private Handler.Callback getHCallback() {
        return BRHandler.get(getH()).mCallback();
    }

    private Object getLaunchActivityItem(Object obj) {
        List<Object> mActivityCallbacks = BRClientTransaction.get(obj).mActivityCallbacks();
        if (mActivityCallbacks != null) {
            for (Object obj2 : mActivityCallbacks) {
                if (BRLaunchActivityItem.getRealClass().getName().equals(obj2.getClass().getCanonicalName())) {
                    return obj2;
                }
            }
            return null;
        }
        return null;
    }

    private boolean handleCreateService(Object obj) {
        if (GActivityThread.getAppConfig() != null) {
            String appPackageName = GActivityThread.getAppPackageName();
            ServiceInfo info = BRActivityThreadCreateServiceData.get(obj).info();
            if (info.name.equals(ProxyManifest.getProxyService(GActivityThread.getAppPid())) || info.name.equals(ProxyManifest.getProxyJobService(GActivityThread.getAppPid()))) {
                return false;
            }
            String string = Deobfuscator$GameLoaderEsp$GCore.getString(-8780895781495L);
            Slog.d(string, Deobfuscator$GameLoaderEsp$GCore.getString(-8841025323639L) + obj);
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(appPackageName, info.name));
            GBoxCore.getBActivityManager().startService(intent, null, false, GActivityThread.getUserId());
            return true;
        }
        return false;
    }

    private boolean handleLaunchActivity(Object obj) {
        Intent intent;
        IBinder iBinder;
        ProxyActivityRecord create;
        ActivityInfo activityInfo;
        Object launchActivityItem = BuildCompat.isPie() ? getLaunchActivityItem(obj) : obj;
        if (launchActivityItem == null) {
            return false;
        }
        if (BuildCompat.isPie()) {
            intent = BRLaunchActivityItem.get(launchActivityItem).mIntent();
            iBinder = BRClientTransaction.get(obj).mActivityToken();
        } else {
            ActivityThreadActivityClientRecordContext activityThreadActivityClientRecordContext = BRActivityThreadActivityClientRecord.get(launchActivityItem);
            intent = activityThreadActivityClientRecordContext.intent();
            iBinder = activityThreadActivityClientRecordContext.token();
        }
        if (intent == null || (activityInfo = (create = ProxyActivityRecord.create(intent)).mActivityInfo) == null) {
            return false;
        }
        if (GActivityThread.getAppConfig() == null) {
            GBoxCore.getBActivityManager().restartProcess(activityInfo.packageName, activityInfo.processName, create.mUserId);
            Intent launchIntentForPackage = GBoxCore.getBPackageManager().getLaunchIntentForPackage(activityInfo.packageName, create.mUserId);
            intent.setExtrasClassLoader(getClass().getClassLoader());
            ProxyActivityRecord.saveStub(intent, launchIntentForPackage, create.mActivityInfo, create.mActivityRecord, create.mUserId);
            if (BuildCompat.isPie()) {
                LaunchActivityItemContext launchActivityItemContext = BRLaunchActivityItem.get(launchActivityItem);
                launchActivityItemContext._set_mIntent(intent);
                launchActivityItemContext._set_mInfo(activityInfo);
                return true;
            }
            ActivityThreadActivityClientRecordContext activityThreadActivityClientRecordContext2 = BRActivityThreadActivityClientRecord.get(launchActivityItem);
            activityThreadActivityClientRecordContext2._set_intent(intent);
            activityThreadActivityClientRecordContext2._set_activityInfo(activityInfo);
            return true;
        } else if (!GActivityThread.currentActivityThread().isInit()) {
            GActivityThread.currentActivityThread().bindApplication(activityInfo.packageName, activityInfo.processName);
            return true;
        } else {
            GBoxCore.getBActivityManager().onActivityCreated(BRIActivityManager.get(BRActivityManagerNative.get().getDefault()).getTaskForActivity(iBinder, false).intValue(), iBinder, create.mActivityRecord);
            if (!BuildCompat.isS()) {
                if (BuildCompat.isPie()) {
                    LaunchActivityItemContext launchActivityItemContext2 = BRLaunchActivityItem.get(launchActivityItem);
                    launchActivityItemContext2._set_mIntent(create.mTarget);
                    launchActivityItemContext2._set_mInfo(activityInfo);
                    return false;
                }
                ActivityThreadActivityClientRecordContext activityThreadActivityClientRecordContext3 = BRActivityThreadActivityClientRecord.get(launchActivityItem);
                activityThreadActivityClientRecordContext3._set_intent(create.mTarget);
                activityThreadActivityClientRecordContext3._set_activityInfo(activityInfo);
                return false;
            }
            Object launchingActivity = BRActivityThread.get(GBoxCore.mainThread()).getLaunchingActivity(iBinder);
            if (launchingActivity != null) {
                ActivityThreadActivityClientRecordContext activityThreadActivityClientRecordContext4 = BRActivityThreadActivityClientRecord.get(launchingActivity);
                activityThreadActivityClientRecordContext4._set_intent(create.mTarget);
                activityThreadActivityClientRecordContext4._set_activityInfo(activityInfo);
                activityThreadActivityClientRecordContext4._set_packageInfo(GActivityThread.currentActivityThread().getPackageInfo());
            } else {
                LaunchActivityItemContext launchActivityItemContext3 = BRLaunchActivityItem.get(launchActivityItem);
                launchActivityItemContext3._set_mIntent(create.mTarget);
                launchActivityItemContext3._set_mInfo(activityInfo);
            }
            checkActivityClient();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0082 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:4:0x000b, B:6:0x0011, B:8:0x0023, B:10:0x002e, B:19:0x0070, B:21:0x0082, B:25:0x0095, B:27:0x009e, B:14:0x0044, B:16:0x0056, B:18:0x0061), top: B:35:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0095 A[Catch: all -> 0x00b3, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00b3, blocks: (B:4:0x000b, B:6:0x0011, B:8:0x0023, B:10:0x002e, B:19:0x0070, B:21:0x0082, B:25:0x0095, B:27:0x009e, B:14:0x0044, B:16:0x0056, B:18:0x0061), top: B:35:0x000b }] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleMessage(android.os.Message r4) {
        /*
            r3 = this;
            r0 = r3
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.mBeing
            r1 = 1
            boolean r0 = r0.getAndSet(r1)
            if (r0 != 0) goto Lbe
            boolean r0 = com.gbox.utils.compat.BuildCompat.isPie()     // Catch: java.lang.Throwable -> Lb3
            if (r0 == 0) goto L44
            r0 = r4
            int r0 = r0.what     // Catch: java.lang.Throwable -> Lb3
            black.android.app.ActivityThreadHStatic r1 = black.android.app.BRActivityThreadH.get()     // Catch: java.lang.Throwable -> Lb3
            java.lang.Integer r1 = r1.EXECUTE_TRANSACTION()     // Catch: java.lang.Throwable -> Lb3
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> Lb3
            if (r0 != r1) goto L70
            r0 = r3
            r1 = r4
            java.lang.Object r1 = r1.obj     // Catch: java.lang.Throwable -> Lb3
            boolean r0 = r0.handleLaunchActivity(r1)     // Catch: java.lang.Throwable -> Lb3
            if (r0 == 0) goto L70
            r0 = r3
            android.os.Handler r0 = r0.getH()     // Catch: java.lang.Throwable -> Lb3
            r1 = r4
            android.os.Message r1 = android.os.Message.obtain(r1)     // Catch: java.lang.Throwable -> Lb3
            boolean r0 = r0.sendMessageAtFrontOfQueue(r1)     // Catch: java.lang.Throwable -> Lb3
        L3a:
            r0 = r3
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.mBeing
            r1 = 0
            r0.set(r1)
            r0 = 1
            return r0
        L44:
            r0 = r4
            int r0 = r0.what     // Catch: java.lang.Throwable -> Lb3
            black.android.app.ActivityThreadHStatic r1 = black.android.app.BRActivityThreadH.get()     // Catch: java.lang.Throwable -> Lb3
            java.lang.Integer r1 = r1.LAUNCH_ACTIVITY()     // Catch: java.lang.Throwable -> Lb3
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> Lb3
            if (r0 != r1) goto L70
            r0 = r3
            r1 = r4
            java.lang.Object r1 = r1.obj     // Catch: java.lang.Throwable -> Lb3
            boolean r0 = r0.handleLaunchActivity(r1)     // Catch: java.lang.Throwable -> Lb3
            if (r0 == 0) goto L70
            r0 = r3
            android.os.Handler r0 = r0.getH()     // Catch: java.lang.Throwable -> Lb3
            r1 = r4
            android.os.Message r1 = android.os.Message.obtain(r1)     // Catch: java.lang.Throwable -> Lb3
            boolean r0 = r0.sendMessageAtFrontOfQueue(r1)     // Catch: java.lang.Throwable -> Lb3
            goto L3a
        L70:
            r0 = r4
            int r0 = r0.what     // Catch: java.lang.Throwable -> Lb3
            black.android.app.ActivityThreadHStatic r1 = black.android.app.BRActivityThreadH.get()     // Catch: java.lang.Throwable -> Lb3
            java.lang.Integer r1 = r1.CREATE_SERVICE()     // Catch: java.lang.Throwable -> Lb3
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> Lb3
            if (r0 != r1) goto L95
            r0 = r3
            r1 = r4
            java.lang.Object r1 = r1.obj     // Catch: java.lang.Throwable -> Lb3
            boolean r0 = r0.handleCreateService(r1)     // Catch: java.lang.Throwable -> Lb3
            r5 = r0
        L8b:
            r0 = r3
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.mBeing
            r1 = 0
            r0.set(r1)
            r0 = r5
            return r0
        L95:
            r0 = r3
            android.os.Handler$Callback r0 = r0.mOtherCallback     // Catch: java.lang.Throwable -> Lb3
            r6 = r0
            r0 = r6
            if (r0 == 0) goto La9
            r0 = r6
            r1 = r4
            boolean r0 = r0.handleMessage(r1)     // Catch: java.lang.Throwable -> Lb3
            r5 = r0
            goto L8b
        La9:
            r0 = r3
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.mBeing
            r1 = 0
            r0.set(r1)
            r0 = 0
            return r0
        Lb3:
            r4 = move-exception
            r0 = r3
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.mBeing
            r1 = 0
            r0.set(r1)
            r0 = r4
            throw r0
        Lbe:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gbox.fake.service.HCallbackProxy.handleMessage(android.os.Message):boolean");
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public void injectHook() {
        Handler.Callback hCallback = getHCallback();
        this.mOtherCallback = hCallback;
        if (hCallback != null && (hCallback == this || hCallback.getClass().getName().equals(getClass().getName()))) {
            this.mOtherCallback = null;
        }
        BRHandler.get(getH())._set_mCallback(this);
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        Handler.Callback hCallback = getHCallback();
        return (hCallback == null || hCallback == this) ? false : true;
    }
}
