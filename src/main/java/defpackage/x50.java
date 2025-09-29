package defpackage;

/* loaded from: classes.dex */
public abstract class x50 {
    public static final x50 a = new a();
    public static final x50 b = new b();
    public static final x50 c = new e();
    public static final x50 d = new c();
    public static final x50 e;
    public static final x50 f;
    public static final x50 g;
    public static final hi1 h;
    public static final boolean i;

    public static class a extends x50 {
        @Override // defpackage.x50
        public g a(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        @Override // defpackage.x50
        public float b(int i, int i2, int i3, int i4) {
            if (Math.min(i2 / i4, i / i3) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r1);
        }
    }

    public static class b extends x50 {
        @Override // defpackage.x50
        public g a(int i, int i2, int i3, int i4) {
            return g.MEMORY;
        }

        @Override // defpackage.x50
        public float b(int i, int i2, int i3, int i4) {
            int iCeil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            return 1.0f / (r2 << (Math.max(1, Integer.highestOneBit(iCeil)) >= iCeil ? 0 : 1));
        }
    }

    public static class c extends x50 {
        @Override // defpackage.x50
        public g a(int i, int i2, int i3, int i4) {
            return b(i, i2, i3, i4) == 1.0f ? g.QUALITY : x50.c.a(i, i2, i3, i4);
        }

        @Override // defpackage.x50
        public float b(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, x50.c.b(i, i2, i3, i4));
        }
    }

    public static class d extends x50 {
        @Override // defpackage.x50
        public g a(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        @Override // defpackage.x50
        public float b(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    public static class e extends x50 {
        @Override // defpackage.x50
        public g a(int i, int i2, int i3, int i4) {
            return x50.i ? g.QUALITY : g.MEMORY;
        }

        @Override // defpackage.x50
        public float b(int i, int i2, int i3, int i4) {
            if (x50.i) {
                return Math.min(i3 / i, i4 / i2);
            }
            if (Math.max(i2 / i4, i / i3) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r2);
        }
    }

    public static class f extends x50 {
        @Override // defpackage.x50
        public g a(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        @Override // defpackage.x50
        public float b(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        e = dVar;
        f = new f();
        g = dVar;
        h = hi1.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        i = true;
    }

    public abstract g a(int i2, int i3, int i4, int i5);

    public abstract float b(int i2, int i3, int i4, int i5);
}
