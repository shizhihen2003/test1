package defpackage;

/* loaded from: classes.dex */
public abstract class a03 {
    public String a;
    public long b = 0;
    public long c = 0;
    public double d = 0.0d;
    public double e = 0.0d;
    public double f = 0.0d;
    public float g = 0.0f;
    public float h = 0.0f;
    public float i = 0.0f;
    public boolean j = false;

    public a03(String str) {
        this.a = str;
    }

    public final double a(a03 a03Var) {
        if (a03Var != null) {
            return l03.a(this.e, this.d, a03Var.e, a03Var.d);
        }
        return 0.0d;
    }
}
