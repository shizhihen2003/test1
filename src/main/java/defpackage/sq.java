package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class sq extends qo2 {
    public ArrayList k;
    public int l;

    public sq(aw awVar, int i) {
        super(awVar);
        this.k = new ArrayList();
        this.f = i;
        q();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0153  */
    @Override // defpackage.qo2, defpackage.j20
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(defpackage.j20 r27) {
        /*
            Method dump skipped, instructions count: 1062
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq.a(j20):void");
    }

    @Override // defpackage.qo2
    public void d() {
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((qo2) it.next()).d();
        }
        int size = this.k.size();
        if (size < 1) {
            return;
        }
        aw awVar = ((qo2) this.k.get(0)).b;
        aw awVar2 = ((qo2) this.k.get(size - 1)).b;
        if (this.f == 0) {
            yv yvVar = awVar.Q;
            yv yvVar2 = awVar2.S;
            l20 l20VarI = i(yvVar, 0);
            int iF = yvVar.f();
            aw awVarR = r();
            if (awVarR != null) {
                iF = awVarR.Q.f();
            }
            if (l20VarI != null) {
                b(this.h, l20VarI, iF);
            }
            l20 l20VarI2 = i(yvVar2, 0);
            int iF2 = yvVar2.f();
            aw awVarS = s();
            if (awVarS != null) {
                iF2 = awVarS.S.f();
            }
            if (l20VarI2 != null) {
                b(this.i, l20VarI2, -iF2);
            }
        } else {
            yv yvVar3 = awVar.R;
            yv yvVar4 = awVar2.T;
            l20 l20VarI3 = i(yvVar3, 1);
            int iF3 = yvVar3.f();
            aw awVarR2 = r();
            if (awVarR2 != null) {
                iF3 = awVarR2.R.f();
            }
            if (l20VarI3 != null) {
                b(this.h, l20VarI3, iF3);
            }
            l20 l20VarI4 = i(yvVar4, 1);
            int iF4 = yvVar4.f();
            aw awVarS2 = s();
            if (awVarS2 != null) {
                iF4 = awVarS2.T.f();
            }
            if (l20VarI4 != null) {
                b(this.i, l20VarI4, -iF4);
            }
        }
        this.h.a = this;
        this.i.a = this;
    }

    @Override // defpackage.qo2
    public void e() {
        for (int i = 0; i < this.k.size(); i++) {
            ((qo2) this.k.get(i)).e();
        }
    }

    @Override // defpackage.qo2
    public void f() {
        this.c = null;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((qo2) it.next()).f();
        }
    }

    @Override // defpackage.qo2
    public long j() {
        int size = this.k.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = j + r4.h.f + ((qo2) this.k.get(i)).j() + r4.i.f;
        }
        return j;
    }

    @Override // defpackage.qo2
    public boolean m() {
        int size = this.k.size();
        for (int i = 0; i < size; i++) {
            if (!((qo2) this.k.get(i)).m()) {
                return false;
            }
        }
        return true;
    }

    public final void q() {
        aw awVar;
        aw awVar2 = this.b;
        aw awVarN = awVar2.N(this.f);
        while (true) {
            aw awVar3 = awVarN;
            awVar = awVar2;
            awVar2 = awVar3;
            if (awVar2 == null) {
                break;
            } else {
                awVarN = awVar2.N(this.f);
            }
        }
        this.b = awVar;
        this.k.add(awVar.P(this.f));
        aw awVarL = awVar.L(this.f);
        while (awVarL != null) {
            this.k.add(awVarL.P(this.f));
            awVarL = awVarL.L(this.f);
        }
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            qo2 qo2Var = (qo2) it.next();
            int i = this.f;
            if (i == 0) {
                qo2Var.b.c = this;
            } else if (i == 1) {
                qo2Var.b.d = this;
            }
        }
        if (this.f == 0 && ((bw) this.b.M()).U1() && this.k.size() > 1) {
            ArrayList arrayList = this.k;
            this.b = ((qo2) arrayList.get(arrayList.size() - 1)).b;
        }
        this.l = this.f == 0 ? this.b.B() : this.b.U();
    }

    public final aw r() {
        for (int i = 0; i < this.k.size(); i++) {
            qo2 qo2Var = (qo2) this.k.get(i);
            if (qo2Var.b.X() != 8) {
                return qo2Var.b;
            }
        }
        return null;
    }

    public final aw s() {
        for (int size = this.k.size() - 1; size >= 0; size--) {
            qo2 qo2Var = (qo2) this.k.get(size);
            if (qo2Var.b.X() != 8) {
                return qo2Var.b;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            qo2 qo2Var = (qo2) it.next();
            sb.append("<");
            sb.append(qo2Var);
            sb.append("> ");
        }
        return sb.toString();
    }
}
