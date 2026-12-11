package kotlinx.coroutines;

import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
@Metadata(d1 = {"��\u001e\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\u001a\u0011\u0010��\u001a\u00020\u0001*\u00020\u0002H\u0007¢\u0006\u0002\b\u0003\u001a\u0011\u0010��\u001a\u00020\u0004*\u00020\u0005H\u0007¢\u0006\u0002\b\u0003\u001a\n\u0010\u0006\u001a\u00020\u0002*\u00020\u0001*\u0010\b\u0007\u0010\u0007\"\u00020\u00042\u00020\u0004B\u0002\b\b¨\u0006\t"}, d2 = {"asCoroutineDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "Ljava/util/concurrent/Executor;", "from", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Ljava/util/concurrent/ExecutorService;", "asExecutor", "CloseableCoroutineDispatcher", "Lkotlinx/coroutines/ExperimentalCoroutinesApi;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.jar:kotlinx/coroutines/ExecutorsKt.class */
public final class ExecutorsKt {
    public static /* synthetic */ void CloseableCoroutineDispatcher$annotations() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
        if (r0 == 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.concurrent.Executor asExecutor(kotlinx.coroutines.CoroutineDispatcher r4) {
        /*
            r0 = r4
            boolean r0 = r0 instanceof kotlinx.coroutines.ExecutorCoroutineDispatcher
            if (r0 == 0) goto Lf
            r0 = r4
            kotlinx.coroutines.ExecutorCoroutineDispatcher r0 = (kotlinx.coroutines.ExecutorCoroutineDispatcher) r0
            r5 = r0
            goto L11
        Lf:
            r0 = 0
            r5 = r0
        L11:
            r0 = r5
            if (r0 == 0) goto L20
            r0 = r5
            java.util.concurrent.Executor r0 = r0.getExecutor()
            r6 = r0
            r0 = r6
            r5 = r0
            r0 = r6
            if (r0 != 0) goto L2c
        L20:
            kotlinx.coroutines.DispatcherExecutor r0 = new kotlinx.coroutines.DispatcherExecutor
            r1 = r0
            r2 = r4
            r1.<init>(r2)
            java.util.concurrent.Executor r0 = (java.util.concurrent.Executor) r0
            r5 = r0
        L2c:
            r0 = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.ExecutorsKt.asExecutor(kotlinx.coroutines.CoroutineDispatcher):java.util.concurrent.Executor");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
        if (r0 == 0) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [kotlinx.coroutines.CoroutineDispatcher] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlinx.coroutines.CoroutineDispatcher from(java.util.concurrent.Executor r4) {
        /*
            r0 = r4
            boolean r0 = r0 instanceof kotlinx.coroutines.DispatcherExecutor
            if (r0 == 0) goto Lf
            r0 = r4
            kotlinx.coroutines.DispatcherExecutor r0 = (kotlinx.coroutines.DispatcherExecutor) r0
            r5 = r0
            goto L11
        Lf:
            r0 = 0
            r5 = r0
        L11:
            r0 = r5
            if (r0 == 0) goto L20
            r0 = r5
            kotlinx.coroutines.CoroutineDispatcher r0 = r0.dispatcher
            r6 = r0
            r0 = r6
            r5 = r0
            r0 = r6
            if (r0 != 0) goto L2c
        L20:
            kotlinx.coroutines.ExecutorCoroutineDispatcherImpl r0 = new kotlinx.coroutines.ExecutorCoroutineDispatcherImpl
            r1 = r0
            r2 = r4
            r1.<init>(r2)
            kotlinx.coroutines.CoroutineDispatcher r0 = (kotlinx.coroutines.CoroutineDispatcher) r0
            r5 = r0
        L2c:
            r0 = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.ExecutorsKt.from(java.util.concurrent.Executor):kotlinx.coroutines.CoroutineDispatcher");
    }

    public static final ExecutorCoroutineDispatcher from(ExecutorService executorService) {
        return new ExecutorCoroutineDispatcherImpl(executorService);
    }
}
