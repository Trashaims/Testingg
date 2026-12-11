package com.airbnb.lottie.model.content;

import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
/* loaded from: classes.jar:com/airbnb/lottie/model/content/BlurEffect.class */
public class BlurEffect {
    final AnimatableFloatValue blurriness;

    public BlurEffect(AnimatableFloatValue animatableFloatValue) {
        this.blurriness = animatableFloatValue;
    }

    public AnimatableFloatValue getBlurriness() {
        return this.blurriness;
    }
}
