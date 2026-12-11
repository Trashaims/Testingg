package android.app;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ProviderInfo;
import android.os.Handler;
import android.os.IBinder;
import android.util.ArrayMap;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;
/* loaded from: classes.jar:android/app/ActivityThread.class */
public class ActivityThread {
    public Map<IBinder, ActivityClientRecord> mActivities;
    public AppBindData mBoundApplication;
    public H mH = null;
    public Application mInitialApplication;
    public Instrumentation mInstrumentation;
    public Map<String, WeakReference<?>> mPackages;
    public ArrayMap<ProviderKey, Object> mProviderMap;

    /* loaded from: classes.jar:android/app/ActivityThread$ActivityClientRecord.class */
    public static final class ActivityClientRecord {
        public Activity activity;
        public ActivityInfo activityInfo;
        public Intent intent;
        public IBinder token;
    }

    /* loaded from: classes.jar:android/app/ActivityThread$AppBindData.class */
    static final class AppBindData {
        AppBindData() {
        }
    }

    /* loaded from: classes.jar:android/app/ActivityThread$H.class */
    static class H extends Handler {
        H() {
        }
    }

    /* loaded from: classes.jar:android/app/ActivityThread$ProviderKey.class */
    public static final class ProviderKey {
        public final String authority;
        public final int userId;

        public ProviderKey(String str, int i) {
            this.authority = str;
            this.userId = i;
        }

        public boolean equals(Object obj) {
            boolean z = false;
            if (obj instanceof ProviderKey) {
                ProviderKey providerKey = (ProviderKey) obj;
                z = false;
                if (Objects.equals(this.authority, providerKey.authority)) {
                    z = false;
                    if (this.userId == providerKey.userId) {
                        z = true;
                    }
                }
            }
            return z;
        }

        public int hashCode() {
            String str = this.authority;
            return (str != null ? str.hashCode() : 0) ^ this.userId;
        }
    }

    public static ActivityThread currentActivityThread() {
        throw new RuntimeException();
    }

    public Handler getHandler() {
        throw new RuntimeException();
    }

    public String getProcessName() {
        throw new RuntimeException();
    }

    public ContentProviderHolder installProvider(Context context, ContentProviderHolder contentProviderHolder, ProviderInfo providerInfo, boolean z, boolean z2, boolean z3) {
        throw new RuntimeException();
    }
}
