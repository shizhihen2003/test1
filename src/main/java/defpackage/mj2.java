package defpackage;

import defpackage.i22;
import defpackage.mj2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class mj2 {
    public final String a;
    public final Map b = new LinkedHashMap();

    public interface a {
        boolean a(b bVar);
    }

    public static final class b {
        public final i22 a;
        public final nj2 b;
        public boolean c = false;
        public boolean d = false;

        public b(i22 i22Var, nj2 nj2Var) {
            this.a = i22Var;
            this.b = nj2Var;
        }

        public boolean a() {
            return this.d;
        }

        public boolean b() {
            return this.c;
        }

        public i22 c() {
            return this.a;
        }

        public nj2 d() {
            return this.b;
        }

        public void e(boolean z) {
            this.d = z;
        }

        public void f(boolean z) {
            this.c = z;
        }
    }

    public mj2(String str) {
        this.a = str;
    }

    public static /* synthetic */ boolean m(b bVar) {
        return bVar.a() && bVar.b();
    }

    public i22.g d() {
        i22.g gVar = new i22.g();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.b.entrySet()) {
            b bVar = (b) entry.getValue();
            if (bVar.a() && bVar.b()) {
                String str = (String) entry.getKey();
                gVar.a(bVar.c());
                arrayList.add(str);
            }
        }
        b41.a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.a);
        return gVar;
    }

    public Collection e() {
        return Collections.unmodifiableCollection(j(new a() { // from class: lj2
            @Override // mj2.a
            public final boolean a(mj2.b bVar) {
                return mj2.m(bVar);
            }
        }));
    }

    public i22.g f() {
        i22.g gVar = new i22.g();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.b.entrySet()) {
            b bVar = (b) entry.getValue();
            if (bVar.b()) {
                gVar.a(bVar.c());
                arrayList.add((String) entry.getKey());
            }
        }
        b41.a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.a);
        return gVar;
    }

    public Collection g() {
        return Collections.unmodifiableCollection(j(new a() { // from class: jj2
            @Override // mj2.a
            public final boolean a(mj2.b bVar) {
                return bVar.b();
            }
        }));
    }

    public Collection h() {
        return Collections.unmodifiableCollection(k(new a() { // from class: kj2
            @Override // mj2.a
            public final boolean a(mj2.b bVar) {
                return bVar.b();
            }
        }));
    }

    public final b i(String str, i22 i22Var, nj2 nj2Var) {
        b bVar = (b) this.b.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(i22Var, nj2Var);
        this.b.put(str, bVar2);
        return bVar2;
    }

    public final Collection j(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.b.entrySet()) {
            if (aVar == null || aVar.a((b) entry.getValue())) {
                arrayList.add(((b) entry.getValue()).c());
            }
        }
        return arrayList;
    }

    public final Collection k(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.b.entrySet()) {
            if (aVar == null || aVar.a((b) entry.getValue())) {
                arrayList.add(((b) entry.getValue()).d());
            }
        }
        return arrayList;
    }

    public boolean l(String str) {
        if (this.b.containsKey(str)) {
            return ((b) this.b.get(str)).b();
        }
        return false;
    }

    public void p(String str) {
        this.b.remove(str);
    }

    public void q(String str, i22 i22Var, nj2 nj2Var) {
        i(str, i22Var, nj2Var).e(true);
    }

    public void r(String str, i22 i22Var, nj2 nj2Var) {
        i(str, i22Var, nj2Var).f(true);
    }

    public void s(String str) {
        if (this.b.containsKey(str)) {
            b bVar = (b) this.b.get(str);
            bVar.f(false);
            if (bVar.a()) {
                return;
            }
            this.b.remove(str);
        }
    }

    public void t(String str) {
        if (this.b.containsKey(str)) {
            b bVar = (b) this.b.get(str);
            bVar.e(false);
            if (bVar.b()) {
                return;
            }
            this.b.remove(str);
        }
    }

    public void u(String str, i22 i22Var, nj2 nj2Var) {
        if (this.b.containsKey(str)) {
            b bVar = new b(i22Var, nj2Var);
            b bVar2 = (b) this.b.get(str);
            bVar.f(bVar2.b());
            bVar.e(bVar2.a());
            this.b.put(str, bVar);
        }
    }
}
