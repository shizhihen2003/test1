package defpackage;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class v01 {
    public final List a;
    public final w41 b;
    public final String c;
    public final long d;
    public final a e;
    public final long f;
    public final String g;
    public final List h;
    public final f5 i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final c5 q;
    public final d5 r;
    public final t4 s;
    public final List t;
    public final b u;
    public final boolean v;
    public final ef w;
    public final z60 x;

    public enum a {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum b {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public v01(List list, w41 w41Var, String str, long j, a aVar, long j2, String str2, List list2, f5 f5Var, int i, int i2, int i3, float f, float f2, float f3, float f4, c5 c5Var, d5 d5Var, List list3, b bVar, t4 t4Var, boolean z, ef efVar, z60 z60Var) {
        this.a = list;
        this.b = w41Var;
        this.c = str;
        this.d = j;
        this.e = aVar;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = f5Var;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = c5Var;
        this.r = d5Var;
        this.t = list3;
        this.u = bVar;
        this.s = t4Var;
        this.v = z;
        this.w = efVar;
        this.x = z60Var;
    }

    public ef a() {
        return this.w;
    }

    public w41 b() {
        return this.b;
    }

    public z60 c() {
        return this.x;
    }

    public long d() {
        return this.d;
    }

    public List e() {
        return this.t;
    }

    public a f() {
        return this.e;
    }

    public List g() {
        return this.h;
    }

    public b h() {
        return this.u;
    }

    public String i() {
        return this.c;
    }

    public long j() {
        return this.f;
    }

    public float k() {
        return this.p;
    }

    public float l() {
        return this.o;
    }

    public String m() {
        return this.g;
    }

    public List n() {
        return this.a;
    }

    public int o() {
        return this.l;
    }

    public int p() {
        return this.k;
    }

    public int q() {
        return this.j;
    }

    public float r() {
        return this.n / this.b.e();
    }

    public c5 s() {
        return this.q;
    }

    public d5 t() {
        return this.r;
    }

    public String toString() {
        return y("");
    }

    public t4 u() {
        return this.s;
    }

    public float v() {
        return this.m;
    }

    public f5 w() {
        return this.i;
    }

    public boolean x() {
        return this.v;
    }

    public String y(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i());
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        v01 v01VarT = this.b.t(j());
        if (v01VarT != null) {
            sb.append("\t\tParents: ");
            sb.append(v01VarT.i());
            v01 v01VarT2 = this.b.t(v01VarT.j());
            while (v01VarT2 != null) {
                sb.append("->");
                sb.append(v01VarT2.i());
                v01VarT2 = this.b.t(v01VarT2.j());
            }
            sb.append(str);
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        if (!g().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(g().size());
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        if (q() != 0 && p() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(q()), Integer.valueOf(p()), Integer.valueOf(o())));
        }
        if (!this.a.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (Object obj : this.a) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(obj);
                sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
        }
        return sb.toString();
    }
}
