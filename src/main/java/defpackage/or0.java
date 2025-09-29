package defpackage;

import android.graphics.Matrix;
import defpackage.na0;

/* loaded from: classes.dex */
public abstract class or0 implements bq0 {
    public static bq0 e(hb2 hb2Var, long j, int i, Matrix matrix) {
        return new cb(hb2Var, j, i, matrix);
    }

    @Override // defpackage.bq0
    public void a(na0.b bVar) {
        bVar.m(c());
    }

    @Override // defpackage.bq0
    public abstract hb2 b();

    @Override // defpackage.bq0
    public abstract int c();

    @Override // defpackage.bq0
    public abstract Matrix d();

    @Override // defpackage.bq0
    public abstract long getTimestamp();
}
