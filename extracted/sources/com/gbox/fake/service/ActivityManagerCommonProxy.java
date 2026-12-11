package com.gbox.fake.service;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.fake.provider.FileProviderHandler;
import com.gbox.utils.ComponentUtils;
import com.gbox.utils.MethodParameterUtils;
import com.gbox.utils.Slog;
import com.gbox.utils.compat.BuildCompat;
import com.gbox.utils.compat.StartActivityCompat;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/ActivityManagerCommonProxy.class */
public class ActivityManagerCommonProxy {
    public static final String TAG = "CommonStub";

    @ProxyMethod("activityDestroyed")
    /* loaded from: classes.jar:com/gbox/fake/service/ActivityManagerCommonProxy$ActivityDestroyed.class */
    public static class ActivityDestroyed extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            GBoxCore.getBActivityManager().onActivityDestroyed((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("activityResumed")
    /* loaded from: classes.jar:com/gbox/fake/service/ActivityManagerCommonProxy$ActivityResumed.class */
    public static class ActivityResumed extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            GBoxCore.getBActivityManager().onActivityResumed((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("finishActivity")
    /* loaded from: classes.jar:com/gbox/fake/service/ActivityManagerCommonProxy$FinishActivity.class */
    public static class FinishActivity extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            GBoxCore.getBActivityManager().onFinishActivity((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getAppTasks")
    /* loaded from: classes.jar:com/gbox/fake/service/ActivityManagerCommonProxy$GetAppTasks.class */
    public static class GetAppTasks extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("startActivities")
    /* loaded from: classes.jar:com/gbox/fake/service/ActivityManagerCommonProxy$StartActivities.class */
    public static class StartActivities extends MethodHook {
        public int getIntents() {
            return BuildCompat.isR() ? 3 : 2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            int intents = getIntents();
            Intent[] intentArr = (Intent[]) objArr[intents];
            String[] strArr = (String[]) objArr[intents + 1];
            IBinder iBinder = (IBinder) objArr[intents + 2];
            Bundle bundle = (Bundle) objArr[intents + 3];
            if (ComponentUtils.isSelf(intentArr)) {
                for (Intent intent : intentArr) {
                    intent.setExtrasClassLoader(obj.getClass().getClassLoader());
                }
                return Integer.valueOf(GBoxCore.getBActivityManager().startActivities(GActivityThread.getUserId(), intentArr, strArr, iBinder, bundle));
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("startActivity")
    /* loaded from: classes.jar:com/gbox/fake/service/ActivityManagerCommonProxy$StartActivity.class */
    public static class StartActivity extends MethodHook {
        static final boolean $assertionsDisabled = false;

        private Intent getIntent(Object[] objArr) {
            Object obj = objArr[(BuildCompat.isR() ? 3 : 2) == 1 ? 1 : 0];
            if (obj instanceof Intent) {
                return (Intent) obj;
            }
            for (Object obj2 : objArr) {
                if (obj2 instanceof Intent) {
                    return (Intent) obj2;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            Intent intent = getIntent(objArr);
            Slog.d(ActivityManagerCommonProxy.TAG, "Hook in : " + intent);
            if (intent.getParcelableExtra("_B_|_target_") != null) {
                return method.invoke(obj, objArr);
            }
            if (ComponentUtils.isRequestInstall(intent)) {
                if (GBoxCore.get().requestInstallPackage(FileProviderHandler.convertFile(GActivityThread.getApplication(), intent.getData()))) {
                    return 0;
                }
                intent.setData(FileProviderHandler.convertFileUri(GActivityThread.getApplication(), intent.getData()));
                return method.invoke(obj, objArr);
            }
            String dataString = intent.getDataString();
            if (dataString != null) {
                if (dataString.equals("package:" + GActivityThread.getAppPackageName())) {
                    intent.setData(Uri.parse("package:" + GBoxCore.getHostPkg()));
                }
            }
            ResolveInfo resolveActivity = GBoxCore.getBPackageManager().resolveActivity(intent, 128, StartActivityCompat.getResolvedType(objArr), GActivityThread.getUserId());
            ResolveInfo resolveInfo = resolveActivity;
            if (resolveActivity == null) {
                String str = intent.getPackage();
                if (intent.getPackage() == null && intent.getComponent() == null) {
                    intent.setPackage(GActivityThread.getAppPackageName());
                } else {
                    str = intent.getPackage();
                }
                ResolveInfo resolveActivity2 = GBoxCore.getBPackageManager().resolveActivity(intent, 128, StartActivityCompat.getResolvedType(objArr), GActivityThread.getUserId());
                if (resolveActivity2 == null) {
                    intent.setPackage(str);
                    return method.invoke(obj, objArr);
                }
                resolveInfo = resolveActivity2;
            }
            intent.setExtrasClassLoader(obj.getClass().getClassLoader());
            intent.setComponent(new ComponentName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name));
            GBoxCore.getBActivityManager().startActivityAms(GActivityThread.getUserId(), StartActivityCompat.getIntent(objArr), StartActivityCompat.getResolvedType(objArr), StartActivityCompat.getResultTo(objArr), StartActivityCompat.getResultWho(objArr), StartActivityCompat.getRequestCode(objArr), StartActivityCompat.getFlags(objArr), StartActivityCompat.getOptions(objArr));
            return 0;
        }
    }

    @ProxyMethod("startIntentSenderForResult")
    /* loaded from: classes.jar:com/gbox/fake/service/ActivityManagerCommonProxy$StartIntentSenderForResult.class */
    public static class StartIntentSenderForResult extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getCallingActivity")
    /* loaded from: classes.jar:com/gbox/fake/service/ActivityManagerCommonProxy$getCallingActivity.class */
    public static class getCallingActivity extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return GBoxCore.getBActivityManager().getCallingActivity((IBinder) objArr[0], GActivityThread.getUserId());
        }
    }

    @ProxyMethod("getCallingPackage")
    /* loaded from: classes.jar:com/gbox/fake/service/ActivityManagerCommonProxy$getCallingPackage.class */
    public static class getCallingPackage extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return GBoxCore.getBActivityManager().getCallingPackage((IBinder) objArr[0], GActivityThread.getUserId());
        }
    }
}
