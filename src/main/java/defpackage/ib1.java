package defpackage;

/* loaded from: classes.dex */
public class ib1 {
    public final int a;
    public final int b;
    public boolean e;
    public final StringBuilder d = new StringBuilder();
    public int c = 0;

    public ib1(int i, int i2) {
        this.b = i;
        this.a = i2;
        this.e = i2 == 0;
    }

    public String a() {
        return this.d.length() != 0 ? this.d.substring(1) : "";
    }

    public void b(String str, int i) {
        int i2 = this.b;
        if (i < i2 || i >= i2 + this.a) {
            return;
        }
        if (!str.equals("arg" + this.c)) {
            this.e = true;
        }
        this.d.append(',');
        this.d.append(str);
        this.c++;
    }
}
