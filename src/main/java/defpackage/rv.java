package defpackage;

import android.text.TextUtils;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import defpackage.tv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class rv {
    public final int a;
    public final String b;
    public final FileDownloadHeader c;
    public tv d;
    public String e;
    public Map f;
    public List g;

    public static class b {
        public Integer a;
        public String b;
        public String c;
        public FileDownloadHeader d;
        public tv e;

        public rv a() {
            tv tvVar;
            Integer num = this.a;
            if (num == null || (tvVar = this.e) == null || this.b == null) {
                throw new IllegalArgumentException();
            }
            return new rv(tvVar, num.intValue(), this.b, this.c, this.d);
        }

        public b b(tv tvVar) {
            this.e = tvVar;
            return this;
        }

        public b c(int i) {
            this.a = Integer.valueOf(i);
            return this;
        }

        public b d(String str) {
            this.c = str;
            return this;
        }

        public b e(FileDownloadHeader fileDownloadHeader) {
            this.d = fileDownloadHeader;
            return this;
        }

        public b f(String str) {
            this.b = str;
            return this;
        }
    }

    public final void a(yc0 yc0Var) {
        if (yc0Var.c(this.e, this.d.a)) {
            return;
        }
        if (!TextUtils.isEmpty(this.e)) {
            yc0Var.e("If-Match", this.e);
        }
        this.d.a(yc0Var);
    }

    public final void b(yc0 yc0Var) {
        HashMap mapB;
        FileDownloadHeader fileDownloadHeader = this.c;
        if (fileDownloadHeader == null || (mapB = fileDownloadHeader.b()) == null) {
            return;
        }
        if (fd0.a) {
            fd0.h(this, "%d add outside header: %s", Integer.valueOf(this.a), mapB);
        }
        for (Map.Entry entry : mapB.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    yc0Var.e(str, (String) it.next());
                }
            }
        }
    }

    public yc0 c() {
        yc0 yc0VarA = yy.i().a(this.b);
        b(yc0VarA);
        a(yc0VarA);
        d(yc0VarA);
        this.f = yc0VarA.i();
        if (fd0.a) {
            fd0.a(this, "<---- %s request header %s", Integer.valueOf(this.a), this.f);
        }
        yc0VarA.execute();
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        yc0 yc0VarC = pv1.c(this.f, yc0VarA, arrayList);
        if (fd0.a) {
            fd0.a(this, "----> %s response header %s", Integer.valueOf(this.a), yc0VarC.b());
        }
        return yc0VarC;
    }

    public final void d(yc0 yc0Var) {
        FileDownloadHeader fileDownloadHeader = this.c;
        if (fileDownloadHeader == null || fileDownloadHeader.b().get("User-Agent") == null) {
            yc0Var.e("User-Agent", td0.d());
        }
    }

    public String e() {
        List list = this.g;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (String) this.g.get(r0.size() - 1);
    }

    public tv f() {
        return this.d;
    }

    public Map g() {
        return this.f;
    }

    public boolean h() {
        return this.d.b > 0;
    }

    public void i(long j) {
        tv tvVar = this.d;
        long j2 = tvVar.b;
        if (j == j2) {
            fd0.i(this, "no data download, no need to update", new Object[0]);
            return;
        }
        tv tvVarB = tv.b.b(tvVar.a, j, tvVar.c, tvVar.d - (j - j2));
        this.d = tvVarB;
        if (fd0.a) {
            fd0.e(this, "after update profile:%s", tvVarB);
        }
    }

    public rv(tv tvVar, int i, String str, String str2, FileDownloadHeader fileDownloadHeader) {
        this.a = i;
        this.b = str;
        this.e = str2;
        this.c = fileDownloadHeader;
        this.d = tvVar;
    }
}
