package com.gbox.proxy;

import com.gbox.GBoxCore;
import java.util.Locale;
/* loaded from: classes.jar:com/gbox/proxy/ProxyManifest.class */
public class ProxyManifest {
    public static final int FREE_COUNT = 50;

    public static String TransparentProxyActivity(int i) {
        return String.format(Locale.CHINA, "com.gbox.proxy.TransparentProxyActivity$P%d", Integer.valueOf(i));
    }

    public static String getBindProvider() {
        return GBoxCore.getHostPkg() + ".SystemCallProvider";
    }

    public static String getProcessName(int i) {
        return GBoxCore.getHostPkg() + ":p" + i;
    }

    public static String getProxyActivity(int i) {
        return String.format(Locale.CHINA, "com.gbox.proxy.ProxyActivity$P%d", Integer.valueOf(i));
    }

    public static String getProxyAuthorities(int i) {
        return String.format(Locale.CHINA, "%s.proxy_content_provider_%d", GBoxCore.getHostPkg(), Integer.valueOf(i));
    }

    public static String getProxyFileProvider() {
        return GBoxCore.getHostPkg() + ".FileProvider";
    }

    public static String getProxyJobService(int i) {
        return String.format(Locale.CHINA, "com.gbox.proxy.ProxyJobService$P%d", Integer.valueOf(i));
    }

    public static String getProxyPendingActivity(int i) {
        return String.format(Locale.CHINA, "com.gbox.proxy.ProxyPendingActivity$P%d", Integer.valueOf(i));
    }

    public static String getProxyReceiver() {
        return GBoxCore.getHostPkg() + ".stub_receiver";
    }

    public static String getProxyService(int i) {
        return String.format(Locale.CHINA, "com.gbox.proxy.ProxyService$P%d", Integer.valueOf(i));
    }

    public static boolean isProxy(String str) {
        return getBindProvider().equals(str) || str.contains("proxy_content_provider_");
    }
}
