package defpackage;

import android.database.sqlite.SQLiteFullException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes2.dex */
public class v50 implements Handler.Callback {
    public final FileDownloadModel a;
    public final a c;
    public final int d;
    public final int e;
    public final int f;
    public long g;
    public Handler h;
    public HandlerThread i;
    public volatile Thread k;
    public volatile boolean j = false;
    public volatile long l = 0;
    public final AtomicLong m = new AtomicLong();
    public final AtomicBoolean n = new AtomicBoolean(false);
    public final AtomicBoolean o = new AtomicBoolean(false);
    public final AtomicBoolean p = new AtomicBoolean(true);
    public final zc0 b = yy.i().f();

    public static class a {
        public boolean a;
        public Exception b;
        public int c;

        public Exception a() {
            return this.b;
        }

        public int b() {
            return this.c;
        }

        public boolean c() {
            return this.a;
        }

        public void d(Exception exc) {
            this.b = exc;
        }

        public void e(boolean z) {
            this.a = z;
        }

        public void f(int i) {
            this.c = i;
        }
    }

    public v50(FileDownloadModel fileDownloadModel, int i, int i2, int i3) {
        this.a = fileDownloadModel;
        this.e = i2 < 5 ? 5 : i2;
        this.f = i3;
        this.c = new a();
        this.d = i;
    }

    public static long a(long j, long j2) {
        if (j2 <= 0) {
            return -1L;
        }
        if (j == -1) {
            return 1L;
        }
        long j3 = j / j2;
        if (j3 <= 0) {
            return 1L;
        }
        return j3;
    }

