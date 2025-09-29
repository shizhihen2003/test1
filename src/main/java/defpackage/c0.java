package defpackage;

import defpackage.my1;
import java.util.Arrays;

/* loaded from: classes2.dex */
public abstract class c0 {
    public e0[] a;
    public int b;
    public int c;

    public final e0 b() {
        e0 e0VarC;
        synchronized (this) {
            try {
                e0[] e0VarArrD = this.a;
                if (e0VarArrD == null) {
                    e0VarArrD = d(2);
                    this.a = e0VarArrD;
                } else if (this.b >= e0VarArrD.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(e0VarArrD, e0VarArrD.length * 2);
                    rt0.e(objArrCopyOf, "copyOf(this, newSize)");
                    this.a = (e0[]) objArrCopyOf;
                    e0VarArrD = (e0[]) objArrCopyOf;
                }
                int i = this.c;
                do {
                    e0VarC = e0VarArrD[i];
                    if (e0VarC == null) {
                        e0VarC = c();
                        e0VarArrD[i] = e0VarC;
                    }
                    i++;
                    if (i >= e0VarArrD.length) {
                        i = 0;
                    }
                } while (!e0VarC.a(this));
                this.c = i;
                this.b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return e0VarC;
    }

    public abstract e0 c();

    public abstract e0[] d(int i);

    public final void e(e0 e0Var) {
        int i;
        fx[] fxVarArrB;
        synchronized (this) {
            try {
                int i2 = this.b - 1;
                this.b = i2;
                if (i2 == 0) {
                    this.c = 0;
                }
                fxVarArrB = e0Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (fx fxVar : fxVarArrB) {
            if (fxVar != null) {
                my1.a aVar = my1.a;
                fxVar.resumeWith(my1.a(pi2.a));
            }
        }
    }

    public final e0[] f() {
        return this.a;
    }
}
