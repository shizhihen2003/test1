package defpackage;

/* loaded from: classes.dex */
public final class ft2 {
    public Thread[] a = new Thread[4];

    public ft2(Runnable runnable, Runnable runnable2) {
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                this.a[0] = new Thread(runnable);
            } else {
                this.a[i] = new Thread(runnable2);
            }
        }
    }

    public final void a() {
        try {
            for (Thread thread : this.a) {
                thread.setDaemon(true);
                thread.start();
            }
        } catch (Throwable th) {
            ut2.j(th, "ThreadPool", "start");
        }
    }

    public final void b() {
        Thread[] threadArr = this.a;
        if (threadArr == null) {
            return;
        }
        int length = threadArr.length;
        for (int i = 0; i < length; i++) {
            this.a[i].interrupt();
            this.a[i] = null;
        }
        this.a = null;
    }
}
