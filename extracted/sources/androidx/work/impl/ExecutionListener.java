package androidx.work.impl;

import androidx.work.impl.model.WorkGenerationalId;
/* loaded from: classes.jar:androidx/work/impl/ExecutionListener.class */
public interface ExecutionListener {
    void onExecuted(WorkGenerationalId workGenerationalId, boolean z);
}
