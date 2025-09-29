package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes2.dex */
public class rd0 {
    public ThreadPoolExecutor b;
    public int d;
    public SparseArray a = new SparseArray();
    public final String c = "Network";
    public int e = 0;

    public rd0(int i) {
        this.b = bd0.a(i, "Network");
        this.d = i;
    }

    public void a(int i) {
        d();
        synchronized (this) {
            try {
                r50 r50Var = (r50) this.a.get(i);
                if (r50Var != null) {
                    r50Var.r();
                    boolean zRemove = this.b.remove(r50Var);
                    if (fd0.a) {
                        fd0.a(this, "successful cancel %d %B", Integer.valueOf(i), Boolean.valueOf(zRemove));
                    }
                }
                this.a.remove(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized int b() {
        d();
        return this.a.size();
    }

    public void c(r50 r50Var) {
        r50Var.s();
        synchronized (this) {
            this.a.put(r50Var.k(), r50Var);
        }
        this.b.execute(r50Var);
        int i = this.e;
        if (i < 600) {
            this.e = i + 1;
        } else {
            d();
            this.e = 0;
        }
    }

    public final synchronized void d() {
        try {
            SparseArray sparseArray = new SparseArray();
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = this.a.keyAt(i);
                r50 r50Var = (r50) this.a.get(iKeyAt);
                if (r50Var.p()) {
                    sparseArray.put(iKeyAt, r50Var);
                }
            }
            this.a = sparseArray;
        } catch (Throwable th) {
            throw th;
        }
    }

    public int e(String str, int i) {
        if (str == null) {
            return 0;
        }
        int size = this.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            r50 r50Var = (r50) this.a.valueAt(i2);
            if (r50Var != null && r50Var.p() && r50Var.k() != i && str.equals(r50Var.l())) {
                return r50Var.k();
            }
        }
        return 0;
    }

    public synchronized List f() {
        ArrayList arrayList;
        d();
        arrayList = new ArrayList();
        for (int i = 0; i < this.a.size(); i++) {
            SparseArray sparseArray = this.a;
            arrayList.add(Integer.valueOf(((r50) sparseArray.get(sparseArray.keyAt(i))).k()));
        }
        return arrayList;
    }

    public boolean g(int i) {
        r50 r50Var = (r50) this.a.get(i);
        return r50Var != null && r50Var.p();
    }

    public synchronized boolean h(int i) {
        if (b() > 0) {
            fd0.i(this, "Can't change the max network thread count, because the  network thread pool isn't in IDLE, please try again after all running tasks are completed or invoking FileDownloader#pauseAll directly.", new Object[0]);
            return false;
        }
        int iB = kd0.b(i);
        if (fd0.a) {
            fd0.a(this, "change the max network thread count, from %d to %d", Integer.valueOf(this.d), Integer.valueOf(iB));
        }
        List<Runnable> listShutdownNow = this.b.shutdownNow();
        this.b = bd0.a(iB, "Network");
        if (listShutdownNow.size() > 0) {
            fd0.i(this, "recreate the network thread pool and discard %d tasks", Integer.valueOf(listShutdownNow.size()));
        }
        this.d = iB;
        return true;
    }
}
