package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import defpackage.ep;
import defpackage.ib;
import defpackage.ov;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class i22 {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final ep f;
    public InputConfiguration g;

    public static class a {
        public final Set a = new LinkedHashSet();
        public final ep.a b = new ep.a();
        public final List c = new ArrayList();
        public final List d = new ArrayList();
        public final List e = new ArrayList();
        public final List f = new ArrayList();
        public InputConfiguration g;
    }

    public static class b extends a {
        public static b o(nj2 nj2Var) {
            d dVarM = nj2Var.m(null);
            if (dVarM != null) {
                b bVar = new b();
                dVarM.a(nj2Var, bVar);
                return bVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + nj2Var.u(nj2Var.toString()));
        }

        public b a(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                e((CameraDevice.StateCallback) it.next());
            }
            return this;
        }

        public b b(Collection collection) {
            this.b.a(collection);
            return this;
        }

        public b c(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                j((CameraCaptureSession.StateCallback) it.next());
            }
            return this;
        }

        public b d(ok okVar) {
            this.b.c(okVar);
            if (!this.f.contains(okVar)) {
                this.f.add(okVar);
            }
            return this;
        }

        public b e(CameraDevice.StateCallback stateCallback) {
            if (this.c.contains(stateCallback)) {
                return this;
            }
            this.c.add(stateCallback);
            return this;
        }

        public b f(c cVar) {
            this.e.add(cVar);
            return this;
        }

        public b g(ov ovVar) {
            this.b.e(ovVar);
            return this;
        }

        public b h(r10 r10Var) {
            this.a.add(e.a(r10Var).a());
            return this;
        }

        public b i(ok okVar) {
            this.b.c(okVar);
            return this;
        }

        public b j(CameraCaptureSession.StateCallback stateCallback) {
            if (this.d.contains(stateCallback)) {
                return this;
            }
            this.d.add(stateCallback);
            return this;
        }

        public b k(r10 r10Var) {
            this.a.add(e.a(r10Var).a());
            this.b.f(r10Var);
            return this;
        }

        public b l(String str, Object obj) {
            this.b.g(str, obj);
            return this;
        }

        public i22 m() {
            return new i22(new ArrayList(this.a), this.c, this.d, this.f, this.e, this.b.h(), this.g);
        }

        public b n() {
            this.a.clear();
            this.b.i();
            return this;
        }

        public List p() {
            return Collections.unmodifiableList(this.f);
        }

        public b q(ov ovVar) {
            this.b.o(ovVar);
            return this;
        }

        public b r(InputConfiguration inputConfiguration) {
            this.g = inputConfiguration;
            return this;
        }

        public b s(int i) {
            this.b.p(i);
            return this;
        }
    }

    public interface c {
        void a(i22 i22Var, f fVar);
    }

    public interface d {
        void a(nj2 nj2Var, b bVar);
    }

    public static abstract class e {

        public static abstract class a {
            public abstract e a();

            public abstract a b(String str);

            public abstract a c(List list);

            public abstract a d(int i);
        }

        public static a a(r10 r10Var) {
            return new ib.b().e(r10Var).c(Collections.emptyList()).b(null).d(-1);
        }

        public abstract String b();

        public abstract List c();

        public abstract r10 d();

        public abstract int e();
    }

    public enum f {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    public static final class g extends a {
        public static final List k = Arrays.asList(1, 5, 3);
        public final y92 h = new y92();
        public boolean i = true;
        public boolean j = false;

        public void a(i22 i22Var) {
            ep epVarH = i22Var.h();
            if (epVarH.g() != -1) {
                this.j = true;
                this.b.p(f(epVarH.g(), this.b.m()));
            }
            this.b.b(i22Var.h().f());
            this.c.addAll(i22Var.b());
            this.d.addAll(i22Var.i());
            this.b.a(i22Var.g());
            this.f.addAll(i22Var.j());
            this.e.addAll(i22Var.c());
            if (i22Var.e() != null) {
                this.g = i22Var.e();
            }
            this.a.addAll(i22Var.f());
            this.b.l().addAll(epVarH.e());
            if (!d().containsAll(this.b.l())) {
                b41.a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.i = false;
            }
            this.b.e(epVarH.d());
        }

        public void b(ov.a aVar, Object obj) {
            this.b.d(aVar, obj);
        }

        public i22 c() {
            if (!this.i) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            ArrayList arrayList = new ArrayList(this.a);
            this.h.d(arrayList);
            return new i22(arrayList, this.c, this.d, this.f, this.e, this.b.h(), this.g);
        }

        public final List d() {
            ArrayList arrayList = new ArrayList();
            for (e eVar : this.a) {
                arrayList.add(eVar.d());
                Iterator it = eVar.c().iterator();
                while (it.hasNext()) {
                    arrayList.add((r10) it.next());
                }
            }
            return arrayList;
        }

        public boolean e() {
            return this.j && this.i;
        }

        public final int f(int i, int i2) {
            List list = k;
            return list.indexOf(Integer.valueOf(i)) >= list.indexOf(Integer.valueOf(i2)) ? i : i2;
        }
    }

    public i22(List list, List list2, List list3, List list4, List list5, ep epVar, InputConfiguration inputConfiguration) {
        this.a = list;
        this.b = Collections.unmodifiableList(list2);
        this.c = Collections.unmodifiableList(list3);
        this.d = Collections.unmodifiableList(list4);
        this.e = Collections.unmodifiableList(list5);
        this.f = epVar;
        this.g = inputConfiguration;
    }

    public static i22 a() {
        return new i22(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new ArrayList(0), new ep.a().h(), null);
    }

    public List b() {
        return this.b;
    }

    public List c() {
        return this.e;
    }

    public ov d() {
        return this.f.d();
    }

    public InputConfiguration e() {
        return this.g;
    }

    public List f() {
        return this.a;
    }

    public List g() {
        return this.f.b();
    }

    public ep h() {
        return this.f;
    }

    public List i() {
        return this.c;
    }

    public List j() {
        return this.d;
    }

    public List k() {
        ArrayList arrayList = new ArrayList();
        for (e eVar : this.a) {
            arrayList.add(eVar.d());
            Iterator it = eVar.c().iterator();
            while (it.hasNext()) {
                arrayList.add((r10) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int l() {
        return this.f.g();
    }
}
