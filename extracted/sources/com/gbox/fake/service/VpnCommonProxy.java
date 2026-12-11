package com.gbox.fake.service;

import black.com.android.internal.net.BRVpnConfig;
import black.com.android.internal.net.VpnConfigContext;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.proxy.ProxyVpnService;
import com.gbox.utils.MethodParameterUtils;
import java.lang.reflect.Method;
import java.util.List;
/* loaded from: classes.jar:com/gbox/fake/service/VpnCommonProxy.class */
public class VpnCommonProxy {

    @ProxyMethod("prepareVpn")
    /* loaded from: classes.jar:com/gbox/fake/service/VpnCommonProxy$PrepareVpn.class */
    public static class PrepareVpn extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("establishVpn")
    /* loaded from: classes.jar:com/gbox/fake/service/VpnCommonProxy$establishVpn.class */
    public static class establishVpn extends MethodHook {
        private void handlePackage(List<String> list) {
            if (list != null && list.contains(GActivityThread.getAppPackageName())) {
                list.add(GBoxCore.getHostPkg());
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            VpnConfigContext vpnConfigContext = BRVpnConfig.get(objArr[0]);
            vpnConfigContext._set_user(ProxyVpnService.class.getName());
            handlePackage(vpnConfigContext.allowedApplications());
            handlePackage(vpnConfigContext.disallowedApplications());
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setVpnPackageAuthorization")
    /* loaded from: classes.jar:com/gbox/fake/service/VpnCommonProxy$setVpnPackageAuthorization.class */
    public static class setVpnPackageAuthorization extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }
}
