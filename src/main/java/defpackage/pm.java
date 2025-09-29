package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class pm extends kc1 {

    public static final class a {
        public final List a = new ArrayList();

        public a(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                df2.a(it.next());
                this.a.add(null);
            }
        }

        public void a() {
            Iterator it = this.a.iterator();
            if (it.hasNext()) {
                df2.a(it.next());
                throw null;
            }
        }

        public List b() {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.a.iterator();
            if (!it.hasNext()) {
                return arrayList;
            }
            df2.a(it.next());
            throw null;
        }

        public List c() {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.a.iterator();
            if (!it.hasNext()) {
                return arrayList;
            }
            df2.a(it.next());
            throw null;
        }

        public List d() {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.a.iterator();
            if (!it.hasNext()) {
                return arrayList;
            }
            df2.a(it.next());
            throw null;
        }

        public List e() {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.a.iterator();
            if (!it.hasNext()) {
                return arrayList;
            }
            df2.a(it.next());
            throw null;
        }
    }

    public pm(om... omVarArr) {
        a(Arrays.asList(omVarArr));
    }

    public static pm e() {
        return new pm(new om[0]);
    }

    @Override // defpackage.kc1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public kc1 clone() {
        pm pmVarE = e();
        pmVarE.a(c());
        return pmVarE;
    }

    public a d() {
        return new a(c());
    }
}
