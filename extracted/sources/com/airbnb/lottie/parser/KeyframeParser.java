package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.lang.ref.WeakReference;
/* loaded from: classes.jar:com/airbnb/lottie/parser/KeyframeParser.class */
class KeyframeParser {
    private static final float MAX_CP_VALUE = 100.0f;
    private static SparseArrayCompat<WeakReference<Interpolator>> pathInterpolatorCache;
    private static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
    static JsonReader.Options NAMES = JsonReader.Options.of("t", "s", "e", "o", "i", "h", "to", "ti");
    static JsonReader.Options INTERPOLATOR_NAMES = JsonReader.Options.of("x", "y");

    KeyframeParser() {
    }

    private static WeakReference<Interpolator> getInterpolator(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (KeyframeParser.class) {
            try {
                weakReference = pathInterpolatorCache().get(i);
            } catch (Throwable th) {
                throw th;
            }
        }
        return weakReference;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x007f, code lost:
        if (r9 == null) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [android.view.animation.Interpolator] */
    /* JADX WARN: Type inference failed for: r0v30, types: [android.view.animation.Interpolator] */
    /* JADX WARN: Type inference failed for: r0v37, types: [android.view.animation.Interpolator] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.view.animation.Interpolator interpolatorFor(android.graphics.PointF r5, android.graphics.PointF r6) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.KeyframeParser.interpolatorFor(android.graphics.PointF, android.graphics.PointF):android.view.animation.Interpolator");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> Keyframe<T> parse(JsonReader jsonReader, LottieComposition lottieComposition, float f, ValueParser<T> valueParser, boolean z, boolean z2) throws IOException {
        return (z && z2) ? parseMultiDimensionalKeyframe(lottieComposition, jsonReader, f, valueParser) : z ? parseKeyframe(lottieComposition, jsonReader, f, valueParser) : parseStaticValue(jsonReader, f, valueParser);
    }

    private static <T> Keyframe<T> parseKeyframe(LottieComposition lottieComposition, JsonReader jsonReader, float f, ValueParser<T> valueParser) throws IOException {
        Interpolator interpolatorFor;
        T t;
        jsonReader.beginObject();
        PointF pointF = null;
        T t2 = null;
        PointF pointF2 = null;
        boolean z = false;
        float f2 = 0.0f;
        PointF pointF3 = null;
        T t3 = null;
        PointF pointF4 = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.selectName(NAMES)) {
                case 0:
                    f2 = (float) jsonReader.nextDouble();
                    break;
                case 1:
                    t2 = valueParser.parse(jsonReader, f);
                    break;
                case 2:
                    t3 = valueParser.parse(jsonReader, f);
                    break;
                case 3:
                    pointF = JsonUtils.jsonToPoint(jsonReader, 1.0f);
                    break;
                case 4:
                    pointF4 = JsonUtils.jsonToPoint(jsonReader, 1.0f);
                    break;
                case 5:
                    if (jsonReader.nextInt() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case 6:
                    pointF3 = JsonUtils.jsonToPoint(jsonReader, f);
                    break;
                case 7:
                    pointF2 = JsonUtils.jsonToPoint(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            interpolatorFor = LINEAR_INTERPOLATOR;
            t = t2;
        } else {
            interpolatorFor = (pointF == null || pointF4 == null) ? LINEAR_INTERPOLATOR : interpolatorFor(pointF, pointF4);
            t = t3;
        }
        Keyframe<T> keyframe = new Keyframe<>(lottieComposition, t2, t, interpolatorFor, f2, null);
        keyframe.pathCp1 = pointF3;
        keyframe.pathCp2 = pointF2;
        return keyframe;
    }

    private static <T> Keyframe<T> parseMultiDimensionalKeyframe(LottieComposition lottieComposition, JsonReader jsonReader, float f, ValueParser<T> valueParser) throws IOException {
        Interpolator interpolator;
        Interpolator interpolatorFor;
        Interpolator interpolator2;
        T t;
        jsonReader.beginObject();
        PointF pointF = null;
        boolean z = false;
        PointF pointF2 = null;
        PointF pointF3 = null;
        PointF pointF4 = null;
        T t2 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointF7 = null;
        float f2 = 0.0f;
        PointF pointF8 = null;
        T t3 = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.selectName(NAMES)) {
                case 0:
                    f2 = (float) jsonReader.nextDouble();
                    break;
                case 1:
                    t2 = valueParser.parse(jsonReader, f);
                    break;
                case 2:
                    t3 = valueParser.parse(jsonReader, f);
                    break;
                case 3:
                    if (jsonReader.peek() != JsonReader.Token.BEGIN_OBJECT) {
                        pointF2 = JsonUtils.jsonToPoint(jsonReader, f);
                        break;
                    } else {
                        jsonReader.beginObject();
                        float f3 = 0.0f;
                        float f4 = 0.0f;
                        float f5 = 0.0f;
                        float f6 = 0.0f;
                        while (jsonReader.hasNext()) {
                            int selectName = jsonReader.selectName(INTERPOLATOR_NAMES);
                            if (selectName != 0) {
                                if (selectName != 1) {
                                    jsonReader.skipValue();
                                } else if (jsonReader.peek() == JsonReader.Token.NUMBER) {
                                    f6 = (float) jsonReader.nextDouble();
                                    f4 = f6;
                                } else {
                                    jsonReader.beginArray();
                                    f4 = (float) jsonReader.nextDouble();
                                    f6 = jsonReader.peek() == JsonReader.Token.NUMBER ? (float) jsonReader.nextDouble() : f4;
                                    jsonReader.endArray();
                                }
                            } else if (jsonReader.peek() == JsonReader.Token.NUMBER) {
                                f5 = (float) jsonReader.nextDouble();
                                f3 = f5;
                            } else {
                                jsonReader.beginArray();
                                f3 = (float) jsonReader.nextDouble();
                                f5 = jsonReader.peek() == JsonReader.Token.NUMBER ? (float) jsonReader.nextDouble() : f3;
                                jsonReader.endArray();
                            }
                        }
                        pointF4 = new PointF(f3, f4);
                        pointF5 = new PointF(f5, f6);
                        jsonReader.endObject();
                        break;
                    }
                case 4:
                    if (jsonReader.peek() != JsonReader.Token.BEGIN_OBJECT) {
                        pointF3 = JsonUtils.jsonToPoint(jsonReader, f);
                        break;
                    } else {
                        jsonReader.beginObject();
                        float f7 = 0.0f;
                        float f8 = 0.0f;
                        float f9 = 0.0f;
                        float f10 = 0.0f;
                        while (jsonReader.hasNext()) {
                            int selectName2 = jsonReader.selectName(INTERPOLATOR_NAMES);
                            if (selectName2 != 0) {
                                if (selectName2 != 1) {
                                    jsonReader.skipValue();
                                } else if (jsonReader.peek() == JsonReader.Token.NUMBER) {
                                    f10 = (float) jsonReader.nextDouble();
                                    f8 = f10;
                                } else {
                                    jsonReader.beginArray();
                                    f8 = (float) jsonReader.nextDouble();
                                    f10 = jsonReader.peek() == JsonReader.Token.NUMBER ? (float) jsonReader.nextDouble() : f8;
                                    jsonReader.endArray();
                                }
                            } else if (jsonReader.peek() == JsonReader.Token.NUMBER) {
                                f9 = (float) jsonReader.nextDouble();
                                f7 = f9;
                            } else {
                                jsonReader.beginArray();
                                f7 = (float) jsonReader.nextDouble();
                                f9 = jsonReader.peek() == JsonReader.Token.NUMBER ? (float) jsonReader.nextDouble() : f7;
                                jsonReader.endArray();
                            }
                        }
                        pointF6 = new PointF(f7, f8);
                        pointF7 = new PointF(f9, f10);
                        jsonReader.endObject();
                        break;
                    }
                case 5:
                    if (jsonReader.nextInt() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case 6:
                    pointF8 = JsonUtils.jsonToPoint(jsonReader, f);
                    break;
                case 7:
                    pointF = JsonUtils.jsonToPoint(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            interpolator = LINEAR_INTERPOLATOR;
            t = t2;
        } else {
            if (pointF2 != null && pointF3 != null) {
                interpolator = interpolatorFor(pointF2, pointF3);
            } else if (pointF4 != null && pointF5 != null && pointF6 != null && pointF7 != null) {
                Interpolator interpolatorFor2 = interpolatorFor(pointF4, pointF6);
                interpolatorFor = interpolatorFor(pointF5, pointF7);
                interpolator2 = interpolatorFor2;
                t = t3;
                interpolator = null;
                Keyframe<T> keyframe = (interpolator2 != null || interpolatorFor == null) ? new Keyframe<>(lottieComposition, t2, t, interpolator, f2, null) : new Keyframe<>(lottieComposition, t2, t, interpolator2, interpolatorFor, f2, null);
                keyframe.pathCp1 = pointF8;
                keyframe.pathCp2 = pointF;
                return keyframe;
            } else {
                interpolator = LINEAR_INTERPOLATOR;
            }
            t = t3;
        }
        interpolator2 = null;
        interpolatorFor = null;
        if (interpolator2 != null) {
        }
        keyframe.pathCp1 = pointF8;
        keyframe.pathCp2 = pointF;
        return keyframe;
    }

    private static <T> Keyframe<T> parseStaticValue(JsonReader jsonReader, float f, ValueParser<T> valueParser) throws IOException {
        return new Keyframe<>(valueParser.parse(jsonReader, f));
    }

    private static SparseArrayCompat<WeakReference<Interpolator>> pathInterpolatorCache() {
        if (pathInterpolatorCache == null) {
            pathInterpolatorCache = new SparseArrayCompat<>();
        }
        return pathInterpolatorCache;
    }

    private static void putInterpolator(int i, WeakReference<Interpolator> weakReference) {
        synchronized (KeyframeParser.class) {
            try {
                pathInterpolatorCache.put(i, weakReference);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
