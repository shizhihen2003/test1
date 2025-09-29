package defpackage;

/* loaded from: classes2.dex */
public class x30 {
    public static final x30 c;
    public static final x30 d;
    public static final x30 e;
    public static final x30 f;
    public static final x30 g;
    public static final x30 h;
    public static final x30 i;
    public static final x30 j;
    public static final x30 k;
    public static final x30 l;
    public static final x30 m;
    public static final x30 n;
    public static final x30[] o;
    public final int a;
    public final boolean b;

    static {
        x30 x30Var = new x30(0, false);
        c = x30Var;
        x30 x30Var2 = new x30(1, true);
        d = x30Var2;
        x30 x30Var3 = new x30(2, false);
        e = x30Var3;
        x30 x30Var4 = new x30(3, true);
        f = x30Var4;
        x30 x30Var5 = new x30(4, false);
        g = x30Var5;
        x30 x30Var6 = new x30(5, true);
        h = x30Var6;
        x30 x30Var7 = new x30(6, false);
        i = x30Var7;
        x30 x30Var8 = new x30(7, true);
        j = x30Var8;
        x30 x30Var9 = new x30(8, false);
        k = x30Var9;
        x30 x30Var10 = new x30(9, true);
        l = x30Var10;
        x30 x30Var11 = new x30(10, false);
        m = x30Var11;
        x30 x30Var12 = new x30(10, true);
        n = x30Var12;
        o = new x30[]{x30Var, x30Var2, x30Var3, x30Var4, x30Var5, x30Var6, x30Var7, x30Var8, x30Var9, x30Var10, x30Var11, x30Var12};
    }

    public x30(int i2, boolean z) {
        this.a = i2;
        this.b = z;
    }

    public boolean a(x30 x30Var) {
        int i2 = this.a;
        int i3 = x30Var.a;
        return i2 < i3 || ((!this.b || l == this) && i2 == i3);
    }

    public x30 b() {
        return !this.b ? o[this.a + 1] : this;
    }
}
