package defpackage;

import android.util.Size;
import android.view.Surface;
import androidx.camera.core.e;
import androidx.camera.core.j;
import androidx.camera.core.l;
import androidx.camera.core.o;
import defpackage.rq0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public class ip {
    public final Set a = new HashSet();
    public final Set b = new HashSet();
    public jp1 c = null;
    public o d;
    public b e;
    public a f;

    public static abstract class a {
        public ok a;
        public r10 b;

        public static a g(Size size, int i) {
            return new xa(size, i, new j70());
        }

        public void a() {
            this.b.c();
        }

        public ok b() {
            return this.a;
        }

        public abstract int c();

        public abstract j70 d();

        public abstract Size e();

        public r10 f() {
            return this.b;
        }

        public void h(ok okVar) {
            this.a = okVar;
        }

        public void i(Surface surface) {
            rn1.j(this.b == null, "The surface is already set.");
            this.b = new lr0(surface);
        }
    }

    public static abstract class b {
        public static b d(int i) {
            return new ya(new j70(), new j70(), i);
        }

        public abstract int a();

        public abstract j70 b();

        public abstract j70 c();
    }

    public int b() {
        zd2.a();
        rn1.j(this.d != null, "The ImageReader is not initialized.");
        return this.d.j();
    }

    public final /* synthetic */ void c(rq0 rq0Var) {
        j jVarH = rq0Var.h();
        Objects.requireNonNull(jVarH);
        e(jVarH);
    }

    public final void d(j jVar) {
        Object objC = jVar.getImageInfo().b().c(this.c.g());
        Objects.requireNonNull(objC);
        int iIntValue = ((Integer) objC).intValue();
        rn1.j(this.a.contains(Integer.valueOf(iIntValue)), "Received an unexpected stage id" + iIntValue);
        this.a.remove(Integer.valueOf(iIntValue));
        if (this.a.isEmpty()) {
            this.c.l();
            this.c = null;
        }
        this.e.b().accept(jVar);
    }

    public void e(j jVar) {
        zd2.a();
        if (this.c == null) {
            this.b.add(jVar);
        } else {
            d(jVar);
        }
    }

    public void f(jp1 jp1Var) {
        zd2.a();
        rn1.j(b() > 0, "Too many acquire images. Close image to be able to process next.");
        rn1.j(this.c == null || this.a.isEmpty(), "The previous request is not complete");
        this.c = jp1Var;
        this.a.addAll(jp1Var.f());
        this.e.c().accept(jp1Var);
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            d((j) it.next());
        }
        this.b.clear();
    }

    public void g() {
        zd2.a();
        o oVar = this.d;
        if (oVar != null) {
            oVar.m();
        }
        a aVar = this.f;
        if (aVar != null) {
            aVar.a();
        }
    }

    public b h(a aVar) {
        this.f = aVar;
        Size sizeE = aVar.e();
        l lVar = new l(sizeE.getWidth(), sizeE.getHeight(), aVar.c(), 4);
        this.d = new o(lVar);
        aVar.h(lVar.n());
        Surface surfaceA = lVar.a();
        Objects.requireNonNull(surfaceA);
        aVar.i(surfaceA);
        lVar.f(new rq0.a() { // from class: gp
            @Override // rq0.a
            public final void a(rq0 rq0Var) {
                this.a.c(rq0Var);
            }
        }, go.d());
        aVar.d().a(new dw() { // from class: hp
            @Override // defpackage.dw
            public final void accept(Object obj) {
                this.a.f((jp1) obj);
            }
        });
        b bVarD = b.d(aVar.c());
        this.e = bVarD;
        return bVarD;
    }

    public void setOnImageCloseListener(e.a aVar) {
        zd2.a();
        rn1.j(this.d != null, "The ImageReader is not initialized.");
        this.d.setOnImageCloseListener(aVar);
    }
}
