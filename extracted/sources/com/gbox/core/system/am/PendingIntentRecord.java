package com.gbox.core.system.am;

import java.util.Objects;
/* loaded from: classes.jar:com/gbox/core/system/am/PendingIntentRecord.class */
public class PendingIntentRecord {
    public String packageName;
    public int uid;

    public boolean equals(Object obj) {
        boolean z = true;
        if (this == obj) {
            return true;
        }
        if (obj instanceof PendingIntentRecord) {
            PendingIntentRecord pendingIntentRecord = (PendingIntentRecord) obj;
            if (this.uid != pendingIntentRecord.uid || !Objects.equals(this.packageName, pendingIntentRecord.packageName)) {
                z = false;
            }
            return z;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.uid), this.packageName);
    }
}
