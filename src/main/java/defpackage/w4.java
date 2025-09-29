package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public class w4 implements h5 {
    public final List a;

    public w4(List list) {
        this.a = list;
    }

    @Override // defpackage.h5
    public mc a() {
        return ((h01) this.a.get(0)).i() ? new qm1(this.a) : new ek1(this.a);
    }

    @Override // defpackage.h5
    public List b() {
        return this.a;
    }

    @Override // defpackage.h5
    public boolean c() {
        return this.a.size() == 1 && ((h01) this.a.get(0)).i();
    }
}
