package defpackage;

import android.graphics.Point;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLngBounds;

/* loaded from: classes.dex */
public abstract class d81 {
    public float b;
    public float c;
    public float d;
    public float e;
    public CameraPosition f;
    public LatLngBounds i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public a a = a.none;
    public boolean g = false;
    public Point h = null;

    public enum a {
        none,
        zoomIn,
        changeCenter,
        changeGeoCenterZoom,
        zoomOut,
        zoomTo,
        zoomBy,
        scrollBy,
        newCameraPosition,
        newLatLngBounds,
        newLatLngBoundsWithSize,
        changeGeoCenterZoomTiltBearing
    }
}
