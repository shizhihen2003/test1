package defpackage;

import android.graphics.Path;

/* loaded from: classes.dex */
public class d32 implements uw {
    public final boolean a;
    public final Path.FillType b;
    public final String c;
    public final s4 d;
    public final v4 e;
    public final boolean f;

    public d32(String str, boolean z, Path.FillType fillType, s4 s4Var, v4 v4Var, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = s4Var;
        this.e = v4Var;
        this.f = z2;
    }

    @Override // defpackage.uw
    public fw a(x51 x51Var, w41 w41Var, oc ocVar) {
        return new le0(x51Var, ocVar, this);
    }

    public s4 b() {
        return this.d;
    }

    public Path.FillType c() {
        return this.b;
    }

    public String d() {
        return this.c;
    }

    public v4 e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + '}';
    }
}
