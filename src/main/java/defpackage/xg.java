package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import defpackage.ej0;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* loaded from: classes.dex */
public class xg implements vx1 {
    public static final a f = new a();
    public static final b g = new b();
    public final Context a;
    public final List b;
    public final b c;
    public final a d;
    public final dj0 e;

    public static class a {
        public ej0 a(ej0.a aVar, nj0 nj0Var, ByteBuffer byteBuffer, int i) {
            return new o62(aVar, nj0Var, byteBuffer, i);
        }
    }

    public static class b {
        public final Queue a = ck2.f(0);

        public synchronized oj0 a(ByteBuffer byteBuffer) {
            oj0 oj0Var;
            try {
                oj0Var = (oj0) this.a.poll();
                if (oj0Var == null) {
                    oj0Var = new oj0();
                }
            } catch (Throwable th) {
                throw th;
            }
            return oj0Var.p(byteBuffer);
        }

        public synchronized void b(oj0 oj0Var) {
            oj0Var.a();
            this.a.offer(oj0Var);
        }
    }

    public xg(Context context, List list, ee eeVar, r8 r8Var) {
        this(context, list, eeVar, r8Var, g, f);
    }

    public static int e(nj0 nj0Var, int i, int i2) {
        int iMin = Math.min(nj0Var.a() / i2, nj0Var.d() / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("Downsampling GIF, sampleSize: ");
            sb.append(iMax);
            sb.append(", target dimens: [");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            sb.append("], actual dimens: [");
            sb.append(nj0Var.d());
            sb.append("x");
            sb.append(nj0Var.a());
            sb.append("]");
        }
        return iMax;
    }

    public final ij0 c(ByteBuffer byteBuffer, int i, int i2, oj0 oj0Var, ji1 ji1Var) {
        long jB = v31.b();
        try {
            nj0 nj0VarC = oj0Var.c();
            if (nj0VarC.b() > 0 && nj0VarC.c() == 0) {
                Bitmap.Config config = ji1Var.c(pj0.a) == b00.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                ej0 ej0VarA = this.d.a(this.e, nj0VarC, byteBuffer, e(nj0VarC, i, i2));
                ej0VarA.e(config);
                ej0VarA.b();
                Bitmap bitmapA = ej0VarA.a();
                if (bitmapA == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Decoded GIF from stream in ");
                        sb.append(v31.a(jB));
                    }
                    return null;
                }
                ij0 ij0Var = new ij0(new fj0(this.a, ej0VarA, ui2.c(), i, i2, bitmapA));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Decoded GIF from stream in ");
                    sb2.append(v31.a(jB));
                }
                return ij0Var;
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Decoded GIF from stream in ");
                sb3.append(v31.a(jB));
            }
        }
    }

    @Override // defpackage.vx1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ij0 b(ByteBuffer byteBuffer, int i, int i2, ji1 ji1Var) {
        oj0 oj0VarA = this.c.a(byteBuffer);
        try {
            return c(byteBuffer, i, i2, oj0VarA, ji1Var);
        } finally {
            this.c.b(oj0VarA);
        }
    }

    @Override // defpackage.vx1
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, ji1 ji1Var) {
        return !((Boolean) ji1Var.c(pj0.b)).booleanValue() && com.bumptech.glide.load.a.g(this.b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    public xg(Context context, List list, ee eeVar, r8 r8Var, b bVar, a aVar) {
        this.a = context.getApplicationContext();
        this.b = list;
        this.d = aVar;
        this.e = new dj0(eeVar, r8Var);
        this.c = bVar;
    }
}
