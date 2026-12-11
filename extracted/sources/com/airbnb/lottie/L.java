package com.airbnb.lottie;

import android.content.Context;
import com.airbnb.lottie.configurations.reducemotion.ReducedMotionOption;
import com.airbnb.lottie.configurations.reducemotion.SystemReducedMotionOption;
import com.airbnb.lottie.network.DefaultLottieNetworkFetcher;
import com.airbnb.lottie.network.LottieNetworkCacheProvider;
import com.airbnb.lottie.network.LottieNetworkFetcher;
import com.airbnb.lottie.network.NetworkCache;
import com.airbnb.lottie.network.NetworkFetcher;
import com.airbnb.lottie.utils.LottieTrace;
import java.io.File;
/* loaded from: classes.jar:com/airbnb/lottie/L.class */
public class L {
    public static boolean DBG = false;
    public static final String TAG = "LOTTIE";
    private static LottieNetworkCacheProvider cacheProvider;
    private static boolean disablePathInterpolatorCache = true;
    private static LottieNetworkFetcher fetcher;
    private static ThreadLocal<LottieTrace> lottieTrace;
    private static volatile NetworkCache networkCache;
    private static boolean networkCacheEnabled = true;
    private static volatile NetworkFetcher networkFetcher;
    private static boolean traceEnabled;
    private static AsyncUpdates defaultAsyncUpdates = AsyncUpdates.AUTOMATIC;
    private static ReducedMotionOption reducedMotionOption = new SystemReducedMotionOption();

    private L() {
    }

    public static void beginSection(String str) {
        if (traceEnabled) {
            getTrace().beginSection(str);
        }
    }

    public static float endSection(String str) {
        if (traceEnabled) {
            return getTrace().endSection(str);
        }
        return 0.0f;
    }

    public static AsyncUpdates getDefaultAsyncUpdates() {
        return defaultAsyncUpdates;
    }

    public static boolean getDisablePathInterpolatorCache() {
        return disablePathInterpolatorCache;
    }

    public static ReducedMotionOption getReducedMotionOption() {
        return reducedMotionOption;
    }

    private static LottieTrace getTrace() {
        LottieTrace lottieTrace2 = lottieTrace.get();
        LottieTrace lottieTrace3 = lottieTrace2;
        if (lottieTrace2 == null) {
            lottieTrace3 = new LottieTrace();
            lottieTrace.set(lottieTrace3);
        }
        return lottieTrace3;
    }

    public static boolean isTraceEnabled() {
        return traceEnabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ File lambda$networkCache$0(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    public static NetworkCache networkCache(Context context) {
        if (networkCacheEnabled) {
            final Context applicationContext = context.getApplicationContext();
            NetworkCache networkCache2 = networkCache;
            NetworkCache networkCache3 = networkCache2;
            if (networkCache2 == null) {
                synchronized (NetworkCache.class) {
                    try {
                        NetworkCache networkCache4 = networkCache;
                        networkCache3 = networkCache4;
                        if (networkCache4 == null) {
                            LottieNetworkCacheProvider lottieNetworkCacheProvider = cacheProvider;
                            if (lottieNetworkCacheProvider == null) {
                                lottieNetworkCacheProvider = new LottieNetworkCacheProvider(applicationContext) { // from class: com.airbnb.lottie.L$$ExternalSyntheticLambda0
                                    public final Context f$0;

                                    {
                                        this.f$0 = applicationContext;
                                    }

                                    @Override // com.airbnb.lottie.network.LottieNetworkCacheProvider
                                    public final File getCacheDir() {
                                        return L.lambda$networkCache$0(this.f$0);
                                    }
                                };
                            }
                            NetworkCache networkCache5 = new NetworkCache(lottieNetworkCacheProvider);
                            networkCache = networkCache5;
                            networkCache3 = networkCache5;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return networkCache3;
        }
        return null;
    }

    public static NetworkFetcher networkFetcher(Context context) {
        NetworkFetcher networkFetcher2 = networkFetcher;
        NetworkFetcher networkFetcher3 = networkFetcher2;
        if (networkFetcher2 == null) {
            synchronized (NetworkFetcher.class) {
                try {
                    NetworkFetcher networkFetcher4 = networkFetcher;
                    networkFetcher3 = networkFetcher4;
                    if (networkFetcher4 == null) {
                        NetworkCache networkCache2 = networkCache(context);
                        DefaultLottieNetworkFetcher defaultLottieNetworkFetcher = fetcher;
                        if (defaultLottieNetworkFetcher == null) {
                            defaultLottieNetworkFetcher = new DefaultLottieNetworkFetcher();
                        }
                        networkFetcher3 = new NetworkFetcher(networkCache2, defaultLottieNetworkFetcher);
                        networkFetcher = networkFetcher3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return networkFetcher3;
    }

    public static void setCacheProvider(LottieNetworkCacheProvider lottieNetworkCacheProvider) {
        LottieNetworkCacheProvider lottieNetworkCacheProvider2 = cacheProvider;
        if (lottieNetworkCacheProvider2 == null && lottieNetworkCacheProvider == null) {
            return;
        }
        if (lottieNetworkCacheProvider2 == null || !lottieNetworkCacheProvider2.equals(lottieNetworkCacheProvider)) {
            cacheProvider = lottieNetworkCacheProvider;
            networkCache = null;
        }
    }

    public static void setDefaultAsyncUpdates(AsyncUpdates asyncUpdates) {
        defaultAsyncUpdates = asyncUpdates;
    }

    public static void setDisablePathInterpolatorCache(boolean z) {
        disablePathInterpolatorCache = z;
    }

    public static void setFetcher(LottieNetworkFetcher lottieNetworkFetcher) {
        LottieNetworkFetcher lottieNetworkFetcher2 = fetcher;
        if (lottieNetworkFetcher2 == null && lottieNetworkFetcher == null) {
            return;
        }
        if (lottieNetworkFetcher2 == null || !lottieNetworkFetcher2.equals(lottieNetworkFetcher)) {
            fetcher = lottieNetworkFetcher;
            networkFetcher = null;
        }
    }

    public static void setNetworkCacheEnabled(boolean z) {
        networkCacheEnabled = z;
    }

    public static void setReducedMotionOption(ReducedMotionOption reducedMotionOption2) {
        reducedMotionOption = reducedMotionOption2;
    }

    public static void setTraceEnabled(boolean z) {
        if (traceEnabled == z) {
            return;
        }
        traceEnabled = z;
        if (z && lottieTrace == null) {
            lottieTrace = new ThreadLocal<>();
        }
    }
}
