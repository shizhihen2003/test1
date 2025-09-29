package defpackage;

import defpackage.gw1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class tb1 {
    public final hc1 a;
    public final a b;

    public static class a {
        public final Map a = new HashMap();

        /* renamed from: tb1$a$a, reason: collision with other inner class name */
        public static class C0110a {
            public final List a;

            public C0110a(List list) {
                this.a = list;
            }
        }

        public void a() {
            this.a.clear();
        }

        public List b(Class cls) {
            C0110a c0110a = (C0110a) this.a.get(cls);
            if (c0110a == null) {
                return null;
            }
            return c0110a.a;
        }

        public void c(Class cls, List list) {
            if (((C0110a) this.a.put(cls, new C0110a(list))) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public tb1(ym1 ym1Var) {
        this(new hc1(ym1Var));
    }

    public static Class b(Object obj) {
        return obj.getClass();
    }

    public synchronized void a(Class cls, Class cls2, sb1 sb1Var) {
        this.a.b(cls, cls2, sb1Var);
        this.b.a();
    }

    public synchronized List c(Class cls) {
        return this.a.g(cls);
    }

    public List d(Object obj) {
        List listE = e(b(obj));
        if (listE.isEmpty()) {
            throw new gw1.c(obj);
        }
        int size = listE.size();
        List listEmptyList = Collections.emptyList();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            rb1 rb1Var = (rb1) listE.get(i);
            if (rb1Var.a(obj)) {
                if (z) {
                    listEmptyList = new ArrayList(size - i);
                    z = false;
                }
                listEmptyList.add(rb1Var);
            }
        }
        if (listEmptyList.isEmpty()) {
            throw new gw1.c(obj, listE);
        }
        return listEmptyList;
    }

    public final synchronized List e(Class cls) {
        List listB;
        listB = this.b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.a.e(cls));
            this.b.c(cls, listB);
        }
        return listB;
    }

    public tb1(hc1 hc1Var) {
        this.b = new a();
        this.a = hc1Var;
    }
}
