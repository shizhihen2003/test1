package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* loaded from: classes.dex */
public class zi1 extends yi1 {
    public zi1(int i, Surface surface) {
        this(new OutputConfiguration(i, surface));
    }

    public static zi1 k(OutputConfiguration outputConfiguration) {
        return new zi1(outputConfiguration);
    }

    @Override // defpackage.yi1, defpackage.xi1, wi1.a
    public String d() {
        return null;
    }

    @Override // defpackage.yi1, defpackage.xi1, wi1.a
    public void f(String str) {
        ((OutputConfiguration) g()).setPhysicalCameraId(str);
    }

    @Override // defpackage.yi1, defpackage.xi1, wi1.a
    public Object g() {
        rn1.a(this.a instanceof OutputConfiguration);
        return this.a;
    }

    public zi1(Object obj) {
        super(obj);
    }
}
