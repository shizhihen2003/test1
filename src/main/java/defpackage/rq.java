package defpackage;

import defpackage.aw;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class rq {
    public aw a;
    public aw b;
    public aw c;
    public aw d;
    public aw e;
    public aw f;
    public aw g;
    public ArrayList h;
    public int i;
    public int j;
    public float k = 0.0f;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;

    public rq(aw awVar, int i, boolean z) {
        this.a = awVar;
        this.p = i;
        this.q = z;
    }

    public static boolean c(aw awVar, int i) {
        int i2;
        return awVar.X() != 8 && awVar.b0[i] == aw.b.MATCH_CONSTRAINT && ((i2 = awVar.y[i]) == 0 || i2 == 3);
    }

    public void a() {
        if (!this.v) {
            b();
        }
        this.v = true;
    }

    public final void b() {
        int i = this.p * 2;
        aw awVar = this.a;
        this.o = true;
        aw awVar2 = awVar;
        boolean z = false;
        while (!z) {
            this.i++;
            aw[] awVarArr = awVar.P0;
            int i2 = this.p;
            aw awVar3 = null;
            awVarArr[i2] = null;
            awVar.O0[i2] = null;
            if (awVar.X() != 8) {
                this.l++;
                aw.b bVarW = awVar.w(this.p);
                aw.b bVar = aw.b.MATCH_CONSTRAINT;
                if (bVarW != bVar) {
                    this.m += awVar.G(this.p);
                }
                int iF = this.m + awVar.Y[i].f();
                this.m = iF;
                int i3 = i + 1;
                this.m = iF + awVar.Y[i3].f();
                int iF2 = this.n + awVar.Y[i].f();
                this.n = iF2;
                this.n = iF2 + awVar.Y[i3].f();
                if (this.b == null) {
                    this.b = awVar;
                }
                this.d = awVar;
                aw.b[] bVarArr = awVar.b0;
                int i4 = this.p;
                if (bVarArr[i4] == bVar) {
                    int i5 = awVar.y[i4];
                    if (i5 == 0 || i5 == 3 || i5 == 2) {
                        this.j++;
                        float f = awVar.N0[i4];
                        if (f > 0.0f) {
                            this.k += f;
                        }
                        if (c(awVar, i4)) {
                            if (f < 0.0f) {
                                this.r = true;
                            } else {
                                this.s = true;
                            }
                            if (this.h == null) {
                                this.h = new ArrayList();
                            }
                            this.h.add(awVar);
                        }
                        if (this.f == null) {
                            this.f = awVar;
                        }
                        aw awVar4 = this.g;
                        if (awVar4 != null) {
                            awVar4.O0[this.p] = awVar;
                        }
                        this.g = awVar;
                    }
                    if (this.p == 0) {
                        if (awVar.w != 0 || awVar.z != 0 || awVar.A != 0) {
                            this.o = false;
                        }
                    } else if (awVar.x != 0 || awVar.C != 0 || awVar.D != 0) {
                        this.o = false;
                    }
                    if (awVar.f0 != 0.0f) {
                        this.o = false;
                        this.u = true;
                    }
                }
            }
            if (awVar2 != awVar) {
                awVar2.P0[this.p] = awVar;
            }
            yv yvVar = awVar.Y[i + 1].f;
            if (yvVar != null) {
                aw awVar5 = yvVar.d;
                yv yvVar2 = awVar5.Y[i].f;
                if (yvVar2 != null && yvVar2.d == awVar) {
                    awVar3 = awVar5;
                }
            }
            if (awVar3 == null) {
                awVar3 = awVar;
                z = true;
            }
            awVar2 = awVar;
            awVar = awVar3;
        }
        aw awVar6 = this.b;
        if (awVar6 != null) {
            this.m -= awVar6.Y[i].f();
        }
        aw awVar7 = this.d;
        if (awVar7 != null) {
            this.m -= awVar7.Y[i + 1].f();
        }
        this.c = awVar;
        if (this.p == 0 && this.q) {
            this.e = awVar;
        } else {
            this.e = this.a;
        }
        this.t = this.s && this.r;
    }
}
