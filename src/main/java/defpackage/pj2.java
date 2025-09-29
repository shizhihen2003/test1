package defpackage;

import android.util.Size;
import defpackage.fq0;
import defpackage.nj2;

/* loaded from: classes.dex */
public abstract class pj2 {
    public static void a(nj2.a aVar, int i) {
        Size sizeS;
        fq0 fq0Var = (fq0) aVar.c();
        int I = fq0Var.I(-1);
        if (I == -1 || I != i) {
            ((fq0.a) aVar).d(i);
        }
        if (I == -1 || i == -1 || I == i) {
            return;
        }
        if (Math.abs(gn.b(i) - gn.b(I)) % 180 != 90 || (sizeS = fq0Var.s(null)) == null) {
            return;
        }
        ((fq0.a) aVar).a(new Size(sizeS.getHeight(), sizeS.getWidth()));
    }
}
