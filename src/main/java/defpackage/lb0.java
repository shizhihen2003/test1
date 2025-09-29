package defpackage;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.services.FileDownloadService;
import defpackage.bn0;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class lb0 extends bn0.a implements cn0 {
    public final gd0 a;
    public final WeakReference b;

    public interface a {
        void a(lb0 lb0Var);

        void onDisconnected();
    }

    public lb0(WeakReference weakReference, gd0 gd0Var) {
        this.b = weakReference;
        this.a = gd0Var;
    }

    @Override // defpackage.cn0
    public void a() {
        nd0.a().onDisconnected();
    }

    @Override // defpackage.bn0
    public byte b(int i) {
        return this.a.f(i);
    }

    @Override // defpackage.bn0
    public void d(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        this.a.n(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    @Override // defpackage.bn0
    public boolean g(int i) {
        return this.a.k(i);
    }

    @Override // defpackage.bn0
    public void i() {
        this.a.c();
    }

    @Override // defpackage.bn0
    public boolean isIdle() {
        return this.a.j();
    }

    @Override // defpackage.bn0
    public boolean j(String str, String str2) {
        return this.a.i(str, str2);
    }

    @Override // defpackage.bn0
    public boolean k(int i) {
        return this.a.m(i);
    }

    @Override // defpackage.bn0
    public void l(an0 an0Var) {
    }

    @Override // defpackage.bn0
    public boolean m(int i) {
        return this.a.d(i);
    }

    @Override // defpackage.bn0
    public long o(int i) {
        return this.a.g(i);
    }

    @Override // defpackage.bn0
    public void p(boolean z) {
        WeakReference weakReference = this.b;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((FileDownloadService) this.b.get()).stopForeground(z);
    }

    @Override // defpackage.cn0
    public IBinder r(Intent intent) {
        return null;
    }

    @Override // defpackage.bn0
    public void s(an0 an0Var) {
    }

    @Override // defpackage.bn0
    public long t(int i) {
        return this.a.e(i);
    }

    @Override // defpackage.cn0
    public void u(Intent intent, int i, int i2) {
        nd0.a().a(this);
    }

    @Override // defpackage.bn0
    public void v(int i, Notification notification) {
        WeakReference weakReference = this.b;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((FileDownloadService) this.b.get()).startForeground(i, notification);
    }

    @Override // defpackage.bn0
    public void x() {
        this.a.l();
    }
}
