package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public final class o61 {
    public final pk0 a = new pk0();
    public final b b = new b();
    public final Map c = new HashMap();
    public final Map d = new HashMap();
    public final int e;
    public int f;

    public static final class a implements wm1 {
        public final b a;
        public int b;
        public Class c;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // defpackage.wm1
        public void a() {
            this.a.d(this);
        }

        public void b(int i, Class cls) {
            this.b = i;
            this.c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.b == aVar.b && this.c == aVar.c;
        }

        public int hashCode() {
            int i = this.b * 31;
            Class cls = this.c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.b + "array=" + this.c + '}';
        }
    }

    public static final class b extends kc {
        @Override // defpackage.kc
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        public a f(int i, Class cls) {
            a aVar = (a) c();
            aVar.b(i, cls);
            return aVar;
        }
    }

    public o61(int i) {
        this.e = i;
    }

    public synchronized void a() {
        d(0);
    }

    public final void b(int i, Class cls) {
        NavigableMap navigableMapJ = j(cls);
        Integer num = (Integer) navigableMapJ.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapJ.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapJ.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public final void c() {
        d(this.e);
    }

    public final void d(int i) {
        while (this.f > i) {
            Object objF = this.a.f();
            h8 h8VarF = f(objF);
            this.f -= h8VarF.b(objF) * h8VarF.a();
            b(h8VarF.b(objF), objF.getClass());
            if (Log.isLoggable(h8VarF.getTag(), 2)) {
                h8VarF.getTag();
                StringBuilder sb = new StringBuilder();
                sb.append("evicted: ");
                sb.append(h8VarF.b(objF));
            }
        }
    }

    public synchronized Object e(int i, Class cls) {
        Integer num;
        try {
            num = (Integer) j(cls).ceilingKey(Integer.valueOf(i));
        } catch (Throwable th) {
            throw th;
        }
        return i(m(i, num) ? this.b.f(num.intValue(), cls) : this.b.f(i, cls), cls);
    }

    public final h8 f(Object obj) {
        return g(obj.getClass());
    }

    public final h8 g(Class cls) {
        h8 ogVar = (h8) this.d.get(cls);
        if (ogVar == null) {
            if (cls.equals(int[].class)) {
                ogVar = new kt0();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                ogVar = new og();
            }
            this.d.put(cls, ogVar);
        }
        return ogVar;
    }

    public final Object h(a aVar) {
        return this.a.a(aVar);
    }

    public final Object i(a aVar, Class cls) {
        h8 h8VarG = g(cls);
        Object objH = h(aVar);
        if (objH != null) {
            this.f -= h8VarG.b(objH) * h8VarG.a();
            b(h8VarG.b(objH), cls);
        }
        if (objH != null) {
            return objH;
        }
        if (Log.isLoggable(h8VarG.getTag(), 2)) {
            h8VarG.getTag();
            StringBuilder sb = new StringBuilder();
            sb.append("Allocated ");
            sb.append(aVar.b);
            sb.append(" bytes");
        }
        return h8VarG.newArray(aVar.b);
    }

    public final NavigableMap j(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(cls, treeMap);
        return treeMap;
    }

    public final boolean k() {
        int i = this.f;
        return i == 0 || this.e / i >= 2;
    }

    public final boolean l(int i) {
        return i <= this.e / 2;
    }

    public final boolean m(int i, Integer num) {
        return num != null && (k() || num.intValue() <= i * 8);
    }

    public synchronized void n(Object obj) {
        Class<?> cls = obj.getClass();
        h8 h8VarG = g(cls);
        int iB = h8VarG.b(obj);
        int iA = h8VarG.a() * iB;
        if (l(iA)) {
            a aVarF = this.b.f(iB, cls);
            this.a.d(aVarF, obj);
            NavigableMap navigableMapJ = j(cls);
            Integer num = (Integer) navigableMapJ.get(Integer.valueOf(aVarF.b));
            Integer numValueOf = Integer.valueOf(aVarF.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapJ.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += iA;
            c();
        }
    }
}
