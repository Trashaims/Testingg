package kotlin.time;

import kotlin.Metadata;
@Metadata(d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\bg\u0018��2\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u0003H&ø\u0001��¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\t\u001a\u00020��2\u0006\u0010\n\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020��2\u0006\u0010\n\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\f\u0082\u0002\u0004\n\u0002\b!¨\u0006\u000f"}, d2 = {"Lkotlin/time/TimeMark;", "", "elapsedNow", "Lkotlin/time/Duration;", "elapsedNow-UwyO8pc", "()J", "hasNotPassedNow", "", "hasPassedNow", "minus", "duration", "minus-LRDsOJo", "(J)Lkotlin/time/TimeMark;", "plus", "plus-LRDsOJo", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.jar:kotlin/time/TimeMark.class */
public interface TimeMark {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes.jar:kotlin/time/TimeMark$DefaultImpls.class */
    public static final class DefaultImpls {
        public static boolean hasNotPassedNow(TimeMark timeMark) {
            return Duration.m2536isNegativeimpl(timeMark.mo2492elapsedNowUwyO8pc());
        }

        public static boolean hasPassedNow(TimeMark timeMark) {
            return !Duration.m2536isNegativeimpl(timeMark.mo2492elapsedNowUwyO8pc());
        }

        /* renamed from: minus-LRDsOJo  reason: not valid java name */
        public static TimeMark m2645minusLRDsOJo(TimeMark timeMark, long j) {
            return timeMark.mo2495plusLRDsOJo(Duration.m2556unaryMinusUwyO8pc(j));
        }

        /* renamed from: plus-LRDsOJo  reason: not valid java name */
        public static TimeMark m2646plusLRDsOJo(TimeMark timeMark, long j) {
            return new AdjustedTimeMark(timeMark, j, null);
        }
    }

    /* renamed from: elapsedNow-UwyO8pc */
    long mo2492elapsedNowUwyO8pc();

    boolean hasNotPassedNow();

    boolean hasPassedNow();

    /* renamed from: minus-LRDsOJo */
    TimeMark mo2493minusLRDsOJo(long j);

    /* renamed from: plus-LRDsOJo */
    TimeMark mo2495plusLRDsOJo(long j);
}
