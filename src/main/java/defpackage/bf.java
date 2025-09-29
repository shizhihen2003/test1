package defpackage;

/* loaded from: classes2.dex */
public class bf extends af {
    public final ue[] a;
    public int b = -1;
    public int c = -1;
    public boolean d = false;

    public bf(ue... ueVarArr) {
        this.a = ueVarArr;
    }

    @Override // defpackage.af
    public af a(int i) {
        this.c = i;
        return this;
    }

    @Override // defpackage.af
    public af b(int i) {
        this.b = i;
        return this;
    }

    @Override // defpackage.af
    public af e() {
        this.d = true;
        return this;
    }

    public ue[] f() {
        return this.a;
    }

    public int g() {
        return this.c;
    }

    public int h() {
        return this.b;
    }

    public boolean i() {
        return this.d;
    }
}
