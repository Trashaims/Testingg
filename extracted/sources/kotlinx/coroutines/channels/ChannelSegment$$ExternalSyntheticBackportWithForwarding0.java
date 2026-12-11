package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicReferenceArray;
/* loaded from: classes.jar:kotlinx/coroutines/channels/ChannelSegment$$ExternalSyntheticBackportWithForwarding0.class */
public final /* synthetic */ class ChannelSegment$$ExternalSyntheticBackportWithForwarding0 {
    public static /* synthetic */ boolean m(AtomicReferenceArray atomicReferenceArray, int i, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i, obj, obj2)) {
            if (atomicReferenceArray.get(i) != obj) {
                return false;
            }
        }
        return true;
    }
}
