package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import defpackage.sl;

/* loaded from: classes.dex */
public class rl implements sl.a {
    public final CameraCharacteristics a;

    public rl(CameraCharacteristics cameraCharacteristics) {
        this.a = cameraCharacteristics;
    }

    @Override // sl.a
    public Object a(CameraCharacteristics.Key key) {
        return this.a.get(key);
    }
}
