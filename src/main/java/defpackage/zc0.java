package defpackage;

import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.List;

/* loaded from: classes2.dex */
public interface zc0 {

    public interface a extends Iterable {
        void a(FileDownloadModel fileDownloadModel);

        void b(FileDownloadModel fileDownloadModel);

        void c(int i, FileDownloadModel fileDownloadModel);

        void f();
    }

    void a(int i);

    a b();

    void c(int i, Throwable th);

    void clear();

    void d(int i, long j);

    void e(sv svVar);

    void f(int i, String str, long j, long j2, int i2);

    void g(int i, int i2, long j);

    void h(int i);

    void i(int i);

    void j(FileDownloadModel fileDownloadModel);

    void k(int i, Throwable th, long j);

    void l(int i, long j);

    void m(int i, long j, String str, String str2);

    List n(int i);

    FileDownloadModel o(int i);

    void p(int i, int i2);

    void q(int i, long j);

    boolean remove(int i);
}
