package defpackage;

import com.amap.api.col.p0002sl.a;
import defpackage.rs2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class kt2 extends q33 implements pt2 {
    public es2 h;
    public ds2 i;

    public kt2(rs2 rs2Var, es2 es2Var) {
        super(rs2Var);
        this.i = new ds2();
        this.h = es2Var;
        this.f = new gt2();
        this.a.b.g(this);
        e();
    }

    public static boolean n(it2 it2Var) {
        return it2Var.i < 0;
    }

    @Override // defpackage.pt2
    public final void a(boolean z) {
        if (r()) {
            ns2 ns2Var = this.a.g;
            sr2 sr2Var = ns2Var.n;
            ns2Var.k();
            ArrayList arrayListG = ns2Var.g(sr2Var, rs2.c.m(), rs2.c.n());
            if (arrayListG.size() <= 0) {
                return;
            }
            ArrayList arrayListL = l(arrayListG, this.h, this.a.b.o(), z);
            if (arrayListL != null) {
                p(arrayListL);
                arrayListL.clear();
            }
            arrayListG.clear();
            this.a.b.q().postInvalidate();
        }
    }

    @Override // defpackage.q33
    public final ArrayList c(ArrayList arrayList) {
        rs2 rs2Var;
        rs2.a aVar;
        rs2.a aVar2;
        ArrayList arrayList2 = null;
        if (arrayList != null && arrayList.size() != 0 && (rs2Var = this.a) != null && (aVar = rs2Var.d) != null && aVar.c != null) {
            m(arrayList);
            if (arrayList.size() == 0) {
                return null;
            }
            es2 es2Var = this.h;
            if (es2Var.m == null) {
                es2Var.getClass();
            } else {
                es2Var.getClass();
                a aVar3 = new a(arrayList, null);
                aVar3.R(this.h);
                ArrayList arrayList3 = (ArrayList) aVar3.J();
                aVar3.R(null);
                arrayList2 = arrayList3;
            }
            o(arrayList);
            rs2 rs2Var2 = this.a;
            if (rs2Var2 != null && (aVar2 = rs2Var2.d) != null) {
                aVar2.j();
            }
        }
        return arrayList2;
    }

    @Override // defpackage.q33
    public final ArrayList f(ArrayList arrayList) {
        int size;
        rs2.a aVar;
        dt2 dt2Var;
        if (arrayList == null || (size = arrayList.size()) == 0) {
            return null;
        }
        int i = 0;
        ArrayList arrayList2 = null;
        int iB = -1;
        while (i < size) {
            it2 it2Var = (it2) arrayList.get(i);
            if (it2Var != null) {
                rs2 rs2Var = this.a;
                if (rs2Var == null || (aVar = rs2Var.d) == null || (dt2Var = aVar.c) == null) {
                    return null;
                }
                dt2Var.size();
                if (this.h.i) {
                    try {
                        iB = (h81.c() && z33.e()) ? -1 : this.h.q.b(it2Var);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (iB >= 0) {
                        arrayList.remove(i);
                        size--;
                        i--;
                        dt2 dt2Var2 = this.h.r;
                        if (dt2Var2 != null) {
                            synchronized (dt2Var2) {
                                try {
                                    Iterator it = dt2Var2.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        it2 it2Var2 = (it2) it.next();
                                        if (it2Var2 != null && it2Var2.equals(it2Var)) {
                                            it2Var2.i = iB;
                                            this.a.d.j();
                                            break;
                                        }
                                    }
                                } finally {
                                }
                            }
                        } else {
                            continue;
                        }
                    } else {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        it2 it2Var3 = new it2(it2Var);
                        it2Var3.a = -1;
                        arrayList2.add(it2Var3);
                    }
                } else {
                    continue;
                }
            }
            i++;
        }
        return arrayList2;
    }

    @Override // defpackage.q33
    public final void g() {
        rs2.c cVar;
        super.g();
        this.i.clear();
        rs2 rs2Var = this.a;
        if (rs2Var != null && (cVar = rs2Var.b) != null) {
            cVar.l(this);
        }
        this.a = null;
    }

    public final ArrayList l(ArrayList arrayList, es2 es2Var, float f, boolean z) {
        dt2 dt2Var;
        int size;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList == null || es2Var == null || !es2Var.c() || (dt2Var = es2Var.r) == null) {
            return null;
        }
        dt2Var.clear();
        if (f > es2Var.e || f < es2Var.f || (size = arrayList.size()) <= 0) {
            return null;
        }
        for (int i = 0; i < size; i++) {
            try {
                it2 it2Var = (it2) arrayList.get(i);
                if (it2Var != null) {
                    int iA = es2Var.p.a(it2Var.b());
                    it2 it2Var2 = new it2(it2Var.b, it2Var.c, it2Var.d, es2Var.n);
                    it2Var2.i = iA;
                    it2Var2.g = it2Var.g;
                    es2Var.r.add(it2Var2);
                    if (n(it2Var2) && !z && !this.i.contains(it2Var2)) {
                        if (!es2Var.i) {
                            it2Var2.a = -1;
                        }
                        arrayList2.add(it2Var2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList2;
    }

    public final void m(List list) {
        int size;
        if (list == null || (size = list.size()) == 0) {
            return;
        }
        int i = 0;
        while (i < size) {
            if (!this.i.g((it2) list.get(i))) {
                list.remove(i);
                i--;
                size--;
            }
            i++;
        }
    }

    public final void o(ArrayList arrayList) {
        int size;
        if (arrayList == null || this.i == null || (size = arrayList.size()) == 0) {
            return;
        }
        for (int i = 0; i < size; i++) {
            this.i.e((it2) arrayList.get(i));
        }
    }

    public final void p(ArrayList arrayList) {
        if (this.f == null || arrayList == null || arrayList.size() == 0) {
            return;
        }
        this.f.d(arrayList, true);
    }

    public final void q() {
        a(false);
    }

    public final boolean r() {
        rs2.a aVar;
        dt2 dt2Var;
        rs2 rs2Var = this.a;
        if (rs2Var == null || (aVar = rs2Var.d) == null || (dt2Var = aVar.c) == null || dt2Var.size() <= 0) {
            return false;
        }
        return this.h.c();
    }
}
