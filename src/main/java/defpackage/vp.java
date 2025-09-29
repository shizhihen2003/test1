package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.ep;
import defpackage.i22;
import defpackage.ja2;
import defpackage.nh;
import defpackage.nk;
import defpackage.ov;
import defpackage.wa2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class vp implements wp {
    public va2 e;
    public ja2 f;
    public i22 g;
    public e l;
    public ListenableFuture m;
    public nh.a n;
    public final Object a = new Object();
    public final List b = new ArrayList();
    public final CameraCaptureSession.CaptureCallback c = new a();
    public ov h = si1.M();
    public pm i = pm.e();
    public final Map j = new HashMap();
    public List k = Collections.emptyList();
    public final a72 o = new a72();
    public final of2 p = new of2();
    public final f d = new f();

    public class a extends CameraCaptureSession.CaptureCallback {
        public a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        }
    }

    public class b implements ni0 {
        public b() {
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r1) {
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            synchronized (vp.this.a) {
                try {
                    vp.this.e.e();
                    int i = d.a[vp.this.l.ordinal()];
                    if ((i == 4 || i == 6 || i == 7) && !(th instanceof CancellationException)) {
                        b41.l("CaptureSession", "Opening session with fail " + vp.this.l, th);
                        vp.this.l();
                    }
                } finally {
                }
            }
        }
    }

    public class c extends CameraCaptureSession.CaptureCallback {
        public c() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            synchronized (vp.this.a) {
                try {
                    i22 i22Var = vp.this.g;
                    if (i22Var == null) {
                        return;
                    }
                    ep epVarH = i22Var.h();
                    b41.a("CaptureSession", "Submit FLASH_MODE_OFF request");
                    vp vpVar = vp.this;
                    vpVar.f(Collections.singletonList(vpVar.p.a(epVarH)));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.values().length];
            a = iArr;
            try {
                iArr[e.UNINITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e.INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e.GET_SURFACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[e.OPENING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[e.OPENED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[e.CLOSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[e.RELEASING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[e.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public enum e {
        UNINITIALIZED,
        INITIALIZED,
        GET_SURFACE,
        OPENING,
        OPENED,
        CLOSED,
        RELEASING,
        RELEASED
    }

    public final class f extends ja2.a {
        public f() {
        }

        @Override // ja2.a
        public void q(ja2 ja2Var) {
            synchronized (vp.this.a) {
                try {
                    switch (d.a[vp.this.l.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                        case 5:
                            throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + vp.this.l);
                        case 4:
                        case 6:
                        case 7:
                            vp.this.l();
                            break;
                        case 8:
                            b41.a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                            break;
                    }
                    b41.c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + vp.this.l);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // ja2.a
        public void r(ja2 ja2Var) {
            synchronized (vp.this.a) {
                try {
                    switch (d.a[vp.this.l.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                        case 5:
                        case 8:
                            throw new IllegalStateException("onConfigured() should not be possible in state: " + vp.this.l);
                        case 4:
                            vp vpVar = vp.this;
                            vpVar.l = e.OPENED;
                            vpVar.f = ja2Var;
                            if (vpVar.g != null) {
                                List listC = vpVar.i.d().c();
                                if (!listC.isEmpty()) {
                                    vp vpVar2 = vp.this;
                                    vpVar2.o(vpVar2.w(listC));
                                }
                            }
                            b41.a("CaptureSession", "Attempting to send capture request onConfigured");
                            vp vpVar3 = vp.this;
                            vpVar3.q(vpVar3.g);
                            vp.this.p();
                            break;
                        case 6:
                            vp.this.f = ja2Var;
                            break;
                        case 7:
                            ja2Var.close();
                            break;
                    }
                    b41.a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + vp.this.l);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // ja2.a
        public void s(ja2 ja2Var) {
            synchronized (vp.this.a) {
                try {
                    if (d.a[vp.this.l.ordinal()] == 1) {
                        throw new IllegalStateException("onReady() should not be possible in state: " + vp.this.l);
                    }
                    b41.a("CaptureSession", "CameraCaptureSession.onReady() " + vp.this.l);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // ja2.a
        public void t(ja2 ja2Var) {
            synchronized (vp.this.a) {
                try {
                    if (vp.this.l == e.UNINITIALIZED) {
                        throw new IllegalStateException("onSessionFinished() should not be possible in state: " + vp.this.l);
                    }
                    b41.a("CaptureSession", "onSessionFinished()");
                    vp.this.l();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public vp() {
        this.l = e.UNINITIALIZED;
        this.l = e.INITIALIZED;
    }

    public static ov u(List list) {
        nc1 nc1VarP = nc1.P();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ov ovVarD = ((ep) it.next()).d();
            for (ov.a aVar : ovVarD.d()) {
                Object objC = ovVarD.c(aVar, null);
                if (nc1VarP.g(aVar)) {
                    Object objC2 = nc1VarP.c(aVar, null);
                    if (!Objects.equals(objC2, objC)) {
                        b41.a("CaptureSession", "Detect conflicting option " + aVar.c() + " : " + objC + " != " + objC2);
                    }
                } else {
                    nc1VarP.o(aVar, objC);
                }
            }
        }
        return nc1VarP;
    }

    @Override // defpackage.wp
    public ListenableFuture a(final i22 i22Var, final CameraDevice cameraDevice, va2 va2Var) {
        synchronized (this.a) {
            try {
                if (d.a[this.l.ordinal()] == 2) {
                    this.l = e.GET_SURFACE;
                    ArrayList arrayList = new ArrayList(i22Var.k());
                    this.k = arrayList;
                    this.e = va2Var;
                    oi0 oi0VarE = oi0.a(va2Var.d(arrayList, 5000L)).e(new u9() { // from class: tp
                        @Override // defpackage.u9
                        public final ListenableFuture apply(Object obj) {
                            return this.a.s(i22Var, cameraDevice, (List) obj);
                        }
                    }, this.e.b());
                    ri0.b(oi0VarE, new b(), this.e.b());
                    return ri0.j(oi0VarE);
                }
                b41.c("CaptureSession", "Open not allowed in state: " + this.l);
                return ri0.f(new IllegalStateException("open() should not allow the state: " + this.l));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wp
    public void b() {
        ArrayList arrayList;
        synchronized (this.a) {
            try {
                if (this.b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(this.b);
                    this.b.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Iterator it2 = ((ep) it.next()).b().iterator();
                while (it2.hasNext()) {
                    ((ok) it2.next()).a();
                }
            }
        }
    }

    @Override // defpackage.wp
    public void c(i22 i22Var) {
        synchronized (this.a) {
            try {
                switch (d.a[this.l.ordinal()]) {
                    case 1:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.l);
                    case 2:
                    case 3:
                    case 4:
                        this.g = i22Var;
                        break;
                    case 5:
                        this.g = i22Var;
                        if (i22Var != null) {
                            if (!this.j.keySet().containsAll(i22Var.k())) {
                                b41.c("CaptureSession", "Does not have the proper configured lists");
                                return;
                            } else {
                                b41.a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                                q(this.g);
                                break;
                            }
                        } else {
                            return;
                        }
                    case 6:
                    case 7:
                    case 8:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                }
            } finally {
            }
        }
    }

    @Override // defpackage.wp
    public void close() {
        synchronized (this.a) {
            int i = d.a[this.l.ordinal()];
            if (i == 1) {
                throw new IllegalStateException("close() should not be possible in state: " + this.l);
            }
            if (i == 2) {
                this.l = e.RELEASED;
            } else if (i == 3) {
                rn1.h(this.e, "The Opener shouldn't null in state:" + this.l);
                this.e.e();
                this.l = e.RELEASED;
            } else if (i == 4) {
                rn1.h(this.e, "The Opener shouldn't null in state:" + this.l);
                this.e.e();
                this.l = e.CLOSED;
                this.g = null;
            } else if (i == 5) {
                if (this.g != null) {
                    List listB = this.i.d().b();
                    if (!listB.isEmpty()) {
                        try {
                            f(w(listB));
                        } catch (IllegalStateException e2) {
                            b41.d("CaptureSession", "Unable to issue the request before close the capture session", e2);
                        }
                    }
                }
                rn1.h(this.e, "The Opener shouldn't null in state:" + this.l);
                this.e.e();
                this.l = e.CLOSED;
                this.g = null;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059 A[Catch: all -> 0x001c, TryCatch #1 {, blocks: (B:4:0x0003, B:5:0x000d, B:28:0x0091, B:7:0x0012, B:10:0x0018, B:16:0x0027, B:15:0x0020, B:17:0x002c, B:19:0x0059, B:20:0x005d, B:22:0x0061, B:23:0x006c, B:24:0x006e, B:26:0x0070, B:27:0x008d, B:31:0x0098, B:32:0x00b0), top: B:37:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061 A[Catch: all -> 0x001c, TryCatch #1 {, blocks: (B:4:0x0003, B:5:0x000d, B:28:0x0091, B:7:0x0012, B:10:0x0018, B:16:0x0027, B:15:0x0020, B:17:0x002c, B:19:0x0059, B:20:0x005d, B:22:0x0061, B:23:0x006c, B:24:0x006e, B:26:0x0070, B:27:0x008d, B:31:0x0098, B:32:0x00b0), top: B:37:0x0003, inners: #0 }] */
    @Override // defpackage.wp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.common.util.concurrent.ListenableFuture d(boolean r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.a
            monitor-enter(r0)
            int[] r1 = vp.d.a     // Catch: java.lang.Throwable -> L1c
            vp$e r2 = r3.l     // Catch: java.lang.Throwable -> L1c
            int r2 = r2.ordinal()     // Catch: java.lang.Throwable -> L1c
            r1 = r1[r2]     // Catch: java.lang.Throwable -> L1c
            switch(r1) {
                case 1: goto L98;
                case 2: goto L8d;
                case 3: goto L70;
                case 4: goto L2c;
                case 5: goto L12;
                case 6: goto L12;
                case 7: goto L5d;
                default: goto L10;
            }     // Catch: java.lang.Throwable -> L1c
        L10:
            goto L91
        L12:
            ja2 r1 = r3.f     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L2c
            if (r4 == 0) goto L27
            r1.g()     // Catch: java.lang.Throwable -> L1c android.hardware.camera2.CameraAccessException -> L1f
            goto L27
        L1c:
            r4 = move-exception
            goto Lb1
        L1f:
            r4 = move-exception
            java.lang.String r1 = "CaptureSession"
            java.lang.String r2 = "Unable to abort captures."
            defpackage.b41.d(r1, r2, r4)     // Catch: java.lang.Throwable -> L1c
        L27:
            ja2 r4 = r3.f     // Catch: java.lang.Throwable -> L1c
            r4.close()     // Catch: java.lang.Throwable -> L1c
        L2c:
            pm r4 = r3.i     // Catch: java.lang.Throwable -> L1c
            pm$a r4 = r4.d()     // Catch: java.lang.Throwable -> L1c
            r4.a()     // Catch: java.lang.Throwable -> L1c
            vp$e r4 = vp.e.RELEASING     // Catch: java.lang.Throwable -> L1c
            r3.l = r4     // Catch: java.lang.Throwable -> L1c
            va2 r4 = r3.e     // Catch: java.lang.Throwable -> L1c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1c
            r1.<init>()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch: java.lang.Throwable -> L1c
            vp$e r2 = r3.l     // Catch: java.lang.Throwable -> L1c
            r1.append(r2)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L1c
            defpackage.rn1.h(r4, r1)     // Catch: java.lang.Throwable -> L1c
            va2 r4 = r3.e     // Catch: java.lang.Throwable -> L1c
            boolean r4 = r4.e()     // Catch: java.lang.Throwable -> L1c
            if (r4 == 0) goto L5d
            r3.l()     // Catch: java.lang.Throwable -> L1c
            goto L91
        L5d:
            com.google.common.util.concurrent.ListenableFuture r4 = r3.m     // Catch: java.lang.Throwable -> L1c
            if (r4 != 0) goto L6c
            up r4 = new up     // Catch: java.lang.Throwable -> L1c
            r4.<init>()     // Catch: java.lang.Throwable -> L1c
            com.google.common.util.concurrent.ListenableFuture r4 = defpackage.nh.a(r4)     // Catch: java.lang.Throwable -> L1c
            r3.m = r4     // Catch: java.lang.Throwable -> L1c
        L6c:
            com.google.common.util.concurrent.ListenableFuture r4 = r3.m     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            return r4
        L70:
            va2 r4 = r3.e     // Catch: java.lang.Throwable -> L1c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1c
            r1.<init>()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch: java.lang.Throwable -> L1c
            vp$e r2 = r3.l     // Catch: java.lang.Throwable -> L1c
            r1.append(r2)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L1c
            defpackage.rn1.h(r4, r1)     // Catch: java.lang.Throwable -> L1c
            va2 r4 = r3.e     // Catch: java.lang.Throwable -> L1c
            r4.e()     // Catch: java.lang.Throwable -> L1c
        L8d:
            vp$e r4 = vp.e.RELEASED     // Catch: java.lang.Throwable -> L1c
            r3.l = r4     // Catch: java.lang.Throwable -> L1c
        L91:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            r4 = 0
            com.google.common.util.concurrent.ListenableFuture r4 = defpackage.ri0.h(r4)
            return r4
        L98:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1c
            r1.<init>()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = "release() should not be possible in state: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L1c
            vp$e r2 = r3.l     // Catch: java.lang.Throwable -> L1c
            r1.append(r2)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        Lb1:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp.d(boolean):com.google.common.util.concurrent.ListenableFuture");
    }

    @Override // defpackage.wp
    public List e() {
        List listUnmodifiableList;
        synchronized (this.a) {
            listUnmodifiableList = Collections.unmodifiableList(this.b);
        }
        return listUnmodifiableList;
    }

    @Override // defpackage.wp
    public void f(List list) {
        synchronized (this.a) {
            try {
                switch (d.a[this.l.ordinal()]) {
                    case 1:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.l);
                    case 2:
                    case 3:
                    case 4:
                        this.b.addAll(list);
                        break;
                    case 5:
                        this.b.addAll(list);
                        p();
                        break;
                    case 6:
                    case 7:
                    case 8:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                }
            } finally {
            }
        }
    }

    @Override // defpackage.wp
    public i22 g() {
        i22 i22Var;
        synchronized (this.a) {
            i22Var = this.g;
        }
        return i22Var;
    }

    public final CameraCaptureSession.CaptureCallback k(List list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(dp.a((ok) it.next()));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return lj.a(arrayList);
    }

    public void l() {
        e eVar = this.l;
        e eVar2 = e.RELEASED;
        if (eVar == eVar2) {
            b41.a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.l = eVar2;
        this.f = null;
        nh.a aVar = this.n;
        if (aVar != null) {
            aVar.c(null);
            this.n = null;
        }
    }

    public final wi1 m(i22.e eVar, Map map, String str) {
        Surface surface = (Surface) map.get(eVar.d());
        rn1.h(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        wi1 wi1Var = new wi1(eVar.e(), surface);
        if (str != null) {
            wi1Var.e(str);
        } else {
            wi1Var.e(eVar.b());
        }
        if (!eVar.c().isEmpty()) {
            wi1Var.b();
            Iterator it = eVar.c().iterator();
            while (it.hasNext()) {
                Surface surface2 = (Surface) map.get((r10) it.next());
                rn1.h(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                wi1Var.a(surface2);
            }
        }
        return wi1Var;
    }

    public final List n(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wi1 wi1Var = (wi1) it.next();
            if (!arrayList.contains(wi1Var.d())) {
                arrayList.add(wi1Var.d());
                arrayList2.add(wi1Var);
            }
        }
        return arrayList2;
    }

    public int o(List list) {
        nk nkVar;
        ArrayList arrayList;
        boolean z;
        synchronized (this.a) {
            if (list.isEmpty()) {
                return -1;
            }
            try {
                nkVar = new nk();
                arrayList = new ArrayList();
                b41.a("CaptureSession", "Issuing capture request.");
                Iterator it = list.iterator();
                z = false;
                while (it.hasNext()) {
                    ep epVar = (ep) it.next();
                    if (epVar.e().isEmpty()) {
                        b41.a("CaptureSession", "Skipping issuing empty capture request.");
                    } else {
                        Iterator it2 = epVar.e().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                r10 r10Var = (r10) it2.next();
                                if (!this.j.containsKey(r10Var)) {
                                    b41.a("CaptureSession", "Skipping capture request with invalid surface: " + r10Var);
                                    break;
                                }
                            } else {
                                if (epVar.g() == 2) {
                                    z = true;
                                }
                                ep.a aVarK = ep.a.k(epVar);
                                if (epVar.g() == 5 && epVar.c() != null) {
                                    aVarK.n(epVar.c());
                                }
                                i22 i22Var = this.g;
                                if (i22Var != null) {
                                    aVarK.e(i22Var.h().d());
                                }
                                aVarK.e(this.h);
                                aVarK.e(epVar.d());
                                CaptureRequest captureRequestB = ck.b(aVarK.h(), this.f.h(), this.j);
                                if (captureRequestB == null) {
                                    b41.a("CaptureSession", "Skipping issuing request without surface.");
                                    return -1;
                                }
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it3 = epVar.b().iterator();
                                while (it3.hasNext()) {
                                    dp.b((ok) it3.next(), arrayList2);
                                }
                                nkVar.a(captureRequestB, arrayList2);
                                arrayList.add(captureRequestB);
                            }
                        }
                    }
                }
            } catch (CameraAccessException e2) {
                b41.c("CaptureSession", "Unable to access camera: " + e2.getMessage());
                Thread.dumpStack();
            }
            if (arrayList.isEmpty()) {
                b41.a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                return -1;
            }
            if (this.o.a(arrayList, z)) {
                this.f.k();
                nkVar.c(new nk.a() { // from class: sp
                    @Override // nk.a
                    public final void a(CameraCaptureSession cameraCaptureSession, int i, boolean z2) {
                        this.a.r(cameraCaptureSession, i, z2);
                    }
                });
            }
            if (this.p.b(arrayList, z)) {
                nkVar.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new c()));
            }
            return this.f.e(arrayList, nkVar);
        }
    }

    public void p() {
        if (this.b.isEmpty()) {
            return;
        }
        try {
            o(this.b);
        } finally {
            this.b.clear();
        }
    }

    public int q(i22 i22Var) {
        synchronized (this.a) {
            try {
            } catch (Throwable th) {
                throw th;
            }
            if (i22Var == null) {
                b41.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                return -1;
            }
            ep epVarH = i22Var.h();
            if (epVarH.e().isEmpty()) {
                b41.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                try {
                    this.f.k();
                } catch (CameraAccessException e2) {
                    b41.c("CaptureSession", "Unable to access camera: " + e2.getMessage());
                    Thread.dumpStack();
                }
                return -1;
            }
            try {
                b41.a("CaptureSession", "Issuing request for session.");
                ep.a aVarK = ep.a.k(epVarH);
                ov ovVarU = u(this.i.d().e());
                this.h = ovVarU;
                aVarK.e(ovVarU);
                CaptureRequest captureRequestB = ck.b(aVarK.h(), this.f.h(), this.j);
                if (captureRequestB == null) {
                    b41.a("CaptureSession", "Skipping issuing empty request for session.");
                    return -1;
                }
                return this.f.i(captureRequestB, k(epVarH.b(), this.c));
            } catch (CameraAccessException e3) {
                b41.c("CaptureSession", "Unable to access camera: " + e3.getMessage());
                Thread.dumpStack();
                return -1;
            }
            throw th;
        }
    }

    public final /* synthetic */ void r(CameraCaptureSession cameraCaptureSession, int i, boolean z) {
        synchronized (this.a) {
            try {
                if (this.l == e.OPENED) {
                    q(this.g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ Object t(nh.a aVar) {
        String str;
        synchronized (this.a) {
            rn1.j(this.n == null, "Release completer expected to be null");
            this.n = aVar;
            str = "Release[session=" + this + "]";
        }
        return str;
    }

    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public final ListenableFuture s(List list, i22 i22Var, CameraDevice cameraDevice) {
        synchronized (this.a) {
            try {
                int i = d.a[this.l.ordinal()];
                if (i != 1 && i != 2) {
                    if (i == 3) {
                        this.j.clear();
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            this.j.put((r10) this.k.get(i2), (Surface) list.get(i2));
                        }
                        this.l = e.OPENING;
                        b41.a("CaptureSession", "Opening capture session.");
                        ja2.a aVarV = wa2.v(this.d, new wa2.a(i22Var.i()));
                        hk hkVar = new hk(i22Var.d());
                        pm pmVarM = hkVar.M(pm.e());
                        this.i = pmVarM;
                        List listD = pmVarM.d().d();
                        ep.a aVarK = ep.a.k(i22Var.h());
                        Iterator it = listD.iterator();
                        while (it.hasNext()) {
                            aVarK.e(((ep) it.next()).d());
                        }
                        ArrayList arrayList = new ArrayList();
                        String strR = hkVar.R(null);
                        Iterator it2 = i22Var.f().iterator();
                        while (it2.hasNext()) {
                            wi1 wi1VarM = m((i22.e) it2.next(), this.j, strR);
                            ov ovVarD = i22Var.d();
                            ov.a aVar = hk.C;
                            if (ovVarD.g(aVar)) {
                                wi1VarM.f(((Long) i22Var.d().f(aVar)).longValue());
                            }
                            arrayList.add(wi1VarM);
                        }
                        j22 j22VarA = this.e.a(0, n(arrayList), aVarV);
                        if (i22Var.l() == 5 && i22Var.e() != null) {
                            j22VarA.f(ps0.b(i22Var.e()));
                        }
                        try {
                            CaptureRequest captureRequestC = ck.c(aVarK.h(), cameraDevice);
                            if (captureRequestC != null) {
                                j22VarA.g(captureRequestC);
                            }
                            return this.e.c(cameraDevice, j22VarA, this.k);
                        } catch (CameraAccessException e2) {
                            return ri0.f(e2);
                        }
                    }
                    if (i != 5) {
                        return ri0.f(new CancellationException("openCaptureSession() not execute in state: " + this.l));
                    }
                }
                return ri0.f(new IllegalStateException("openCaptureSession() should not be possible in state: " + this.l));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List w(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ep.a aVarK = ep.a.k((ep) it.next());
            aVarK.p(1);
            Iterator it2 = this.g.h().e().iterator();
            while (it2.hasNext()) {
                aVarK.f((r10) it2.next());
            }
            arrayList.add(aVarK.h());
        }
        return arrayList;
    }
}
