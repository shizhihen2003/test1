package defpackage;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class gw1 {
    public final tb1 a;
    public final z80 b;
    public final wx1 c;
    public final zx1 d;
    public final com.bumptech.glide.load.data.b e;
    public final uf2 f;
    public final aq0 g;
    public final ub1 h = new ub1();
    public final w21 i = new w21();
    public final ym1 j;

    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    public static class c extends a {
        public c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public c(Object obj, List list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + obj);
        }

        public c(Class cls, Class cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class d extends a {
        public d(Class cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class e extends a {
        public e(Class cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public gw1() {
        ym1 ym1VarE = qb0.e();
        this.j = ym1VarE;
        this.a = new tb1(ym1VarE);
        this.b = new z80();
        this.c = new wx1();
        this.d = new zx1();
        this.e = new com.bumptech.glide.load.data.b();
        this.f = new uf2();
        this.g = new aq0();
        r(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    public gw1 a(Class cls, y80 y80Var) {
        this.b.a(cls, y80Var);
        return this;
    }

    public gw1 b(Class cls, yx1 yx1Var) {
        this.d.a(cls, yx1Var);
        return this;
    }

    public gw1 c(Class cls, Class cls2, sb1 sb1Var) {
        this.a.a(cls, cls2, sb1Var);
        return this;
    }

    public gw1 d(Class cls, Class cls2, vx1 vx1Var) {
        e("legacy_append", cls, cls2, vx1Var);
        return this;
    }

    public gw1 e(String str, Class cls, Class cls2, vx1 vx1Var) {
        this.c.a(str, vx1Var, cls, cls2);
        return this;
    }

    public final List f(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.c.d(cls, cls2)) {
            for (Class cls5 : this.f.b(cls4, cls3)) {
                arrayList.add(new e00(cls, cls4, cls5, this.c.b(cls, cls4), this.f.a(cls4, cls5), this.j));
            }
        }
        return arrayList;
    }

    public List g() {
        List listB = this.g.b();
        if (listB.isEmpty()) {
            throw new b();
        }
        return listB;
    }

    public v21 h(Class cls, Class cls2, Class cls3) {
        v21 v21VarA = this.i.a(cls, cls2, cls3);
        if (this.i.c(v21VarA)) {
            return null;
        }
        if (v21VarA == null) {
            List listF = f(cls, cls2, cls3);
            v21VarA = listF.isEmpty() ? null : new v21(cls, cls2, cls3, listF, this.j);
            this.i.d(cls, cls2, cls3, v21VarA);
        }
        return v21VarA;
    }

    public List i(Object obj) {
        return this.a.d(obj);
    }

    public List j(Class cls, Class cls2, Class cls3) {
        List listA = this.h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList();
            Iterator it = this.a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class cls4 : this.c.d((Class) it.next(), cls2)) {
                    if (!this.f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public yx1 k(px1 px1Var) {
        yx1 yx1VarB = this.d.b(px1Var.a());
        if (yx1VarB != null) {
            return yx1VarB;
        }
        throw new d(px1Var.a());
    }

    public com.bumptech.glide.load.data.a l(Object obj) {
        return this.e.a(obj);
    }

    public y80 m(Object obj) {
        y80 y80VarB = this.b.b(obj.getClass());
        if (y80VarB != null) {
            return y80VarB;
        }
        throw new e(obj.getClass());
    }

    public boolean n(px1 px1Var) {
        return this.d.b(px1Var.a()) != null;
    }

    public gw1 o(ImageHeaderParser imageHeaderParser) {
        this.g.a(imageHeaderParser);
        return this;
    }

    public gw1 p(a.InterfaceC0044a interfaceC0044a) {
        this.e.b(interfaceC0044a);
        return this;
    }

    public gw1 q(Class cls, Class cls2, dy1 dy1Var) {
        this.f.c(cls, cls2, dy1Var);
        return this;
    }

    public final gw1 r(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        this.c.e(arrayList);
        return this;
    }
}
