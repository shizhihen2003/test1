package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import cn.leancloud.utils.NotificationCompat;
import com.facebook.common.util.ByteConstants;
import java.util.Map;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* loaded from: classes.dex */
public abstract class xc implements Cloneable {
    public boolean A;
    public boolean B;
    public boolean D;
    public int a;
    public Drawable e;
    public int f;
    public Drawable g;
    public int i;
    public boolean q;
    public Drawable s;
    public int t;
    public boolean x;
    public Resources.Theme y;
    public boolean z;
    public float b = 1.0f;
    public e40 c = e40.e;
    public po1 d = po1.NORMAL;
    public boolean j = true;
    public int m = -1;
    public int n = -1;
    public oz0 p = w80.c();
    public boolean r = true;
    public ji1 u = new ji1();
    public Map v = new ih();
    public Class w = Object.class;
    public boolean C = true;

    public static boolean F(int i, int i2) {
        return (i & i2) != 0;
    }

    public final boolean A() {
        return this.z;
    }

    public final boolean B() {
        return this.j;
    }

    public final boolean C() {
        return E(8);
    }

    public boolean D() {
        return this.C;
    }

    public final boolean E(int i) {
        return F(this.a, i);
    }

    public final boolean G() {
        return this.r;
    }

    public final boolean H() {
        return this.q;
    }

    public final boolean I() {
        return E(2048);
    }

    public final boolean J() {
        return ck2.u(this.n, this.m);
    }

    public xc K() {
        this.x = true;
        return T();
    }

    public xc L() {
        return P(x50.e, new oq());
    }

    public xc M() {
        return O(x50.d, new pq());
    }

    public xc N() {
        return O(x50.c, new pe0());
    }

    public final xc O(x50 x50Var, ag2 ag2Var) {
        return S(x50Var, ag2Var, false);
    }

    public final xc P(x50 x50Var, ag2 ag2Var) {
        if (this.z) {
            return clone().P(x50Var, ag2Var);
        }
        g(x50Var);
        return b0(ag2Var, false);
    }

    public xc Q(int i, int i2) {
        if (this.z) {
            return clone().Q(i, i2);
        }
        this.n = i;
        this.m = i2;
        this.a |= NotificationCompat.FLAG_GROUP_SUMMARY;
        return U();
    }

    public xc R(po1 po1Var) {
        if (this.z) {
            return clone().R(po1Var);
        }
        this.d = (po1) qn1.d(po1Var);
        this.a |= 8;
        return U();
    }

    public final xc S(x50 x50Var, ag2 ag2Var, boolean z) {
        xc xcVarZ = z ? Z(x50Var, ag2Var) : P(x50Var, ag2Var);
        xcVarZ.C = true;
        return xcVarZ;
    }

    public final xc T() {
        return this;
    }

    public final xc U() {
        if (this.x) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return T();
    }

    public xc V(hi1 hi1Var, Object obj) {
        if (this.z) {
            return clone().V(hi1Var, obj);
        }
        qn1.d(hi1Var);
        qn1.d(obj);
        this.u.e(hi1Var, obj);
        return U();
    }

    public xc W(oz0 oz0Var) {
        if (this.z) {
            return clone().W(oz0Var);
        }
        this.p = (oz0) qn1.d(oz0Var);
        this.a |= 1024;
        return U();
    }