    public void b() {
        Handler handler = this.h;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.i.quit();
            this.k = Thread.currentThread();
            while (this.j) {
                LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(100L));
            }
            this.k = null;
        }
    }

    public final Exception c(Exception exc) {
        long length;
        String strK = this.a.k();
        if ((!this.a.o() && !kd0.a().f) || !(exc instanceof IOException) || !new File(strK).exists()) {
            return exc;
        }
        long jU = td0.u(strK);
        if (jU > 4096) {
            return exc;
        }
        File file = new File(strK);
        if (file.exists()) {
            length = file.length();
        } else {
            fd0.c(this, exc, "Exception with: free space isn't enough, and the target file not exist.", new Object[0]);
            length = 0;
        }
        return new id0(jU, 4096L, length, exc);
    }

    public final void d() {
        w();
        this.a.z((byte) -3);
        this.b.d(this.a.f(), this.a.l());
        this.b.h(this.a.f());
        v((byte) -3);
        if (kd0.a().g) {
            xc0.a(this.a);
        }
    }

    public final void e(Exception exc) {
        Exception exc2;
        Exception excC = c(exc);
        if (excC instanceof SQLiteFullException) {
            i((SQLiteFullException) excC);
            exc2 = excC;
        } else {
            try {
                this.a.z((byte) -1);
                this.a.u(exc.toString());
                this.b.k(this.a.f(), excC, this.a.h());
                exc2 = excC;
            } catch (SQLiteFullException e) {
                SQLiteFullException sQLiteFullException = e;
                i(sQLiteFullException);
                exc2 = sQLiteFullException;
            }
        }
        this.c.d(exc2);
        v((byte) -1);
    }

    public final void f() {
        this.a.z((byte) -2);
        this.b.q(this.a.f(), this.a.h());
        v((byte) -2);
    }

    public final void g() {
        if (this.a.h() == this.a.l()) {
            this.b.l(this.a.f(), this.a.h());
            return;
        }
        if (this.o.compareAndSet(true, false)) {
            if (fd0.a) {
                fd0.e(this, "handleProgress update model's status with progress", new Object[0]);
            }
            this.a.z((byte) 3);
        }
        if (this.n.compareAndSet(true, false)) {
            if (fd0.a) {
                fd0.e(this, "handleProgress notify user progress status", new Object[0]);
            }
            v((byte) 3);
        }
    }

    public final void h(Exception exc, int i) {
        Exception excC = c(exc);
        this.c.d(excC);
        this.c.f(this.d - i);
        this.a.z((byte) 5);
        this.a.u(excC.toString());
        this.b.c(this.a.f(), excC);
        v((byte) 5);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean handleMessage(android.os.Message r5) {
        /*
            r4 = this;
            r0 = 1
            r4.j = r0
            int r1 = r5.what
            r2 = 3
            r3 = 0
            if (r1 == r2) goto L19
            r2 = 5
            if (r1 == r2) goto Ld
            goto L1c
        Ld:
            java.lang.Object r1 = r5.obj     // Catch: java.lang.Throwable -> L17
            java.lang.Exception r1 = (java.lang.Exception) r1     // Catch: java.lang.Throwable -> L17
            int r5 = r5.arg1     // Catch: java.lang.Throwable -> L17
            r4.h(r1, r5)     // Catch: java.lang.Throwable -> L17
            goto L1c
        L17:
            r5 = move-exception
            goto L28
        L19:
            r4.g()     // Catch: java.lang.Throwable -> L17
        L1c:
            r4.j = r3
            java.lang.Thread r5 = r4.k
            if (r5 == 0) goto L27
            java.lang.Thread r5 = r4.k
            java.util.concurrent.locks.LockSupport.unpark(r5)
        L27:
            return r0
        L28:
            r4.j = r3
            java.lang.Thread r0 = r4.k
            if (r0 == 0) goto L33
            java.lang.Thread r0 = r4.k
            java.util.concurrent.locks.LockSupport.unpark(r0)
        L33:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v50.handleMessage(android.os.Message):boolean");
    }

    public final void i(SQLiteFullException sQLiteFullException) {
        int iF = this.a.f();
        if (fd0.a) {
            fd0.a(this, "the data of the task[%d] is dirty, because the SQLite full exception[%s], so remove it from the database directly.", Integer.valueOf(iF), sQLiteFullException.toString());
        }
        this.a.u(sQLiteFullException.toString());
        this.a.z((byte) -1);
        this.b.remove(iF);
        this.b.h(iF);
    }

    public final void j(long j) {
        if (!this.p.compareAndSet(true, false)) {
            long j2 = j - this.l;
            if (this.g == -1 || this.m.get() < this.g || j2 < this.e) {
                return;
            }
        }
        if (this.n.compareAndSet(false, true)) {
            if (fd0.a) {
                fd0.e(this, "inspectNeedCallbackToUser need callback to user", new Object[0]);
            }
            this.l = j;
            this.m.set(0L);
        }
    }

    public final boolean k() {
        if (this.a.o()) {
            FileDownloadModel fileDownloadModel = this.a;
            fileDownloadModel.A(fileDownloadModel.h());
            return false;
        }
        if (this.a.h() == this.a.l()) {
            return false;
        }
        o(new cd0(td0.n("sofar[%d] not equal total[%d]", Long.valueOf(this.a.h()), Long.valueOf(this.a.l()))));
        return true;
    }

    public boolean l() {
        HandlerThread handlerThread = this.i;
        return handlerThread != null && handlerThread.isAlive();
    }

    public void m() {
        if (k()) {
            return;
        }
        d();
    }

    public void n(boolean z, long j, String str, String str2) {
        String strC = this.a.c();
        if (strC != null && !strC.equals(str)) {
            throw new IllegalArgumentException(td0.n("callback onConnected must with precondition succeed, but the etag is changes(%s != %s)", str, strC));
        }
        this.c.e(z);
        this.a.z((byte) 2);
        this.a.A(j);
        this.a.t(str);
        this.a.v(str2);
        this.b.m(this.a.f(), j, str, str2);
        v((byte) 2);
        this.g = a(j, this.f);
        this.o.compareAndSet(false, true);
    }

    public void o(Exception exc) {
        e(exc);
    }

    public void p() {
        HandlerThread handlerThread = new HandlerThread("source-status-callback");
        this.i = handlerThread;
        handlerThread.start();
        this.h = new Handler(this.i.getLooper(), this);
    }

    public void q() {
        f();
    }

    public void r() {
        this.a.z((byte) 1);
        this.b.a(this.a.f());
        v((byte) 1);
    }

    public void s(long j) {
        this.m.addAndGet(j);
        this.a.n(j);
        j(SystemClock.elapsedRealtime());
        if (this.h == null) {
            g();
        } else if (this.n.get()) {
            x(this.h.obtainMessage(3));
        }
    }

    public void t(Exception exc, int i) {
        this.m.set(0L);
        Handler handler = this.h;
        if (handler == null) {
            h(exc, i);
        } else {
            x(handler.obtainMessage(5, i, 0, exc));
        }
    }

    public void u() {
        this.a.z((byte) 6);
        v((byte) 6);
        this.b.i(this.a.f());
    }

    public final void v(byte b) {
        if (b != -2) {
            ua1.a().b(com.liulishuo.filedownloader.message.a.d(b, this.a, this.c));
        } else if (fd0.a) {
            fd0.a(this, "High concurrent cause, Already paused and we don't need to call-back to Task in here, %d", Integer.valueOf(this.a.f()));
        }
    }

    public final void w() {
        String strK = this.a.k();
        String strJ = this.a.j();
        File file = new File(strK);
        try {
            File file2 = new File(strJ);
            if (file2.exists()) {
                long length = file2.length();
                if (!file2.delete()) {
                    throw new IOException(td0.n("Can't delete the old file([%s], [%d]), so can't replace it with the new downloaded one.", strJ, Long.valueOf(length)));
                }
                fd0.i(this, "The target file([%s], [%d]) will be replaced with the new downloaded file[%d]", strJ, Long.valueOf(length), Long.valueOf(file.length()));
            }
            boolean zRenameTo = true ^ file.renameTo(file2);
            if (zRenameTo) {
                throw new IOException(td0.n("Can't rename the  temp downloaded file(%s) to the target file(%s)", strK, strJ));
            }
            if (zRenameTo && file.exists() && !file.delete()) {
                fd0.i(this, "delete the temp file(%s) failed, on completed downloading.", strK);
            }
        } catch (Throwable th) {
            if (1 != 0 && file.exists() && !file.delete()) {
                fd0.i(this, "delete the temp file(%s) failed, on completed downloading.", strK);
            }
            throw th;
        }
    }

    public final synchronized void x(Message message) {
        if (!this.i.isAlive()) {
            if (fd0.a) {
                fd0.a(this, "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.", Integer.valueOf(message.what));
            }
            return;
        }
        try {
            this.h.sendMessage(message);
        } catch (IllegalStateException e) {
            if (this.i.isAlive()) {
                throw e;
            }
            if (fd0.a) {
                fd0.a(this, "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.", Integer.valueOf(message.what));
            }
        }
    }
}
