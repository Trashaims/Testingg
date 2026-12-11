package androidx.work;
/* loaded from: classes.jar:androidx/work/SystemClock.class */
public class SystemClock implements Clock {
    @Override // androidx.work.Clock
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
