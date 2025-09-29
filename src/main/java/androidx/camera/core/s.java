package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.location.Location;
import android.media.AudioRecord;
import android.media.CamcorderProfile;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.s;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.b41;
import defpackage.fq0;
import defpackage.go;
import defpackage.i22;
import defpackage.kl2;
import defpackage.lr0;
import defpackage.mc1;
import defpackage.nc1;
import defpackage.nh;
import defpackage.nj2;
import defpackage.oj2;
import defpackage.ol2;
import defpackage.ov;
import defpackage.r10;
import defpackage.rn1;
import defpackage.si1;
import defpackage.tb2;
import defpackage.wm;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class s extends r {
    public static final e T = new e();
    public static final int[] U = {8, 6, 5, 4};
    public ListenableFuture A;
    public i22.b B;
    public MediaMuxer C;
    public final AtomicBoolean D;
    public int E;
    public int F;
    public Surface G;
    public volatile AudioRecord H;
    public volatile int I;
    public volatile boolean J;
    public int K;
    public int L;
    public int M;
    public r10 N;
    public volatile Uri O;
    public volatile ParcelFileDescriptor P;
    public final AtomicBoolean Q;
    public j R;
    public Throwable S;
    public final MediaCodec.BufferInfo m;
    public final Object n;
    public final AtomicBoolean o;
    public final AtomicBoolean p;
    public final AtomicBoolean q;
    public final MediaCodec.BufferInfo r;
    public final AtomicBoolean s;
    public final AtomicBoolean t;
    public HandlerThread u;
    public Handler v;
    public HandlerThread w;
    public Handler x;
    public MediaCodec y;
    public MediaCodec z;

    public class a implements i22.c {
        public final /* synthetic */ String a;
        public final /* synthetic */ Size b;

        public a(String str, Size size) {
            this.a = str;
            this.b = size;
        }

        @Override // i22.c
        public void a(i22 i22Var, i22.f fVar) {
            if (s.this.q(this.a)) {
                s.this.o0(this.a, this.b);
                s.this.u();
            }
        }
    }

    public static class b {
        public static int a(MediaCodec.CodecException codecException) {
            return codecException.getErrorCode();
        }
    }

    public static class c {
        public static MediaMuxer a(FileDescriptor fileDescriptor, int i) throws IOException {
            return new MediaMuxer(fileDescriptor, i);
        }
    }

    public static final class d implements nj2.a, fq0.a {
        public final nc1 a;

        public d() {
            this(nc1.P());
        }

        public static d f(ov ovVar) {
            return new d(nc1.Q(ovVar));
        }

        @Override // defpackage.cb0
        public mc1 b() {
            return this.a;
        }

        public s e() {
            if (b().c(fq0.g, null) == null || b().c(fq0.j, null) == null) {
                return new s(c());
            }
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }

        @Override // nj2.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public kl2 c() {
            return new kl2(si1.N(this.a));
        }

        public d h(int i) {
            b().o(kl2.E, Integer.valueOf(i));
            return this;
        }

        public d i(int i) {
            b().o(kl2.G, Integer.valueOf(i));
            return this;
        }

        public d j(int i) {
            b().o(kl2.H, Integer.valueOf(i));
            return this;
        }

        public d k(int i) {
            b().o(kl2.F, Integer.valueOf(i));
            return this;
        }

        public d l(int i) {
            b().o(kl2.C, Integer.valueOf(i));
            return this;
        }

        public d m(int i) {
            b().o(kl2.D, Integer.valueOf(i));
            return this;
        }

        public d n(Size size) {
            b().o(fq0.l, size);
            return this;
        }

        public d o(int i) {
            b().o(nj2.v, Integer.valueOf(i));
            return this;
        }

        public d p(int i) {
            b().o(fq0.g, Integer.valueOf(i));
            return this;
        }

        public d q(Class cls) {
            b().o(tb2.p, cls);
            if (b().c(tb2.o, null) == null) {
                r(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public d r(String str) {
            b().o(tb2.o, str);
            return this;
        }

        @Override // fq0.a
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public d a(Size size) {
            b().o(fq0.j, size);
            return this;
        }

        @Override // fq0.a
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public d d(int i) {
            b().o(fq0.h, Integer.valueOf(i));
            return this;
        }

        public d u(int i) {
            b().o(kl2.B, Integer.valueOf(i));
            return this;
        }

        public d(nc1 nc1Var) {
            this.a = nc1Var;
            Class cls = (Class) nc1Var.c(tb2.p, null);
            if (cls == null || cls.equals(s.class)) {
                q(s.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    public static final class e {
        public static final Size a;
        public static final kl2 b;

        static {
            Size size = new Size(1920, 1080);
            a = size;
            b = new d().u(30).l(8388608).m(1).h(64000).k(8000).i(1).j(1024).n(size).o(3).p(1).c();
        }

        public kl2 a() {
            return b;
        }
    }

    public static final class f {
        public Location a;
    }

    public interface g {
        void a(int i, String str, Throwable th);

        void b(i iVar);
    }

    public static final class h {
        public static final f g = new f();
        public final File a;
        public final FileDescriptor b;
        public final ContentResolver c;
        public final Uri d;
        public final ContentValues e;
        public final f f;

        public static final class a {
            public File a;
            public FileDescriptor b;
            public ContentResolver c;
            public Uri d;
            public ContentValues e;
            public f f;

            public a(File file) {
                this.a = file;
            }

            public h a() {
                return new h(this.a, this.b, this.c, this.d, this.e, this.f);
            }
        }

        public h(File file, FileDescriptor fileDescriptor, ContentResolver contentResolver, Uri uri, ContentValues contentValues, f fVar) {
            this.a = file;
            this.b = fileDescriptor;
            this.c = contentResolver;
            this.d = uri;
            this.e = contentValues;
            this.f = fVar == null ? g : fVar;
        }

        public ContentResolver a() {
            return this.c;
        }

        public ContentValues b() {
            return this.e;
        }

        public File c() {
            return this.a;
        }

        public FileDescriptor d() {
            return this.b;
        }

        public f e() {
            return this.f;
        }

        public Uri f() {
            return this.d;
        }

        public boolean g() {
            return c() != null;
        }

        public boolean h() {
            return d() != null;
        }

        public boolean i() {
            return (f() == null || a() == null || b() == null) ? false : true;
        }
    }

    public static class i {
        public Uri a;

        public i(Uri uri) {
            this.a = uri;
        }

        public Uri a() {
            return this.a;
        }
    }

    public enum j {
        VIDEO_ENCODER_INIT_STATUS_UNINITIALIZED,
        VIDEO_ENCODER_INIT_STATUS_INITIALIZED_FAILED,
        VIDEO_ENCODER_INIT_STATUS_INSUFFICIENT_RESOURCE,
        VIDEO_ENCODER_INIT_STATUS_RESOURCE_RECLAIMED
    }

    public static final class k implements g {
        public Executor a;
        public g b;

        public k(Executor executor, g gVar) {
            this.a = executor;
            this.b = gVar;
        }

        @Override // androidx.camera.core.s.g
        public void a(final int i, final String str, final Throwable th) {
            try {
                this.a.execute(new Runnable() { // from class: jl2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.e(i, str, th);
                    }
                });
            } catch (RejectedExecutionException unused) {
                b41.c("VideoCapture", "Unable to post to the supplied executor.");
            }
        }

        @Override // androidx.camera.core.s.g
        public void b(final i iVar) {
            try {
                this.a.execute(new Runnable() { // from class: il2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.f(iVar);
                    }
                });
            } catch (RejectedExecutionException unused) {
                b41.c("VideoCapture", "Unable to post to the supplied executor.");
            }
        }

        public final /* synthetic */ void e(int i, String str, Throwable th) {
            this.b.a(i, str, th);
        }

        public final /* synthetic */ void f(i iVar) {
            this.b.b(iVar);
        }
    }

    public s(kl2 kl2Var) {
        super(kl2Var);
        this.m = new MediaCodec.BufferInfo();
        this.n = new Object();
        this.o = new AtomicBoolean(true);
        this.p = new AtomicBoolean(true);
        this.q = new AtomicBoolean(true);
        this.r = new MediaCodec.BufferInfo();
        this.s = new AtomicBoolean(false);
        this.t = new AtomicBoolean(false);
        this.A = null;
        this.B = new i22.b();
        this.D = new AtomicBoolean(false);
        this.J = false;
        this.Q = new AtomicBoolean(true);
        this.R = j.VIDEO_ENCODER_INIT_STATUS_UNINITIALIZED;
    }

    public static MediaFormat X(kl2 kl2Var, Size size) {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", size.getWidth(), size.getHeight());
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", kl2Var.P());
        mediaFormatCreateVideoFormat.setInteger("frame-rate", kl2Var.R());
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", kl2Var.Q());
        return mediaFormatCreateVideoFormat;
    }

    public static /* synthetic */ void c0(boolean z, MediaCodec mediaCodec) {
        if (!z || mediaCodec == null) {
            return;
        }
        mediaCodec.release();
    }

    public static /* synthetic */ Object e0(AtomicReference atomicReference, nh.a aVar) {
        atomicReference.set(aVar);
        return "startRecording";
    }

    @Override // androidx.camera.core.r
    public void B() {
        i0();
        ListenableFuture listenableFuture = this.A;
        if (listenableFuture != null) {
            listenableFuture.addListener(new Runnable() { // from class: bl2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b0();
                }
            }, go.d());
        } else {
            b0();
        }
    }

    @Override // androidx.camera.core.r
    public void E() {
        i0();
    }

    @Override // androidx.camera.core.r
    public Size F(Size size) {
        if (this.G != null) {
            this.y.stop();
            this.y.release();
            this.z.stop();
            this.z.release();
            k0(false);
        }
        try {
            this.y = MediaCodec.createEncoderByType("video/avc");
            this.z = MediaCodec.createEncoderByType("audio/mp4a-latm");
            o0(f(), size);
            s();
            return size;
        } catch (IOException e2) {
            throw new IllegalStateException("Unable to create MediaCodec due to: " + e2.getCause());
        }
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public boolean g0(g gVar) throws IllegalStateException, MediaCodec.CryptoException {
        boolean zS0 = false;
        long j2 = 0;
        while (!zS0 && this.J) {
            if (this.p.get()) {
                this.p.set(false);
                this.J = false;
            }
            if (this.z != null && this.H != null) {
                try {
                    int iDequeueInputBuffer = this.z.dequeueInputBuffer(-1L);
                    if (iDequeueInputBuffer >= 0) {
                        ByteBuffer byteBufferY = Y(this.z, iDequeueInputBuffer);
                        byteBufferY.clear();
                        int i2 = this.H.read(byteBufferY, this.I);
                        if (i2 > 0) {
                            this.z.queueInputBuffer(iDequeueInputBuffer, 0, i2, System.nanoTime() / 1000, this.J ? 0 : 4);
                        }
                    }
                } catch (MediaCodec.CodecException e2) {
                    b41.e("VideoCapture", "audio dequeueInputBuffer CodecException " + e2.getMessage());
                } catch (IllegalStateException e3) {
                    b41.e("VideoCapture", "audio dequeueInputBuffer IllegalStateException " + e3.getMessage());
                }
                do {
                    int iDequeueOutputBuffer = this.z.dequeueOutputBuffer(this.r, 0L);
                    if (iDequeueOutputBuffer == -2) {
                        synchronized (this.n) {
                            try {
                                int iAddTrack = this.C.addTrack(this.z.getOutputFormat());
                                this.F = iAddTrack;
                                if (iAddTrack >= 0 && this.E >= 0) {
                                    b41.e("VideoCapture", "MediaMuxer start on audio encoder thread.");
                                    this.C.start();
                                    this.D.set(true);
                                }
                            } finally {
                            }
                        }
                    } else if (iDequeueOutputBuffer != -1) {
                        if (this.r.presentationTimeUs > j2) {
                            zS0 = s0(iDequeueOutputBuffer);
                            j2 = this.r.presentationTimeUs;
                        } else {
                            b41.k("VideoCapture", "Drops frame, current frame's timestamp " + this.r.presentationTimeUs + " is earlier that last frame " + j2);
                            this.z.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        }
                    }
                    if (iDequeueOutputBuffer >= 0) {
                    }
                } while (!zS0);
            }
        }
        try {
            b41.e("VideoCapture", "audioRecorder stop");
            this.H.stop();
        } catch (IllegalStateException e4) {
            gVar.a(1, "Audio recorder stop failed!", e4);
        }
        try {
            this.z.stop();
        } catch (IllegalStateException e5) {
            gVar.a(1, "Audio encoder stop failed!", e5);
        }
        b41.e("VideoCapture", "Audio encode thread end");
        this.o.set(true);
        return false;
    }

    public final AudioRecord V(kl2 kl2Var) {
        int i2 = this.K == 1 ? 16 : 12;
        try {
            int minBufferSize = AudioRecord.getMinBufferSize(this.L, i2, 2);
            if (minBufferSize <= 0) {
                minBufferSize = kl2Var.N();
            }
            int i3 = minBufferSize;
            AudioRecord audioRecord = new AudioRecord(5, this.L, i2, 2, i3 * 2);
            if (audioRecord.getState() != 1) {
                return null;
            }
            this.I = i3;
            b41.e("VideoCapture", "source: 5 audioSampleRate: " + this.L + " channelConfig: " + i2 + " audioFormat: 2 bufferSize: " + i3);
            return audioRecord;
        } catch (Exception e2) {
            b41.d("VideoCapture", "Exception, keep trying.", e2);
            return null;
        }
    }

    public final MediaFormat W() {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", this.L, this.K);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger("bitrate", this.M);
        return mediaFormatCreateAudioFormat;
    }

    public final ByteBuffer Y(MediaCodec mediaCodec, int i2) {
        return mediaCodec.getInputBuffer(i2);
    }

    public final ByteBuffer Z(MediaCodec mediaCodec, int i2) {
        return mediaCodec.getOutputBuffer(i2);
    }

    public final MediaMuxer a0(h hVar) throws Throwable {
        MediaMuxer mediaMuxerA;
        if (hVar.g()) {
            File fileC = hVar.c();
            this.O = Uri.fromFile(hVar.c());
            return new MediaMuxer(fileC.getAbsolutePath(), 0);
        }
        if (hVar.h()) {
            if (Build.VERSION.SDK_INT >= 26) {
                return c.a(hVar.d(), 0);
            }
            throw new IllegalArgumentException("Using a FileDescriptor to record a video is only supported for Android 8.0 or above.");
        }
        if (!hVar.i()) {
            throw new IllegalArgumentException("The OutputFileOptions should assign before recording");
        }
        this.O = hVar.a().insert(hVar.f(), hVar.b() != null ? new ContentValues(hVar.b()) : new ContentValues());
        if (this.O == null) {
            throw new IOException("Invalid Uri!");
        }
        try {
            if (Build.VERSION.SDK_INT < 26) {
                String strA = ol2.a(hVar.a(), this.O);
                b41.e("VideoCapture", "Saved Location Path: " + strA);
                mediaMuxerA = new MediaMuxer(strA, 0);
            } else {
                this.P = hVar.a().openFileDescriptor(this.O, "rw");
                mediaMuxerA = c.a(this.P.getFileDescriptor(), 0);
            }
            return mediaMuxerA;
        } catch (IOException e2) {
            this.O = null;
            throw e2;
        }
    }

    public final /* synthetic */ void f0() {
        this.A = null;
        if (d() != null) {
            o0(f(), c());
            u();
        }
    }

    @Override // androidx.camera.core.r
    public nj2 h(boolean z, oj2 oj2Var) {
        ov ovVarA = oj2Var.a(oj2.b.VIDEO_CAPTURE, 1);
        if (z) {
            ovVarA = ov.w(ovVarA, T.a());
        }
        if (ovVarA == null) {
            return null;
        }
        return o(ovVarA).c();
    }

    public final /* synthetic */ void h0(g gVar, String str, Size size, h hVar, nh.a aVar) {
        if (!r0(gVar, str, size, hVar)) {
            gVar.b(new i(this.O));
            this.O = null;
        }
        aVar.c(null);
    }

    public final void j0() {
        this.w.quitSafely();
        MediaCodec mediaCodec = this.z;
        if (mediaCodec != null) {
            mediaCodec.release();
            this.z = null;
        }
        if (this.H != null) {
            this.H.release();
            this.H = null;
        }
    }

    public final void k0(final boolean z) {
        r10 r10Var = this.N;
        if (r10Var == null) {
            return;
        }
        final MediaCodec mediaCodec = this.y;
        r10Var.c();
        this.N.i().addListener(new Runnable() { // from class: al2
            @Override // java.lang.Runnable
            public final void run() {
                s.c0(z, mediaCodec);
            }
        }, go.d());
        if (z) {
            this.y = null;
        }
        this.G = null;
        this.N = null;
    }

    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public final void b0() {
        this.u.quitSafely();
        j0();
        if (this.G != null) {
            k0(true);
        }
    }

    public final boolean m0(h hVar) {
        boolean z;
        b41.e("VideoCapture", "check Recording Result First Video Key Frame Write: " + this.s.get());
        if (this.s.get()) {
            z = true;
        } else {
            b41.e("VideoCapture", "The recording result has no key frame.");
            z = false;
        }
        if (hVar.g()) {
            File fileC = hVar.c();
            if (!z) {
                b41.e("VideoCapture", "Delete file.");
                fileC.delete();
            }
        } else if (hVar.i() && !z) {
            b41.e("VideoCapture", "Delete file.");
            if (this.O != null) {
                hVar.a().delete(this.O, null, null);
            }
        }
        return z;
    }

    public final void n0(Size size, String str) {
        try {
            for (int i2 : U) {
                if (CamcorderProfile.hasProfile(Integer.parseInt(str), i2)) {
                    CamcorderProfile camcorderProfile = CamcorderProfile.get(Integer.parseInt(str), i2);
                    if (size.getWidth() == camcorderProfile.videoFrameWidth && size.getHeight() == camcorderProfile.videoFrameHeight) {
                        this.K = camcorderProfile.audioChannels;
                        this.L = camcorderProfile.audioSampleRate;
                        this.M = camcorderProfile.audioBitRate;
                        return;
                    }
                }
            }
        } catch (NumberFormatException unused) {
            b41.e("VideoCapture", "The camera Id is not an integer because the camera may be a removable device. Use the default values for the audio related settings.");
        }
        kl2 kl2Var = (kl2) g();
        this.K = kl2Var.M();
        this.L = kl2Var.O();
        this.M = kl2Var.L();
    }

    @Override // androidx.camera.core.r
    public nj2.a o(ov ovVar) {
        return d.f(ovVar);
    }

    public void o0(String str, Size size) {
        kl2 kl2Var = (kl2) g();
        this.y.reset();
        this.R = j.VIDEO_ENCODER_INIT_STATUS_UNINITIALIZED;
        try {
            this.y.configure(X(kl2Var, size), (Surface) null, (MediaCrypto) null, 1);
            if (this.G != null) {
                k0(false);
            }
            final Surface surfaceCreateInputSurface = this.y.createInputSurface();
            this.G = surfaceCreateInputSurface;
            this.B = i22.b.o(kl2Var);
            r10 r10Var = this.N;
            if (r10Var != null) {
                r10Var.c();
            }
            lr0 lr0Var = new lr0(this.G, size, i());
            this.N = lr0Var;
            ListenableFuture listenableFutureI = lr0Var.i();
            Objects.requireNonNull(surfaceCreateInputSurface);
            listenableFutureI.addListener(new Runnable() { // from class: cl2
                @Override // java.lang.Runnable
                public final void run() {
                    surfaceCreateInputSurface.release();
                }
            }, go.d());
            this.B.h(this.N);
            this.B.f(new a(str, size));
            K(this.B.m());
            this.Q.set(true);
            n0(size, str);
            this.z.reset();
            this.z.configure(W(), (Surface) null, (MediaCrypto) null, 1);
            if (this.H != null) {
                this.H.release();
            }
            this.H = V(kl2Var);
            if (this.H == null) {
                b41.c("VideoCapture", "AudioRecord object cannot initialized correctly!");
                this.Q.set(false);
            }
            synchronized (this.n) {
                this.E = -1;
                this.F = -1;
            }
            this.J = false;
        } catch (MediaCodec.CodecException e2) {
            int iA = b.a(e2);
            String diagnosticInfo = e2.getDiagnosticInfo();
            if (iA == 1100) {
                b41.e("VideoCapture", "CodecException: code: " + iA + " diagnostic: " + diagnosticInfo);
                this.R = j.VIDEO_ENCODER_INIT_STATUS_INSUFFICIENT_RESOURCE;
            } else if (iA == 1101) {
                b41.e("VideoCapture", "CodecException: code: " + iA + " diagnostic: " + diagnosticInfo);
                this.R = j.VIDEO_ENCODER_INIT_STATUS_RESOURCE_RECLAIMED;
            }
            this.S = e2;
        } catch (IllegalArgumentException e3) {
            e = e3;
            this.R = j.VIDEO_ENCODER_INIT_STATUS_INITIALIZED_FAILED;
            this.S = e;
        } catch (IllegalStateException e4) {
            e = e4;
            this.R = j.VIDEO_ENCODER_INIT_STATUS_INITIALIZED_FAILED;
            this.S = e;
        }
    }

    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public void d0(final h hVar, final Executor executor, final g gVar) throws IllegalStateException {
        Location location;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            go.d().execute(new Runnable() { // from class: dl2
                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException {
                    this.a.d0(hVar, executor, gVar);
                }
            });
            return;
        }
        b41.e("VideoCapture", "startRecording");
        this.s.set(false);
        this.t.set(false);
        final k kVar = new k(executor, gVar);
        wm wmVarD = d();
        if (wmVarD == null) {
            kVar.a(5, "Not bound to a Camera [" + this + "]", null);
            return;
        }
        j jVar = this.R;
        if (jVar == j.VIDEO_ENCODER_INIT_STATUS_INSUFFICIENT_RESOURCE || jVar == j.VIDEO_ENCODER_INIT_STATUS_INITIALIZED_FAILED || jVar == j.VIDEO_ENCODER_INIT_STATUS_RESOURCE_RECLAIMED) {
            kVar.a(1, "Video encoder initialization failed before start recording ", this.S);
            return;
        }
        if (!this.q.get()) {
            kVar.a(3, "It is still in video recording!", null);
            return;
        }
        if (this.Q.get()) {
            try {
                if (this.H.getState() == 1) {
                    this.H.startRecording();
                }
            } catch (IllegalStateException e2) {
                b41.e("VideoCapture", "AudioRecorder cannot start recording, disable audio." + e2.getMessage());
                this.Q.set(false);
                j0();
            }
            if (this.H.getRecordingState() != 3) {
                b41.e("VideoCapture", "AudioRecorder startRecording failed - incorrect state: " + this.H.getRecordingState());
                this.Q.set(false);
                j0();
            }
        }
        final AtomicReference atomicReference = new AtomicReference();
        this.A = nh.a(new nh.c() { // from class: el2
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return s.e0(atomicReference, aVar);
            }
        });
        final nh.a aVar = (nh.a) rn1.g((nh.a) atomicReference.get());
        this.A.addListener(new Runnable() { // from class: fl2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.f0();
            }
        }, go.d());
        try {
            b41.e("VideoCapture", "videoEncoder start");
            this.y.start();
            if (this.Q.get()) {
                b41.e("VideoCapture", "audioEncoder start");
                this.z.start();
            }
            try {
                synchronized (this.n) {
                    try {
                        MediaMuxer mediaMuxerA0 = a0(hVar);
                        this.C = mediaMuxerA0;
                        rn1.g(mediaMuxerA0);
                        this.C.setOrientationHint(k(wmVarD));
                        f fVarE = hVar.e();
                        if (fVarE != null && (location = fVarE.a) != null) {
                            this.C.setLocation((float) location.getLatitude(), (float) fVarE.a.getLongitude());
                        }
                    } finally {
                    }
                }
                this.o.set(false);
                this.p.set(false);
                this.q.set(false);
                this.J = true;
                this.B.n();
                this.B.k(this.N);
                K(this.B.m());
                w();
                if (this.Q.get()) {
                    this.x.post(new Runnable() { // from class: gl2
                        @Override // java.lang.Runnable
                        public final void run() throws IllegalStateException, MediaCodec.CryptoException {
                            this.a.g0(kVar);
                        }
                    });
                }
                final String strF = f();
                final Size sizeC = c();
                this.v.post(new Runnable() { // from class: hl2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.h0(kVar, strF, sizeC, hVar, aVar);
                    }
                });
            } catch (IOException e3) {
                aVar.c(null);
                kVar.a(2, "MediaMuxer creation failed!", e3);
            }
        } catch (IllegalStateException e4) {
            aVar.c(null);
            kVar.a(1, "Audio/Video encoder start fail", e4);
        }
    }

    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public void i0() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            go.d().execute(new Runnable() { // from class: zk2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.i0();
                }
            });
            return;
        }
        b41.e("VideoCapture", "stopRecording");
        this.B.n();
        this.B.h(this.N);
        K(this.B.m());
        w();
        if (this.J) {
            if (this.Q.get()) {
                this.p.set(true);
            } else {
                this.o.set(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006e A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:19:0x0041, B:21:0x0057, B:23:0x005b, B:32:0x006e, B:33:0x0090, B:28:0x0062, B:30:0x006a), top: B:74:0x0041 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean r0(androidx.camera.core.s.g r8, java.lang.String r9, android.util.Size r10, androidx.camera.core.s.h r11) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.s.r0(androidx.camera.core.s$g, java.lang.String, android.util.Size, androidx.camera.core.s$h):boolean");
    }

    public final boolean s0(int i2) {
        ByteBuffer byteBufferZ = Z(this.z, i2);
        byteBufferZ.position(this.r.offset);
        if (this.D.get()) {
            try {
                MediaCodec.BufferInfo bufferInfo = this.r;
                if (bufferInfo.size <= 0 || bufferInfo.presentationTimeUs <= 0) {
                    b41.e("VideoCapture", "mAudioBufferInfo size: " + this.r.size + " presentationTimeUs: " + this.r.presentationTimeUs);
                } else {
                    synchronized (this.n) {
                        try {
                            if (!this.t.get()) {
                                b41.e("VideoCapture", "First audio sample written.");
                                this.t.set(true);
                            }
                            this.C.writeSampleData(this.F, byteBufferZ, this.r);
                        } finally {
                        }
                    }
                }
            } catch (Exception e2) {
                b41.c("VideoCapture", "audio error:size=" + this.r.size + "/offset=" + this.r.offset + "/timeUs=" + this.r.presentationTimeUs);
                e2.printStackTrace();
            }
        }
        this.z.releaseOutputBuffer(i2, false);
        return (this.r.flags & 4) != 0;
    }

    public final boolean t0(int i2) {
        if (i2 < 0) {
            b41.c("VideoCapture", "Output buffer should not have negative index: " + i2);
            return false;
        }
        ByteBuffer outputBuffer = this.y.getOutputBuffer(i2);
        if (outputBuffer == null) {
            b41.a("VideoCapture", "OutputBuffer was null.");
            return false;
        }
        if (this.D.get()) {
            MediaCodec.BufferInfo bufferInfo = this.m;
            if (bufferInfo.size > 0) {
                outputBuffer.position(bufferInfo.offset);
                MediaCodec.BufferInfo bufferInfo2 = this.m;
                outputBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                this.m.presentationTimeUs = System.nanoTime() / 1000;
                synchronized (this.n) {
                    try {
                        if (!this.s.get()) {
                            if ((this.m.flags & 1) != 0) {
                                b41.e("VideoCapture", "First video key frame written.");
                                this.s.set(true);
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putInt("request-sync", 0);
                                this.y.setParameters(bundle);
                            }
                        }
                        this.C.writeSampleData(this.E, outputBuffer, this.m);
                    } finally {
                    }
                }
            } else {
                b41.e("VideoCapture", "mVideoBufferInfo.size <= 0, index " + i2);
            }
        }
        this.y.releaseOutputBuffer(i2, false);
        return (this.m.flags & 4) != 0;
    }

    @Override // androidx.camera.core.r
    public void y() {
        this.u = new HandlerThread("CameraX-video encoding thread");
        this.w = new HandlerThread("CameraX-audio encoding thread");
        this.u.start();
        this.v = new Handler(this.u.getLooper());
        this.w.start();
        this.x = new Handler(this.w.getLooper());
    }
}
