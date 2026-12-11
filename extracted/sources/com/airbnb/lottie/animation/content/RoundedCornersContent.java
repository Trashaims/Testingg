package com.airbnb.lottie.animation.content;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.RoundedCorners;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.jar:com/airbnb/lottie/animation/content/RoundedCornersContent.class */
public class RoundedCornersContent implements ShapeModifierContent, BaseKeyframeAnimation.AnimationListener {
    private static final float ROUNDED_CORNER_MAGIC_NUMBER = 0.5519f;
    private final LottieDrawable lottieDrawable;
    private final String name;
    private final BaseKeyframeAnimation<Float, Float> roundedCorners;
    private ShapeData shapeData;

    public RoundedCornersContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, RoundedCorners roundedCorners) {
        this.lottieDrawable = lottieDrawable;
        this.name = roundedCorners.getName();
        BaseKeyframeAnimation<Float, Float> createAnimation = roundedCorners.getCornerRadius().createAnimation();
        this.roundedCorners = createAnimation;
        baseLayer.addAnimation(createAnimation);
        createAnimation.addUpdateListener(this);
    }

    private static int floorDiv(int i, int i2) {
        int i3 = i / i2;
        int i4 = i3;
        if ((i ^ i2) < 0) {
            i4 = i3;
            if (i2 * i3 != i) {
                i4 = i3 - 1;
            }
        }
        return i4;
    }

    private static int floorMod(int i, int i2) {
        return i - (floorDiv(i, i2) * i2);
    }

    private ShapeData getShapeData(ShapeData shapeData) {
        List<CubicCurveData> curves = shapeData.getCurves();
        boolean isClosed = shapeData.isClosed();
        int size = curves.size() - 1;
        int i = 0;
        while (size >= 0) {
            CubicCurveData cubicCurveData = curves.get(size);
            CubicCurveData cubicCurveData2 = curves.get(floorMod(size - 1, curves.size()));
            PointF vertex = (size != 0 || isClosed) ? cubicCurveData2.getVertex() : shapeData.getInitialPoint();
            i = (((size != 0 || isClosed) ? cubicCurveData2.getControlPoint2() : vertex).equals(vertex) && cubicCurveData.getControlPoint1().equals(vertex) && !(!shapeData.isClosed() && (size == 0 || size == curves.size() - 1))) ? i + 2 : i + 1;
            size--;
        }
        ShapeData shapeData2 = this.shapeData;
        if (shapeData2 == null || shapeData2.getCurves().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new CubicCurveData());
            }
            this.shapeData = new ShapeData(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.shapeData.setClosed(isClosed);
        return this.shapeData;
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    public BaseKeyframeAnimation<Float, Float> getRoundedCorners() {
        return this.roundedCorners;
    }

    @Override // com.airbnb.lottie.animation.content.ShapeModifierContent
    public ShapeData modifyShape(ShapeData shapeData) {
        boolean z;
        List<CubicCurveData> curves = shapeData.getCurves();
        if (curves.size() <= 2) {
            return shapeData;
        }
        float floatValue = this.roundedCorners.getValue().floatValue();
        if (floatValue == 0.0f) {
            return shapeData;
        }
        ShapeData shapeData2 = getShapeData(shapeData);
        shapeData2.setInitialPoint(shapeData.getInitialPoint().x, shapeData.getInitialPoint().y);
        List<CubicCurveData> curves2 = shapeData2.getCurves();
        boolean isClosed = shapeData.isClosed();
        int i = 0;
        int i2 = 0;
        while (i < curves.size()) {
            CubicCurveData cubicCurveData = curves.get(i);
            CubicCurveData cubicCurveData2 = curves.get(floorMod(i - 1, curves.size()));
            CubicCurveData cubicCurveData3 = curves.get(floorMod(i - 2, curves.size()));
            PointF vertex = (i != 0 || isClosed) ? cubicCurveData2.getVertex() : shapeData.getInitialPoint();
            PointF controlPoint2 = (i != 0 || isClosed) ? cubicCurveData2.getControlPoint2() : vertex;
            PointF controlPoint1 = cubicCurveData.getControlPoint1();
            PointF vertex2 = cubicCurveData3.getVertex();
            PointF vertex3 = cubicCurveData.getVertex();
            if (!shapeData.isClosed()) {
                z = true;
                if (i != 0) {
                    if (i == curves.size() - 1) {
                        z = true;
                    }
                }
                if (controlPoint2.equals(vertex) || !controlPoint1.equals(vertex) || z) {
                    CubicCurveData cubicCurveData4 = curves2.get(floorMod(i2 - 1, curves2.size()));
                    cubicCurveData4.setControlPoint2(cubicCurveData2.getControlPoint2().x, cubicCurveData2.getControlPoint2().y);
                    cubicCurveData4.setVertex(cubicCurveData2.getVertex().x, cubicCurveData2.getVertex().y);
                    curves2.get(i2).setControlPoint1(cubicCurveData.getControlPoint1().x, cubicCurveData.getControlPoint1().y);
                    i2++;
                } else {
                    float f = vertex.x;
                    float f2 = vertex2.x;
                    float f3 = vertex.y;
                    float f4 = vertex2.y;
                    float f5 = vertex3.x;
                    float f6 = vertex.x;
                    float f7 = vertex3.y;
                    float f8 = vertex.y;
                    float hypot = (float) Math.hypot(f - f2, f3 - f4);
                    float hypot2 = (float) Math.hypot(f5 - f6, f7 - f8);
                    float min = Math.min(floatValue / hypot, 0.5f);
                    float min2 = Math.min(floatValue / hypot2, 0.5f);
                    float f9 = vertex.x + ((vertex2.x - vertex.x) * min);
                    float f10 = vertex.y + ((vertex2.y - vertex.y) * min);
                    float f11 = vertex.x + ((vertex3.x - vertex.x) * min2);
                    float f12 = vertex.y + ((vertex3.y - vertex.y) * min2);
                    float f13 = vertex.x;
                    float f14 = vertex.y;
                    float f15 = vertex.x;
                    float f16 = vertex.y;
                    CubicCurveData cubicCurveData5 = curves2.get(floorMod(i2 - 1, curves2.size()));
                    CubicCurveData cubicCurveData6 = curves2.get(i2);
                    cubicCurveData5.setControlPoint2(f9, f10);
                    cubicCurveData5.setVertex(f9, f10);
                    if (i == 0) {
                        shapeData2.setInitialPoint(f9, f10);
                    }
                    cubicCurveData6.setControlPoint1(f9 - ((f9 - f13) * ROUNDED_CORNER_MAGIC_NUMBER), f10 - ((f10 - f14) * ROUNDED_CORNER_MAGIC_NUMBER));
                    cubicCurveData6.setControlPoint2(f11 - ((f11 - f15) * ROUNDED_CORNER_MAGIC_NUMBER), f12 - ((f12 - f16) * ROUNDED_CORNER_MAGIC_NUMBER));
                    cubicCurveData6.setVertex(f11, f12);
                    curves2.get(i2 + 1).setControlPoint1(f11, f12);
                    i2 += 2;
                }
                i++;
            }
            z = false;
            if (controlPoint2.equals(vertex)) {
            }
            CubicCurveData cubicCurveData42 = curves2.get(floorMod(i2 - 1, curves2.size()));
            cubicCurveData42.setControlPoint2(cubicCurveData2.getControlPoint2().x, cubicCurveData2.getControlPoint2().y);
            cubicCurveData42.setVertex(cubicCurveData2.getVertex().x, cubicCurveData2.getVertex().y);
            curves2.get(i2).setControlPoint1(cubicCurveData.getControlPoint1().x, cubicCurveData.getControlPoint1().y);
            i2++;
            i++;
        }
        return shapeData2;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.lottieDrawable.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
    }
}
