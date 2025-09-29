package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ql0 extends aw implements ol0 {
    public aw[] V0 = new aw[4];
    public int W0 = 0;

    @Override // defpackage.ol0
    public void a(aw awVar) {
        if (awVar == this || awVar == null) {
            return;
        }
        int i = this.W0 + 1;
        aw[] awVarArr = this.V0;
        if (i > awVarArr.length) {
            this.V0 = (aw[]) Arrays.copyOf(awVarArr, awVarArr.length * 2);
        }
        aw[] awVarArr2 = this.V0;
        int i2 = this.W0;
        awVarArr2[i2] = awVar;
        this.W0 = i2 + 1;
    }

    @Override // defpackage.ol0
    public void b() {
        this.W0 = 0;
        Arrays.fill(this.V0, (Object) null);
    }

    @Override // defpackage.ol0
    public void c(bw bwVar) {
    }

    @Override // defpackage.aw
    public void n(aw awVar, HashMap map) {
        super.n(awVar, map);
        ql0 ql0Var = (ql0) awVar;
        this.W0 = 0;
        int i = ql0Var.W0;
        for (int i2 = 0; i2 < i; i2++) {
            a((aw) map.get(ql0Var.V0[i2]));
        }
    }

    public void v1(ArrayList arrayList, int i, po2 po2Var) {
        for (int i2 = 0; i2 < this.W0; i2++) {
            po2Var.a(this.V0[i2]);
        }
        for (int i3 = 0; i3 < this.W0; i3++) {
            qk0.a(this.V0[i3], i, arrayList, po2Var);
        }
    }

    public int w1(int i) {
        int i2;
        int i3;
        for (int i4 = 0; i4 < this.W0; i4++) {
            aw awVar = this.V0[i4];
            if (i == 0 && (i3 = awVar.S0) != -1) {
                return i3;
            }
            if (i == 1 && (i2 = awVar.T0) != -1) {
                return i2;
            }
        }
        return -1;
    }
}
