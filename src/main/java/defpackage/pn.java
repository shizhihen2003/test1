package defpackage;

import defpackage.wm;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class pn {
    public final int c;
    public int e;
    public final StringBuilder a = new StringBuilder();
    public final Object b = new Object();
    public final Map d = new HashMap();

    public static class a {
        public wm.a a;
        public final Executor b;
        public final b c;

        public a(wm.a aVar, Executor executor, b bVar) {
            this.a = aVar;
            this.b = executor;
            this.c = bVar;
        }

        public wm.a a() {
            return this.a;
        }

        public void b() {
            try {
                Executor executor = this.b;
                final b bVar = this.c;
                Objects.requireNonNull(bVar);
                executor.execute(new Runnable() { // from class: on
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.a();
                    }
                });
            } catch (RejectedExecutionException e) {
                b41.d("CameraStateRegistry", "Unable to notify camera.", e);
            }
        }

        public wm.a c(wm.a aVar) {
            wm.a aVar2 = this.a;
            this.a = aVar;
            return aVar2;
        }
    }

    public interface b {
        void a();
    }

    public pn(int i) {
        this.c = i;
        synchronized ("mLock") {
            this.e = i;
        }
    }

    public static boolean b(wm.a aVar) {
        return aVar != null && aVar.a();
    }

    public boolean a() {
        synchronized (this.b) {
            try {
                Iterator it = this.d.entrySet().iterator();
                while (it.hasNext()) {
                    if (((a) ((Map.Entry) it.next()).getValue()).a() == wm.a.CLOSING) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(lk lkVar, wm.a aVar, boolean z) {
        HashMap map;
        synchronized (this.b) {
            try {
                int i = this.e;
                if ((aVar == wm.a.RELEASED ? g(lkVar) : h(lkVar, aVar)) == aVar) {
                    return;
                }
                if (i < 1 && this.e > 0) {
                    map = new HashMap();
                    for (Map.Entry entry : this.d.entrySet()) {
                        if (((a) entry.getValue()).a() == wm.a.PENDING_OPEN) {
                            map.put((lk) entry.getKey(), (a) entry.getValue());
                        }
                    }
                } else if (aVar != wm.a.PENDING_OPEN || this.e <= 0) {
                    map = null;
                } else {
                    map = new HashMap();
                    map.put(lkVar, (a) this.d.get(lkVar));
                }
                if (map != null && !z) {
                    map.remove(lkVar);
                }
                if (map != null) {
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).b();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (b41.f("CameraStateRegistry")) {
            this.a.setLength(0);
            this.a.append("Recalculating open cameras:\n");
            this.a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.a.append("-------------------------------------------------------------------\n");
        }
        int i = 0;
        for (Map.Entry entry : this.d.entrySet()) {
            if (b41.f("CameraStateRegistry")) {
                this.a.append(String.format(Locale.US, "%-45s%-22s\n", ((lk) entry.getKey()).toString(), ((a) entry.getValue()).a() != null ? ((a) entry.getValue()).a().toString() : "UNKNOWN"));
            }
            if (b(((a) entry.getValue()).a())) {
                i++;
            }
        }
        if (b41.f("CameraStateRegistry")) {
            this.a.append("-------------------------------------------------------------------\n");
            this.a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i), Integer.valueOf(this.c)));
            b41.a("CameraStateRegistry", this.a.toString());
        }
        this.e = Math.max(this.c - i, 0);
    }

    public void e(lk lkVar, Executor executor, b bVar) {
        synchronized (this.b) {
            rn1.j(!this.d.containsKey(lkVar), "Camera is already registered: " + lkVar);
            this.d.put(lkVar, new a(null, executor, bVar));
        }
    }

    public boolean f(lk lkVar) {
        boolean z;
        synchronized (this.b) {
            try {
                a aVar = (a) rn1.h((a) this.d.get(lkVar), "Camera must first be registered with registerCamera()");
                if (b41.f("CameraStateRegistry")) {
                    this.a.setLength(0);
                    this.a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", lkVar, Integer.valueOf(this.e), Boolean.valueOf(b(aVar.a())), aVar.a()));
                }
                if (this.e > 0 || b(aVar.a())) {
                    aVar.c(wm.a.OPENING);
                    z = true;
                } else {
                    z = false;
                }
                if (b41.f("CameraStateRegistry")) {
                    StringBuilder sb = this.a;
                    Locale locale = Locale.US;
                    Object[] objArr = new Object[1];
                    objArr[0] = z ? "SUCCESS" : "FAIL";
                    sb.append(String.format(locale, " --> %s", objArr));
                    b41.a("CameraStateRegistry", this.a.toString());
                }
                if (z) {
                    d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final wm.a g(lk lkVar) {
        a aVar = (a) this.d.remove(lkVar);
        if (aVar == null) {
            return null;
        }
        d();
        return aVar.a();
    }

    public final wm.a h(lk lkVar, wm.a aVar) {
        wm.a aVarC = ((a) rn1.h((a) this.d.get(lkVar), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).c(aVar);
        wm.a aVar2 = wm.a.OPENING;
        if (aVar == aVar2) {
            rn1.j(b(aVar) || aVarC == aVar2, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (aVarC != aVar) {
            d();
        }
        return aVarC;
    }
}
