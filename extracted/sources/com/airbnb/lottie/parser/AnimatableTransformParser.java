package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableScaleValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
/* loaded from: classes.jar:com/airbnb/lottie/parser/AnimatableTransformParser.class */
public class AnimatableTransformParser {
    private static final JsonReader.Options NAMES = JsonReader.Options.of("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");
    private static final JsonReader.Options ANIMATABLE_NAMES = JsonReader.Options.of("k");

    private AnimatableTransformParser() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x002b, code lost:
        if (r4.getKeyframes().get(0).startValue.equals(0.0f, 0.0f) != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean isAnchorPointIdentity(com.airbnb.lottie.model.animatable.AnimatablePathValue r4) {
        /*
            r0 = r4
            if (r0 == 0) goto L2e
            r0 = r4
            boolean r0 = r0.isStatic()
            r7 = r0
            r0 = 0
            r6 = r0
            r0 = r6
            r5 = r0
            r0 = r7
            if (r0 == 0) goto L30
            r0 = r6
            r5 = r0
            r0 = r4
            java.util.List r0 = r0.getKeyframes()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.airbnb.lottie.value.Keyframe r0 = (com.airbnb.lottie.value.Keyframe) r0
            T r0 = r0.startValue
            android.graphics.PointF r0 = (android.graphics.PointF) r0
            r1 = 0
            r2 = 0
            boolean r0 = r0.equals(r1, r2)
            if (r0 == 0) goto L30
        L2e:
            r0 = 1
            r5 = r0
        L30:
            r0 = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.AnimatableTransformParser.isAnchorPointIdentity(com.airbnb.lottie.model.animatable.AnimatablePathValue):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
        if (r4.getKeyframes().get(0).startValue.equals(0.0f, 0.0f) != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean isPositionIdentity(com.airbnb.lottie.model.animatable.AnimatableValue<android.graphics.PointF, android.graphics.PointF> r4) {
        /*
            r0 = r4
            if (r0 == 0) goto L3b
            r0 = r4
            boolean r0 = r0 instanceof com.airbnb.lottie.model.animatable.AnimatableSplitDimensionPathValue
            r7 = r0
            r0 = 0
            r6 = r0
            r0 = r6
            r5 = r0
            r0 = r7
            if (r0 != 0) goto L3d
            r0 = r6
            r5 = r0
            r0 = r4
            boolean r0 = r0.isStatic()
            if (r0 == 0) goto L3d
            r0 = r6
            r5 = r0
            r0 = r4
            java.util.List r0 = r0.getKeyframes()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.airbnb.lottie.value.Keyframe r0 = (com.airbnb.lottie.value.Keyframe) r0
            T r0 = r0.startValue
            android.graphics.PointF r0 = (android.graphics.PointF) r0
            r1 = 0
            r2 = 0
            boolean r0 = r0.equals(r1, r2)
            if (r0 == 0) goto L3d
        L3b:
            r0 = 1
            r5 = r0
        L3d:
            r0 = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.AnimatableTransformParser.isPositionIdentity(com.airbnb.lottie.model.animatable.AnimatableValue):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x002b, code lost:
        if (((java.lang.Float) ((com.airbnb.lottie.value.Keyframe) r3.getKeyframes().get(0)).startValue).floatValue() == 0.0f) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean isRotationIdentity(com.airbnb.lottie.model.animatable.AnimatableFloatValue r3) {
        /*
            r0 = r3
            if (r0 == 0) goto L2e
            r0 = r3
            boolean r0 = r0.isStatic()
            r6 = r0
            r0 = 0
            r5 = r0
            r0 = r5
            r4 = r0
            r0 = r6
            if (r0 == 0) goto L30
            r0 = r5
            r4 = r0
            r0 = r3
            java.util.List r0 = r0.getKeyframes()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.airbnb.lottie.value.Keyframe r0 = (com.airbnb.lottie.value.Keyframe) r0
            T r0 = r0.startValue
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L30
        L2e:
            r0 = 1
            r4 = r0
        L30:
            r0 = r4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.AnimatableTransformParser.isRotationIdentity(com.airbnb.lottie.model.animatable.AnimatableFloatValue):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x002b, code lost:
        if (((com.airbnb.lottie.value.ScaleXY) ((com.airbnb.lottie.value.Keyframe) r4.getKeyframes().get(0)).startValue).equals(1.0f, 1.0f) != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean isScaleIdentity(com.airbnb.lottie.model.animatable.AnimatableScaleValue r4) {
        /*
            r0 = r4
            if (r0 == 0) goto L2e
            r0 = r4
            boolean r0 = r0.isStatic()
            r7 = r0
            r0 = 0
            r6 = r0
            r0 = r6
            r5 = r0
            r0 = r7
            if (r0 == 0) goto L30
            r0 = r6
            r5 = r0
            r0 = r4
            java.util.List r0 = r0.getKeyframes()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.airbnb.lottie.value.Keyframe r0 = (com.airbnb.lottie.value.Keyframe) r0
            T r0 = r0.startValue
            com.airbnb.lottie.value.ScaleXY r0 = (com.airbnb.lottie.value.ScaleXY) r0
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 1065353216(0x3f800000, float:1.0)
            boolean r0 = r0.equals(r1, r2)
            if (r0 == 0) goto L30
        L2e:
            r0 = 1
            r5 = r0
        L30:
            r0 = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.AnimatableTransformParser.isScaleIdentity(com.airbnb.lottie.model.animatable.AnimatableScaleValue):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x002b, code lost:
        if (((java.lang.Float) ((com.airbnb.lottie.value.Keyframe) r3.getKeyframes().get(0)).startValue).floatValue() == 0.0f) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean isSkewAngleIdentity(com.airbnb.lottie.model.animatable.AnimatableFloatValue r3) {
        /*
            r0 = r3
            if (r0 == 0) goto L2e
            r0 = r3
            boolean r0 = r0.isStatic()
            r6 = r0
            r0 = 0
            r5 = r0
            r0 = r5
            r4 = r0
            r0 = r6
            if (r0 == 0) goto L30
            r0 = r5
            r4 = r0
            r0 = r3
            java.util.List r0 = r0.getKeyframes()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.airbnb.lottie.value.Keyframe r0 = (com.airbnb.lottie.value.Keyframe) r0
            T r0 = r0.startValue
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L30
        L2e:
            r0 = 1
            r4 = r0
        L30:
            r0 = r4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.AnimatableTransformParser.isSkewAngleIdentity(com.airbnb.lottie.model.animatable.AnimatableFloatValue):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x002b, code lost:
        if (((java.lang.Float) ((com.airbnb.lottie.value.Keyframe) r3.getKeyframes().get(0)).startValue).floatValue() == 0.0f) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean isSkewIdentity(com.airbnb.lottie.model.animatable.AnimatableFloatValue r3) {
        /*
            r0 = r3
            if (r0 == 0) goto L2e
            r0 = r3
            boolean r0 = r0.isStatic()
            r6 = r0
            r0 = 0
            r5 = r0
            r0 = r5
            r4 = r0
            r0 = r6
            if (r0 == 0) goto L30
            r0 = r5
            r4 = r0
            r0 = r3
            java.util.List r0 = r0.getKeyframes()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.airbnb.lottie.value.Keyframe r0 = (com.airbnb.lottie.value.Keyframe) r0
            T r0 = r0.startValue
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L30
        L2e:
            r0 = 1
            r4 = r0
        L30:
            r0 = r4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.AnimatableTransformParser.isSkewIdentity(com.airbnb.lottie.model.animatable.AnimatableFloatValue):boolean");
    }

    public static AnimatableTransform parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        boolean z = jsonReader.peek() == JsonReader.Token.BEGIN_OBJECT;
        if (z) {
            jsonReader.beginObject();
        }
        AnimatableFloatValue animatableFloatValue = null;
        AnimatablePathValue animatablePathValue = null;
        AnimatableValue<PointF, PointF> animatableValue = null;
        AnimatableScaleValue animatableScaleValue = null;
        AnimatableFloatValue animatableFloatValue2 = null;
        AnimatableFloatValue animatableFloatValue3 = null;
        AnimatableIntegerValue animatableIntegerValue = null;
        AnimatableFloatValue animatableFloatValue4 = null;
        AnimatableFloatValue animatableFloatValue5 = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.selectName(NAMES)) {
                case 0:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        if (jsonReader.selectName(ANIMATABLE_NAMES) != 0) {
                            jsonReader.skipName();
                            jsonReader.skipValue();
                        } else {
                            animatablePathValue = AnimatablePathValueParser.parse(jsonReader, lottieComposition);
                        }
                    }
                    jsonReader.endObject();
                    continue;
                case 1:
                    animatableValue = AnimatablePathValueParser.parseSplitPath(jsonReader, lottieComposition);
                    continue;
                case 2:
                    animatableScaleValue = AnimatableValueParser.parseScale(jsonReader, lottieComposition);
                    continue;
                case 3:
                    lottieComposition.addWarning("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                    continue;
                case 6:
                    animatableFloatValue4 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                    continue;
                case 7:
                    animatableFloatValue5 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                    continue;
                case 8:
                    animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                    continue;
                case 9:
                    animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                    continue;
                default:
                    jsonReader.skipName();
                    jsonReader.skipValue();
                    continue;
            }
            animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
            if (animatableFloatValue.getKeyframes().isEmpty()) {
                animatableFloatValue.getKeyframes().add(new Keyframe(lottieComposition, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(lottieComposition.getEndFrame())));
            } else if (((Keyframe) animatableFloatValue.getKeyframes().get(0)).startValue == 0) {
                animatableFloatValue.getKeyframes().set(0, new Keyframe(lottieComposition, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(lottieComposition.getEndFrame())));
            }
        }
        if (z) {
            jsonReader.endObject();
        }
        AnimatablePathValue animatablePathValue2 = isAnchorPointIdentity(animatablePathValue) ? null : animatablePathValue;
        AnimatableValue<PointF, PointF> animatableValue2 = isPositionIdentity(animatableValue) ? null : animatableValue;
        AnimatableFloatValue animatableFloatValue6 = isRotationIdentity(animatableFloatValue) ? null : animatableFloatValue;
        AnimatableScaleValue animatableScaleValue2 = animatableScaleValue;
        if (isScaleIdentity(animatableScaleValue)) {
            animatableScaleValue2 = null;
        }
        if (isSkewIdentity(animatableFloatValue2)) {
            animatableFloatValue2 = null;
        }
        if (isSkewAngleIdentity(animatableFloatValue3)) {
            animatableFloatValue3 = null;
        }
        return new AnimatableTransform(animatablePathValue2, animatableValue2, animatableScaleValue2, animatableFloatValue6, animatableIntegerValue, animatableFloatValue4, animatableFloatValue5, animatableFloatValue2, animatableFloatValue3);
    }
}
