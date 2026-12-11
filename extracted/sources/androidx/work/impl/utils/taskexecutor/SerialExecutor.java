package androidx.work.impl.utils.taskexecutor;

import java.util.concurrent.Executor;
/* loaded from: classes.jar:androidx/work/impl/utils/taskexecutor/SerialExecutor.class */
public interface SerialExecutor extends Executor {
    boolean hasPendingTasks();
}
