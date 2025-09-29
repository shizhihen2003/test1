package defpackage;

import android.graphics.Paint;
import java.util.List;

/* loaded from: classes.dex */
public class m32 implements uw {
    public final String a;
    public final t4 b;
    public final List c;
    public final s4 d;
    public final v4 e;
    public final t4 f;
    public final b g;
    public final c h;
    public final float i;
    public final boolean j;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[c.values().length];
            b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap b() {
            int i = a.a[ordinal()];
            return i != 1 ? i != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    public enum c {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join b() {
            int i = a.b[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public m32(String str, t4 t4Var, List list, s4 s4Var, v4 v4Var, t4 t4Var2, b bVar, c cVar, float f, boolean z) {
        this.a = str;
        this.b = t4Var;
        this.c = list;
        this.d = s4Var;
        this.e = v4Var;
        this.f = t4Var2;
        this.g = bVar;
        this.h = cVar;
        this.i = f;
        this.j = z;
    }

    @Override // defpackage.uw
    public fw a(x51 x51Var, w41 w41Var, oc ocVar) {
        return new d82(x51Var, ocVar, this);
    }

    public b b() {
        return this.g;
    }

    public s4 c() {
        return this.d;
    }

    public t4 d() {
        return this.b;
    }

    public c e() {
        return this.h;
    }

    public List f() {
        return this.c;
    }

    public float g() {
        return this.i;
    }

    public String h() {
        return this.a;
    }

    public v4 i() {
        return this.e;
    }

    public t4 j() {
        return this.f;
    }

    public boolean k() {
        return this.j;
    }
}
