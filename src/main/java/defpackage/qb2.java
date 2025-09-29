package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.i;
import androidx.camera.core.j;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class qb2 {
    public static qb2 q(Executor executor, i.l lVar, i.m mVar, i.n nVar, Rect rect, Matrix matrix, int i, int i2, int i3, List list) {
        rn1.b((mVar == null) == (nVar == null), "onDiskCallback and outputFileOptions should be both null or both non-null.");
        rn1.b((lVar == null) ^ (mVar == null), "One and only one on-disk or in-memory callback should be present.");
        return new mb(executor, lVar, mVar, nVar, rect, matrix, i, i2, i3, list);
    }

    public abstract Executor d();

    public abstract int e();

    public abstract Rect f();

    public abstract i.l g();

    public abstract int h();

    public abstract i.m i();

    public abstract i.n j();

    public abstract int k();

    public abstract Matrix l();

    public abstract List m();

    public final /* synthetic */ void n(mp0 mp0Var) {
        boolean z = g() != null;
        boolean z2 = i() != null;
        if (z && !z2) {
            i.l lVarG = g();
            Objects.requireNonNull(lVarG);
            lVarG.b(mp0Var);
        } else {
            if (!z2 || z) {
                throw new IllegalStateException("One and only one callback is allowed.");
            }
            i.m mVarI = i();
            Objects.requireNonNull(mVarI);
            mVarI.b(mp0Var);
        }
    }

    public final /* synthetic */ void o(i.o oVar) {
        i.m mVarI = i();
        Objects.requireNonNull(mVarI);
        Objects.requireNonNull(oVar);
        mVarI.a(oVar);
    }

    public final /* synthetic */ void p(j jVar) {
        i.l lVarG = g();
        Objects.requireNonNull(lVarG);
        Objects.requireNonNull(jVar);
        lVarG.a(jVar);
    }

    public void r(final mp0 mp0Var) {
        d().execute(new Runnable() { // from class: nb2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.n(mp0Var);
            }
        });
    }

    public void s(final i.o oVar) {
        d().execute(new Runnable() { // from class: ob2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.o(oVar);
            }
        });
    }

    public void t(final j jVar) {
        d().execute(new Runnable() { // from class: pb2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.p(jVar);
            }
        });
    }
}
