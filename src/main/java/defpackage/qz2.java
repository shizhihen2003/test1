package defpackage;

import android.os.SystemClock;
import android.util.LongSparseArray;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class qz2 {
    public static volatile qz2 g;
    public static Object h = new Object();
    public Object e = new Object();
    public Object f = new Object();
    public LongSparseArray a = new LongSparseArray();
    public LongSparseArray b = new LongSparseArray();
    public LongSparseArray c = new LongSparseArray();
    public LongSparseArray d = new LongSparseArray();

    public static class a {
        public int a;
        public long b;
        public boolean c;

        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public static qz2 a() {
        if (g == null) {
            synchronized (h) {
                try {
                    if (g == null) {
                        g = new qz2();
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public static short c(LongSparseArray longSparseArray, long j) {
        synchronized (longSparseArray) {
            try {
                a aVar = (a) longSparseArray.get(j);
                if (aVar == null) {
                    return (short) 0;
                }
                short sMax = (short) Math.max(1L, Math.min(32767L, (f() - aVar.b) / 1000));
                if (!aVar.c) {
                    sMax = (short) (-sMax);
                }
                return sMax;
            } finally {
            }
        }
    }

    public static void e(List list, LongSparseArray longSparseArray, LongSparseArray longSparseArray2) {
        long jF = f();
        byte b = 0;
        if (longSparseArray.size() == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                pz2 pz2Var = (pz2) it.next();
                a aVar = new a(b);
                aVar.a = pz2Var.b();
                aVar.b = jF;
                aVar.c = false;
                longSparseArray2.put(pz2Var.a(), aVar);
            }
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            pz2 pz2Var2 = (pz2) it2.next();
            long jA = pz2Var2.a();
            a aVar2 = (a) longSparseArray.get(jA);
            if (aVar2 == null) {
                aVar2 = new a(b);
                aVar2.a = pz2Var2.b();
                aVar2.b = jF;
                aVar2.c = true;
            } else if (aVar2.a != pz2Var2.b()) {
                aVar2.a = pz2Var2.b();
                aVar2.b = jF;
                aVar2.c = true;
            }
            longSparseArray2.put(jA, aVar2);
        }
    }

    public static long f() {
        return SystemClock.elapsedRealtime();
    }

    public final short b(long j) {
        return c(this.a, j);
    }

    public final void d(List list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.e) {
            e(list, this.a, this.b);
            LongSparseArray longSparseArray = this.a;
            this.a = this.b;
            this.b = longSparseArray;
            longSparseArray.clear();
        }
    }

    public final short g(long j) {
        return c(this.c, j);
    }

    public final void h(List list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.f) {
            e(list, this.c, this.d);
            LongSparseArray longSparseArray = this.c;
            this.c = this.d;
            this.d = longSparseArray;
            longSparseArray.clear();
        }
    }
}
