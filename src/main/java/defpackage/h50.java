package defpackage;

import defpackage.j21;
import defpackage.km0;
import defpackage.ll0;
import defpackage.mc0;
import defpackage.od2;
import defpackage.wr0;
import defpackage.xe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class h50 implements xj1 {
    public static final Set p = new LinkedHashSet(Arrays.asList(we.class, kl0.class, lc0.class, jm0.class, nd2.class, i21.class, vr0.class));
    public static final Map q;
    public CharSequence a;
    public boolean d;
    public boolean h;
    public final List i;
    public final ks0 j;
    public final List k;
    public final d50 l;
    public int b = 0;
    public int c = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public final Map m = new LinkedHashMap();
    public List n = new ArrayList();
    public Set o = new LinkedHashSet();

    public static class a implements i91 {
        public final ue a;

        public a(ue ueVar) {
            this.a = ueVar;
        }

        @Override // defpackage.i91
        public ue a() {
            return this.a;
        }

        @Override // defpackage.i91
        public CharSequence b() {
            ue ueVar = this.a;
            if (!(ueVar instanceof pj1)) {
                return null;
            }
            CharSequence charSequenceI = ((pj1) ueVar).i();
            if (charSequenceI.length() == 0) {
                return null;
            }
            return charSequenceI;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(we.class, new xe.a());
        map.put(kl0.class, new ll0.a());
        map.put(lc0.class, new mc0.a());
        map.put(jm0.class, new km0.b());
        map.put(nd2.class, new od2.a());
        map.put(i21.class, new j21.a());
        map.put(vr0.class, new wr0.a());
        q = Collections.unmodifiableMap(map);
    }

    public h50(List list, ks0 ks0Var, List list2) {
        this.i = list;
        this.j = ks0Var;
        this.k = list2;
        d50 d50Var = new d50();
        this.l = d50Var;
        f(d50Var);
    }

    public static List k(List list, Set set) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(q.get((Class) it.next()));
        }
        return arrayList;
    }

    public static Set r() {
        return p;
    }

    @Override // defpackage.xj1
    public int a() {
        return this.b;
    }

    @Override // defpackage.xj1
    public boolean b() {
        return this.h;
    }

    @Override // defpackage.xj1
    public int c() {
        return this.g;
    }

    @Override // defpackage.xj1
    public int d() {
        return this.e;
    }

    @Override // defpackage.xj1
    public ue e() {
        return (ue) this.n.get(r0.size() - 1);
    }

    public final void f(ue ueVar) {
        this.n.add(ueVar);
        this.o.add(ueVar);
    }

    public final ue g(ue ueVar) {
        while (!e().f(ueVar.g())) {
            m(e());
        }
        e().g().b(ueVar.g());
        f(ueVar);
        return ueVar;
    }

    @Override // defpackage.xj1
    public int getColumn() {
        return this.c;
    }

    @Override // defpackage.xj1
    public CharSequence getLine() {
        return this.a;
    }

    public final void h(pj1 pj1Var) {
        for (b21 b21Var : pj1Var.j()) {
            pj1Var.g().i(b21Var);
            String strN = b21Var.n();
            if (!this.m.containsKey(strN)) {
                this.m.put(strN, b21Var);
            }
        }
    }

    public final void i() {
        CharSequence charSequenceSubSequence;
        if (this.d) {
            int i = this.b + 1;
            CharSequence charSequence = this.a;
            CharSequence charSequenceSubSequence2 = charSequence.subSequence(i, charSequence.length());
            int iA = yj1.a(this.c);
            StringBuilder sb = new StringBuilder(charSequenceSubSequence2.length() + iA);
            for (int i2 = 0; i2 < iA; i2++) {
                sb.append(' ');
            }
            sb.append(charSequenceSubSequence2);
            charSequenceSubSequence = sb.toString();
        } else {
            CharSequence charSequence2 = this.a;
            charSequenceSubSequence = charSequence2.subSequence(this.b, charSequence2.length());
        }
        e().h(charSequenceSubSequence);
    }

    public final void j() {
        if (this.a.charAt(this.b) != '\t') {
            this.b++;
            this.c++;
        } else {
            this.b++;
            int i = this.c;
            this.c = i + yj1.a(i);
        }
    }

    public final void l() {
        this.n.remove(r0.size() - 1);
    }

    public final void m(ue ueVar) {
        if (e() == ueVar) {
            l();
        }
        if (ueVar instanceof pj1) {
            h((pj1) ueVar);
        }
        ueVar.c();
    }

    public final c50 n() {
        o(this.n);
        v();
        return this.l.g();
    }

    public final void o(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            m((ue) list.get(size));
        }
    }

    public final bf p(ue ueVar) {
        a aVar = new a(ueVar);
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            af afVarA = ((ve) it.next()).a(this, aVar);
            if (afVarA instanceof bf) {
                return (bf) afVarA;
            }
        }
        return null;
    }

    public final void q() {
        int i = this.b;
        int i2 = this.c;
        this.h = true;
        int length = this.a.length();
        while (true) {
            if (i >= length) {
                break;
            }
            char cCharAt = this.a.charAt(i);
            if (cCharAt == '\t') {
                i++;
                i2 += 4 - (i2 % 4);
            } else if (cCharAt != ' ') {
                this.h = false;
                break;
            } else {
                i++;
                i2++;
            }
        }
        this.e = i;
        this.f = i2;
        this.g = i2 - this.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f7, code lost:
    
        x(r10.e);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(java.lang.CharSequence r11) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h50.s(java.lang.CharSequence):void");
    }

    public c50 t(String str) {
        int i = 0;
        while (true) {
            int iC = yj1.c(str, i);
            if (iC == -1) {
                break;
            }
            s(str.substring(i, iC));
            i = iC + 1;
            if (i < str.length() && str.charAt(iC) == '\r' && str.charAt(i) == '\n') {
                i = iC + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            s(str.substring(i));
        }
        return n();
    }

    public final void u() {
        ue ueVarE = e();
        l();
        this.o.remove(ueVarE);
        if (ueVarE instanceof pj1) {
            h((pj1) ueVarE);
        }
        ueVarE.g().l();
    }

    public final void v() {
        hs0 hs0VarA = this.j.a(new js0(this.k, this.m));
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((ue) it.next()).d(hs0VarA);
        }
    }

    public final void w(int i) {
        int i2;
        int i3 = this.f;
        if (i >= i3) {
            this.b = this.e;
            this.c = i3;
        }
        int length = this.a.length();
        while (true) {
            i2 = this.c;
            if (i2 >= i || this.b == length) {
                break;
            } else {
                j();
            }
        }
        if (i2 <= i) {
            this.d = false;
            return;
        }
        this.b--;
        this.c = i;
        this.d = true;
    }

    public final void x(int i) {
        int i2 = this.e;
        if (i >= i2) {
            this.b = i2;
            this.c = this.f;
        }
        int length = this.a.length();
        while (true) {
            int i3 = this.b;
            if (i3 >= i || i3 == length) {
                break;
            } else {
                j();
            }
        }
        this.d = false;
    }
}
