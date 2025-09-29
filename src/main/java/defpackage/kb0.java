package defpackage;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.services.FileDownloadService;
import defpackage.bn0;
import defpackage.ua1;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class kb0 extends bn0.a implements ua1.b, cn0 {
    public final RemoteCallbackList a = new RemoteCallbackList();
    public final gd0 b;
    public final WeakReference c;

    public kb0(WeakReference weakReference, gd0 gd0Var) {
        this.c = weakReference;
        this.b = gd0Var;
        ua1.a().c(this);
    }

    @Override // defpackage.cn0
    public void a() {
        ua1.a().c(null);
    }

    @Override // defpackage.bn0
    public byte b(int i) {
        return this.b.f(i);
    }

    @Override // ua1.b
    public void c(MessageSnapshot messageSnapshot) {
        z(messageSnapshot);
    }

    @Override // defpackage.bn0
    public void d(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        this.b.n(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    @Override // defpackage.bn0
    public boolean g(int i) {
        return this.b.k(i);
    }

    @Override // defpackage.bn0
    public void i() {
        this.b.c();
    }

    @Override // defpackage.bn0
    public boolean isIdle() {
        return this.b.j();
    }

    @Override // defpackage.bn0
    public boolean j(String str, String str2) {
        return this.b.i(str, str2);
    }

    @Override // defpackage.bn0
    public boolean k(int i) {
        return this.b.m(i);
    }

    @Override // defpackage.bn0
    public void l(an0 an0Var) {
        this.a.unregister(an0Var);
    }

    @Override // defpackage.bn0
    public boolean m(int i) {
        return this.b.d(i);
    }

    @Override // defpackage.bn0
    public long o(int i) {
        return this.b.g(i);
    }

    @Override // defpackage.bn0
    public void p(boolean z) {
        WeakReference weakReference = this.c;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((FileDownloadService) this.c.get()).stopForeground(z);
    }

    @Override // defpackage.cn0
    public IBinder r(Intent intent) {
        return this;
    }

    @Override // defpackage.bn0
    public void s(an0 an0Var) {
        this.a.register(an0Var);
    }

    @Override // defpackage.bn0
    public long t(int i) {
        return this.b.e(i);
    }

    @Override // defpackage.cn0
    public void u(Intent intent, int i, int i2) {
    }

    @Override // defpackage.bn0
    public void v(int i, Notification notification) {
        WeakReference weakReference = this.c;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((FileDownloadService) this.c.get()).startForeground(i, notification);
    }

    @Override // defpackage.bn0
    public void x() {
        this.b.l();
    }

    public final synchronized int z(MessageSnapshot messageSnapshot) {
        int iBeginBroadcast;
        RemoteCallbackList remoteCallbackList;
        try {
            iBeginBroadcast = this.a.beginBroadcast();
            for (int i = 0; i < iBeginBroadcast; i++) {
                try {
                    try {
                        ((an0) this.a.getBroadcastItem(i)).q(messageSnapshot);
                    } catch (RemoteException e) {
                        fd0.c(this, e, "callback error", new Object[0]);
                        remoteCallbackList = this.a;
                    }
                } catch (Throwable th) {
                    this.a.finishBroadcast();
                    throw th;
                }
            }
            remoteCallbackList = this.a;
            remoteCallbackList.finishBroadcast();
        } catch (Throwable th2) {
            throw th2;
        }
        return iBeginBroadcast;
    }
}
