package defpackage;

import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;

/* loaded from: classes.dex */
public abstract class un {
    public static tn a(LatLng latLng) {
        return new tn(v33.d(latLng));
    }

    public static tn b(CameraPosition cameraPosition) {
        return new tn(v33.c(cameraPosition));
    }

    public static tn c(LatLngBounds latLngBounds, int i) {
        return new tn(v33.g(latLngBounds, i));
    }

    public static tn d(LatLng latLng, float f) {
        return new tn(v33.e(latLng, f));
    }
}
