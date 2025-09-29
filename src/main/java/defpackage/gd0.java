package defpackage;

import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class gd0 implements vn0 {
    public final zc0 a;
    public final rd0 b;

    public gd0() {
        yy yyVarI = yy.i();
        this.a = yyVarI.f();
        this.b = new rd0(yyVarI.j());
    }

    @Override // defpackage.vn0
    public boolean a(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            return false;
        }
        boolean zG = this.b.g(fileDownloadModel.f());
        if (qd0.a(fileDownloadModel.i())) {
            if (!zG) {
                return false;
            }
        } else if (!zG) {
            fd0.b(this, "%d status is[%s](not finish) & but not in the pool", Integer.valueOf(fileDownloadModel.f()), Byte.valueOf(fileDownloadModel.i()));
            return false;
        }
        return true;
    }

    @Override // defpackage.vn0
    public int b(String str, int i) {
        return this.b.e(str, i);
    }

    public void c() {
        this.a.clear();
    }

    public boolean d(int i) {
        if (i == 0) {
            fd0.i(this, "The task[%d] id is invalid, can't clear it.", Integer.valueOf(i));
            return false;
        }
        if (h(i)) {
            fd0.i(this, "The task[%d] is downloading, can't clear it.", Integer.valueOf(i));
            return false;
        }
        this.a.remove(i);
        this.a.h(i);
        return true;
    }

    public long e(int i) {
        FileDownloadModel fileDownloadModelO = this.a.o(i);
        if (fileDownloadModelO == null) {
            return 0L;
        }
        int iB = fileDownloadModelO.b();
        if (iB <= 1) {
            return fileDownloadModelO.h();
        }
        List listN = this.a.n(i);
        if (listN == null || listN.size() != iB) {
            return 0L;
        }
        return sv.f(listN);
    }

    public byte f(int i) {
        FileDownloadModel fileDownloadModelO = this.a.o(i);
        if (fileDownloadModelO == null) {
            return (byte) 0;
        }
        return fileDownloadModelO.i();
    }

    public long g(int i) {
        FileDownloadModel fileDownloadModelO = this.a.o(i);
        if (fileDownloadModelO == null) {
            return 0L;
        }
        return fileDownloadModelO.l();
    }

    public boolean h(int i) {
        return a(this.a.o(i));
    }

    public boolean i(String str, String str2) {
        return h(td0.q(str, str2));
    }

    public boolean j() {
        return this.b.b() <= 0;
    }

    public boolean k(int i) {
        if (fd0.a) {
            fd0.a(this, "request pause the task %d", Integer.valueOf(i));
        }
        FileDownloadModel fileDownloadModelO = this.a.o(i);
        if (fileDownloadModelO == null) {
            return false;
        }
        fileDownloadModelO.z((byte) -2);
        this.b.a(i);
        return true;
    }

    public void l() {
        List listF = this.b.f();
        if (fd0.a) {
            fd0.a(this, "pause all tasks %d", Integer.valueOf(listF.size()));
        }
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            k(((Integer) it.next()).intValue());
        }
    }

    public synchronized boolean m(int i) {
        return this.b.h(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0188 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:4:0x0009, B:6:0x0010, B:9:0x0026, B:12:0x0035, B:14:0x0045, B:16:0x004f, B:18:0x0053, B:19:0x0066, B:23:0x0073, B:25:0x0079, B:27:0x007d, B:31:0x008e, B:34:0x009b, B:36:0x00a1, B:38:0x00a5, B:43:0x00b8, B:46:0x00c1, B:49:0x00cc, B:51:0x00da, B:53:0x00de, B:55:0x00ef, B:59:0x00fd, B:61:0x0104, B:63:0x010b, B:65:0x0111, B:67:0x0118, B:69:0x011e, B:71:0x0124, B:73:0x013e, B:74:0x0142, B:76:0x0148, B:85:0x0188, B:86:0x018d, B:78:0x0159, B:80:0x0163, B:82:0x0169, B:83:0x016e, B:48:0x00c7, B:33:0x0096), top: B:91:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void n(java.lang.String r19, java.lang.String r20, boolean r21, int r22, int r23, int r24, boolean r25, com.liulishuo.filedownloader.model.FileDownloadHeader r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd0.n(java.lang.String, java.lang.String, boolean, int, int, int, boolean, com.liulishuo.filedownloader.model.FileDownloadHeader, boolean):void");
    }
}
