package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class no2 extends aw {
    public ArrayList V0 = new ArrayList();

    public void a(aw awVar) {
        this.V0.add(awVar);
        if (awVar.M() != null) {
            ((no2) awVar.M()).x1(awVar);
        }
        awVar.g1(this);
    }

    @Override // defpackage.aw
    public void v0() {
        this.V0.clear();
        super.v0();
    }

    public ArrayList v1() {
        return this.V0;
    }

    public abstract void w1();

    public void x1(aw awVar) {
        this.V0.remove(awVar);
        awVar.v0();
    }

    public void y1() {
        this.V0.clear();
    }

    @Override // defpackage.aw
    public void z0(gh ghVar) {
        super.z0(ghVar);
        int size = this.V0.size();
        for (int i = 0; i < size; i++) {
            ((aw) this.V0.get(i)).z0(ghVar);
        }
    }
}
