package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ox1 extends oc0 {
    public final int c;
    public final List d;
    public final r00 e;
    public final Object f;
    public final Map g;
    public final Collection h;

    public ox1(r00 r00Var, List list, int i) {
        super(null, null);
        this.e = r00Var;
        this.c = i;
        this.d = list;
        this.f = null;
        this.g = null;
        this.h = null;
    }

    @Override // defpackage.oc0
    public void d(r00 r00Var, Object obj, Type type, Map map) {
    }

    @Override // defpackage.oc0
    public void h(Object obj, Object obj2) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        ku0 ku0Var;
        Object objA;
        Map map = this.g;
        if (map != null) {
            map.put(this.f, obj2);
            return;
        }
        Collection collection = this.h;
        if (collection != null) {
            collection.add(obj2);
            return;
        }
        this.d.set(this.c, obj2);
        List list = this.d;
        if (!(list instanceof ku0) || (objA = (ku0Var = (ku0) list).A()) == null || Array.getLength(objA) <= this.c) {
            return;
        }
        if (ku0Var.x() != null) {
            obj2 = bh2.h(obj2, ku0Var.x(), this.e.h());
        }
        Array.set(objA, this.c, obj2);
    }

    public ox1(Map map, Object obj) {
        super(null, null);
        this.e = null;
        this.c = -1;
        this.d = null;
        this.f = obj;
        this.g = map;
        this.h = null;
    }

    public ox1(Collection collection) {
        super(null, null);
        this.e = null;
        this.c = -1;
        this.d = null;
        this.f = null;
        this.g = null;
        this.h = collection;
    }
}
