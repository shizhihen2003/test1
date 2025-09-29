package defpackage;

import android.util.SparseArray;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import defpackage.zc0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class le1 implements zc0 {
    public final SparseArray a = new SparseArray();
    public final SparseArray b = new SparseArray();

    public class a implements zc0.a {
        public a() {
        }

        @Override // zc0.a
        public void a(FileDownloadModel fileDownloadModel) {
        }

        @Override // zc0.a
        public void b(FileDownloadModel fileDownloadModel) {
        }

        @Override // zc0.a
        public void c(int i, FileDownloadModel fileDownloadModel) {
        }

        @Override // zc0.a
        public void f() {
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return le1.this.new b();
        }
    }

    public class b implements Iterator {
        public b() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FileDownloadModel next() {
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
        }
    }

    @Override // defpackage.zc0
    public void a(int i) {
    }

    @Override // defpackage.zc0
    public zc0.a b() {
        return new a();
    }

    @Override // defpackage.zc0
    public void c(int i, Throwable th) {
    }

    @Override // defpackage.zc0
    public void clear() {
        this.a.clear();
    }

    @Override // defpackage.zc0
    public void d(int i, long j) {
        remove(i);
    }

    @Override // defpackage.zc0
    public void e(sv svVar) {
        int iC = svVar.c();
        List arrayList = (List) this.b.get(iC);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b.put(iC, arrayList);
        }
        arrayList.add(svVar);
    }

    @Override // defpackage.zc0
    public void f(int i, String str, long j, long j2, int i2) {
    }

    @Override // defpackage.zc0
    public void g(int i, int i2, long j) {
        List<sv> list = (List) this.b.get(i);
        if (list == null) {
            return;
        }
        for (sv svVar : list) {
            if (svVar.d() == i2) {
                svVar.g(j);
                return;
            }
        }
    }

    @Override // defpackage.zc0
    public void h(int i) {
        this.b.remove(i);
    }

    @Override // defpackage.zc0
    public void i(int i) {
    }

    @Override // defpackage.zc0
    public void j(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            fd0.i(this, "update but model == null!", new Object[0]);
        } else if (o(fileDownloadModel.f()) == null) {
            r(fileDownloadModel);
        } else {
            this.a.remove(fileDownloadModel.f());
            this.a.put(fileDownloadModel.f(), fileDownloadModel);
        }
    }

    @Override // defpackage.zc0
    public void k(int i, Throwable th, long j) {
    }

    @Override // defpackage.zc0
    public void l(int i, long j) {
    }

    @Override // defpackage.zc0
    public void m(int i, long j, String str, String str2) {
    }

    @Override // defpackage.zc0
    public List n(int i) {
        ArrayList arrayList = new ArrayList();
        List list = (List) this.b.get(i);
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    @Override // defpackage.zc0
    public FileDownloadModel o(int i) {
        return (FileDownloadModel) this.a.get(i);
    }

    @Override // defpackage.zc0
    public void p(int i, int i2) {
    }

    @Override // defpackage.zc0
    public void q(int i, long j) {
    }

    public void r(FileDownloadModel fileDownloadModel) {
        this.a.put(fileDownloadModel.f(), fileDownloadModel);
    }

    @Override // defpackage.zc0
    public boolean remove(int i) {
        this.a.remove(i);
        return true;
    }
}
