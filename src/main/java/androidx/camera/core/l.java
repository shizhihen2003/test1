package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.camera.core.e;
import defpackage.b41;
import defpackage.bq0;
import defpackage.j4;
import defpackage.ok;
import defpackage.rn1;
import defpackage.rq0;
import defpackage.s22;
import defpackage.vk;
import defpackage.wk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class l implements rq0, e.a {
    public final Object a;
    public ok b;
    public int c;
    public rq0.a d;
    public boolean e;
    public final rq0 f;
    public rq0.a g;
    public Executor h;
    public final LongSparseArray i;
    public final LongSparseArray j;
    public int k;
    public final List l;
    public final List m;

    public class a extends ok {
        public a() {
        }

        @Override // defpackage.ok
        public void b(vk vkVar) {
            super.b(vkVar);
            l.this.s(vkVar);
        }
    }

    public l(int i, int i2, int i3, int i4) {
        this(k(i, i2, i3, i4));
    }

    public static rq0 k(int i, int i2, int i3, int i4) {
        return new j4(ImageReader.newInstance(i, i2, i3, i4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enqueueImageProxy$1(rq0.a aVar) {
        aVar.a(this);
    }

    @Override // defpackage.rq0
    public Surface a() {
        Surface surfaceA;
        synchronized (this.a) {
            surfaceA = this.f.a();
        }
        return surfaceA;
    }

    @Override // androidx.camera.core.e.a
    public void b(j jVar) {
        synchronized (this.a) {
            l(jVar);
        }
    }

    @Override // defpackage.rq0
    public j c() {
        synchronized (this.a) {
            try {
                if (this.l.isEmpty()) {
                    return null;
                }
                if (this.k >= this.l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.l.size() - 1; i++) {
                    if (!this.m.contains(this.l.get(i))) {
                        arrayList.add((j) this.l.get(i));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((j) it.next()).close();
                }
                int size = this.l.size();
                List list = this.l;
                this.k = size;
                j jVar = (j) list.get(size - 1);
                this.m.add(jVar);
                return jVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rq0
    public void close() {
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                Iterator it = new ArrayList(this.l).iterator();
                while (it.hasNext()) {
                    ((j) it.next()).close();
                }
                this.l.clear();
                this.f.close();
                this.e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rq0
    public int d() {
        int iD;
        synchronized (this.a) {
            iD = this.f.d();
        }
        return iD;
    }

    @Override // defpackage.rq0
    public void e() {
        synchronized (this.a) {
            this.f.e();
            this.g = null;
            this.h = null;
            this.c = 0;
        }
    }

    @Override // defpackage.rq0
    public void f(rq0.a aVar, Executor executor) {
        synchronized (this.a) {
            this.g = (rq0.a) rn1.g(aVar);
            this.h = (Executor) rn1.g(executor);
            this.f.f(this.d, executor);
        }
    }

    @Override // defpackage.rq0
    public int g() {
        int iG;
        synchronized (this.a) {
            iG = this.f.g();
        }
        return iG;
    }

    @Override // defpackage.rq0
    public int getHeight() {
        int height;
        synchronized (this.a) {
            height = this.f.getHeight();
        }
        return height;
    }

    @Override // defpackage.rq0
    public int getWidth() {
        int width;
        synchronized (this.a) {
            width = this.f.getWidth();
        }
        return width;
    }

    @Override // defpackage.rq0
    public j h() {
        synchronized (this.a) {
            try {
                if (this.l.isEmpty()) {
                    return null;
                }
                if (this.k >= this.l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                List list = this.l;
                int i = this.k;
                this.k = i + 1;
                j jVar = (j) list.get(i);
                this.m.add(jVar);
                return jVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(j jVar) {
        synchronized (this.a) {
            try {
                int iIndexOf = this.l.indexOf(jVar);
                if (iIndexOf >= 0) {
                    this.l.remove(iIndexOf);
                    int i = this.k;
                    if (iIndexOf <= i) {
                        this.k = i - 1;
                    }
                }
                this.m.remove(jVar);
                if (this.c > 0) {
                    o(this.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(s22 s22Var) {
        final rq0.a aVar;
        Executor executor;
        synchronized (this.a) {
            try {
                if (this.l.size() < g()) {
                    s22Var.addOnImageCloseListener(this);
                    this.l.add(s22Var);
                    aVar = this.g;
                    executor = this.h;
                } else {
                    b41.a("TAG", "Maximum image number reached.");
                    s22Var.close();
                    aVar = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new Runnable() { // from class: ya1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$enqueueImageProxy$1(aVar);
                    }
                });
            } else {
                aVar.a(this);
            }
        }
    }

    public ok n() {
        return this.b;
    }

    public void o(rq0 rq0Var) {
        j jVarH;
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                int size = this.j.size() + this.l.size();
                if (size >= rq0Var.g()) {
                    b41.a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        jVarH = rq0Var.h();
                        if (jVarH != null) {
                            this.c--;
                            size++;
                            this.j.put(jVarH.getImageInfo().getTimestamp(), jVarH);
                            q();
                        }
                    } catch (IllegalStateException e) {
                        b41.b("MetadataImageReader", "Failed to acquire next image.", e);
                        jVarH = null;
                    }
                    if (jVarH == null || this.c <= 0) {
                        break;
                    }
                } while (size < rq0Var.g());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void p(rq0 rq0Var) {
        synchronized (this.a) {
            this.c++;
        }
        o(rq0Var);
    }

    public final void q() {
        synchronized (this.a) {
            try {
                for (int size = this.i.size() - 1; size >= 0; size--) {
                    bq0 bq0Var = (bq0) this.i.valueAt(size);
                    long timestamp = bq0Var.getTimestamp();
                    j jVar = (j) this.j.get(timestamp);
                    if (jVar != null) {
                        this.j.remove(timestamp);
                        this.i.removeAt(size);
                        m(new s22(jVar, bq0Var));
                    }
                }
                r();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r() {
        synchronized (this.a) {
            try {
                if (this.j.size() != 0 && this.i.size() != 0) {
                    Long lValueOf = Long.valueOf(this.j.keyAt(0));
                    Long lValueOf2 = Long.valueOf(this.i.keyAt(0));
                    rn1.a(!lValueOf2.equals(lValueOf));
                    if (lValueOf2.longValue() > lValueOf.longValue()) {
                        for (int size = this.j.size() - 1; size >= 0; size--) {
                            if (this.j.keyAt(size) < lValueOf2.longValue()) {
                                ((j) this.j.valueAt(size)).close();
                                this.j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.i.size() - 1; size2 >= 0; size2--) {
                            if (this.i.keyAt(size2) < lValueOf.longValue()) {
                                this.i.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    public void s(vk vkVar) {
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                this.i.put(vkVar.getTimestamp(), new wk(vkVar));
                q();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public l(rq0 rq0Var) {
        this.a = new Object();
        this.b = new a();
        this.c = 0;
        this.d = new rq0.a() { // from class: za1
            @Override // rq0.a
            public final void a(rq0 rq0Var2) {
                this.a.p(rq0Var2);
            }
        };
        this.e = false;
        this.i = new LongSparseArray();
        this.j = new LongSparseArray();
        this.m = new ArrayList();
        this.f = rq0Var;
        this.k = 0;
        this.l = new ArrayList(g());
    }
}
