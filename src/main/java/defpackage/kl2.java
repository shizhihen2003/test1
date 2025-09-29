package defpackage;

import defpackage.ov;

/* loaded from: classes.dex */
public final class kl2 implements nj2, fq0, sd2 {
    public static final ov.a B;
    public static final ov.a C;
    public static final ov.a D;
    public static final ov.a E;
    public static final ov.a F;
    public static final ov.a G;
    public static final ov.a H;
    public final si1 A;

    static {
        Class cls = Integer.TYPE;
        B = ov.a.a("camerax.core.videoCapture.recordingFrameRate", cls);
        C = ov.a.a("camerax.core.videoCapture.bitRate", cls);
        D = ov.a.a("camerax.core.videoCapture.intraFrameInterval", cls);
        E = ov.a.a("camerax.core.videoCapture.audioBitRate", cls);
        F = ov.a.a("camerax.core.videoCapture.audioSampleRate", cls);
        G = ov.a.a("camerax.core.videoCapture.audioChannelCount", cls);
        H = ov.a.a("camerax.core.videoCapture.audioMinBufferSize", cls);
    }

    public kl2(si1 si1Var) {
        this.A = si1Var;
    }

    public int L() {
        return ((Integer) f(E)).intValue();
    }

    public int M() {
        return ((Integer) f(G)).intValue();
    }

    public int N() {
        return ((Integer) f(H)).intValue();
    }

    public int O() {
        return ((Integer) f(F)).intValue();
    }

    public int P() {
        return ((Integer) f(C)).intValue();
    }

    public int Q() {
        return ((Integer) f(D)).intValue();
    }

    public int R() {
        return ((Integer) f(B)).intValue();
    }

    @Override // defpackage.bv1
    public ov n() {
        return this.A;
    }

    @Override // defpackage.dq0
    public int p() {
        return 34;
    }
}
