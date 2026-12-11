package androidx.work;
/* loaded from: classes.jar:androidx/work/RunnableScheduler.class */
public interface RunnableScheduler {
    void cancel(Runnable runnable);

    void scheduleWithDelay(long j, Runnable runnable);
}
