package androidx.core.location;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import java.util.List;
/* loaded from: classes.jar:androidx/core/location/LocationListenerCompat.class */
public interface LocationListenerCompat extends LocationListener {

    /* loaded from: classes.jar:androidx/core/location/LocationListenerCompat$_CC.class */
    public final /* synthetic */ class _CC {
        public static void $default$onFlushComplete(LocationListenerCompat locationListenerCompat, int i) {
        }

        public static void $default$onLocationChanged(LocationListenerCompat locationListenerCompat, List list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                locationListenerCompat.onLocationChanged((Location) list.get(i));
            }
        }

        public static void $default$onProviderDisabled(LocationListenerCompat locationListenerCompat, String str) {
        }

        public static void $default$onProviderEnabled(LocationListenerCompat locationListenerCompat, String str) {
        }

        public static void $default$onStatusChanged(LocationListenerCompat locationListenerCompat, String str, int i, Bundle bundle) {
        }
    }

    @Override // android.location.LocationListener
    void onFlushComplete(int i);

    @Override // android.location.LocationListener
    void onLocationChanged(List<Location> list);

    @Override // android.location.LocationListener
    void onProviderDisabled(String str);

    @Override // android.location.LocationListener
    void onProviderEnabled(String str);

    @Override // android.location.LocationListener
    void onStatusChanged(String str, int i, Bundle bundle);
}
