package com.gbox.fake.service;

import android.net.wifi.WifiInfo;
import black.android.net.wifi.BRIWifiManagerStub;
import black.android.net.wifi.BRWifiInfo;
import black.android.net.wifi.BRWifiSsid;
import black.android.os.BRServiceManager;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/IWifiManagerProxy.class */
public class IWifiManagerProxy extends BinderInvocationStub {
    public static final String TAG = "IWifiManagerProxy";

    @ProxyMethod("getConnectionInfo")
    /* loaded from: classes.jar:com/gbox/fake/service/IWifiManagerProxy$GetConnectionInfo.class */
    public static class GetConnectionInfo extends MethodHook {
        public static String intIP2StringIP(int i) {
            return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
        }

        public static int ip2Int(String str) {
            String[] split = str.split("\\.");
            int i = 0;
            for (int i2 = 0; i2 < split.length; i2++) {
                i |= Integer.parseInt(split[i2]) << (i2 * 8);
            }
            return i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            WifiInfo wifiInfo = (WifiInfo) method.invoke(obj, objArr);
            BRWifiInfo.get(wifiInfo)._set_mBSSID("ac:62:5a:82:65:c4");
            BRWifiInfo.get(wifiInfo)._set_mMacAddress("ac:62:5a:82:65:c4");
            BRWifiInfo.get(wifiInfo)._set_mWifiSsid(BRWifiSsid.get().createFromAsciiEncoded("BlackBox_Wifi"));
            return wifiInfo;
        }
    }

    public IWifiManagerProxy() {
        super(BRServiceManager.get().getService("wifi"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRIWifiManagerStub.get().asInterface(BRServiceManager.get().getService("wifi"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("wifi");
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
