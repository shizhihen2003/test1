package defpackage;

import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import defpackage.rv;
import defpackage.t50;
import defpackage.tv;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class r50 implements Runnable, so1 {
    public static final ThreadPoolExecutor F = bd0.c("ConnectionBlock");
    public String A;
    public long B;
    public long C;
    public long D;
    public long E;
    public final v50 a;
    public final int b;
    public final FileDownloadModel c;
    public final FileDownloadHeader d;
    public final boolean e;
    public final boolean f;
    public final zc0 g;
    public final vn0 i;
    public boolean j;
    public int m;
    public boolean n;
    public final boolean p;
    public final ArrayList q;
    public t50 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final AtomicBoolean w;
    public volatile boolean x;
    public volatile boolean y;
    public volatile Exception z;

    public static class b {
        public FileDownloadModel a;
        public FileDownloadHeader b;
        public vn0 c;
        public Integer d;
        public Integer e;
        public Boolean f;
        public Boolean g;
        public Integer h;

        public r50 a() {
            if (this.a == null || this.c == null || this.d == null || this.e == null || this.f == null || this.g == null || this.h == null) {
                throw new IllegalArgumentException();
            }
            return new r50(this.a, this.b, this.c, this.d.intValue(), this.e.intValue(), this.f.booleanValue(), this.g.booleanValue(), this.h.intValue());
        }

        public b b(Integer num) {
            this.e = num;
            return this;
        }

        public b c(Boolean bool) {
            this.f = bool;
            return this;
        }

        public b d(FileDownloadHeader fileDownloadHeader) {
            this.b = fileDownloadHeader;
            return this;
        }

        public b e(Integer num) {
            this.h = num;
            return this;
        }

        public b f(Integer num) {
            this.d = num;
            return this;
        }

        public b g(FileDownloadModel fileDownloadModel) {
            this.a = fileDownloadModel;
            return this;
        }

        public b h(vn0 vn0Var) {
            this.c = vn0Var;
            return this;
        }

        public b i(Boolean bool) {
            this.g = bool;
            return this;
        }
    }

    public class c extends Throwable {
        public c() {
        }
    }

    public class d extends Throwable {
        public d() {
        }
    }

    @Override // defpackage.so1
    public void a(t50 t50Var, long j, long j2) {
        if (this.x) {
            if (fd0.a) {
                fd0.a(this, "the task[%d] has already been paused, so pass the completed callback", Integer.valueOf(this.c.f()));
                return;
            }
            return;
        }
        int i = t50Var.i;
        if (fd0.a) {
            fd0.a(this, "the connection has been completed(%d): [%d, %d)  %d", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.c.l()));
        }
        if (!this.s) {
            synchronized (this.q) {
                this.q.remove(t50Var);
            }
        } else {
            if (j == 0 || j2 == this.c.l()) {
                return;
            }
            fd0.b(this, "the single task not completed corrected(%d, %d != %d) for task(%d)", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.c.l()), Integer.valueOf(this.c.f()));
        }
    }

    @Override // defpackage.so1
    public void b(Exception exc) {
        this.y = true;
        this.z = exc;
        if (this.x) {
            if (fd0.a) {
                fd0.a(this, "the task[%d] has already been paused, so pass the error callback", Integer.valueOf(this.c.f()));
            }
        } else {
            Iterator it = ((ArrayList) this.q.clone()).iterator();
            while (it.hasNext()) {
                t50 t50Var = (t50) it.next();
                if (t50Var != null) {
                    t50Var.a();
                }
            }
        }
    }

    @Override // defpackage.so1
    public void c(Exception exc) {
        if (this.x) {
            if (fd0.a) {
                fd0.a(this, "the task[%d] has already been paused, so pass the retry callback", Integer.valueOf(this.c.f()));
            }
        } else {
            int i = this.m;
            int i2 = i - 1;
            this.m = i2;
            if (i < 0) {
                fd0.b(this, "valid retry times is less than 0(%d) for download task(%d)", Integer.valueOf(i2), Integer.valueOf(this.c.f()));
            }
            this.a.t(exc, this.m);
        }
    }

    @Override // defpackage.so1
    public void d(long j) {
        if (this.x) {
            return;
        }
        this.a.s(j);
    }

    @Override // defpackage.so1
    public boolean e(Exception exc) {
        if (exc instanceof ed0) {
            int iB = ((ed0) exc).b();
            if (this.s && iB == 416 && !this.j) {
                td0.f(this.c.j(), this.c.k());
                this.j = true;
                return true;
            }
        }
        return this.m > 0 && !(exc instanceof cd0);
    }

    @Override // defpackage.so1
    public void f() {
        this.g.l(this.c.f(), this.c.h());
    }

    public final int g(long j) {
        if (q()) {
            return this.t ? this.c.b() : yy.i().c(this.c.f(), this.c.m(), this.c.g(), j);
        }
        return 1;
    }

    public final void h() throws d, c {
        int iF = this.c.f();
        if (this.c.q()) {
            String strJ = this.c.j();
            int iQ = td0.q(this.c.m(), strJ);
            if (dd0.d(iF, strJ, this.e, false)) {
                this.g.remove(iF);
                this.g.h(iF);
                throw new c();
            }
            FileDownloadModel fileDownloadModelO = this.g.o(iQ);
            if (fileDownloadModelO != null) {
                if (dd0.e(iF, fileDownloadModelO, this.i, false)) {
                    this.g.remove(iF);
                    this.g.h(iF);
                    throw new c();
                }
                List<sv> listN = this.g.n(iQ);
                this.g.remove(iQ);
                this.g.h(iQ);
                td0.e(this.c.j());
                if (td0.C(iQ, fileDownloadModelO)) {
                    this.c.y(fileDownloadModelO.h());
                    this.c.A(fileDownloadModelO.l());
                    this.c.t(fileDownloadModelO.c());
                    this.c.s(fileDownloadModelO.b());
                    this.g.j(this.c);
                    if (listN != null) {
                        for (sv svVar : listN) {
                            svVar.i(iF);
                            this.g.e(svVar);
                        }
                    }
                    throw new d();
                }
            }
            if (dd0.c(iF, this.c.h(), this.c.k(), strJ, this.i)) {
                this.g.remove(iF);
                this.g.h(iF);
                throw new c();
            }
        }
    }

    public final void i() {
        if (this.f && !td0.a("android.permission.ACCESS_NETWORK_STATE")) {
            throw new cd0(td0.n("Task[%d] can't start the download runnable, because this task require wifi, but user application nor current process has %s, so we can't check whether the network type connection.", Integer.valueOf(this.c.f()), "android.permission.ACCESS_NETWORK_STATE"));
        }
        if (this.f && td0.I()) {
            throw new hd0();
        }
    }

    public final void j(List list, long j) throws InterruptedException {
        int iF = this.c.f();
        String strC = this.c.c();
        String strM = this.A;
        if (strM == null) {
            strM = this.c.m();
        }
        String strK = this.c.k();
        if (fd0.a) {
            fd0.a(this, "fetch data with multiple connection(count: [%d]) for task[%d] totalLength[%d]", Integer.valueOf(list.size()), Integer.valueOf(iF), Long.valueOf(j));
        }
        boolean z = this.t;
        Iterator it = list.iterator();
        long jA = 0;
        while (it.hasNext()) {
            sv svVar = (sv) it.next();
            long jA2 = svVar.b() == -1 ? j - svVar.a() : (svVar.b() - svVar.a()) + 1;
            jA += svVar.a() - svVar.e();
            if (jA2 != 0) {
                t50 t50VarA = new t50.b().g(iF).c(Integer.valueOf(svVar.d())).b(this).i(strM).e(z ? strC : null).f(this.d).j(this.f).d(tv.b.b(svVar.e(), svVar.a(), svVar.b(), jA2)).h(strK).a();
                if (fd0.a) {
                    fd0.a(this, "enable multiple connection: %s", svVar);
                }
                if (t50VarA == null) {
                    throw new IllegalArgumentException("the download runnable must not be null!");
                }
                this.q.add(t50VarA);
            } else if (fd0.a) {
                fd0.a(this, "pass connection[%d-%d], because it has been completed", Integer.valueOf(svVar.c()), Integer.valueOf(svVar.d()));
            }
        }
        if (jA != this.c.h()) {
            fd0.i(this, "correct the sofar[%d] from connection table[%d]", Long.valueOf(this.c.h()), Long.valueOf(jA));
            this.c.y(jA);
        }
        ArrayList arrayList = new ArrayList(this.q.size());
        Iterator it2 = this.q.iterator();
        while (it2.hasNext()) {
            t50 t50Var = (t50) it2.next();
            if (this.x) {
                t50Var.c();
            } else {
                arrayList.add(Executors.callable(t50Var));
            }
        }
        if (this.x) {
            this.c.z((byte) -2);
            return;
        }
        List<Future> listInvokeAll = F.invokeAll(arrayList);
        if (fd0.a) {
            for (Future future : listInvokeAll) {
                fd0.a(this, "finish sub-task for [%d] %B %B", Integer.valueOf(iF), Boolean.valueOf(future.isDone()), Boolean.valueOf(future.isCancelled()));
            }
        }
    }

    public int k() {
        return this.c.f();
    }

    public String l() {
        return this.c.k();
    }

    public final void m(long j, String str) {
        jd0 jd0VarC = null;
        if (j != -1) {
            try {
                jd0VarC = td0.c(this.c.k());
                long length = new File(str).length();
                long j2 = j - length;
                long jU = td0.u(str);
                if (jU < j2) {
                    throw new id0(jU, j2, length);
                }
                if (!kd0.a().f) {
                    jd0VarC.a(j);
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    jd0VarC.close();
                }
                throw th;
            }
        }
        if (jd0VarC != null) {
            jd0VarC.close();
        }
    }

    public final void n(Map map, rv rvVar, yc0 yc0Var) throws ed0, d {
        int iF = this.c.f();
        int iD = yc0Var.d();
        this.u = td0.B(iD, yc0Var);
        boolean z = iD == 200 || iD == 201 || iD == 0;
        String strC = this.c.c();
        String strJ = td0.j(iF, yc0Var);
        if (iD != 412 && ((strC == null || strC.equals(strJ) || (!z && !this.u)) && (iD != 201 || !rvVar.h()))) {
            if (iD == 416) {
                if (this.c.h() <= 0) {
                    if (!this.n) {
                        this.n = true;
                    }
                }
            }
            this.A = rvVar.e();
            if (!this.u && !z) {
                throw new ed0(iD, map, yc0Var.b());
            }
            long jL = td0.l(yc0Var);
            String strK = this.c.q() ? td0.k(yc0Var, this.c.m()) : null;
            this.v = jL == -1;
            this.a.n(this.t && this.u, jL, strJ, strK);
            return;
        }
        if (this.t) {
            fd0.i(this, "there is precondition failed on this request[%d] with old etag[%s]、new etag[%s]、response code is %d", Integer.valueOf(iF), strC, strJ, Integer.valueOf(iD));
        }
        this.g.h(this.c.f());
        td0.f(this.c.j(), this.c.k());
        this.t = false;
        if (strC != null && strC.equals(strJ)) {
            fd0.i(this, "the old etag[%s] is the same to the new etag[%s], but the response status code is %d not Partial(206), so wo have to start this task from very beginning for task[%d]!", strC, strJ, Integer.valueOf(iD), Integer.valueOf(iF));
            strJ = null;
        }
        this.c.y(0L);
        this.c.A(0L);
        this.c.t(strJ);
        this.c.r();
        this.g.f(iF, this.c.c(), this.c.h(), this.c.l(), this.c.b());
        throw new d();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(java.util.List r11) {
        /*
            r10 = this;
            com.liulishuo.filedownloader.model.FileDownloadModel r0 = r10.c
            int r0 = r0.b()
            com.liulishuo.filedownloader.model.FileDownloadModel r1 = r10.c
            java.lang.String r1 = r1.k()
            com.liulishuo.filedownloader.model.FileDownloadModel r2 = r10.c
            java.lang.String r2 = r2.j()
            r3 = 0
            r4 = 1
            if (r0 <= r4) goto L18
            r5 = r4
            goto L19
        L18:
            r5 = r3
        L19:
            boolean r6 = r10.n
            r7 = 0
            if (r6 == 0) goto L21
        L1f:
            r5 = r7
            goto L58
        L21:
            if (r5 == 0) goto L28
            boolean r6 = r10.p
            if (r6 != 0) goto L28
            goto L1f
        L28:
            com.liulishuo.filedownloader.model.FileDownloadModel r6 = r10.c
            int r6 = r6.f()
            com.liulishuo.filedownloader.model.FileDownloadModel r9 = r10.c
            boolean r6 = defpackage.td0.C(r6, r9)
            if (r6 == 0) goto L1f
            boolean r6 = r10.p
            if (r6 != 0) goto L44
            java.io.File r11 = new java.io.File
            r11.<init>(r1)
            long r5 = r11.length()
            goto L58
        L44:
            if (r5 == 0) goto L52
            int r5 = r11.size()
            if (r0 == r5) goto L4d
            goto L1f
        L4d:
            long r5 = defpackage.sv.f(r11)
            goto L58
        L52:
            com.liulishuo.filedownloader.model.FileDownloadModel r11 = r10.c
            long r5 = r11.h()
        L58:
            com.liulishuo.filedownloader.model.FileDownloadModel r11 = r10.c
            r11.y(r5)
            int r11 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r11 <= 0) goto L62
            r3 = r4
        L62:
            r10.t = r3
            if (r3 != 0) goto L74
            zc0 r11 = r10.g
            com.liulishuo.filedownloader.model.FileDownloadModel r0 = r10.c
            int r0 = r0.f()
            r11.h(r0)
            defpackage.td0.f(r2, r1)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r50.o(java.util.List):void");
    }

    public boolean p() {
        return this.w.get() || this.a.l();
    }

    public final boolean q() {
        return (!this.t || this.c.b() > 1) && this.u && this.p && !this.v;
    }

    public void r() {
        this.x = true;
        t50 t50Var = this.r;
        if (t50Var != null) {
            t50Var.c();
        }
        Iterator it = ((ArrayList) this.q.clone()).iterator();
        while (it.hasNext()) {
            t50 t50Var2 = (t50) it.next();
            if (t50Var2 != null) {
                t50Var2.c();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0176, code lost:
    
        if (r8 == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0178, code lost:
    
        v(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x017c, code lost:
    
        r10.a.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0183, code lost:
    
        if (r10.t == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0185, code lost:
    
        u(r7, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0189, code lost:
    
        t(r5, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01a0, code lost:
    
        throw new java.lang.IllegalAccessException(defpackage.td0.n("invalid connection count %d, the connection count must be larger than 0", java.lang.Integer.valueOf(r7)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
    
        if (defpackage.fd0.a == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a1, code lost:
    
        defpackage.fd0.a(r10, "High concurrent cause, start runnable but already paused %d", java.lang.Integer.valueOf(r10.c.f()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b2, code lost:
    
        r10.a.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b9, code lost:
    
        if (r10.x == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00be, code lost:
    
        if (r10.y == false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c1, code lost:
    
        r10.a.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e3, code lost:
    
        if (r10.x == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e5, code lost:
    
        r10.c.z((byte) -2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ea, code lost:
    
        r10.a.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f1, code lost:
    
        if (r10.x == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f7, code lost:
    
        if (r10.y == false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fb, code lost:
    
        r10.a.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0101, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0115, code lost:
    
        r5 = r10.c.l();
        m(r5, r10.c.k());
        r7 = g(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0128, code lost:
    
        if (r7 <= 0) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x012e, code lost:
    
        if (r5 != 0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0130, code lost:
    
        r10.a.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0137, code lost:
    
        if (r10.x == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x013d, code lost:
    
        if (r10.y == false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0141, code lost:
    
        r10.a.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0148, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x014d, code lost:
    
        if (r10.x == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x014f, code lost:
    
        r10.c.z((byte) -2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0154, code lost:
    
        r10.a.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x015b, code lost:
    
        if (r10.x == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0161, code lost:
    
        if (r10.y == false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0165, code lost:
    
        r10.a.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x016c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x016f, code lost:
    
        if (r7 != 1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0171, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0173, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0174, code lost:
    
        r10.s = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ca A[Catch: all -> 0x0030, TryCatch #5 {all -> 0x0030, blocks: (B:3:0x0003, B:6:0x0012, B:8:0x001a, B:10:0x001e, B:13:0x0033, B:26:0x0090, B:28:0x0094, B:29:0x0099, B:31:0x009d, B:33:0x00a1, B:44:0x00c9, B:46:0x00e5, B:69:0x0115, B:83:0x014b, B:85:0x014f, B:99:0x0174, B:101:0x0178, B:102:0x017c, B:104:0x0185, B:105:0x0189, B:106:0x018d, B:107:0x01a0, B:120:0x01c4, B:122:0x01ca, B:123:0x01cf, B:108:0x01a1), top: B:154:0x0003, inners: #15, #14, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01cf A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r50.run():void");
    }

    public void s() {
        o(this.g.n(this.c.f()));
        this.a.r();
    }

    public final void t(long j, int i) throws InterruptedException {
        long j2 = j / i;
        int iF = this.c.f();
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (i2 < i) {
            long j4 = i2 == i + (-1) ? -1L : (j3 + j2) - 1;
            sv svVar = new sv();
            svVar.i(iF);
            svVar.j(i2);
            svVar.k(j3);
            svVar.g(j3);
            svVar.h(j4);
            arrayList.add(svVar);
            this.g.e(svVar);
            j3 += j2;
            i2++;
        }
        this.c.s(i);
        this.g.p(iF, i);
        j(arrayList, j);
    }

    public final void u(int i, List list) throws InterruptedException {
        if (i <= 1 || list.size() != i) {
            throw new IllegalArgumentException();
        }
        j(list, this.c.l());
    }

    public final void v(long j) throws SecurityException, IllegalArgumentException {
        tv tvVarC;
        if (this.u) {
            tvVarC = tv.b.c(this.c.h(), this.c.h(), j - this.c.h());
        } else {
            this.c.y(0L);
            tvVarC = tv.b.a(j);
        }
        this.r = new t50.b().g(this.c.f()).c(-1).b(this).i(this.c.m()).e(this.c.c()).f(this.d).j(this.f).d(tvVarC).h(this.c.k()).a();
        this.c.s(1);
        this.g.p(this.c.f(), 1);
        if (!this.x) {
            this.r.run();
        } else {
            this.c.z((byte) -2);
            this.r.c();
        }
    }

    public final void w() {
        yc0 yc0VarC = null;
        try {
            rv rvVarA = new rv.b().c(this.c.f()).f(this.c.m()).d(this.c.c()).e(this.d).b(this.n ? tv.b.e() : tv.b.d()).a();
            yc0VarC = rvVarA.c();
            n(rvVarA.g(), rvVarA, yc0VarC);
            if (yc0VarC != null) {
                yc0VarC.g();
            }
        } catch (Throwable th) {
            if (yc0VarC != null) {
                yc0VarC.g();
            }
            throw th;
        }
    }

    public r50(FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, vn0 vn0Var, int i, int i2, boolean z, boolean z2, int i3) {
        this.b = 5;
        this.n = false;
        this.q = new ArrayList(5);
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.w = new AtomicBoolean(true);
        this.x = false;
        this.j = false;
        this.c = fileDownloadModel;
        this.d = fileDownloadHeader;
        this.e = z;
        this.f = z2;
        this.g = yy.i().f();
        this.p = yy.i().l();
        this.i = vn0Var;
        this.m = i3;
        this.a = new v50(fileDownloadModel, i3, i, i2);
    }
}
