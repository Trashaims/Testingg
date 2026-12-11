package com.gbox.fake.delegate;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.util.Log;
import black.android.app.BRActivity;
import black.android.app.BRActivityThread;
import com.gbox.GBoxCore;
import com.gbox.fake.hook.HookManager;
import com.gbox.fake.hook.IInjectHook;
import com.gbox.fake.service.HCallbackProxy;
import com.gbox.fake.service.IActivityClientProxy;
import com.gbox.utils.HackAppUtils;
import com.gbox.utils.compat.ActivityCompat;
import com.gbox.utils.compat.ActivityManagerCompat;
import com.gbox.utils.compat.ContextCompat;
import java.lang.reflect.Field;
/* loaded from: classes.jar:com/gbox/fake/delegate/AppInstrumentation.class */
public final class AppInstrumentation extends BaseInstrumentationDelegate implements IInjectHook {
    static final boolean $assertionsDisabled = false;
    private static final String TAG = "AppInstrumentation";

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.jar:com/gbox/fake/delegate/AppInstrumentation$SAppInstrumentationHolder.class */
    public static final class SAppInstrumentationHolder {
        static final AppInstrumentation sAppInstrumentation = new AppInstrumentation();

        private SAppInstrumentationHolder() {
        }
    }

    private void checkActivity(Activity activity) {
        String str = TAG;
        Log.d(str, "callActivityOnCreate: " + activity.getClass().getName());
        HackAppUtils.enableQQLogOutput(activity.getPackageName(), activity.getClassLoader());
        checkHCallback();
        HookManager.get().checkEnv(IActivityClientProxy.class);
        ActivityInfo mActivityInfo = BRActivity.get(activity).mActivityInfo();
        ContextCompat.fix(activity);
        ActivityCompat.fix(activity);
        if (mActivityInfo.theme != 0) {
            activity.getTheme().applyStyle(mActivityInfo.theme, true);
        }
        ActivityManagerCompat.setActivityOrientation(activity, mActivityInfo.screenOrientation);
    }

    private void checkHCallback() {
        HookManager.get().checkEnv(HCallbackProxy.class);
    }

    private boolean checkInstrumentation(Instrumentation instrumentation) {
        Field[] declaredFields;
        Class<? super Object> superclass;
        if (instrumentation instanceof AppInstrumentation) {
            return true;
        }
        Class<?> cls = instrumentation.getClass();
        Class<?> cls2 = cls;
        if (Instrumentation.class.equals(cls)) {
            return false;
        }
        do {
            for (Field field : cls2.getDeclaredFields()) {
                if (Instrumentation.class.isAssignableFrom(field.getType())) {
                    field.setAccessible(true);
                    try {
                        if (field.get(instrumentation) instanceof AppInstrumentation) {
                            return true;
                        }
                    } catch (Exception e) {
                        return false;
                    }
                }
            }
            superclass = cls2.getSuperclass();
            cls2 = superclass;
        } while (!Instrumentation.class.equals(superclass));
        return false;
    }

    public static AppInstrumentation get() {
        return SAppInstrumentationHolder.sAppInstrumentation;
    }

    private Instrumentation getCurrInstrumentation() {
        return BRActivityThread.get(GBoxCore.mainThread()).mInstrumentation();
    }

    @Override // com.gbox.fake.delegate.BaseInstrumentationDelegate, android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle) {
        checkActivity(activity);
        super.callActivityOnCreate(activity, bundle);
    }

    @Override // com.gbox.fake.delegate.BaseInstrumentationDelegate, android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        checkActivity(activity);
        super.callActivityOnCreate(activity, bundle, persistableBundle);
    }

    @Override // com.gbox.fake.delegate.BaseInstrumentationDelegate, android.app.Instrumentation
    public void callApplicationOnCreate(Application application) {
        checkHCallback();
        super.callApplicationOnCreate(application);
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public void injectHook() {
        try {
            Instrumentation currInstrumentation = getCurrInstrumentation();
            if (currInstrumentation != this && !checkInstrumentation(currInstrumentation)) {
                this.mBaseInstrumentation = currInstrumentation;
                BRActivityThread.get(GBoxCore.mainThread())._set_mInstrumentation(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return !checkInstrumentation(getCurrInstrumentation());
    }

    @Override // com.gbox.fake.delegate.BaseInstrumentationDelegate, android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        try {
            return super.newActivity(classLoader, str, intent);
        } catch (ClassNotFoundException e) {
            return this.mBaseInstrumentation.newActivity(classLoader, str, intent);
        }
    }

    @Override // com.gbox.fake.delegate.BaseInstrumentationDelegate, android.app.Instrumentation
    public Application newApplication(ClassLoader classLoader, String str, Context context) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        ContextCompat.fix(context);
        return super.newApplication(classLoader, str, context);
    }
}
