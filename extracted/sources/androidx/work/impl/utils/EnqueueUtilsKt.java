package androidx.work.impl.utils;

import android.os.Build;
import androidx.work.Configuration;
import androidx.work.Data;
import androidx.work.WorkRequest;
import androidx.work.impl.Scheduler;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkContinuationImpl;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.WorkSpec;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"��<\n��\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n��\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH��\u001a\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH��\u001a\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007\u001a\u001e\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0001H\u0002\u001a\u001e\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u000f\u001a\u00020\u000eH��\"\u000e\u0010��\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n��\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n��\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n��\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n��¨\u0006\u0018"}, d2 = {"ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", "", "ARGUMENT_SERVICE_CLASS_NAME", "ARGUMENT_SERVICE_PACKAGE_NAME", "REMOTE_DELEGATING_LISTENABLE_WORKER_CLASS_NAME", "checkContentUriTriggerWorkerLimits", "", "workDatabase", "Landroidx/work/impl/WorkDatabase;", "configuration", "Landroidx/work/Configuration;", "continuation", "Landroidx/work/impl/WorkContinuationImpl;", "tryDelegateConstrainedWorkSpec", "Landroidx/work/impl/model/WorkSpec;", "workSpec", "tryDelegateRemoteListenableWorker", "usesScheduler", "", "schedulers", "", "Landroidx/work/impl/Scheduler;", "className", "wrapWorkSpecIfNeeded", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.jar:androidx/work/impl/utils/EnqueueUtilsKt.class */
public final class EnqueueUtilsKt {
    public static final String ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME = "androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME";
    public static final String ARGUMENT_SERVICE_CLASS_NAME = "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME";
    public static final String ARGUMENT_SERVICE_PACKAGE_NAME = "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME";
    public static final String REMOTE_DELEGATING_LISTENABLE_WORKER_CLASS_NAME = "androidx.work.multiprocess.RemoteListenableDelegatingWorker";

    public static final void checkContentUriTriggerWorkerLimits(WorkDatabase workDatabase, Configuration configuration, WorkContinuationImpl continuation) {
        int i;
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        List mutableListOf = CollectionsKt.mutableListOf(continuation);
        int i2 = 0;
        while (!mutableListOf.isEmpty()) {
            WorkContinuationImpl workContinuationImpl = (WorkContinuationImpl) CollectionsKt.removeLast(mutableListOf);
            List<? extends WorkRequest> work = workContinuationImpl.getWork();
            Intrinsics.checkNotNullExpressionValue(work, "current.work");
            List<? extends WorkRequest> list = work;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                int i3 = 0;
                while (true) {
                    i = i3;
                    if (!it.hasNext()) {
                        break;
                    } else if (((WorkRequest) it.next()).getWorkSpec().constraints.hasContentUriTriggers()) {
                        int i4 = i3 + 1;
                        i3 = i4;
                        if (i4 < 0) {
                            CollectionsKt.throwCountOverflow();
                            i3 = i4;
                        }
                    }
                }
            } else {
                i = 0;
            }
            int i5 = i2 + i;
            List<WorkContinuationImpl> parents = workContinuationImpl.getParents();
            i2 = i5;
            if (parents != null) {
                mutableListOf.addAll(parents);
                i2 = i5;
            }
        }
        if (i2 == 0) {
            return;
        }
        int countNonFinishedContentUriTriggerWorkers = workDatabase.workSpecDao().countNonFinishedContentUriTriggerWorkers();
        int contentUriTriggerWorkersLimit = configuration.getContentUriTriggerWorkersLimit();
        if (countNonFinishedContentUriTriggerWorkers + i2 <= contentUriTriggerWorkersLimit) {
            return;
        }
        throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: " + contentUriTriggerWorkersLimit + ";\nalready enqueued count: " + countNonFinishedContentUriTriggerWorkers + ";\ncurrent enqueue operation count: " + i2 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
        if (r0.requiresStorageNotLow() != false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.work.impl.model.WorkSpec tryDelegateConstrainedWorkSpec(androidx.work.impl.model.WorkSpec r36) {
        /*
            r0 = r36
            r37 = r0
            r0 = r37
            java.lang.String r1 = "workSpec"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r0 = r37
            androidx.work.Constraints r0 = r0.constraints
            r40 = r0
            r0 = r37
            java.lang.String r0 = r0.workerClassName
            r39 = r0
            r0 = r37
            r38 = r0
            r0 = r39
            java.lang.Class<androidx.work.impl.workers.ConstraintTrackingWorker> r1 = androidx.work.impl.workers.ConstraintTrackingWorker.class
            java.lang.String r1 = r1.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L77
            r0 = r40
            boolean r0 = r0.requiresBatteryNotLow()
            if (r0 != 0) goto L33
            r0 = r37
            r38 = r0
            r0 = r40
            boolean r0 = r0.requiresStorageNotLow()
            if (r0 == 0) goto L77
        L33:
            androidx.work.Data$Builder r0 = new androidx.work.Data$Builder
            r1 = r0
            r1.<init>()
            r1 = r37
            androidx.work.Data r1 = r1.input
            androidx.work.Data$Builder r0 = r0.putAll(r1)
            java.lang.String r1 = "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME"
            r2 = r39
            androidx.work.Data$Builder r0 = r0.putString(r1, r2)
            androidx.work.Data r0 = r0.build()
            r37 = r0
            java.lang.Class<androidx.work.impl.workers.ConstraintTrackingWorker> r0 = androidx.work.impl.workers.ConstraintTrackingWorker.class
            java.lang.String r0 = r0.getName()
            r38 = r0
            r0 = r38
            java.lang.String r1 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r0 = r36
            r1 = 0
            r2 = 0
            r3 = r38
            r4 = 0
            r5 = r37
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 16777195(0xffffeb, float:2.3509858E-38)
            r26 = 0
            androidx.work.impl.model.WorkSpec r0 = androidx.work.impl.model.WorkSpec.copy$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r38 = r0
        L77:
            r0 = r38
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.EnqueueUtilsKt.tryDelegateConstrainedWorkSpec(androidx.work.impl.model.WorkSpec):androidx.work.impl.model.WorkSpec");
    }

    public static final WorkSpec tryDelegateRemoteListenableWorker(WorkSpec workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        boolean hasKeyWithValueOfType = workSpec.input.hasKeyWithValueOfType(ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME, String.class);
        boolean hasKeyWithValueOfType2 = workSpec.input.hasKeyWithValueOfType(ARGUMENT_SERVICE_PACKAGE_NAME, String.class);
        boolean hasKeyWithValueOfType3 = workSpec.input.hasKeyWithValueOfType(ARGUMENT_SERVICE_CLASS_NAME, String.class);
        WorkSpec workSpec2 = workSpec;
        if (!hasKeyWithValueOfType) {
            workSpec2 = workSpec;
            if (hasKeyWithValueOfType2) {
                workSpec2 = workSpec;
                if (hasKeyWithValueOfType3) {
                    workSpec2 = WorkSpec.copy$default(workSpec, null, null, REMOTE_DELEGATING_LISTENABLE_WORKER_CLASS_NAME, null, new Data.Builder().putAll(workSpec.input).putString(ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME, workSpec.workerClassName).build(), null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777195, null);
                }
            }
        }
        return workSpec2;
    }

    private static final boolean usesScheduler(List<? extends Scheduler> list, String str) {
        boolean z;
        try {
            Class<?> cls = Class.forName(str);
            List<? extends Scheduler> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    z = false;
                    if (!it.hasNext()) {
                        break;
                    } else if (cls.isAssignableFrom(((Scheduler) it.next()).getClass())) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
        } catch (ClassNotFoundException e) {
            z = false;
        }
        return z;
    }

    public static final WorkSpec wrapWorkSpecIfNeeded(List<? extends Scheduler> schedulers, WorkSpec workSpec) {
        WorkSpec workSpec2;
        Intrinsics.checkNotNullParameter(schedulers, "schedulers");
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        WorkSpec tryDelegateRemoteListenableWorker = tryDelegateRemoteListenableWorker(workSpec);
        int i = Build.VERSION.SDK_INT;
        if (23 > i || i >= 26) {
            workSpec2 = tryDelegateRemoteListenableWorker;
            if (Build.VERSION.SDK_INT <= 22) {
                workSpec2 = tryDelegateRemoteListenableWorker;
                if (usesScheduler(schedulers, Schedulers.GCM_SCHEDULER)) {
                    workSpec2 = tryDelegateConstrainedWorkSpec(tryDelegateRemoteListenableWorker);
                }
            }
        } else {
            workSpec2 = tryDelegateConstrainedWorkSpec(tryDelegateRemoteListenableWorker);
        }
        return workSpec2;
    }
}
