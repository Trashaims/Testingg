package com.gbox.core.system.am;

import android.os.IBinder;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.jar:com/gbox/core/system/am/UserSpace.class */
public class UserSpace {
    public final ActiveServices mActiveServices = new ActiveServices();
    public final ActivityStack mStack = new ActivityStack();
    public final Map<IBinder, PendingIntentRecord> mIntentSenderRecords = new HashMap();
}
