package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class n61 implements r8 {
    public final ok0 a = new ok0();
    public final b b = new b();
    public final Map c = new HashMap();
    public final Map d = new HashMap();
    public final int e;
    public int f;

    public static final class a implements xm1 {
        public final b a;
        public int b;
        public Class c;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // defpackage.xm1
        public void a() {
            this.a.c(this);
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

    public static final class b extends lc {
        @Override // defpackage.lc
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        public a e(int i, Class cls) {
            a aVar = (a) b();
            aVar.b(i, cls);
            return aVar;
        }
    }

    public n61(int i) {
        this.e = i;
    }

    @Override // defpackage.r8
    public synchronized void a(int i) {
        try {
            if (i >= 40) {
                b();
            } else if (i >= 20 || i == 15) {
                g(this.e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.r8
    public synchronized void b() {
        g(0);
    }

    @Override // defpackage.r8
    public synchronized Object c(int i, Class cls) {
        return k(this.b.e(i, cls), cls);
    }

    @Override // defpackage.r8
    public synchronized Object d(int i, Class cls) {
        Integer num;
        try {
            num = (Integer) l(cls).ceilingKey(Integer.valueOf(i));
        } catch (Throwable th) {
            throw th;
        }
        return k(o(i, num) ? this.b.e(num.intValue(), cls) : this.b.e(i, cls), cls);
    }

    public final void e(int i, Class cls) {
        NavigableMap navigableMapL = l(cls);
        Integer num = (Integer) navigableMapL.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapL.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapL.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public final void f() {
        g(this.e);
    }

    public final void g(int i) {
        while (this.f > i) {
            Object objF = this.a.f();
            qn1.d(objF);
            i8 i8VarH = h(objF);
            this.f -= i8VarH.b(objF) * i8VarH.a();
            e(i8VarH.b(objF), objF.getClass());
            if (Log.isLoggable(i8VarH.getTag(), 2)) {
                i8VarH.getTag();
                StringBuilder sb = new StringBuilder();
                sb.append("evicted: ");
                sb.append(i8VarH.b(objF));
            }
        }
    }

    public final i8 h(Object obj) {
        return i(obj.getClass());
    }

    public final i8 i(Class cls) {
        i8 pgVar = (i8) this.d.get(cls);
        if (pgVar == null) {
            if (cls.equals(int[].class)) {
                pgVar = new lt0();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                pgVar = new pg();
            }
            this.d.put(cls, pgVar);
        }
        return pgVar;
    }

    public final Object j(a aVar) {
        return this.a.a(aVar);
    }

    public final Object k(a aVar, Class cls) {
        i8 i8VarI = i(cls);
        Object objJ = j(aVar);
        if (objJ != null) {
            this.f -= i8VarI.b(objJ) * i8VarI.a();
            e(i8VarI.b(objJ), cls);
        }
        if (objJ != null) {
            return objJ;
        }
        if (Log.isLoggable(i8VarI.getTag(), 2)) {
            i8VarI.getTag();
            StringBuilder sb = new StringBuilder();
            sb.append("Allocated ");
            sb.append(aVar.b);
            sb.append(" bytes");
        }
        return i8VarI.newArray(aVar.b);
    }

    public final NavigableMap l(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(cls, treeMap);
        return treeMap;
    }

    public final boolean m() {
        int i = this.f;
        return i == 0 || this.e / i >= 2;
    }

    public final boolean n(int i) {
        return i <= this.e / 2;
    }

    public final boolean o(int i, Integer num) {
        return num != null && (m() || num.intValue() <= i * 8);
    }

    @Override // defpackage.r8
    public synchronized void put(Object obj) {
        Class<?> cls = obj.getClass();
        i8 i8VarI = i(cls);
        int iB = i8VarI.b(obj);
        int iA = i8VarI.a() * iB;
        if (n(iA)) {
            a aVarE = this.b.e(iB, cls);
            this.a.d(aVarE, obj);
            NavigableMap navigableMapL = l(cls);
            Integer num = (Integer) navigableMapL.get(Integer.valueOf(aVarE.b));
            Integer numValueOf = Integer.valueOf(aVarE.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapL.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += iA;
            f();
        }
    }
}
