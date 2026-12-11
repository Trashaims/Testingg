package androidx.core.view;
/* loaded from: classes.jar:androidx/core/view/DifferentialMotionFlingTarget.class */
public interface DifferentialMotionFlingTarget {
    float getScaledScrollFactor();

    boolean startDifferentialMotionFling(float f);

    void stopDifferentialMotionFling();
}
