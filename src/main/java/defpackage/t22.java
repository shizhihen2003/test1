package defpackage;

import android.util.SparseArray;
import androidx.camera.core.j;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.nh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class t22 implements pq0 {
    public final List e;
    public String f;
    public final Object a = new Object();
    public final SparseArray b = new SparseArray();
    public final SparseArray c = new SparseArray();
    public final List d = new ArrayList();
    public boolean g = false;

    public class a implements nh.c {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // nh.c
        public Object a(nh.a aVar) {
            synchronized (t22.this.a) {
                t22.this.b.put(this.a, aVar);
            }
            return "getImageProxy(id: " + this.a + ")";
        }
    }

    public t22(List list, String str) {
        this.e = list;
        this.f = str;
        f();
    }

    @Override // defpackage.pq0
    public ListenableFuture a(int i) {
        ListenableFuture listenableFuture;
        synchronized (this.a) {
            try {
                if (this.g) {
                    throw new IllegalStateException("ImageProxyBundle already closed.");
                }
                listenableFuture = (ListenableFuture) this.c.get(i);
                if (listenableFuture == null) {
                    throw new IllegalArgumentException("ImageProxyBundle does not contain this id: " + i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listenableFuture;
    }

    @Override // defpackage.pq0
    public List b() {
        return Collections.unmodifiableList(this.e);
    }

    public void c(j jVar) {
        synchronized (this.a) {
            try {
                if (this.g) {
                    return;
                }
                Integer num = (Integer) jVar.getImageInfo().b().c(this.f);
                if (num == null) {
                    throw new IllegalArgumentException("CaptureId is null.");
                }
                nh.a aVar = (nh.a) this.b.get(num.intValue());
                if (aVar != null) {
                    this.d.add(jVar);
                    aVar.c(jVar);
                } else {
                    throw new IllegalArgumentException("ImageProxyBundle does not contain this id: " + num);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d() {
        synchronized (this.a) {
            try {
                if (this.g) {
                    return;
                }
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((j) it.next()).close();
                }
                this.d.clear();
                this.c.clear();
                this.b.clear();
                this.g = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.a) {
            try {
                if (this.g) {
                    return;
                }
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((j) it.next()).close();
                }
                this.d.clear();
                this.c.clear();
                this.b.clear();
                f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        synchronized (this.a) {
            try {
                Iterator it = this.e.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next()).intValue();
                    this.c.put(iIntValue, nh.a(new a(iIntValue)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
