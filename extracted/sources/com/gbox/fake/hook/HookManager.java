package com.gbox.fake.hook;

import android.util.Log;
import com.gbox.GBoxCore;
import com.gbox.fake.delegate.AppInstrumentation;
import com.gbox.fake.service.BuildProxy;
import com.gbox.fake.service.HCallbackProxy;
import com.gbox.fake.service.IAccessibilityManagerProxy;
import com.gbox.fake.service.IAccountManagerProxy;
import com.gbox.fake.service.IActivityClientProxy;
import com.gbox.fake.service.IActivityManagerProxy;
import com.gbox.fake.service.IActivityTaskManagerProxy;
import com.gbox.fake.service.IAlarmManagerProxy;
import com.gbox.fake.service.IAppOpsManagerProxy;
import com.gbox.fake.service.IAppWidgetManagerProxy;
import com.gbox.fake.service.IAutofillManagerProxy;
import com.gbox.fake.service.IConnectivityManagerProxy;
import com.gbox.fake.service.IContextHubServiceProxy;
import com.gbox.fake.service.IDeviceIdentifiersPolicyProxy;
import com.gbox.fake.service.IDevicePolicyManagerProxy;
import com.gbox.fake.service.IDisplayManagerProxy;
import com.gbox.fake.service.IFingerprintManagerProxy;
import com.gbox.fake.service.IGraphicsStatsProxy;
import com.gbox.fake.service.IJobServiceProxy;
import com.gbox.fake.service.ILauncherAppsProxy;
import com.gbox.fake.service.ILocaleManagerProxy;
import com.gbox.fake.service.ILocationManagerProxy;
import com.gbox.fake.service.IMediaRouterServiceProxy;
import com.gbox.fake.service.IMediaSessionManagerProxy;
import com.gbox.fake.service.INetworkManagementServiceProxy;
import com.gbox.fake.service.INotificationManagerProxy;
import com.gbox.fake.service.IPackageManagerProxy;
import com.gbox.fake.service.IPermissionManagerProxy;
import com.gbox.fake.service.IPersistentDataBlockServiceProxy;
import com.gbox.fake.service.IPhoneSubInfoProxy;
import com.gbox.fake.service.IPowerManagerProxy;
import com.gbox.fake.service.IShortcutManagerProxy;
import com.gbox.fake.service.IStorageManagerProxy;
import com.gbox.fake.service.IStorageStatsManagerProxy;
import com.gbox.fake.service.ISystemUpdateProxy;
import com.gbox.fake.service.ITelephonyManagerProxy;
import com.gbox.fake.service.ITelephonyRegistryProxy;
import com.gbox.fake.service.IUserManagerProxy;
import com.gbox.fake.service.IVibratorServiceProxy;
import com.gbox.fake.service.IVpnManagerProxy;
import com.gbox.fake.service.IWifiManagerProxy;
import com.gbox.fake.service.IWifiScannerProxy;
import com.gbox.fake.service.IWindowManagerProxy;
import com.gbox.fake.service.context.ContentServiceProxy;
import com.gbox.fake.service.context.RestrictionsManagerProxy;
import com.gbox.fake.service.libcore.OsProxy;
import com.gbox.utils.Slog;
import com.gbox.utils.compat.BuildCompat;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.jar:com/gbox/fake/hook/HookManager.class */
public class HookManager {
    public static final String TAG = "HookManager";
    private static final HookManager sHookManager = new HookManager();
    private final Map<Class<?>, IInjectHook> mInjectors = new HashMap();

    public static HookManager get() {
        return sHookManager;
    }

    void addInjector(IInjectHook iInjectHook) {
        this.mInjectors.put(iInjectHook.getClass(), iInjectHook);
    }

    public void checkAll() {
        for (Class<?> cls : this.mInjectors.keySet()) {
            IInjectHook iInjectHook = this.mInjectors.get(cls);
            if (iInjectHook != null && iInjectHook.isBadEnv()) {
                Log.d(TAG, "checkEnv: " + cls.getSimpleName() + " is bad env");
                iInjectHook.injectHook();
            }
        }
    }

