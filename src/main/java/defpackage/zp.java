package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class zp {
    public final Executor a;
    public final Object b = new Object();
    public final Set c = new LinkedHashSet();
    public final Set d = new LinkedHashSet();
    public final Set e = new LinkedHashSet();
    public final CameraDevice.StateCallback f = new a();

    public class a extends CameraDevice.StateCallback {
        public a() {
        }

        public final void b() {
            List listG;
            synchronized (zp.this.b) {
                listG = zp.this.g();
                zp.this.e.clear();
                zp.this.c.clear();
                zp.this.d.clear();
            }
            Iterator it = listG.iterator();
            while (it.hasNext()) {
                ((ja2) it.next()).a();
            }
        }

        public final void c() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (zp.this.b) {
                linkedHashSet.addAll(zp.this.e);
                linkedHashSet.addAll(zp.this.c);
            }
            zp.this.a.execute(new Runnable() { // from class: yp
                @Override // java.lang.Runnable
                public final void run() {
                    zp.b(linkedHashSet);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            b();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            c();
            b();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            c();
            b();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }
    }

    public zp(Executor executor) {
        this.a = executor;
    }

    public static void b(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ja2 ja2Var = (ja2) it.next();
            ja2Var.c().p(ja2Var);
        }
    }

    public final void a(ja2 ja2Var) {
        ja2 ja2Var2;
        Iterator it = g().iterator();
        while (it.hasNext() && (ja2Var2 = (ja2) it.next()) != ja2Var) {
            ja2Var2.a();
        }
    }

    public CameraDevice.StateCallback c() {
        return this.f;
    }

    public List d() {
        ArrayList arrayList;
        synchronized (this.b) {
            arrayList = new ArrayList(this.c);
        }
        return arrayList;
    }

    public List e() {
        ArrayList arrayList;
        synchronized (this.b) {
            arrayList = new ArrayList(this.d);
        }
        return arrayList;
    }

    public List f() {
        ArrayList arrayList;
        synchronized (this.b) {
            arrayList = new ArrayList(this.e);
        }
        return arrayList;
    }

    public List g() {
        ArrayList arrayList;
        synchronized (this.b) {
            arrayList = new ArrayList();
            arrayList.addAll(d());
            arrayList.addAll(f());
        }
        return arrayList;
    }

    public void h(ja2 ja2Var) {
        synchronized (this.b) {
            this.c.remove(ja2Var);
            this.d.remove(ja2Var);
        }
    }

    public void i(ja2 ja2Var) {
        synchronized (this.b) {
            this.d.add(ja2Var);
        }
    }

    public void j(ja2 ja2Var) {
        a(ja2Var);
        synchronized (this.b) {
            this.e.remove(ja2Var);
        }
    }

    public void k(ja2 ja2Var) {
        synchronized (this.b) {
            this.c.add(ja2Var);
            this.e.remove(ja2Var);
        }
        a(ja2Var);
    }

    public void l(ja2 ja2Var) {
        synchronized (this.b) {
            this.e.add(ja2Var);
        }
    }
}
