package defpackage;

import android.os.CancellationSignal;

/* loaded from: classes.dex */
public final class ro {
    public boolean a;
    public b b;
    public Object c;
    public boolean d;

    public static class a {
        public static void a(Object obj) {
            ((CancellationSignal) obj).cancel();
        }

        public static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    public interface b {
        void a();
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.a) {
                    return;
                }
                this.a = true;
                this.d = true;
                b bVar = this.b;
                Object obj = this.c;
                if (bVar != null) {
                    try {
                        bVar.a();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    a.a(obj);
                }
                synchronized (this) {
                    this.d = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    public final void b() throws InterruptedException {
        while (this.d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void setOnCancelListener(b bVar) {
        synchronized (this) {
            try {
                b();
                if (this.b == bVar) {
                    return;
                }
                this.b = bVar;
                if (this.a && bVar != null) {
                    bVar.a();
                }
            } finally {
            }
        }
    }
}
