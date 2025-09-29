package defpackage;

import android.text.Spannable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import defpackage.c91;
import defpackage.vx;
import defpackage.z81;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class ux extends w {
    public final List a = new ArrayList(0);
    public boolean b;

    public class a implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, nd2 nd2Var) {
            c91Var.c(nd2Var);
            int length = c91Var.length();
            c91Var.builder().append((char) 160);
            c91Var.f(nd2Var, length);
            c91Var.j(nd2Var);
        }
    }

    public class b implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, kl0 kl0Var) {
            c91Var.c(kl0Var);
            int length = c91Var.length();
            c91Var.D(kl0Var);
            vx.d.d(c91Var.C(), Integer.valueOf(kl0Var.n()));
            c91Var.f(kl0Var, length);
            c91Var.j(kl0Var);
        }
    }

    public class c implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, j52 j52Var) {
            c91Var.builder().append(' ');
        }
    }

    public class d implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, hl0 hl0Var) {
            c91Var.y();
        }
    }

    public class e implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, oj1 oj1Var) {
            boolean zY = ux.y(oj1Var);
            if (!zY) {
                c91Var.c(oj1Var);
            }
            int length = c91Var.length();
            c91Var.D(oj1Var);
            vx.f.d(c91Var.C(), Boolean.valueOf(zY));
            c91Var.f(oj1Var, length);
            if (zY) {
                return;
            }
            c91Var.j(oj1Var);
        }
    }

    public class f implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, a21 a21Var) {
            int length = c91Var.length();
            c91Var.D(a21Var);
            vx.e.d(c91Var.C(), a21Var.m());
            c91Var.f(a21Var, length);
        }
    }

    public class g implements c91.c {
        public g() {
        }

        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, kc2 kc2Var) {
            String strM = kc2Var.m();
            c91Var.builder().d(strM);
            if (ux.this.a.isEmpty()) {
                return;
            }
            c91Var.length();
            strM.length();
            Iterator it = ux.this.a.iterator();
            if (it.hasNext()) {
                df2.a(it.next());
                throw null;
            }
        }
    }

    public class h implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, e82 e82Var) {
            int length = c91Var.length();
            c91Var.D(e82Var);
            c91Var.f(e82Var, length);
        }
    }

    public class i implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, j80 j80Var) {
            int length = c91Var.length();
            c91Var.D(j80Var);
            c91Var.f(j80Var, length);
        }
    }

    public class j implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, we weVar) {
            c91Var.c(weVar);
            int length = c91Var.length();
            c91Var.D(weVar);
            c91Var.f(weVar, length);
            c91Var.j(weVar);
        }
    }

    public class k implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, ys ysVar) {
            int length = c91Var.length();
            c91Var.builder().append((char) 160).d(ysVar.m()).append((char) 160);
            c91Var.f(ysVar, length);
        }
    }

    public class l implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, lc0 lc0Var) {
            ux.I(c91Var, lc0Var.q(), lc0Var.r(), lc0Var);
        }
    }

    public class m implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, vr0 vr0Var) {
            ux.I(c91Var, null, vr0Var.n(), vr0Var);
        }
    }

    public class n implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, go0 go0Var) {
            t52 t52VarA = c91Var.s().c().a(go0.class);
            if (t52VarA == null) {
                c91Var.D(go0Var);
                return;
            }
            int length = c91Var.length();
            c91Var.D(go0Var);
            if (length == c91Var.length()) {
                c91Var.builder().append((char) 65532);
            }
            w81 w81VarS = c91Var.s();
            boolean z = go0Var.f() instanceof a21;
            String strB = w81VarS.a().b(go0Var.m());
            nw1 nw1VarC = c91Var.C();
            oq0.a.d(nw1VarC, strB);
            oq0.b.d(nw1VarC, Boolean.valueOf(z));
            oq0.c.d(nw1VarC, null);
            c91Var.d(length, t52VarA.a(w81VarS, nw1VarC));
        }
    }

    public class o implements c91.c {
        @Override // c91.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, l21 l21Var) {
            int length = c91Var.length();
            c91Var.D(l21Var);
            pe peVarF = l21Var.f();
            if (peVarF instanceof ti1) {
                ti1 ti1Var = (ti1) peVarF;
                int iQ = ti1Var.q();
                vx.a.d(c91Var.C(), vx.a.ORDERED);
                vx.c.d(c91Var.C(), Integer.valueOf(iQ));
                ti1Var.s(ti1Var.q() + 1);
            } else {
                vx.a.d(c91Var.C(), vx.a.BULLET);
                vx.b.d(c91Var.C(), Integer.valueOf(ux.B(l21Var)));
            }
            c91Var.f(l21Var, length);
            if (c91Var.e(l21Var)) {
                c91Var.y();
            }
        }
    }

    public static void A(c91.b bVar) {
        bVar.b(l21.class, new o());
    }

    public static int B(oe1 oe1Var) {
        int i2 = 0;
        for (oe1 oe1VarF = oe1Var.f(); oe1VarF != null; oe1VarF = oe1VarF.f()) {
            if (oe1VarF instanceof l21) {
                i2++;
            }
        }
        return i2;
    }

    public static void C(c91.b bVar) {
        bVar.b(ti1.class, new f42());
    }

    public static void D(c91.b bVar) {
        bVar.b(oj1.class, new e());
    }

    public static void E(c91.b bVar) {
        bVar.b(j52.class, new c());
    }

    public static void F(c91.b bVar) {
        bVar.b(e82.class, new h());
    }

    public static void H(c91.b bVar) {
        bVar.b(nd2.class, new a());
    }

    public static void I(c91 c91Var, String str, String str2, oe1 oe1Var) {
        c91Var.c(oe1Var);
        int length = c91Var.length();
        c91Var.builder().append((char) 160).append('\n').append(c91Var.s().d().a(str, str2));
        c91Var.y();
        c91Var.builder().append((char) 160);
        vx.g.d(c91Var.C(), str);
        c91Var.f(oe1Var, length);
        c91Var.j(oe1Var);
    }

    public static void o(c91.b bVar) {
        bVar.b(we.class, new j());
    }

    public static void p(c91.b bVar) {
        bVar.b(fg.class, new f42());
    }

    public static void q(c91.b bVar) {
        bVar.b(ys.class, new k());
    }

    public static ux r() {
        return new ux();
    }

    public static void s(c91.b bVar) {
        bVar.b(j80.class, new i());
    }

    public static void t(c91.b bVar) {
        bVar.b(lc0.class, new l());
    }

    public static void u(c91.b bVar) {
        bVar.b(hl0.class, new d());
    }

    public static void v(c91.b bVar) {
        bVar.b(kl0.class, new b());
    }

    public static void w(c91.b bVar) {
        bVar.b(go0.class, new n());
    }

    public static void x(c91.b bVar) {
        bVar.b(vr0.class, new m());
    }

    public static boolean y(oj1 oj1Var) {
        pe peVarF = oj1Var.f();
        if (peVarF == null) {
            return false;
        }
        oe1 oe1VarF = peVarF.f();
        if (oe1VarF instanceof i21) {
            return ((i21) oe1VarF).n();
        }
        return false;
    }

    public static void z(c91.b bVar) {
        bVar.b(a21.class, new f());
    }

    public final void G(c91.b bVar) {
        bVar.b(kc2.class, new g());
    }

    @Override // defpackage.y81
    public void h(z81.a aVar) {
        at atVar = new at();
        aVar.a(e82.class, new g82()).a(j80.class, new m80()).a(we.class, new ze()).a(ys.class, new ct()).a(lc0.class, atVar).a(vr0.class, atVar).a(l21.class, new n21()).a(kl0.class, new nl0()).a(a21.class, new g21()).a(nd2.class, new qd2());
    }

    @Override // defpackage.y81
    public void i(TextView textView) {
        if (this.b || textView.getMovementMethod() != null) {
            return;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // defpackage.y81
    public void j(TextView textView, Spanned spanned) {
        ui1.a(textView, spanned);
        if (spanned instanceof Spannable) {
            gd2.a((Spannable) spanned, textView);
        }
    }

    @Override // defpackage.y81
    public void k(c91.b bVar) {
        G(bVar);
        F(bVar);
        s(bVar);
        o(bVar);
        q(bVar);
        t(bVar);
        x(bVar);
        w(bVar);
        p(bVar);
        C(bVar);
        A(bVar);
        H(bVar);
        v(bVar);
        E(bVar);
        u(bVar);
        D(bVar);
        z(bVar);
    }
}
