package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.p;
import androidx.camera.core.q;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes.dex */
public class n92 {
    public final p.b a;
    public final k92 b;
    public final wm c;
    public a92 d;
    public a92 e;

    public class a implements ni0 {
        public final /* synthetic */ q a;
        public final /* synthetic */ z22 b;
        public final /* synthetic */ z22 c;

        public a(q qVar, z22 z22Var, z22 z22Var2) {
            this.a = qVar;
            this.b = z22Var;
            this.c = z22Var2;
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(p pVar) {
            rn1.g(pVar);
            n92.this.b.b(pVar);
            n92.this.b.a(this.a);
            n92.this.h(this.b, this.a, this.c, pVar);
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            this.a.y();
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p.b.values().length];
            a = iArr;
            try {
                iArr[p.b.APPLY_CROP_ROTATE_AND_MIRRORING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[p.b.USE_SURFACE_TEXTURE_TRANSFORM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public n92(wm wmVar, p.b bVar, k92 k92Var) {
        this.c = wmVar;
        this.a = bVar;
    }

    public static /* synthetic */ void e(p pVar, z22 z22Var, z22 z22Var2, q.g gVar) {
        int iB = gVar.b() - pVar.c();
        if (z22Var.y()) {
            iB = -iB;
        }
        z22Var2.K(zf2.p(iB));
    }

    public final z22 c(z22 z22Var) {
        int i = b.a[this.a.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return new z22(z22Var.C(), z22Var.B(), z22Var.x(), z22Var.A(), false, z22Var.w(), z22Var.z(), z22Var.y());
            }
            throw new AssertionError("Unknown GlTransformOptions: " + this.a);
        }
        Size sizeB = z22Var.B();
        Rect rectW = z22Var.w();
        int iZ = z22Var.z();
        boolean zY = z22Var.y();
        Size size = zf2.f(iZ) ? new Size(rectW.height(), rectW.width()) : zf2.h(rectW);
        Matrix matrix = new Matrix(z22Var.A());
        matrix.postConcat(zf2.d(zf2.m(sizeB), new RectF(rectW), iZ, zY));
        return new z22(z22Var.C(), size, z22Var.x(), matrix, false, zf2.k(size), 0, false);
    }

    public final /* synthetic */ void d() {
        a92 a92Var = this.d;
        if (a92Var != null) {
            Iterator it = a92Var.b().iterator();
            while (it.hasNext()) {
                ((z22) it.next()).c();
            }
        }
    }

    public void f() {
        this.b.release();
        go.d().execute(new Runnable() { // from class: m92
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d();
            }
        });
    }

    public final void g(z22 z22Var, z22 z22Var2) {
        ri0.b(z22Var2.t(this.a, z22Var.B(), z22Var.w(), z22Var.z(), z22Var.y()), new a(z22Var.u(this.c), z22Var, z22Var2), go.d());
    }

    public void h(final z22 z22Var, q qVar, final z22 z22Var2, final p pVar) {
        qVar.w(go.d(), new q.h() { // from class: l92
            @Override // androidx.camera.core.q.h
            public final void a(q.g gVar) {
                n92.e(pVar, z22Var, z22Var2, gVar);
            }
        });
    }

    public a92 i(a92 a92Var) {
        zd2.a();
        rn1.b(a92Var.b().size() == 1, "Multiple input stream not supported yet.");
        this.e = a92Var;
        z22 z22Var = (z22) a92Var.b().get(0);
        z22 z22VarC = c(z22Var);
        g(z22Var, z22VarC);
        a92 a92VarA = a92.a(Collections.singletonList(z22VarC));
        this.d = a92VarA;
        return a92VarA;
    }
}
