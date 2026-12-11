package androidx.work.impl.utils.taskexecutor;

import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
/* loaded from: classes.jar:androidx/work/impl/utils/taskexecutor/TaskExecutor.class */
public interface TaskExecutor {

    /* loaded from: classes.jar:androidx/work/impl/utils/taskexecutor/TaskExecutor$_CC.class */
    public final /* synthetic */ class _CC {
    }

    void executeOnTaskThread(Runnable runnable);

    Executor getMainThreadExecutor();

    SerialExecutor getSerialTaskExecutor();

    CoroutineDispatcher getTaskCoroutineDispatcher();
}
