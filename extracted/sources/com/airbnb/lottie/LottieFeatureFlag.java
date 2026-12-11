package com.airbnb.lottie;
/* loaded from: classes.jar:com/airbnb/lottie/LottieFeatureFlag.class */
public enum LottieFeatureFlag {
    MergePathsApi19(19);
    
    public final int minRequiredSdkVersion;

    LottieFeatureFlag(int i) {
        this.minRequiredSdkVersion = i;
    }
}
