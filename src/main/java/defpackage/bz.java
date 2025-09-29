package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public abstract class bz implements rb2 {
    public final int a;
    public final int b;
    public vw1 c;

    public bz() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // defpackage.p11
    public void a() {
    }

    @Override // defpackage.rb2
    public final void b(x42 x42Var) {
        x42Var.f(this.a, this.b);
    }

    @Override // defpackage.rb2
    public final void e(vw1 vw1Var) {
        this.c = vw1Var;
    }

    @Override // defpackage.rb2
    public final void f(x42 x42Var) {
    }

    @Override // defpackage.rb2
    public void h(Drawable drawable) {
    }

    @Override // defpackage.p11
    public void i() {
    }

    @Override // defpackage.rb2
    public void j(Drawable drawable) {
    }

    @Override // defpackage.rb2
    public final vw1 k() {
        return this.c;
    }

    @Override // defpackage.p11
    public void onStart() {
    }

    public bz(int i, int i2) {
        if (ck2.u(i, i2)) {
            this.a = i;
            this.b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }
}
