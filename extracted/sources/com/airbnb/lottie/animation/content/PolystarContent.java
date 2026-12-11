package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;
/* loaded from: classes.jar:com/airbnb/lottie/animation/content/PolystarContent.class */
public class PolystarContent implements PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
    private static final float POLYGON_MAGIC_NUMBER = 0.25f;
    private static final float POLYSTAR_MAGIC_NUMBER = 0.47829f;
    private final boolean hidden;
    private final BaseKeyframeAnimation<?, Float> innerRadiusAnimation;
    private final BaseKeyframeAnimation<?, Float> innerRoundednessAnimation;
    private boolean isPathValid;
    private final boolean isReversed;
    private final LottieDrawable lottieDrawable;
    private final String name;
    private final BaseKeyframeAnimation<?, Float> outerRadiusAnimation;
    private final BaseKeyframeAnimation<?, Float> outerRoundednessAnimation;
    private final BaseKeyframeAnimation<?, Float> pointsAnimation;
    private final BaseKeyframeAnimation<?, PointF> positionAnimation;
    private final BaseKeyframeAnimation<?, Float> rotationAnimation;
    private final PolystarShape.Type type;
    private final Path path = new Path();
    private final Path lastSegmentPath = new Path();
    private final PathMeasure lastSegmentPathMeasure = new PathMeasure();
    private final float[] lastSegmentPosition = new float[2];
    private final CompoundTrimPathContent trimPaths = new CompoundTrimPathContent();

    /* renamed from: com.airbnb.lottie.animation.content.PolystarContent$1  reason: invalid class name */
    /* loaded from: classes.jar:com/airbnb/lottie/animation/content/PolystarContent$1.class */
    static /* synthetic */ class AnonymousClass1 {
        static final int[] $SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type;

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x0020 -> B:11:0x0014). Please submit an issue!!! */
        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            $SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public PolystarContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, PolystarShape polystarShape) {
        this.lottieDrawable = lottieDrawable;
        this.name = polystarShape.getName();
        PolystarShape.Type type = polystarShape.getType();
        this.type = type;
        this.hidden = polystarShape.isHidden();
        this.isReversed = polystarShape.isReversed();
        FloatKeyframeAnimation createAnimation = polystarShape.getPoints().createAnimation();
        this.pointsAnimation = createAnimation;
        BaseKeyframeAnimation<PointF, PointF> createAnimation2 = polystarShape.getPosition().createAnimation();
        this.positionAnimation = createAnimation2;
        FloatKeyframeAnimation createAnimation3 = polystarShape.getRotation().createAnimation();
        this.rotationAnimation = createAnimation3;
        FloatKeyframeAnimation createAnimation4 = polystarShape.getOuterRadius().createAnimation();
        this.outerRadiusAnimation = createAnimation4;
        FloatKeyframeAnimation createAnimation5 = polystarShape.getOuterRoundedness().createAnimation();
        this.outerRoundednessAnimation = createAnimation5;
        if (type == PolystarShape.Type.STAR) {
            this.innerRadiusAnimation = polystarShape.getInnerRadius().createAnimation();
            this.innerRoundednessAnimation = polystarShape.getInnerRoundedness().createAnimation();
        } else {
            this.innerRadiusAnimation = null;
            this.innerRoundednessAnimation = null;
        }
        baseLayer.addAnimation(createAnimation);
        baseLayer.addAnimation(createAnimation2);
        baseLayer.addAnimation(createAnimation3);
        baseLayer.addAnimation(createAnimation4);
        baseLayer.addAnimation(createAnimation5);
        if (type == PolystarShape.Type.STAR) {
            baseLayer.addAnimation(this.innerRadiusAnimation);
            baseLayer.addAnimation(this.innerRoundednessAnimation);
        }
        createAnimation.addUpdateListener(this);
        createAnimation2.addUpdateListener(this);
        createAnimation3.addUpdateListener(this);
        createAnimation4.addUpdateListener(this);
        createAnimation5.addUpdateListener(this);
        if (type == PolystarShape.Type.STAR) {
            this.innerRadiusAnimation.addUpdateListener(this);
            this.innerRoundednessAnimation.addUpdateListener(this);
        }
    }

    private void createPolygonPath() {
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation;
        PolystarContent polystarContent = this;
        int floor = (int) Math.floor(polystarContent.pointsAnimation.getValue().floatValue());
        double radians = Math.toRadians((polystarContent.rotationAnimation == null ? 0.0d : baseKeyframeAnimation.getValue().floatValue()) - 90.0d);
        double d = floor;
        float f = (float) (6.283185307179586d / d);
        float floatValue = polystarContent.outerRoundednessAnimation.getValue().floatValue() / 100.0f;
        float floatValue2 = polystarContent.outerRadiusAnimation.getValue().floatValue();
        double d2 = floatValue2;
        float cos = (float) (Math.cos(radians) * d2);
        float sin = (float) (Math.sin(radians) * d2);
        polystarContent.path.moveTo(cos, sin);
        double d3 = f;
        double ceil = Math.ceil(d);
        double d4 = radians + d3;
        int i = 0;
        while (true) {
            double d5 = i;
            if (d5 >= ceil) {
                PointF value = polystarContent.positionAnimation.getValue();
                polystarContent.path.offset(value.x, value.y);
                polystarContent.path.close();
                return;
            }
            float cos2 = (float) (d2 * Math.cos(d4));
            float sin2 = (float) (d2 * Math.sin(d4));
            if (floatValue != 0.0f) {
                double atan2 = (float) (Math.atan2(sin, cos) - 1.5707963267948966d);
                float cos3 = (float) Math.cos(atan2);
                float sin3 = (float) Math.sin(atan2);
                double atan22 = (float) (Math.atan2(sin2, cos2) - 1.5707963267948966d);
                float cos4 = (float) Math.cos(atan22);
                float sin4 = (float) Math.sin(atan22);
                float f2 = floatValue2 * floatValue * POLYGON_MAGIC_NUMBER;
                float f3 = cos3 * f2;
                float f4 = sin3 * f2;
                float f5 = cos4 * f2;
                float f6 = f2 * sin4;
                if (d5 == ceil - 1.0d) {
                    polystarContent = this;
                    polystarContent.lastSegmentPath.reset();
                    polystarContent.lastSegmentPath.moveTo(cos, sin);
                    float f7 = cos - f3;
                    float f8 = sin - f4;
                    float f9 = cos2 + f5;
                    float f10 = f6 + sin2;
                    polystarContent.lastSegmentPath.cubicTo(f7, f8, f9, f10, cos2, sin2);
                    polystarContent.lastSegmentPathMeasure.setPath(polystarContent.lastSegmentPath, false);
                    PathMeasure pathMeasure = polystarContent.lastSegmentPathMeasure;
                    pathMeasure.getPosTan(pathMeasure.getLength() * 0.9999f, polystarContent.lastSegmentPosition, null);
                    Path path = polystarContent.path;
                    float[] fArr = polystarContent.lastSegmentPosition;
                    path.cubicTo(f7, f8, f9, f10, fArr[0], fArr[1]);
                } else {
                    polystarContent = this;
                    polystarContent.path.cubicTo(cos - f3, sin - f4, cos2 + f5, sin2 + f6, cos2, sin2);
                }
            } else if (d5 == ceil - 1.0d) {
                sin = sin2;
                cos = cos2;
                i++;
            } else {
                polystarContent.path.lineTo(cos2, sin2);
            }
            d4 += d3;
            sin = sin2;
            cos = cos2;
            i++;
        }
    }

    private void createStarPath() {
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation;
        float cos;
        float sin;
        double d;
        float f;
        float floatValue = this.pointsAnimation.getValue().floatValue();
        double radians = Math.toRadians((this.rotationAnimation == null ? 0.0d : baseKeyframeAnimation.getValue().floatValue()) - 90.0d);
        double d2 = floatValue;
        float f2 = (float) (6.283185307179586d / d2);
        float f3 = f2;
        if (this.isReversed) {
            f3 = f2 * (-1.0f);
        }
        float f4 = f3 / 2.0f;
        float f5 = floatValue - ((int) floatValue);
        int i = (f5 > 0.0f ? 1 : (f5 == 0.0f ? 0 : -1));
        double d3 = radians;
        if (i != 0) {
            d3 = radians + ((1.0f - f5) * f4);
        }
        float floatValue2 = this.outerRadiusAnimation.getValue().floatValue();
        float floatValue3 = this.innerRadiusAnimation.getValue().floatValue();
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.innerRoundednessAnimation;
        float floatValue4 = baseKeyframeAnimation2 != null ? baseKeyframeAnimation2.getValue().floatValue() / 100.0f : 0.0f;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation3 = this.outerRoundednessAnimation;
        float floatValue5 = baseKeyframeAnimation3 != null ? baseKeyframeAnimation3.getValue().floatValue() / 100.0f : 0.0f;
        if (i != 0) {
            f = ((floatValue2 - floatValue3) * f5) + floatValue3;
            double d4 = f;
            cos = (float) (d4 * Math.cos(d3));
            sin = (float) (d4 * Math.sin(d3));
            this.path.moveTo(cos, sin);
            d = d3 + ((f3 * f5) / 2.0f);
        } else {
            double d5 = floatValue2;
            cos = (float) (Math.cos(d3) * d5);
            sin = (float) (d5 * Math.sin(d3));
            this.path.moveTo(cos, sin);
            d = d3 + f4;
            f = 0.0f;
        }
        double ceil = Math.ceil(d2) * 2.0d;
        int i2 = 0;
        boolean z = false;
        float f6 = f3;
        while (true) {
            double d6 = i2;
            if (d6 >= ceil) {
                PointF value = this.positionAnimation.getValue();
                this.path.offset(value.x, value.y);
                this.path.close();
                return;
            }
            float f7 = z ? floatValue2 : floatValue3;
            int i3 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            float f8 = (i3 == 0 || d6 != ceil - 2.0d) ? f4 : (f6 * f5) / 2.0f;
            if (i3 != 0 && d6 == ceil - 1.0d) {
                f7 = f;
            }
            double d7 = f7;
            float cos2 = (float) (d7 * Math.cos(d));
            float sin2 = (float) (d7 * Math.sin(d));
            if (floatValue4 == 0.0f && floatValue5 == 0.0f) {
                this.path.lineTo(cos2, sin2);
            } else {
                double atan2 = (float) (Math.atan2(sin, cos) - 1.5707963267948966d);
                float cos3 = (float) Math.cos(atan2);
                float sin3 = (float) Math.sin(atan2);
                double atan22 = (float) (Math.atan2(sin2, cos2) - 1.5707963267948966d);
                float cos4 = (float) Math.cos(atan22);
                float sin4 = (float) Math.sin(atan22);
                float f9 = z ? floatValue4 : floatValue5;
                float f10 = z ? floatValue5 : floatValue4;
                float f11 = z ? floatValue3 : floatValue2;
                float f12 = z ? floatValue2 : floatValue3;
                float f13 = f11 * f9 * POLYSTAR_MAGIC_NUMBER;
                float f14 = cos3 * f13;
                float f15 = f13 * sin3;
                float f16 = f12 * f10 * POLYSTAR_MAGIC_NUMBER;
                float f17 = cos4 * f16;
                float f18 = f16 * sin4;
                float f19 = f14;
                float f20 = f17;
                float f21 = f15;
                float f22 = f18;
                if (i != 0) {
                    if (i2 == 0) {
                        f19 = f14 * f5;
                        f21 = f15 * f5;
                        f20 = f17;
                        f22 = f18;
                    } else {
                        f19 = f14;
                        f20 = f17;
                        f21 = f15;
                        f22 = f18;
                        if (d6 == ceil - 1.0d) {
                            f20 = f17 * f5;
                            f22 = f18 * f5;
                            f21 = f15;
                            f19 = f14;
                        }
                    }
                }
                this.path.cubicTo(cos - f19, sin - f21, cos2 + f20, sin2 + f22, cos2, sin2);
            }
            d += f8;
            z = !z;
            i2++;
            cos = cos2;
            sin = sin2;
        }
    }

    private void invalidate() {
        this.isPathValid = false;
        this.lottieDrawable.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2;
        if (t == LottieProperty.POLYSTAR_POINTS) {
            this.pointsAnimation.setValueCallback(lottieValueCallback);
        } else if (t == LottieProperty.POLYSTAR_ROTATION) {
            this.rotationAnimation.setValueCallback(lottieValueCallback);
        } else if (t == LottieProperty.POSITION) {
            this.positionAnimation.setValueCallback(lottieValueCallback);
        } else if (t == LottieProperty.POLYSTAR_INNER_RADIUS && (baseKeyframeAnimation2 = this.innerRadiusAnimation) != null) {
            baseKeyframeAnimation2.setValueCallback(lottieValueCallback);
        } else if (t == LottieProperty.POLYSTAR_OUTER_RADIUS) {
            this.outerRadiusAnimation.setValueCallback(lottieValueCallback);
        } else if (t == LottieProperty.POLYSTAR_INNER_ROUNDEDNESS && (baseKeyframeAnimation = this.innerRoundednessAnimation) != null) {
            baseKeyframeAnimation.setValueCallback(lottieValueCallback);
        } else if (t == LottieProperty.POLYSTAR_OUTER_ROUNDEDNESS) {
            this.outerRoundednessAnimation.setValueCallback(lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        if (this.isPathValid) {
            return this.path;
        }
        this.path.reset();
        if (this.hidden) {
            this.isPathValid = true;
            return this.path;
        }
        int i = AnonymousClass1.$SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type[this.type.ordinal()];
        if (i == 1) {
            createStarPath();
        } else if (i == 2) {
            createPolygonPath();
        }
        this.path.close();
        this.trimPaths.apply(this.path);
        this.isPathValid = true;
        return this.path;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        invalidate();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.resolveKeyPath(keyPath, i, list, keyPath2, this);
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        for (int i = 0; i < list.size(); i++) {
            Content content = list.get(i);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.getType() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.trimPaths.addTrimPath(trimPathContent);
                    trimPathContent.addListener(this);
                }
            }
        }
    }
}
