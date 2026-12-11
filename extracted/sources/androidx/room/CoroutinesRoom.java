package androidx.room;

import android.os.CancellationSignal;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
@Metadata(d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\b\u0007\u0018�� \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/room/CoroutinesRoom;", "", "()V", "Companion", "room-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.jar:androidx/room/CoroutinesRoom.class */
public final class CoroutinesRoom {
    public static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"��>\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JJ\u0010\u0003\u001a\r\u0012\t\u0012\u0007H\u0005¢\u0006\u0002\b\u00060\u0004\"\u0004\b��\u0010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000fH\u0007¢\u0006\u0002\u0010\u0010J?\u0010\u0011\u001a\u0002H\u0005\"\u0004\b��\u0010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000fH\u0087@ø\u0001��¢\u0006\u0002\u0010\u0014J5\u0010\u0011\u001a\u0002H\u0005\"\u0004\b��\u0010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000fH\u0087@ø\u0001��¢\u0006\u0002\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Landroidx/room/CoroutinesRoom$Companion;", "", "()V", "createFlow", "Lkotlinx/coroutines/flow/Flow;", "R", "Lkotlin/jvm/JvmSuppressWildcards;", "db", "Landroidx/room/RoomDatabase;", "inTransaction", "", "tableNames", "", "", "callable", "Ljava/util/concurrent/Callable;", "(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lkotlinx/coroutines/flow/Flow;", "execute", "cancellationSignal", "Landroid/os/CancellationSignal;", "(Landroidx/room/RoomDatabase;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "room-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.jar:androidx/room/CoroutinesRoom$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final <R> Flow<R> createFlow(RoomDatabase roomDatabase, boolean z, String[] strArr, Callable<R> callable) {
            return FlowKt.flow(new CoroutinesRoom$Companion$createFlow$1(z, roomDatabase, strArr, callable, null));
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
            if (r0 == null) goto L17;
         */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final <R> java.lang.Object execute(androidx.room.RoomDatabase r14, boolean r15, final android.os.CancellationSignal r16, java.util.concurrent.Callable<R> r17, kotlin.coroutines.Continuation<? super R> r18) {
            /*
                r13 = this;
                r0 = r14
                boolean r0 = r0.isOpenInternal()
                if (r0 == 0) goto L16
                r0 = r14
                boolean r0 = r0.inTransaction()
                if (r0 == 0) goto L16
                r0 = r17
                java.lang.Object r0 = r0.call()
                return r0
            L16:
                r0 = r18
                kotlin.coroutines.CoroutineContext r0 = r0.getContext()
                androidx.room.TransactionElement$Key r1 = androidx.room.TransactionElement.Key
                kotlin.coroutines.CoroutineContext$Key r1 = (kotlin.coroutines.CoroutineContext.Key) r1
                kotlin.coroutines.CoroutineContext$Element r0 = r0.get(r1)
                androidx.room.TransactionElement r0 = (androidx.room.TransactionElement) r0
                r19 = r0
                r0 = r19
                if (r0 == 0) goto L42
                r0 = r19
                kotlin.coroutines.ContinuationInterceptor r0 = r0.getTransactionDispatcher$room_ktx_release()
                r20 = r0
                r0 = r20
                r19 = r0
                r0 = r20
                if (r0 != 0) goto L59
            L42:
                r0 = r15
                if (r0 == 0) goto L4e
                r0 = r14
                kotlinx.coroutines.CoroutineDispatcher r0 = androidx.room.CoroutinesRoomKt.getTransactionDispatcher(r0)
                r14 = r0
                goto L53
            L4e:
                r0 = r14
                kotlinx.coroutines.CoroutineDispatcher r0 = androidx.room.CoroutinesRoomKt.getQueryDispatcher(r0)
                r14 = r0
            L53:
                r0 = r14
                kotlin.coroutines.ContinuationInterceptor r0 = (kotlin.coroutines.ContinuationInterceptor) r0
                r19 = r0
            L59:
                kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
                r1 = r0
                r2 = r18
                kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r2)
                r3 = 1
                r1.<init>(r2, r3)
                r20 = r0
                r0 = r20
                r0.initCancellability()
                r0 = r20
                kotlinx.coroutines.CancellableContinuation r0 = (kotlinx.coroutines.CancellableContinuation) r0
                r14 = r0
                r0 = r14
                androidx.room.CoroutinesRoom$Companion$execute$4$1 r1 = new androidx.room.CoroutinesRoom$Companion$execute$4$1
                r2 = r1
                r3 = r16
                kotlinx.coroutines.GlobalScope r4 = kotlinx.coroutines.GlobalScope.INSTANCE
                kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
                r5 = r19
                kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
                r6 = 0
                androidx.room.CoroutinesRoom$Companion$execute$4$job$1 r7 = new androidx.room.CoroutinesRoom$Companion$execute$4$job$1
                r8 = r7
                r9 = r17
                r10 = r14
                r11 = 0
                r8.<init>(r9, r10, r11)
                kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
                r8 = 2
                r9 = 0
                kotlinx.coroutines.Job r4 = kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
                r2.<init>(r3, r4)
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                r0.invokeOnCancellation(r1)
                r0 = r20
                java.lang.Object r0 = r0.getResult()
                r14 = r0
                r0 = r14
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r0 != r1) goto Lb5
                r0 = r18
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
            Lb5:
                r0 = r14
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.CoroutinesRoom.Companion.execute(androidx.room.RoomDatabase, boolean, android.os.CancellationSignal, java.util.concurrent.Callable, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
            if (r0 == null) goto L14;
         */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final <R> java.lang.Object execute(androidx.room.RoomDatabase r7, boolean r8, java.util.concurrent.Callable<R> r9, kotlin.coroutines.Continuation<? super R> r10) {
            /*
                r6 = this;
                r0 = r7
                boolean r0 = r0.isOpenInternal()
                if (r0 == 0) goto L15
                r0 = r7
                boolean r0 = r0.inTransaction()
                if (r0 == 0) goto L15
                r0 = r9
                java.lang.Object r0 = r0.call()
                return r0
            L15:
                r0 = r10
                kotlin.coroutines.CoroutineContext r0 = r0.getContext()
                androidx.room.TransactionElement$Key r1 = androidx.room.TransactionElement.Key
                kotlin.coroutines.CoroutineContext$Key r1 = (kotlin.coroutines.CoroutineContext.Key) r1
                kotlin.coroutines.CoroutineContext$Element r0 = r0.get(r1)
                androidx.room.TransactionElement r0 = (androidx.room.TransactionElement) r0
                r11 = r0
                r0 = r11
                if (r0 == 0) goto L41
                r0 = r11
                kotlin.coroutines.ContinuationInterceptor r0 = r0.getTransactionDispatcher$room_ktx_release()
                r12 = r0
                r0 = r12
                r11 = r0
                r0 = r12
                if (r0 != 0) goto L58
            L41:
                r0 = r8
                if (r0 == 0) goto L4d
                r0 = r7
                kotlinx.coroutines.CoroutineDispatcher r0 = androidx.room.CoroutinesRoomKt.getTransactionDispatcher(r0)
                r7 = r0
                goto L52
            L4d:
                r0 = r7
                kotlinx.coroutines.CoroutineDispatcher r0 = androidx.room.CoroutinesRoomKt.getQueryDispatcher(r0)
                r7 = r0
            L52:
                r0 = r7
                kotlin.coroutines.ContinuationInterceptor r0 = (kotlin.coroutines.ContinuationInterceptor) r0
                r11 = r0
            L58:
                r0 = r11
                kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
                androidx.room.CoroutinesRoom$Companion$execute$2 r1 = new androidx.room.CoroutinesRoom$Companion$execute$2
                r2 = r1
                r3 = r9
                r4 = 0
                r2.<init>(r3, r4)
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                r2 = r10
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.CoroutinesRoom.Companion.execute(androidx.room.RoomDatabase, boolean, java.util.concurrent.Callable, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    private CoroutinesRoom() {
    }

    @JvmStatic
    public static final <R> Flow<R> createFlow(RoomDatabase roomDatabase, boolean z, String[] strArr, Callable<R> callable) {
        return Companion.createFlow(roomDatabase, z, strArr, callable);
    }

    @JvmStatic
    public static final <R> Object execute(RoomDatabase roomDatabase, boolean z, CancellationSignal cancellationSignal, Callable<R> callable, Continuation<? super R> continuation) {
        return Companion.execute(roomDatabase, z, cancellationSignal, callable, continuation);
    }

    @JvmStatic
    public static final <R> Object execute(RoomDatabase roomDatabase, boolean z, Callable<R> callable, Continuation<? super R> continuation) {
        return Companion.execute(roomDatabase, z, callable, continuation);
    }
}
