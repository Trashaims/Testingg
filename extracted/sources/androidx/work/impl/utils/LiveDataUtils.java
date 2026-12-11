package androidx.work.impl.utils;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
/* loaded from: classes.jar:androidx/work/impl/utils/LiveDataUtils.class */
public class LiveDataUtils {

    /* JADX INFO: Add missing generic type declarations: [In] */
    /* renamed from: androidx.work.impl.utils.LiveDataUtils$1  reason: invalid class name */
    /* loaded from: classes.jar:androidx/work/impl/utils/LiveDataUtils$1.class */
    class AnonymousClass1<In> implements Observer<In> {
        Out mCurrentOutput = null;
        final Object val$lock;
        final Function val$mappingMethod;
        final MediatorLiveData val$outputLiveData;
        final TaskExecutor val$workTaskExecutor;

        AnonymousClass1(TaskExecutor taskExecutor, Object obj, Function function, MediatorLiveData mediatorLiveData) {
            this.val$workTaskExecutor = taskExecutor;
            this.val$lock = obj;
            this.val$mappingMethod = function;
            this.val$outputLiveData = mediatorLiveData;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(In in) {
            this.val$workTaskExecutor.executeOnTaskThread(new Runnable(this, in) { // from class: androidx.work.impl.utils.LiveDataUtils.1.1
                final AnonymousClass1 this$0;
                final Object val$input;

                {
                    this.this$0 = this;
                    this.val$input = in;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, Out] */
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (this.this$0.val$lock) {
                        ?? apply = this.this$0.val$mappingMethod.apply(this.val$input);
                        if (this.this$0.mCurrentOutput == 0 && apply != 0) {
                            this.this$0.mCurrentOutput = apply;
                            this.this$0.val$outputLiveData.postValue(apply);
                        } else if (this.this$0.mCurrentOutput != 0 && !this.this$0.mCurrentOutput.equals(apply)) {
                            this.this$0.mCurrentOutput = apply;
                            this.this$0.val$outputLiveData.postValue(apply);
                        }
                    }
                }
            });
        }
    }

    private LiveDataUtils() {
    }

    public static <In, Out> LiveData<Out> dedupedMappedLiveDataFor(LiveData<In> liveData, Function<In, Out> function, TaskExecutor taskExecutor) {
        Object obj = new Object();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new AnonymousClass1(taskExecutor, obj, function, mediatorLiveData));
        return mediatorLiveData;
    }
}
