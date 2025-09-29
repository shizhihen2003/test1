package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.location.Location;
import android.media.ImageReader;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.arch.core.util.Function;
import androidx.camera.core.e;
import androidx.camera.core.i;
import androidx.camera.core.k;
import androidx.camera.core.n;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.b41;
import defpackage.bq;
import defpackage.br0;
import defpackage.cu0;
import defpackage.dq0;
import defpackage.ep;
import defpackage.fq0;
import defpackage.gn;
import defpackage.go;
import defpackage.i22;
import defpackage.ir2;
import defpackage.j4;
import defpackage.jp;
import defpackage.k52;
import defpackage.kp0;
import defpackage.la0;
import defpackage.lp0;
import defpackage.lq0;
import defpackage.lr0;
import defpackage.mb2;
import defpackage.mc1;
import defpackage.mp0;
import defpackage.nc1;
import defpackage.nh;
import defpackage.ni0;
import defpackage.nj2;
import defpackage.oj2;
import defpackage.ok;
import defpackage.or0;
import defpackage.ov;
import defpackage.p42;
import defpackage.pp;
import defpackage.qb2;
import defpackage.qc1;
import defpackage.r10;
import defpackage.ri0;
import defpackage.rn1;
import defpackage.rq0;
import defpackage.s22;
import defpackage.si1;
import defpackage.tb2;
import defpackage.tl;
import defpackage.ua0;
import defpackage.vb1;
import defpackage.vm;
import defpackage.vq2;
import defpackage.wm;
import defpackage.wo;
import defpackage.xo;
import defpackage.zd2;
import defpackage.zf2;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class i extends r {
    public static final h L = new h();
    public static final ua0 M = new ua0();
    public i22.b A;
    public androidx.camera.core.o B;
    public androidx.camera.core.n C;
    public ListenableFuture D;
    public ok E;
    public r10 F;
    public j G;
    public final Executor H;
    public lq0 I;
    public mb2 J;
    public final lp0 K;
    public boolean m;
    public final rq0.a n;
    public final Executor o;
    public final int p;
    public final AtomicReference q;
    public final int r;
    public int s;
    public Rational t;
    public ExecutorService u;
    public ep v;
    public wo w;
    public int x;
    public jp y;
    public boolean z;

    public class a extends ok {
        public a() {
        }
    }

    public class b implements k.b {
        public final /* synthetic */ m a;

        public b(m mVar) {
            this.a = mVar;
        }

        @Override // androidx.camera.core.k.b
        public void a(o oVar) {
            this.a.a(oVar);
        }

        @Override // androidx.camera.core.k.b
        public void b(k.c cVar, String str, Throwable th) {
            this.a.b(new mp0(cVar == k.c.FILE_IO_FAILED ? 1 : 0, str, th));
        }
    }

    public class c extends l {
        public final /* synthetic */ n a;
        public final /* synthetic */ int b;
        public final /* synthetic */ Executor c;
        public final /* synthetic */ k.b d;
        public final /* synthetic */ m e;

        public c(n nVar, int i, Executor executor, k.b bVar, m mVar) {
            this.a = nVar;
            this.b = i;
            this.c = executor;
            this.d = bVar;
            this.e = mVar;
        }

        @Override // androidx.camera.core.i.l
        public void a(androidx.camera.core.j jVar) {
            i.this.o.execute(new androidx.camera.core.k(jVar, this.a, jVar.getImageInfo().c(), this.b, this.c, i.this.H, this.d));
        }

        @Override // androidx.camera.core.i.l
        public void b(mp0 mp0Var) {
            this.e.b(mp0Var);
        }
    }

    public class d implements ni0 {
        public final /* synthetic */ nh.a a;

        public d(nh.a aVar) {
            this.a = aVar;
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r1) {
            i.this.Q0();
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            i.this.Q0();
            this.a.f(th);
        }
    }

    public class e implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(0);

        public e() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "CameraX-image_capture_" + this.a.getAndIncrement());
        }
    }

    public class f implements lp0 {
        public f() {
        }

        @Override // defpackage.lp0
        public ListenableFuture a(List list) {
            return i.this.L0(list);
        }

        @Override // defpackage.lp0
        public void b() {
            i.this.F0();
        }

        @Override // defpackage.lp0
        public void c() {
            i.this.Q0();
        }
    }

    public static final class g implements nj2.a, fq0.a {
        public final nc1 a;

        public g() {
            this(nc1.P());
        }

        public static g f(ov ovVar) {
            return new g(nc1.Q(ovVar));
        }

        @Override // defpackage.cb0
        public mc1 b() {
            return this.a;
        }

        public i e() {
            Integer num;
            if (b().c(fq0.g, null) != null && b().c(fq0.j, null) != null) {
                throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
            }
            Integer num2 = (Integer) b().c(kp0.F, null);
            if (num2 != null) {
                rn1.b(b().c(kp0.E, null) == null, "Cannot set buffer format with CaptureProcessor defined.");
                b().o(dq0.f, num2);
            } else if (b().c(kp0.E, null) != null) {
                b().o(dq0.f, 35);
            } else {
                b().o(dq0.f, 256);
            }
            i iVar = new i(c());
            Size size = (Size) b().c(fq0.j, null);
            if (size != null) {
                iVar.I0(new Rational(size.getWidth(), size.getHeight()));
            }
            Integer num3 = (Integer) b().c(kp0.G, 2);
            rn1.h(num3, "Maximum outstanding image count must be at least 1");
            rn1.b(num3.intValue() >= 1, "Maximum outstanding image count must be at least 1");
            rn1.h((Executor) b().c(cu0.n, go.c()), "The IO executor can't be null");
            mc1 mc1VarB = b();
            ov.a aVar = kp0.C;
            if (!mc1VarB.g(aVar) || ((num = (Integer) b().f(aVar)) != null && (num.intValue() == 0 || num.intValue() == 1 || num.intValue() == 2))) {
                return iVar;
            }
            throw new IllegalArgumentException("The flash mode is not allowed to set: " + num);
        }

        @Override // nj2.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public kp0 c() {
            return new kp0(si1.N(this.a));
        }

        public g h(int i) {
            b().o(kp0.B, Integer.valueOf(i));
            return this;
        }

        public g i(int i) {
            b().o(nj2.v, Integer.valueOf(i));
            return this;
        }

        public g j(int i) {
            b().o(fq0.g, Integer.valueOf(i));
            return this;
        }

        public g k(Class cls) {
            b().o(tb2.p, cls);
            if (b().c(tb2.o, null) == null) {
                l(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public g l(String str) {
            b().o(tb2.o, str);
            return this;
        }

        @Override // fq0.a
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public g a(Size size) {
            b().o(fq0.j, size);
            return this;
        }

        @Override // fq0.a
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public g d(int i) {
            b().o(fq0.h, Integer.valueOf(i));
            return this;
        }

        public g(nc1 nc1Var) {
            this.a = nc1Var;
            Class cls = (Class) nc1Var.c(tb2.p, null);
            if (cls == null || cls.equals(i.class)) {
                k(i.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    public static final class h {
        public static final kp0 a = new g().i(4).j(0).c();

        public kp0 a() {
            return a;
        }
    }

    /* renamed from: androidx.camera.core.i$i, reason: collision with other inner class name */
    public static class C0011i {
        public final int a;
        public final int b;
        public final Rational c;
        public final Executor d;
        public final l e;
        public AtomicBoolean f = new AtomicBoolean(false);
        public final Rect g;
        public final Matrix h;

        public C0011i(int i, int i2, Rational rational, Rect rect, Matrix matrix, Executor executor, l lVar) {
            this.a = i;
            this.b = i2;
            if (rational != null) {
                rn1.b(!rational.isZero(), "Target ratio cannot be zero");
                rn1.b(rational.floatValue() > 0.0f, "Target ratio must be positive");
            }
            this.c = rational;
            this.g = rect;
            this.h = matrix;
            this.d = executor;
            this.e = lVar;
        }

        public void c(androidx.camera.core.j jVar) {
            Size size;
            int iS;
            if (!this.f.compareAndSet(false, true)) {
                jVar.close();
                return;
            }
            if (i.M.b(jVar)) {
                try {
                    ByteBuffer buffer = jVar.c()[0].getBuffer();
                    buffer.rewind();
                    byte[] bArr = new byte[buffer.capacity()];
                    buffer.get(bArr);
                    la0 la0VarK = la0.k(new ByteArrayInputStream(bArr));
                    buffer.rewind();
                    size = new Size(la0VarK.u(), la0VarK.p());
                    iS = la0VarK.s();
                } catch (IOException e) {
                    f(1, "Unable to parse JPEG exif", e);
                    jVar.close();
                    return;
                }
            } else {
                size = new Size(jVar.getWidth(), jVar.getHeight());
                iS = this.a;
            }
            final s22 s22Var = new s22(jVar, size, or0.e(jVar.getImageInfo().b(), jVar.getImageInfo().getTimestamp(), iS, this.h));
            s22Var.x(i.c0(this.g, this.c, this.a, size, iS));
            try {
                this.d.execute(new Runnable() { // from class: ip0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d(s22Var);
                    }
                });
            } catch (RejectedExecutionException unused) {
                b41.c("ImageCapture", "Unable to post to the supplied executor.");
                jVar.close();
            }
        }

        public final /* synthetic */ void d(androidx.camera.core.j jVar) {
            this.e.a(jVar);
        }

        public final /* synthetic */ void e(int i, String str, Throwable th) {
            this.e.b(new mp0(i, str, th));
        }

        public void f(final int i, final String str, final Throwable th) {
            if (this.f.compareAndSet(false, true)) {
                try {
                    this.d.execute(new Runnable() { // from class: hp0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.e(i, str, th);
                        }
                    });
                } catch (RejectedExecutionException unused) {
                    b41.c("ImageCapture", "Unable to post to the supplied executor.");
                }
            }
        }
    }

    public static class j implements e.a {
        public final b e;
        public final int f;
        public final c g;
        public final Deque a = new ArrayDeque();
        public C0011i b = null;
        public ListenableFuture c = null;
        public int d = 0;
        public final Object h = new Object();

        public class a implements ni0 {
            public final /* synthetic */ C0011i a;

            public a(C0011i c0011i) {
                this.a = c0011i;
            }

            @Override // defpackage.ni0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(androidx.camera.core.j jVar) {
                synchronized (j.this.h) {
                    rn1.g(jVar);
                    p42 p42Var = new p42(jVar);
                    p42Var.addOnImageCloseListener(j.this);
                    j.this.d++;
                    this.a.c(p42Var);
                    j jVar2 = j.this;
                    jVar2.b = null;
                    jVar2.c = null;
                    jVar2.c();
                }
            }

            @Override // defpackage.ni0
            public void onFailure(Throwable th) {
                synchronized (j.this.h) {
                    try {
                        if (!(th instanceof CancellationException)) {
                            this.a.f(i.j0(th), th != null ? th.getMessage() : "Unknown error", th);
                        }
                        j jVar = j.this;
                        jVar.b = null;
                        jVar.c = null;
                        jVar.c();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public interface b {
            ListenableFuture a(C0011i c0011i);
        }

        public interface c {
            void a(C0011i c0011i);
        }

        public j(int i, b bVar, c cVar) {
            this.f = i;
            this.e = bVar;
            this.g = cVar;
        }

        public void a(Throwable th) {
            C0011i c0011i;
            ListenableFuture listenableFuture;
            ArrayList arrayList;
            synchronized (this.h) {
                c0011i = this.b;
                this.b = null;
                listenableFuture = this.c;
                this.c = null;
                arrayList = new ArrayList(this.a);
                this.a.clear();
            }
            if (c0011i != null && listenableFuture != null) {
                c0011i.f(i.j0(th), th.getMessage(), th);
                listenableFuture.cancel(true);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C0011i) it.next()).f(i.j0(th), th.getMessage(), th);
            }
        }

        @Override // androidx.camera.core.e.a
        public void b(androidx.camera.core.j jVar) {
            synchronized (this.h) {
                this.d--;
                go.d().execute(new Runnable() { // from class: jp0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.c();
                    }
                });
            }
        }

        public void c() {
            synchronized (this.h) {
                try {
                    if (this.b != null) {
                        return;
                    }
                    if (this.d >= this.f) {
                        b41.k("ImageCapture", "Too many acquire images. Close image to be able to process next.");
                        return;
                    }
                    C0011i c0011i = (C0011i) this.a.poll();
                    if (c0011i == null) {
                        return;
                    }
                    this.b = c0011i;
                    c cVar = this.g;
                    if (cVar != null) {
                        cVar.a(c0011i);
                    }
                    ListenableFuture listenableFutureA = this.e.a(c0011i);
                    this.c = listenableFutureA;
                    ri0.b(listenableFutureA, new a(c0011i), go.d());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public List d() {
            ArrayList arrayList;
            ListenableFuture listenableFuture;
            synchronized (this.h) {
                try {
                    arrayList = new ArrayList(this.a);
                    this.a.clear();
                    C0011i c0011i = this.b;
                    this.b = null;
                    if (c0011i != null && (listenableFuture = this.c) != null && listenableFuture.cancel(true)) {
                        arrayList.add(0, c0011i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return arrayList;
        }

        public void e(C0011i c0011i) {
            synchronized (this.h) {
                this.a.offer(c0011i);
                Locale locale = Locale.US;
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(this.b != null ? 1 : 0);
                objArr[1] = Integer.valueOf(this.a.size());
                b41.a("ImageCapture", String.format(locale, "Send image capture request [current, pending] = [%d, %d]", objArr));
                c();
            }
        }
    }

    public static final class k {
        public boolean a;
        public boolean b = false;
        public boolean c;
        public Location d;

        public Location a() {
            return this.d;
        }

        public boolean b() {
            return this.a;
        }

        public boolean c() {
            return this.c;
        }

        public void d(boolean z) {
            this.a = z;
            this.b = true;
        }
    }

    public static abstract class l {
        public abstract void a(androidx.camera.core.j jVar);

        public abstract void b(mp0 mp0Var);
    }

    public interface m {
        void a(o oVar);

        void b(mp0 mp0Var);
    }

    public static final class n {
        public final File a;
        public final ContentResolver b;
        public final Uri c;
        public final ContentValues d;
        public final OutputStream e;
        public final k f;

        public static final class a {
            public File a;
            public ContentResolver b;
            public Uri c;
            public ContentValues d;
            public OutputStream e;
            public k f;

            public a(File file) {
                this.a = file;
            }

            public n a() {
                return new n(this.a, this.b, this.c, this.d, this.e, this.f);
            }

            public a b(k kVar) {
                this.f = kVar;
                return this;
            }
        }

        public n(File file, ContentResolver contentResolver, Uri uri, ContentValues contentValues, OutputStream outputStream, k kVar) {
            this.a = file;
            this.b = contentResolver;
            this.c = uri;
            this.d = contentValues;
            this.e = outputStream;
            this.f = kVar == null ? new k() : kVar;
        }

        public ContentResolver a() {
            return this.b;
        }

        public ContentValues b() {
            return this.d;
        }

        public File c() {
            return this.a;
        }

        public k d() {
            return this.f;
        }

        public OutputStream e() {
            return this.e;
        }

        public Uri f() {
            return this.c;
        }
    }

    public static class o {
        public final Uri a;

        public o(Uri uri) {
            this.a = uri;
        }

        public Uri a() {
            return this.a;
        }
    }

    public i(kp0 kp0Var) {
        super(kp0Var);
        this.m = false;
        this.n = new rq0.a() { // from class: to0
            @Override // rq0.a
            public final void a(rq0 rq0Var) {
                i.x0(rq0Var);
            }
        };
        this.q = new AtomicReference(null);
        this.s = -1;
        this.t = null;
        this.z = false;
        this.D = ri0.h(null);
        this.K = new f();
        kp0 kp0Var2 = (kp0) g();
        if (kp0Var2.g(kp0.B)) {
            this.p = kp0Var2.M();
        } else {
            this.p = 1;
        }
        this.r = kp0Var2.P(0);
        Executor executor = (Executor) rn1.g(kp0Var2.R(go.c()));
        this.o = executor;
        this.H = go.f(executor);
    }

    public static /* synthetic */ Void A0(List list) {
        return null;
    }

    public static /* synthetic */ void C0(nh.a aVar, rq0 rq0Var) {
        try {
            androidx.camera.core.j jVarC = rq0Var.c();
            if (jVarC == null) {
                aVar.f(new IllegalStateException("Unable to acquire image"));
            } else if (!aVar.c(jVarC)) {
                jVarC.close();
            }
        } catch (IllegalStateException e2) {
            aVar.f(e2);
        }
    }

    public static Rect c0(Rect rect, Rational rational, int i, Size size, int i2) {
        if (rect != null) {
            return br0.b(rect, i, size, i2);
        }
        if (rational != null) {
            if (i2 % 180 != 0) {
                rational = new Rational(rational.getDenominator(), rational.getNumerator());
            }
            if (br0.g(size, rational)) {
                Rect rectA = br0.a(size, rational);
                Objects.requireNonNull(rectA);
                return rectA;
            }
        }
        return new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    public static boolean f0(mc1 mc1Var) {
        boolean z;
        Boolean bool = Boolean.TRUE;
        ov.a aVar = kp0.I;
        Boolean bool2 = Boolean.FALSE;
        boolean z2 = false;
        if (bool.equals(mc1Var.c(aVar, bool2))) {
            int i = Build.VERSION.SDK_INT;
            if (i < 26) {
                b41.k("ImageCapture", "Software JPEG only supported on API 26+, but current API level is " + i);
                z = false;
            } else {
                z = true;
            }
            Integer num = (Integer) mc1Var.c(kp0.F, null);
            if (num == null || num.intValue() == 256) {
                z2 = z;
            } else {
                b41.k("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z2) {
                b41.k("ImageCapture", "Unable to support software JPEG. Disabling.");
                mc1Var.o(aVar, bool2);
            }
        }
        return z2;
    }

    public static int j0(Throwable th) {
        if (th instanceof tl) {
            return 3;
        }
        if (th instanceof mp0) {
            return ((mp0) th).a();
        }
        return 0;
    }

    public static boolean p0(List list, int i) {
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void t0(vq2 vq2Var, C0011i c0011i) {
        if (Build.VERSION.SDK_INT >= 26) {
            vq2Var.g(c0011i.b);
            vq2Var.h(c0011i.a);
        }
    }

    public static /* synthetic */ void w0(C0011i c0011i, String str, Throwable th) {
        b41.c("ImageCapture", "Processing image failed! " + str);
        c0011i.f(2, str, th);
    }

    public static /* synthetic */ void x0(rq0 rq0Var) {
        try {
            androidx.camera.core.j jVarC = rq0Var.c();
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("Discarding ImageProxy which was inadvertently acquired: ");
                sb.append(jVarC);
                if (jVarC != null) {
                    jVarC.close();
                }
            } finally {
            }
        } catch (IllegalStateException unused) {
        }
    }

    public static /* synthetic */ void z0(l lVar) {
        lVar.b(new mp0(0, "Request is canceled", null));
    }

    @Override // androidx.camera.core.r
    public void B() {
        ListenableFuture listenableFuture = this.D;
        Z();
        a0();
        this.z = false;
        final ExecutorService executorService = this.u;
        Objects.requireNonNull(executorService);
        listenableFuture.addListener(new Runnable() { // from class: bp0
            @Override // java.lang.Runnable
            public final void run() {
                executorService.shutdown();
            }
        }, go.a());
    }

    @Override // androidx.camera.core.r
    public nj2 C(vm vmVar, nj2.a aVar) {
        nj2 nj2VarC = aVar.c();
        ov.a aVar2 = kp0.E;
        if (nj2VarC.c(aVar2, null) != null && Build.VERSION.SDK_INT >= 29) {
            b41.e("ImageCapture", "Requesting software JPEG due to a CaptureProcessor is set.");
            aVar.b().o(kp0.I, Boolean.TRUE);
        } else if (vmVar.h().a(k52.class)) {
            Boolean bool = Boolean.FALSE;
            mc1 mc1VarB = aVar.b();
            ov.a aVar3 = kp0.I;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(mc1VarB.c(aVar3, bool2))) {
                b41.k("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                b41.e("ImageCapture", "Requesting software JPEG due to device quirk.");
                aVar.b().o(aVar3, bool2);
            }
        }
        boolean zF0 = f0(aVar.b());
        Integer num = (Integer) aVar.b().c(kp0.F, null);
        if (num != null) {
            rn1.b(aVar.b().c(aVar2, null) == null, "Cannot set buffer format with CaptureProcessor defined.");
            aVar.b().o(dq0.f, Integer.valueOf(zF0 ? 35 : num.intValue()));
        } else if (aVar.b().c(aVar2, null) != null || zF0) {
            aVar.b().o(dq0.f, 35);
        } else {
            List list = (List) aVar.b().c(fq0.m, null);
            if (list == null || p0(list, 256)) {
                aVar.b().o(dq0.f, 256);
            } else if (p0(list, 35)) {
                aVar.b().o(dq0.f, 35);
            }
        }
        Integer num2 = (Integer) aVar.b().c(kp0.G, 2);
        rn1.h(num2, "Maximum outstanding image count must be at least 1");
        rn1.b(num2.intValue() >= 1, "Maximum outstanding image count must be at least 1");
        return aVar.c();
    }

    @Override // androidx.camera.core.r
    public void E() {
        Z();
    }

    public final /* synthetic */ Object E0(C0011i c0011i, final nh.a aVar) {
        this.B.f(new rq0.a() { // from class: vo0
            @Override // rq0.a
            public final void a(rq0 rq0Var) {
                i.C0(aVar, rq0Var);
            }
        }, go.d());
        F0();
        final ListenableFuture listenableFutureS0 = s0(c0011i);
        ri0.b(listenableFutureS0, new d(aVar), this.u);
        aVar.a(new Runnable() { // from class: wo0
            @Override // java.lang.Runnable
            public final void run() {
                listenableFutureS0.cancel(true);
            }
        }, go.a());
        return "takePictureInternal";
    }

    @Override // androidx.camera.core.r
    public Size F(Size size) {
        i22.b bVarD0 = d0(f(), (kp0) g(), size);
        this.A = bVarD0;
        K(bVarD0.m());
        s();
        return size;
    }

    public void F0() {
        synchronized (this.q) {
            try {
                if (this.q.get() != null) {
                    return;
                }
                this.q.set(Integer.valueOf(k0()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void G0(Executor executor, final l lVar, boolean z) {
        wm wmVarD = d();
        if (wmVarD == null) {
            executor.execute(new Runnable() { // from class: fp0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.y0(lVar);
                }
            });
            return;
        }
        j jVar = this.G;
        if (jVar == null) {
            executor.execute(new Runnable() { // from class: gp0
                @Override // java.lang.Runnable
                public final void run() {
                    i.z0(lVar);
                }
            });
        } else {
            jVar.e(new C0011i(k(wmVarD), l0(wmVarD, z), this.t, p(), l(), executor, lVar));
        }
    }

    public final void H0(Executor executor, l lVar, m mVar) {
        mp0 mp0Var = new mp0(4, "Not bound to a valid Camera [" + this + "]", null);
        if (lVar != null) {
            lVar.b(mp0Var);
        } else {
            if (mVar == null) {
                throw new IllegalArgumentException("Must have either in-memory or on-disk callback.");
            }
            mVar.b(mp0Var);
        }
    }

    public void I0(Rational rational) {
        this.t = rational;
    }

    public void J0(int i) {
        if (i != 0 && i != 1 && i != 2) {
            throw new IllegalArgumentException("Invalid flash mode: " + i);
        }
        synchronized (this.q) {
            this.s = i;
            P0();
        }
    }

    public void K0(int i) {
        int iO0 = o0();
        if (!I(i) || this.t == null) {
            return;
        }
        this.t = br0.d(Math.abs(gn.b(i) - gn.b(iO0)), this.t);
    }

    public ListenableFuture L0(List list) {
        zd2.a();
        return ri0.o(e().e(list, this.p, this.r), new Function() { // from class: uo0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return i.A0((List) obj);
            }
        }, go.a());
    }

    /* renamed from: M0, reason: merged with bridge method [inline-methods] */
    public void B0(final n nVar, final Executor executor, final m mVar) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            go.d().execute(new Runnable() { // from class: cp0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.B0(nVar, executor, mVar);
                }
            });
        } else {
            if (q0()) {
                O0(executor, null, mVar, nVar);
                return;
            }
            G0(go.d(), new c(nVar, m0(), executor, new b(mVar), mVar), true);
        }
    }

    public final ListenableFuture N0(final C0011i c0011i) {
        return nh.a(new nh.c() { // from class: ep0
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.E0(c0011i, aVar);
            }
        });
    }

    public final void O0(Executor executor, l lVar, m mVar, n nVar) {
        zd2.a();
        wm wmVarD = d();
        if (wmVarD == null) {
            H0(executor, lVar, mVar);
        } else {
            this.J.i(qb2.q(executor, lVar, mVar, nVar, n0(), l(), k(wmVarD), m0(), h0(), this.A.p()));
        }
    }

    public final void P0() {
        synchronized (this.q) {
            try {
                if (this.q.get() != null) {
                    return;
                }
                e().i(k0());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Q0() {
        synchronized (this.q) {
            try {
                Integer num = (Integer) this.q.getAndSet(null);
                if (num == null) {
                    return;
                }
                if (num.intValue() != k0()) {
                    P0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Z() {
        if (this.G != null) {
            this.G.a(new tl("Camera is closed."));
        }
    }

    public void a0() {
        zd2.a();
        if (q0()) {
            b0();
            return;
        }
        j jVar = this.G;
        if (jVar != null) {
            jVar.a(new CancellationException("Request is canceled."));
            this.G = null;
        }
        r10 r10Var = this.F;
        this.F = null;
        this.B = null;
        this.C = null;
        this.D = ri0.h(null);
        if (r10Var != null) {
            r10Var.c();
        }
    }

    public final void b0() {
        zd2.a();
        this.I.a();
        this.I = null;
        this.J.d();
        this.J = null;
    }

    public i22.b d0(final String str, final kp0 kp0Var, final Size size) {
        jp jpVar;
        final vq2 vq2Var;
        vq2 vq2Var2;
        jp ppVar;
        rq0 j4Var;
        zd2.a();
        if (q0()) {
            return e0(str, kp0Var, size);
        }
        i22.b bVarO = i22.b.o(kp0Var);
        int i = Build.VERSION.SDK_INT;
        if (h0() == 2) {
            e().a(bVarO);
        }
        kp0Var.Q();
        int i2 = 256;
        if (r0()) {
            if (i() == 256) {
                j4Var = new j4(ImageReader.newInstance(size.getWidth(), size.getHeight(), i(), 2));
                vq2Var = null;
            } else {
                if (i() != 35) {
                    throw new IllegalArgumentException("Unsupported image format:" + i());
                }
                if (i < 26) {
                    throw new UnsupportedOperationException("Does not support API level < 26");
                }
                vq2 vq2Var3 = new vq2(m0(), 2);
                vb1 vb1Var = new vb1(ImageReader.newInstance(size.getWidth(), size.getHeight(), 35, 2));
                wo woVarC = xo.c();
                androidx.camera.core.n nVarA = new n.e(vb1Var, woVarC, vq2Var3).c(this.u).b(256).a();
                qc1 qc1VarF = qc1.f();
                qc1VarF.h(nVarA.o(), Integer.valueOf(((bq) woVarC.a().get(0)).getId()));
                vb1Var.m(qc1VarF);
                vq2Var = vq2Var3;
                j4Var = nVarA;
            }
            this.E = new a();
            this.B = new androidx.camera.core.o(j4Var);
        } else {
            jp jpVar2 = this.y;
            if (jpVar2 != null || this.z) {
                int i3 = i();
                int i4 = i();
                if (!this.z) {
                    jpVar = jpVar2;
                    vq2Var = null;
                    i2 = i4;
                } else {
                    if (i < 26) {
                        throw new IllegalStateException("Software JPEG only supported on API 26+");
                    }
                    b41.e("ImageCapture", "Using software JPEG encoder.");
                    if (this.y != null) {
                        vq2Var2 = new vq2(m0(), this.x);
                        ppVar = new pp(this.y, this.x, vq2Var2, this.u);
                    } else {
                        vq2Var2 = new vq2(m0(), this.x);
                        ppVar = vq2Var2;
                    }
                    jpVar = ppVar;
                    vq2Var = vq2Var2;
                }
                androidx.camera.core.n nVarA2 = new n.e(size.getWidth(), size.getHeight(), i3, this.x, g0(xo.c()), jpVar).c(this.u).b(i2).a();
                this.C = nVarA2;
                this.E = nVarA2.m();
                this.B = new androidx.camera.core.o(this.C);
            } else {
                androidx.camera.core.l lVar = new androidx.camera.core.l(size.getWidth(), size.getHeight(), i(), 2);
                this.E = lVar.n();
                this.B = new androidx.camera.core.o(lVar);
                vq2Var = null;
            }
        }
        j jVar = this.G;
        if (jVar != null) {
            jVar.a(new CancellationException("Request is canceled."));
        }
        this.G = new j(2, new j.b() { // from class: yo0
            @Override // androidx.camera.core.i.j.b
            public final ListenableFuture a(i.C0011i c0011i) {
                return this.a.N0(c0011i);
            }
        }, vq2Var == null ? null : new j.c() { // from class: zo0
            @Override // androidx.camera.core.i.j.c
            public final void a(i.C0011i c0011i) {
                i.t0(vq2Var, c0011i);
            }
        });
        this.B.f(this.n, go.d());
        r10 r10Var = this.F;
        if (r10Var != null) {
            r10Var.c();
        }
        Surface surfaceA = this.B.a();
        Objects.requireNonNull(surfaceA);
        this.F = new lr0(surfaceA, new Size(this.B.getWidth(), this.B.getHeight()), i());
        androidx.camera.core.n nVar = this.C;
        this.D = nVar != null ? nVar.n() : ri0.h(null);
        ListenableFuture listenableFutureI = this.F.i();
        androidx.camera.core.o oVar = this.B;
        Objects.requireNonNull(oVar);
        listenableFutureI.addListener(new ir2(oVar), go.d());
        bVarO.h(this.F);
        bVarO.f(new i22.c() { // from class: ap0
            @Override // i22.c
            public final void a(i22 i22Var, i22.f fVar) {
                this.a.u0(str, kp0Var, size, i22Var, fVar);
            }
        });
        return bVarO;
    }

    public final i22.b e0(final String str, kp0 kp0Var, Size size) {
        zd2.a();
        String.format("createPipelineWithNode(cameraId: %s, resolution: %s)", str, size);
        rn1.i(this.I == null);
        this.I = new lq0(kp0Var, size);
        rn1.i(this.J == null);
        this.J = new mb2(this.K, this.I);
        i22.b bVarF = this.I.f();
        if (h0() == 2) {
            e().a(bVarF);
        }
        bVarF.f(new i22.c() { // from class: dp0
            @Override // i22.c
            public final void a(i22 i22Var, i22.f fVar) {
                this.a.v0(str, i22Var, fVar);
            }
        });
        return bVarF;
    }

    public final wo g0(wo woVar) {
        List listA = this.w.a();
        return (listA == null || listA.isEmpty()) ? woVar : xo.a(listA);
    }

    @Override // androidx.camera.core.r
    public nj2 h(boolean z, oj2 oj2Var) {
        ov ovVarA = oj2Var.a(oj2.b.IMAGE_CAPTURE, h0());
        if (z) {
            ovVarA = ov.w(ovVarA, L.a());
        }
        if (ovVarA == null) {
            return null;
        }
        return o(ovVarA).c();
    }

    public int h0() {
        return this.p;
    }

    public final int i0(kp0 kp0Var) {
        List listA;
        wo woVarL = kp0Var.L(null);
        if (woVarL == null || (listA = woVarL.a()) == null) {
            return 1;
        }
        return listA.size();
    }

    public int k0() {
        int iO;
        synchronized (this.q) {
            iO = this.s;
            if (iO == -1) {
                iO = ((kp0) g()).O(2);
            }
        }
        return iO;
    }

    public final int l0(wm wmVar, boolean z) {
        if (!z) {
            return m0();
        }
        int iK = k(wmVar);
        Size sizeC = c();
        Objects.requireNonNull(sizeC);
        Rect rectC0 = c0(p(), this.t, iK, sizeC, iK);
        return br0.m(sizeC.getWidth(), sizeC.getHeight(), rectC0.width(), rectC0.height()) ? this.p == 0 ? 100 : 95 : m0();
    }

    public final int m0() {
        kp0 kp0Var = (kp0) g();
        if (kp0Var.g(kp0.K)) {
            return kp0Var.S();
        }
        int i = this.p;
        if (i == 0) {
            return 100;
        }
        if (i == 1 || i == 2) {
            return 95;
        }
        throw new IllegalStateException("CaptureMode " + this.p + " is invalid");
    }

    public final Rect n0() {
        Rect rectP = p();
        Size sizeC = c();
        Objects.requireNonNull(sizeC);
        if (rectP != null) {
            return rectP;
        }
        if (!br0.f(this.t)) {
            return new Rect(0, 0, sizeC.getWidth(), sizeC.getHeight());
        }
        wm wmVarD = d();
        Objects.requireNonNull(wmVarD);
        int iK = k(wmVarD);
        Rational rational = new Rational(this.t.getDenominator(), this.t.getNumerator());
        if (!zf2.f(iK)) {
            rational = this.t;
        }
        Rect rectA = br0.a(sizeC, rational);
        Objects.requireNonNull(rectA);
        return rectA;
    }

    @Override // androidx.camera.core.r
    public nj2.a o(ov ovVar) {
        return g.f(ovVar);
    }

    public int o0() {
        return n();
    }

    public final boolean q0() {
        zd2.a();
        kp0 kp0Var = (kp0) g();
        kp0Var.Q();
        if (r0() || this.y != null || i0(kp0Var) > 1) {
            return false;
        }
        Integer num = (Integer) kp0Var.c(dq0.f, 256);
        Objects.requireNonNull(num);
        if (num.intValue() != 256) {
            return false;
        }
        return this.m;
    }

    public final boolean r0() {
        if (d() == null) {
            return false;
        }
        d().i().J(null);
        return false;
    }

    public ListenableFuture s0(final C0011i c0011i) {
        wo woVarG0;
        String strO;
        b41.a("ImageCapture", "issueTakePicture");
        ArrayList arrayList = new ArrayList();
        if (this.C != null) {
            woVarG0 = g0(xo.c());
            if (woVarG0 == null) {
                return ri0.f(new IllegalArgumentException("ImageCapture cannot set empty CaptureBundle."));
            }
            List listA = woVarG0.a();
            if (listA == null) {
                return ri0.f(new IllegalArgumentException("ImageCapture has CaptureBundle with null capture stages"));
            }
            if (this.y == null && listA.size() > 1) {
                return ri0.f(new IllegalArgumentException("No CaptureProcessor can be found to process the images captured for multiple CaptureStages."));
            }
            if (listA.size() > this.x) {
                return ri0.f(new IllegalArgumentException("ImageCapture has CaptureStages > Max CaptureStage size"));
            }
            this.C.t(woVarG0);
            this.C.u(go.a(), new n.f() { // from class: xo0
                @Override // androidx.camera.core.n.f
                public final void a(String str, Throwable th) {
                    i.w0(c0011i, str, th);
                }
            });
            strO = this.C.o();
        } else {
            woVarG0 = g0(xo.c());
            if (woVarG0 == null) {
                return ri0.f(new IllegalArgumentException("ImageCapture cannot set empty CaptureBundle."));
            }
            List listA2 = woVarG0.a();
            if (listA2 == null) {
                return ri0.f(new IllegalArgumentException("ImageCapture has CaptureBundle with null capture stages"));
            }
            if (listA2.size() > 1) {
                return ri0.f(new IllegalArgumentException("ImageCapture have no CaptureProcess set with CaptureBundle size > 1."));
            }
            strO = null;
        }
        for (bq bqVar : woVarG0.a()) {
            ep.a aVar = new ep.a();
            aVar.p(this.v.g());
            aVar.e(this.v.d());
            aVar.a(this.A.p());
            aVar.f(this.F);
            if (i() == 256) {
                if (M.a()) {
                    aVar.d(ep.h, Integer.valueOf(c0011i.a));
                }
                aVar.d(ep.i, Integer.valueOf(c0011i.b));
            }
            aVar.e(bqVar.a().d());
            if (strO != null) {
                aVar.g(strO, Integer.valueOf(bqVar.getId()));
            }
            aVar.c(this.E);
            arrayList.add(aVar.h());
        }
        return L0(arrayList);
    }

    public String toString() {
        return "ImageCapture:" + j();
    }

    public final /* synthetic */ void u0(String str, kp0 kp0Var, Size size, i22 i22Var, i22.f fVar) {
        j jVar = this.G;
        List listD = jVar != null ? jVar.d() : Collections.emptyList();
        a0();
        if (q(str)) {
            this.A = d0(str, kp0Var, size);
            if (this.G != null) {
                Iterator it = listD.iterator();
                while (it.hasNext()) {
                    this.G.e((C0011i) it.next());
                }
            }
            K(this.A.m());
            u();
        }
    }

    public final /* synthetic */ void v0(String str, i22 i22Var, i22.f fVar) {
        if (!q(str)) {
            b0();
            return;
        }
        this.J.j();
        K(this.A.m());
        u();
        this.J.k();
    }

    @Override // androidx.camera.core.r
    public void y() {
        kp0 kp0Var = (kp0) g();
        this.v = ep.a.j(kp0Var).h();
        this.y = kp0Var.N(null);
        this.x = kp0Var.T(2);
        this.w = kp0Var.L(xo.c());
        this.z = kp0Var.V();
        rn1.h(d(), "Attached camera cannot be null");
        this.u = Executors.newFixedThreadPool(1, new e());
    }

    public final /* synthetic */ void y0(l lVar) {
        lVar.b(new mp0(4, "Not bound to a valid Camera [" + this + "]", null));
    }

    @Override // androidx.camera.core.r
    public void z() {
        P0();
    }
}
