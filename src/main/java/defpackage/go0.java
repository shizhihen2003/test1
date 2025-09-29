package defpackage;

/* loaded from: classes2.dex */
public class go0 extends oe1 {
    public String f;
    public String g;

    public go0(String str, String str2) {
        this.f = str;
        this.g = str2;
    }

    @Override // defpackage.oe1
    public void a(wn2 wn2Var) {
        wn2Var.z(this);
    }

    @Override // defpackage.oe1
    public String k() {
        return "destination=" + this.f + ", title=" + this.g;
    }

    public String m() {
        return this.f;
    }
}
