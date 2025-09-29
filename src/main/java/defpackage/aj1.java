package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* loaded from: classes.dex */
public class aj1 extends zi1 {
    public aj1(int i, Surface surface) {
        this(new OutputConfiguration(i, surface));
    }

    public static aj1 l(OutputConfiguration outputConfiguration) {
        return new aj1(outputConfiguration);
    }

    @Override // defpackage.xi1, defpackage.bj1, wi1.a
    public /* bridge */ /* synthetic */ Surface a() {
        return super.a();
    }

    @Override // defpackage.bj1, wi1.a
    public void b(long j) {
        if (j == -1) {
            return;
        }
        ((OutputConfiguration) g()).setStreamUseCase(j);
    }

    @Override // defpackage.yi1, defpackage.bj1, wi1.a
    public /* bridge */ /* synthetic */ void c(Surface surface) {
        super.c(surface);
    }

    @Override // defpackage.zi1, defpackage.yi1, defpackage.xi1, wi1.a
    public /* bridge */ /* synthetic */ String d() {
        return super.d();
    }

    @Override // defpackage.yi1, defpackage.xi1, wi1.a
    public /* bridge */ /* synthetic */ void e() {
        super.e();
    }

    @Override // defpackage.bj1
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // defpackage.zi1, defpackage.yi1, defpackage.xi1, wi1.a
    public /* bridge */ /* synthetic */ void f(String str) {
        super.f(str);
    }

    @Override // defpackage.zi1, defpackage.yi1, defpackage.xi1, wi1.a
    public /* bridge */ /* synthetic */ Object g() {
        return super.g();
    }

    @Override // defpackage.bj1
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public aj1(Object obj) {
        super(obj);
    }
}
