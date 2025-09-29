package defpackage;

/* loaded from: classes2.dex */
public class kc2 extends oe1 {
    public String f;

    public kc2(String str) {
        this.f = str;
    }

    @Override // defpackage.oe1
    public void a(wn2 wn2Var) {
        wn2Var.k(this);
    }

    @Override // defpackage.oe1
    public String k() {
        return "literal=" + this.f;
    }

    public String m() {
        return this.f;
    }

    public void n(String str) {
        this.f = str;
    }
}