    public xc X(float f) {
        if (this.z) {
            return clone().X(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.b = f;
        this.a |= 2;
        return U();
    }

    public xc Y(boolean z) {
        if (this.z) {
            return clone().Y(true);
        }
        this.j = !z;
        this.a |= 256;
        return U();
    }

    public final xc Z(x50 x50Var, ag2 ag2Var) {
        if (this.z) {
            return clone().Z(x50Var, ag2Var);
        }
        g(x50Var);
        return a0(ag2Var);
    }

    public xc a(xc xcVar) {
        if (this.z) {
            return clone().a(xcVar);
        }
        if (F(xcVar.a, 2)) {
            this.b = xcVar.b;
        }
        if (F(xcVar.a, 262144)) {
            this.A = xcVar.A;
        }
        if (F(xcVar.a, ByteConstants.MB)) {
            this.D = xcVar.D;
        }
        if (F(xcVar.a, 4)) {
            this.c = xcVar.c;
        }
        if (F(xcVar.a, 8)) {
            this.d = xcVar.d;
        }
        if (F(xcVar.a, 16)) {
            this.e = xcVar.e;
            this.f = 0;
            this.a &= -33;
        }
        if (F(xcVar.a, 32)) {
            this.f = xcVar.f;
            this.e = null;
            this.a &= -17;
        }
        if (F(xcVar.a, 64)) {
            this.g = xcVar.g;
            this.i = 0;
            this.a &= -129;
        }
        if (F(xcVar.a, 128)) {
            this.i = xcVar.i;
            this.g = null;
            this.a &= -65;
        }
        if (F(xcVar.a, 256)) {
            this.j = xcVar.j;
        }
        if (F(xcVar.a, NotificationCompat.FLAG_GROUP_SUMMARY)) {
            this.n = xcVar.n;
            this.m = xcVar.m;
        }
        if (F(xcVar.a, 1024)) {
            this.p = xcVar.p;
        }
        if (F(xcVar.a, 4096)) {
            this.w = xcVar.w;
        }
        if (F(xcVar.a, Segment.SIZE)) {
            this.s = xcVar.s;
            this.t = 0;
            this.a &= -16385;
        }
        if (F(xcVar.a, Http2.INITIAL_MAX_FRAME_SIZE)) {
            this.t = xcVar.t;
            this.s = null;
            this.a &= -8193;
        }
        if (F(xcVar.a, 32768)) {
            this.y = xcVar.y;
        }
        if (F(xcVar.a, 65536)) {
            this.r = xcVar.r;
        }
        if (F(xcVar.a, 131072)) {
            this.q = xcVar.q;
        }
        if (F(xcVar.a, 2048)) {
            this.v.putAll(xcVar.v);
            this.C = xcVar.C;
        }
        if (F(xcVar.a, 524288)) {
            this.B = xcVar.B;
        }
        if (!this.r) {
            this.v.clear();
            int i = this.a;
            this.q = false;
            this.a = i & (-133121);
            this.C = true;
        }
        this.a |= xcVar.a;
        this.u.d(xcVar.u);
        return U();
    }

    public xc a0(ag2 ag2Var) {
        return b0(ag2Var, true);
    }

    public xc b() {
        if (this.x && !this.z) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.z = true;
        return K();
    }

    public xc b0(ag2 ag2Var, boolean z) {
        if (this.z) {
            return clone().b0(ag2Var, z);
        }
        n60 n60Var = new n60(ag2Var, z);
        c0(Bitmap.class, ag2Var, z);
        c0(Drawable.class, n60Var, z);
        c0(BitmapDrawable.class, n60Var.c(), z);
        c0(fj0.class, new jj0(ag2Var), z);
        return U();
    }

    public xc c() {
        return Z(x50.e, new oq());
    }

    public xc c0(Class cls, ag2 ag2Var, boolean z) {
        if (this.z) {
            return clone().c0(cls, ag2Var, z);
        }
        qn1.d(cls);
        qn1.d(ag2Var);
        this.v.put(cls, ag2Var);
        int i = this.a;
        this.r = true;
        this.a = 67584 | i;
        this.C = false;
        if (z) {
            this.a = i | 198656;
            this.q = true;
        }
        return U();
    }

    @Override // 
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public xc clone() {
        try {
            xc xcVar = (xc) super.clone();
            ji1 ji1Var = new ji1();
            xcVar.u = ji1Var;
            ji1Var.d(this.u);
            ih ihVar = new ih();
            xcVar.v = ihVar;
            ihVar.putAll(this.v);
            xcVar.x = false;
            xcVar.z = false;
            return xcVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public xc d0(ag2... ag2VarArr) {
        return ag2VarArr.length > 1 ? b0(new jc1(ag2VarArr), true) : ag2VarArr.length == 1 ? a0(ag2VarArr[0]) : U();
    }

    public xc e(Class cls) {
        if (this.z) {
            return clone().e(cls);
        }
        this.w = (Class) qn1.d(cls);
        this.a |= 4096;
        return U();
    }

    public xc e0(boolean z) {
        if (this.z) {
            return clone().e0(z);
        }
        this.D = z;
        this.a |= ByteConstants.MB;
        return U();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof xc)) {
            return false;
        }
        xc xcVar = (xc) obj;
        return Float.compare(xcVar.b, this.b) == 0 && this.f == xcVar.f && ck2.d(this.e, xcVar.e) && this.i == xcVar.i && ck2.d(this.g, xcVar.g) && this.t == xcVar.t && ck2.d(this.s, xcVar.s) && this.j == xcVar.j && this.m == xcVar.m && this.n == xcVar.n && this.q == xcVar.q && this.r == xcVar.r && this.A == xcVar.A && this.B == xcVar.B && this.c.equals(xcVar.c) && this.d == xcVar.d && this.u.equals(xcVar.u) && this.v.equals(xcVar.v) && this.w.equals(xcVar.w) && ck2.d(this.p, xcVar.p) && ck2.d(this.y, xcVar.y);
    }

    public xc f(e40 e40Var) {
        if (this.z) {
            return clone().f(e40Var);
        }
        this.c = (e40) qn1.d(e40Var);
        this.a |= 4;
        return U();
    }

    public xc g(x50 x50Var) {
        return V(x50.h, qn1.d(x50Var));
    }

    public final e40 h() {
        return this.c;
    }

    public int hashCode() {
        return ck2.p(this.y, ck2.p(this.p, ck2.p(this.w, ck2.p(this.v, ck2.p(this.u, ck2.p(this.d, ck2.p(this.c, ck2.q(this.B, ck2.q(this.A, ck2.q(this.r, ck2.q(this.q, ck2.o(this.n, ck2.o(this.m, ck2.q(this.j, ck2.p(this.s, ck2.o(this.t, ck2.p(this.g, ck2.o(this.i, ck2.p(this.e, ck2.o(this.f, ck2.l(this.b)))))))))))))))))))));
    }

    public final int i() {
        return this.f;
    }

    public final Drawable j() {
        return this.e;
    }

    public final Drawable k() {
        return this.s;
    }

    public final int l() {
        return this.t;
    }

    public final boolean m() {
        return this.B;
    }

    public final ji1 n() {
        return this.u;
    }

    public final int o() {
        return this.m;
    }

    public final int p() {
        return this.n;
    }

    public final Drawable q() {
        return this.g;
    }

    public final int r() {
        return this.i;
    }

    public final po1 s() {
        return this.d;
    }

    public final Class t() {
        return this.w;
    }

    public final oz0 u() {
        return this.p;
    }

    public final float v() {
        return this.b;
    }

    public final Resources.Theme w() {
        return this.y;
    }

    public final Map x() {
        return this.v;
    }

    public final boolean y() {
        return this.D;
    }

    public final boolean z() {
        return this.A;
    }
}
