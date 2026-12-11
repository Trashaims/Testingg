package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlinx.coroutines.MainCoroutineDispatcher;
@Metadata(d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000b\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n��R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n��¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/internal/MainDispatcherLoader;", "", "()V", "FAST_SERVICE_LOADER_ENABLED", "", "dispatcher", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "loadMainDispatcher", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.jar:kotlinx/coroutines/internal/MainDispatcherLoader.class */
public final class MainDispatcherLoader {
    private static final boolean FAST_SERVICE_LOADER_ENABLED;
    public static final MainDispatcherLoader INSTANCE;
    public static final MainCoroutineDispatcher dispatcher;

    static {
        MainDispatcherLoader mainDispatcherLoader = new MainDispatcherLoader();
        INSTANCE = mainDispatcherLoader;
        FAST_SERVICE_LOADER_ENABLED = SystemPropsKt.systemProp("kotlinx.coroutines.fast.service.loader", true);
        dispatcher = mainDispatcherLoader.loadMainDispatcher();
    }

    private MainDispatcherLoader() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b7, code lost:
        if (r0 == 0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [kotlinx.coroutines.MainCoroutineDispatcher] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kotlinx.coroutines.MainCoroutineDispatcher loadMainDispatcher() {
        /*
            r5 = this;
            boolean r0 = kotlinx.coroutines.internal.MainDispatcherLoader.FAST_SERVICE_LOADER_ENABLED     // Catch: java.lang.Throwable -> Lc9
            if (r0 == 0) goto L11
            kotlinx.coroutines.internal.FastServiceLoader r0 = kotlinx.coroutines.internal.FastServiceLoader.INSTANCE     // Catch: java.lang.Throwable -> Lc9
            java.util.List r0 = r0.loadMainDispatcherFactory$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> Lc9
            r10 = r0
            goto L26
        L11:
            java.lang.Class<kotlinx.coroutines.internal.MainDispatcherFactory> r0 = kotlinx.coroutines.internal.MainDispatcherFactory.class
            java.lang.Class<kotlinx.coroutines.internal.MainDispatcherFactory> r1 = kotlinx.coroutines.internal.MainDispatcherFactory.class
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.Throwable -> Lc9
            java.util.ServiceLoader r0 = java.util.ServiceLoader.load(r0, r1)     // Catch: java.lang.Throwable -> Lc9
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> Lc9
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.asSequence(r0)     // Catch: java.lang.Throwable -> Lc9
            java.util.List r0 = kotlin.sequences.SequencesKt.toList(r0)     // Catch: java.lang.Throwable -> Lc9
            r10 = r0
        L26:
            r0 = r10
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> Lc9
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> Lc9
            r13 = r0
            r0 = r13
            boolean r0 = r0.hasNext()     // Catch: java.lang.Throwable -> Lc9
            if (r0 != 0) goto L42
            r0 = 0
            r9 = r0
            goto L9c
        L42:
            r0 = r13
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> Lc9
            r9 = r0
            r0 = r13
            boolean r0 = r0.hasNext()     // Catch: java.lang.Throwable -> Lc9
            if (r0 != 0) goto L58
            goto L9c
        L58:
            r0 = r9
            kotlinx.coroutines.internal.MainDispatcherFactory r0 = (kotlinx.coroutines.internal.MainDispatcherFactory) r0     // Catch: java.lang.Throwable -> Lc9
            int r0 = r0.getLoadPriority()     // Catch: java.lang.Throwable -> Lc9
            r7 = r0
            r0 = r9
            r11 = r0
        L67:
            r0 = r13
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> Lc9
            r12 = r0
            r0 = r12
            kotlinx.coroutines.internal.MainDispatcherFactory r0 = (kotlinx.coroutines.internal.MainDispatcherFactory) r0     // Catch: java.lang.Throwable -> Lc9
            int r0 = r0.getLoadPriority()     // Catch: java.lang.Throwable -> Lc9
            r8 = r0
            r0 = r11
            r9 = r0
            r0 = r7
            r6 = r0
            r0 = r7
            r1 = r8
            if (r0 >= r1) goto L8c
            r0 = r12
            r9 = r0
            r0 = r8
            r6 = r0
        L8c:
            r0 = r9
            r11 = r0
            r0 = r6
            r7 = r0
            r0 = r13
            boolean r0 = r0.hasNext()     // Catch: java.lang.Throwable -> Lc9
            if (r0 != 0) goto L67
        L9c:
            r0 = r9
            kotlinx.coroutines.internal.MainDispatcherFactory r0 = (kotlinx.coroutines.internal.MainDispatcherFactory) r0     // Catch: java.lang.Throwable -> Lc9
            r9 = r0
            r0 = r9
            if (r0 == 0) goto Lba
            r0 = r9
            r1 = r10
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.internal.MainDispatchersKt.tryCreateDispatcher(r0, r1)     // Catch: java.lang.Throwable -> Lc9
            r10 = r0
            r0 = r10
            r9 = r0
            r0 = r10
            if (r0 != 0) goto Ld8
        Lba:
            r0 = 0
            r1 = 0
            r2 = 3
            r3 = 0
            kotlinx.coroutines.internal.MissingMainCoroutineDispatcher r0 = kotlinx.coroutines.internal.MainDispatchersKt.createMissingDispatcher$default(r0, r1, r2, r3)     // Catch: java.lang.Throwable -> Lc9
            kotlinx.coroutines.MainCoroutineDispatcher r0 = (kotlinx.coroutines.MainCoroutineDispatcher) r0     // Catch: java.lang.Throwable -> Lc9
            r9 = r0
            goto Ld8
        Lc9:
            r9 = move-exception
            r0 = r9
            r1 = 0
            r2 = 2
            r3 = 0
            kotlinx.coroutines.internal.MissingMainCoroutineDispatcher r0 = kotlinx.coroutines.internal.MainDispatchersKt.createMissingDispatcher$default(r0, r1, r2, r3)
            kotlinx.coroutines.MainCoroutineDispatcher r0 = (kotlinx.coroutines.MainCoroutineDispatcher) r0
            r9 = r0
        Ld8:
            r0 = r9
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.MainDispatcherLoader.loadMainDispatcher():kotlinx.coroutines.MainCoroutineDispatcher");
    }
}
