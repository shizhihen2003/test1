package defpackage;

/* loaded from: classes2.dex */
public class d20 implements f20 {
    public final kc2 a;
    public final char b;
    public final boolean c;
    public final boolean d;
    public d20 e;
    public d20 f;
    public int g = 1;
    public int h = 1;

    public d20(kc2 kc2Var, char c, boolean z, boolean z2, d20 d20Var) {
        this.a = kc2Var;
        this.b = c;
        this.c = z;
        this.d = z2;
        this.e = d20Var;
    }

    @Override // defpackage.f20
    public int a() {
        return this.h;
    }

    @Override // defpackage.f20
    public boolean b() {
        return this.c;
    }

    @Override // defpackage.f20
    public boolean c() {
        return this.d;
    }

    @Override // defpackage.f20
    public int length() {
        return this.g;
    }
}
