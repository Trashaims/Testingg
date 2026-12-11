package com.airbnb.lottie.configurations.reducemotion;

import android.content.Context;
/* loaded from: classes.jar:com/airbnb/lottie/configurations/reducemotion/IgnoreDisabledSystemAnimationsOption.class */
public class IgnoreDisabledSystemAnimationsOption implements ReducedMotionOption {
    @Override // com.airbnb.lottie.configurations.reducemotion.ReducedMotionOption
    public ReducedMotionMode getCurrentReducedMotionMode(Context context) {
        return ReducedMotionMode.STANDARD_MOTION;
    }
}
