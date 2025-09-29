package defpackage;

import android.database.SQLException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import defpackage.zc0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes2.dex */
public class jw1 implements zc0 {
    public Handler c;
    public volatile Thread g;
    public final List e = new ArrayList();
    public AtomicInteger f = new AtomicInteger();
    public final le1 a = new le1();
    public final h62 b = new h62();
    public final long d = kd0.a().b;

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                if (jw1.this.g != null) {
                    LockSupport.unpark(jw1.this.g);
                    jw1.this.g = null;
                }
                return false;
            }
            try {
                jw1.this.f.set(i);
                jw1.this.y(i);
                jw1.this.e.add(Integer.valueOf(i));
                return false;
            } finally {
                jw1.this.f.set(0);
                if (jw1.this.g != null) {
                    LockSupport.unpark(jw1.this.g);
                    jw1.this.g = null;
                }
            }
        }
    }

    public jw1() {
        HandlerThread handlerThread = new HandlerThread(td0.A("RemitHandoverToDB"));
        handlerThread.start();
        this.c = new Handler(handlerThread.getLooper(), new a());
    }

    @Override // defpackage.zc0
    public void a(int i) {
        this.a.a(i);
        if (x(i)) {
            return;
        }
        this.b.a(i);
    }

    @Override // defpackage.zc0
    public zc0.a b() {
        h62 h62Var = this.b;
        le1 le1Var = this.a;
        return h62Var.v(le1Var.a, le1Var.b);
    }

    @Override // defpackage.zc0
    public void c(int i, Throwable th) {
        this.a.c(i, th);
        if (x(i)) {
            return;
        }
        this.b.c(i, th);
    }

    @Override // defpackage.zc0
    public void clear() {
        this.a.clear();
        this.b.clear();
    }

    @Override // defpackage.zc0
    public void d(int i, long j) {
        this.a.d(i, j);
        if (x(i)) {
            this.c.removeMessages(i);
            if (this.f.get() == i) {
                this.g = Thread.currentThread();
                this.c.sendEmptyMessage(0);
                LockSupport.park();
                this.b.d(i, j);
            }
        } else {
            this.b.d(i, j);
        }
        this.e.remove(Integer.valueOf(i));
    }

    @Override // defpackage.zc0
    public void e(sv svVar) {
        this.a.e(svVar);
        if (x(svVar.c())) {
            return;
        }
        this.b.e(svVar);
    }

    @Override // defpackage.zc0
    public void f(int i, String str, long j, long j2, int i2) {
        this.a.f(i, str, j, j2, i2);
        if (x(i)) {
            return;
        }
        this.b.f(i, str, j, j2, i2);
    }

    @Override // defpackage.zc0
    public void g(int i, int i2, long j) {
        this.a.g(i, i2, j);
        if (x(i)) {
            return;
        }
        this.b.g(i, i2, j);
    }

    @Override // defpackage.zc0
    public void h(int i) throws SQLException {
        this.a.h(i);
        if (x(i)) {
            return;
        }
        this.b.h(i);
    }

    @Override // defpackage.zc0
    public void i(int i) {
        this.c.sendEmptyMessageDelayed(i, this.d);
    }

    @Override // defpackage.zc0
    public void j(FileDownloadModel fileDownloadModel) {
        this.a.j(fileDownloadModel);
        if (x(fileDownloadModel.f())) {
            return;
        }
        this.b.j(fileDownloadModel);
    }

    @Override // defpackage.zc0
    public void k(int i, Throwable th, long j) throws SQLException {
        this.a.k(i, th, j);
        if (x(i)) {
            w(i);
        }
        this.b.k(i, th, j);
        this.e.remove(Integer.valueOf(i));
    }

    @Override // defpackage.zc0
    public void l(int i, long j) {
        this.a.l(i, j);
        if (x(i)) {
            return;
        }
        this.b.l(i, j);
    }

    @Override // defpackage.zc0
    public void m(int i, long j, String str, String str2) {
        this.a.m(i, j, str, str2);
        if (x(i)) {
            return;
        }
        this.b.m(i, j, str, str2);
    }

    @Override // defpackage.zc0
    public List n(int i) {
        return this.a.n(i);
    }

    @Override // defpackage.zc0
    public FileDownloadModel o(int i) {
        return this.a.o(i);
    }

    @Override // defpackage.zc0
    public void p(int i, int i2) {
        this.a.p(i, i2);
        if (x(i)) {
            return;
        }
        this.b.p(i, i2);
    }

    @Override // defpackage.zc0
    public void q(int i, long j) throws SQLException {
        this.a.q(i, j);
        if (x(i)) {
            w(i);
        }
        this.b.q(i, j);
        this.e.remove(Integer.valueOf(i));
    }

    @Override // defpackage.zc0
    public boolean remove(int i) {
        this.b.remove(i);
        return this.a.remove(i);
    }

    public final void w(int i) throws SQLException {
        this.c.removeMessages(i);
        if (this.f.get() != i) {
            y(i);
            return;
        }
        this.g = Thread.currentThread();
        this.c.sendEmptyMessage(0);
        LockSupport.park();
    }

    public final boolean x(int i) {
        return !this.e.contains(Integer.valueOf(i));
    }

    public final void y(int i) throws SQLException {
        if (fd0.a) {
            fd0.a(this, "sync cache to db %d", Integer.valueOf(i));
        }
        this.b.j(this.a.o(i));
        List listN = this.a.n(i);
        this.b.h(i);
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            this.b.e((sv) it.next());
        }
    }
}
