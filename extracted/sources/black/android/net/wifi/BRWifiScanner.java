package black.android.net.wifi;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/net/wifi/BRWifiScanner.class */
public class BRWifiScanner {
    public static WifiScannerContext get(Object obj) {
        return (WifiScannerContext) BlackReflection.create(WifiScannerContext.class, obj, false);
    }

    public static WifiScannerStatic get() {
        return (WifiScannerStatic) BlackReflection.create(WifiScannerStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(WifiScannerContext.class);
    }

    public static WifiScannerContext getWithException(Object obj) {
        return (WifiScannerContext) BlackReflection.create(WifiScannerContext.class, obj, true);
    }

    public static WifiScannerStatic getWithException() {
        return (WifiScannerStatic) BlackReflection.create(WifiScannerStatic.class, null, true);
    }
}
