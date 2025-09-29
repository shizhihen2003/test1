package defpackage;

/* loaded from: classes.dex */
public final class sc0 {
    public sc0 a;
    public final int b;
    public final int c;
    public final int d;

    public sc0(ls lsVar, int i, String str, String str2) {
        if (lsVar.o == null) {
            lsVar.o = this;
        } else {
            lsVar.p.a = this;
        }
        lsVar.p = this;
        this.b = i;
        this.c = lsVar.h(str);
        this.d = lsVar.h(str2);
    }

    public int a() {
        return 8;
    }

    public void b(eh ehVar) {
        ehVar.g(this.b & (-393217)).g(this.c).g(this.d);
        ehVar.g(0);
    }

    public void c() {
    }
}
