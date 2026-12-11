package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
/* loaded from: classes.jar:androidx/work/ForegroundUpdater.class */
public interface ForegroundUpdater {
    ListenableFuture<Void> setForegroundAsync(Context context, UUID uuid, ForegroundInfo foregroundInfo);
}
