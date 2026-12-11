package androidx.work.impl.utils;

import android.net.NetworkRequest;
import android.os.Build;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"��\u000e\n��\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0015\u0010��\u001a\u00020\u0001*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"capabilitiesCompat", "", "Landroid/net/NetworkRequest;", "getCapabilitiesCompat", "(Landroid/net/NetworkRequest;)[I", "transportTypesCompat", "getTransportTypesCompat", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.jar:androidx/work/impl/utils/NetworkRequestCompatKt.class */
public final class NetworkRequestCompatKt {
    public static final int[] getCapabilitiesCompat(NetworkRequest networkRequest) {
        int[] intArray;
        Intrinsics.checkNotNullParameter(networkRequest, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            intArray = NetworkRequest31.INSTANCE.capabilities(networkRequest);
        } else {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < 29; i++) {
                int i2 = new int[]{17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9}[i];
                if (NetworkRequest28.INSTANCE.hasCapability$work_runtime_release(networkRequest, i2)) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
            intArray = CollectionsKt.toIntArray(arrayList);
        }
        return intArray;
    }

    public static final int[] getTransportTypesCompat(NetworkRequest networkRequest) {
        int[] intArray;
        Intrinsics.checkNotNullParameter(networkRequest, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            intArray = NetworkRequest31.INSTANCE.transportTypes(networkRequest);
        } else {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < 9; i++) {
                int i2 = new int[]{2, 0, 3, 6, 9, 8, 4, 1, 5}[i];
                if (NetworkRequest28.INSTANCE.hasTransport$work_runtime_release(networkRequest, i2)) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
            intArray = CollectionsKt.toIntArray(arrayList);
        }
        return intArray;
    }
}
