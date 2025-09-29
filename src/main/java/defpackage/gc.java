package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import defpackage.u50;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class gc implements dn0, ServiceConnection {
    public volatile IInterface b;
    public final Class c;
    public final HashMap d = new HashMap();
    public final List e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final Binder a = b();

    public gc(Class cls) {
        this.c = cls;
    }

    public abstract IInterface a(IBinder iBinder);

    public abstract Binder b();

    public abstract void c(IInterface iInterface, Binder binder);

    public final void d(boolean z) {
        if (!z && this.b != null) {
            try {
                e(this.b, this.a);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        if (fd0.a) {
            fd0.a(this, "release connect resources %s", this.b);
        }
        this.b = null;
        ad0.d().a(new u50(z ? u50.a.lost : u50.a.disconnected, this.c));
    }

    public abstract void e(IInterface iInterface, Binder binder);

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.b = a(iBinder);
        if (fd0.a) {
            fd0.a(this, "onServiceConnected %s %s", componentName, this.b);
        }
        try {
            c(this.b, this.a);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        List list = (List) this.f.clone();
        this.f.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ad0.d().a(new u50(u50.a.connected, this.c));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (fd0.a) {
            fd0.a(this, "onServiceDisconnected %s %s", componentName, this.b);
        }
        d(true);
    }
}
