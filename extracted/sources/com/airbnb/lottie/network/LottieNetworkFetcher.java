package com.airbnb.lottie.network;

import java.io.IOException;
/* loaded from: classes.jar:com/airbnb/lottie/network/LottieNetworkFetcher.class */
public interface LottieNetworkFetcher {
    LottieFetchResult fetchSync(String str) throws IOException;
}