    public void checkEnv(Class<?> cls) {
        IInjectHook iInjectHook = this.mInjectors.get(cls);
        if (iInjectHook == null || !iInjectHook.isBadEnv()) {
            return;
        }
        Log.d(TAG, "checkEnv: " + cls.getSimpleName() + " is bad env");
        iInjectHook.injectHook();
    }

    public void init() {
        if (GBoxCore.get().isBlackProcess() || GBoxCore.get().isServerProcess()) {
            addInjector(new IDisplayManagerProxy());
            addInjector(new OsProxy());
            addInjector(new IActivityManagerProxy());
            addInjector(new IPackageManagerProxy());
            addInjector(new ITelephonyManagerProxy());
            addInjector(new HCallbackProxy());
            addInjector(new IAppOpsManagerProxy());
            addInjector(new INotificationManagerProxy());
            addInjector(new IAlarmManagerProxy());
            addInjector(new IAppWidgetManagerProxy());
            addInjector(new ContentServiceProxy());
            addInjector(new IWindowManagerProxy());
            addInjector(new IUserManagerProxy());
            addInjector(new RestrictionsManagerProxy());
            addInjector(new IMediaSessionManagerProxy());
            addInjector(new ILocationManagerProxy());
            addInjector(new IStorageManagerProxy());
            addInjector(new ILauncherAppsProxy());
            addInjector(new IJobServiceProxy());
            addInjector(new IAccessibilityManagerProxy());
            addInjector(new ITelephonyRegistryProxy());
            addInjector(new IDevicePolicyManagerProxy());
            addInjector(new IAccountManagerProxy());
            addInjector(new IConnectivityManagerProxy());
            addInjector(new IPhoneSubInfoProxy());
            addInjector(new IMediaRouterServiceProxy());
            addInjector(new IPowerManagerProxy());
            addInjector(new IContextHubServiceProxy());
            addInjector(new IVibratorServiceProxy());
            addInjector(new IPersistentDataBlockServiceProxy());
            addInjector(AppInstrumentation.get());
            addInjector(new IWifiManagerProxy());
            addInjector(new IWifiScannerProxy());
            addInjector(new BuildProxy());
            if (BuildCompat.isT()) {
                addInjector(new ILocaleManagerProxy());
            }
            if (BuildCompat.isS()) {
                addInjector(new IActivityClientProxy(null));
                addInjector(new IVpnManagerProxy());
            }
            if (BuildCompat.isR()) {
                addInjector(new IPermissionManagerProxy());
            }
            if (BuildCompat.isQ()) {
                addInjector(new IActivityTaskManagerProxy());
            }
            if (BuildCompat.isPie()) {
                addInjector(new ISystemUpdateProxy());
            }
            if (BuildCompat.isOreo()) {
                addInjector(new IAutofillManagerProxy());
                addInjector(new IDeviceIdentifiersPolicyProxy());
                addInjector(new IStorageStatsManagerProxy());
            }
            if (BuildCompat.isN_MR1()) {
                addInjector(new IShortcutManagerProxy());
            }
            if (BuildCompat.isN()) {
                addInjector(new INetworkManagementServiceProxy());
            }
            if (BuildCompat.isM()) {
                addInjector(new IFingerprintManagerProxy());
                addInjector(new IGraphicsStatsProxy());
            }
            if (BuildCompat.isL()) {
                addInjector(new IJobServiceProxy());
            }
        }
        injectAll();
    }

    void injectAll() {
        for (IInjectHook iInjectHook : this.mInjectors.values()) {
            try {
                Slog.d(TAG, "hook: " + iInjectHook);
                iInjectHook.injectHook();
            } catch (Exception e) {
                Slog.d(TAG, "hook error: " + iInjectHook);
            }
        }
    }
}
