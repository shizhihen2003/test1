package defpackage;

import android.hardware.camera2.CameraCharacteristics;

/* loaded from: classes.dex */
public final class ij {
    public final kj a;

    public ij(kj kjVar) {
        this.a = kjVar;
    }

    public static ij a(um umVar) {
        rn1.b(umVar instanceof kj, "CameraInfo doesn't contain Camera2 implementation.");
        return ((kj) umVar).l();
    }

    public Object b(CameraCharacteristics.Key key) {
        return this.a.m().a(key);
    }
}
