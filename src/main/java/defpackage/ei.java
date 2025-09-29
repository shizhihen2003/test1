package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.am;
import defpackage.hk;
import defpackage.nh;
import defpackage.ov;
import defpackage.ti;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class ei {
    public final ti c;
    public final Executor d;
    public nh.a g;
    public boolean a = false;
    public boolean b = false;
    public final Object e = new Object();
    public hk.a f = new hk.a();
    public final ti.c h = new ti.c() { // from class: bi
        @Override // ti.c
        public final boolean a(TotalCaptureResult totalCaptureResult) {
            return this.a.q(totalCaptureResult);
        }
    };

    public ei(ti tiVar, Executor executor) {
        this.c = tiVar;
        this.d = executor;
    }

    public ListenableFuture g(rp rpVar) {
        h(rpVar);
        return ri0.j(nh.a(new nh.c() { // from class: ai
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.n(aVar);
            }
        }));
    }

    public final void h(rp rpVar) {
        synchronized (this.e) {
            try {
                for (ov.a aVar : rpVar.d()) {
                    this.f.b().o(aVar, rpVar.f(aVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ListenableFuture i() {
        j();
        return ri0.j(nh.a(new nh.c() { // from class: zh
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.p(aVar);
            }
        }));
    }

    public final void j() {
        synchronized (this.e) {
            this.f = new hk.a();
        }
    }

    public hk k() {
        hk hkVarA;
        synchronized (this.e) {
            try {
                if (this.g != null) {
                    this.f.b().o(hk.H, Integer.valueOf(this.g.hashCode()));
                }
                hkVarA = this.f.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return hkVarA;
    }

    public ti.c l() {
        return this.h;
    }

    public final /* synthetic */ Object n(final nh.a aVar) {
        this.d.execute(new Runnable() { // from class: ci
            @Override // java.lang.Runnable
            public final void run() {
                this.a.m(aVar);
            }
        });
        return "addCaptureRequestOptions";
    }

    public final /* synthetic */ Object p(final nh.a aVar) {
        this.d.execute(new Runnable() { // from class: di
            @Override // java.lang.Runnable
            public final void run() {
                this.a.o(aVar);
            }
        });
        return "clearCaptureRequestOptions";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ boolean q(android.hardware.camera2.TotalCaptureResult r3) {
        /*
            r2 = this;
            nh$a r0 = r2.g
            r1 = 0
            if (r0 == 0) goto L32
            android.hardware.camera2.CaptureRequest r3 = r3.getRequest()
            java.lang.Object r3 = r3.getTag()
            boolean r0 = r3 instanceof defpackage.hb2
            if (r0 == 0) goto L32
            hb2 r3 = (defpackage.hb2) r3
            java.lang.String r0 = "Camera2CameraControl"
            java.lang.Object r3 = r3.c(r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L32
            nh$a r0 = r2.g
            int r0 = r0.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L32
            nh$a r3 = r2.g
            r2.g = r1
            goto L33
        L32:
            r3 = r1
        L33:
            if (r3 == 0) goto L38
            r3.c(r1)
        L38:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei.q(android.hardware.camera2.TotalCaptureResult):boolean");
    }

    public void s(final boolean z) {
        this.d.execute(new Runnable() { // from class: yh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r(z);
            }
        });
    }

    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final void r(boolean z) {
        if (this.a == z) {
            return;
        }
        this.a = z;
        if (z) {
            if (this.b) {
                v();
            }
        } else {
            nh.a aVar = this.g;
            if (aVar != null) {
                aVar.f(new am.a("The camera control has became inactive."));
                this.g = null;
            }
        }
    }

    /* renamed from: u, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void o(nh.a aVar) {
        this.b = true;
        nh.a aVar2 = this.g;
        if (aVar2 == null) {
            aVar2 = null;
        }
        this.g = aVar;
        if (this.a) {
            v();
        }
        if (aVar2 != null) {
            aVar2.f(new am.a("Camera2CameraControl was updated with new options."));
        }
    }

    public final void v() {
        this.c.m0();
        this.b = false;
    }
}
