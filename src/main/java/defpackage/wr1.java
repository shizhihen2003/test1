package defpackage;

/* loaded from: classes2.dex */
public abstract class wr1 {
    public static final void a(boolean z, Number number) {
        rt0.f(number, "step");
        if (z) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
    }
}
