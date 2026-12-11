package androidx.work.impl.background.systemalarm;
/* loaded from: classes.jar:androidx/work/impl/background/systemalarm/DelayMetCommandHandler$$ExternalSyntheticLambda1.class */
public final /* synthetic */ class DelayMetCommandHandler$$ExternalSyntheticLambda1 implements Runnable {
    public final DelayMetCommandHandler f$0;

    public /* synthetic */ DelayMetCommandHandler$$ExternalSyntheticLambda1(DelayMetCommandHandler delayMetCommandHandler) {
        this.f$0 = delayMetCommandHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.startWork();
    }
}
