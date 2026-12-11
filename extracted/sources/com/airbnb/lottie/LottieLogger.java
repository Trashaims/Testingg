package com.airbnb.lottie;
/* loaded from: classes.jar:com/airbnb/lottie/LottieLogger.class */
public interface LottieLogger {
    void debug(String str);

    void debug(String str, Throwable th);

    void error(String str, Throwable th);

    void warning(String str);

    void warning(String str, Throwable th);
}
