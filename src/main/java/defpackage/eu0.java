package defpackage;

/* loaded from: classes.dex */
public final class eu0 {
    public int a;
    public int b;
    public int c;
    public long d;
    public String e;
    public String f;
    public String g;
    public int h;
    public eu0 i;

    public eu0() {
    }

    public boolean a(eu0 eu0Var) {
        int i = this.b;
        if (i != 1) {
            if (i != 15) {
                if (i == 12) {
                    return eu0Var.e.equals(this.e) && eu0Var.f.equals(this.f);
                }
                if (i != 13) {
                    switch (i) {
                        case 3:
                        case 4:
                            if (eu0Var.c != this.c) {
                                break;
                            }
                            break;
                        case 5:
                        case 6:
                            break;
                        case 7:
                        case 8:
                            break;
                        default:
                            if (!eu0Var.e.equals(this.e) || !eu0Var.f.equals(this.f) || !eu0Var.g.equals(this.g)) {
                                break;
                            }
                            break;
                    }
                    return false;
                }
            }
            return eu0Var.d == this.d;
        }
        return eu0Var.e.equals(this.e);
    }

    public void b(int i) {
        this.b = 3;
        this.c = i;
        this.h = (3 + i) & Integer.MAX_VALUE;
    }

    public void c(int i, String str, String str2, String str3) {
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = str3;
        if (i != 1 && i != 7 && i != 8) {
            if (i == 12) {
                this.h = (i + (str.hashCode() * str2.hashCode())) & Integer.MAX_VALUE;
                return;
            } else if (i != 13) {
                this.h = (i + (str.hashCode() * str2.hashCode() * str3.hashCode())) & Integer.MAX_VALUE;
                return;
            }
        }
        this.h = (i + str.hashCode()) & Integer.MAX_VALUE;
    }

    public eu0(int i, eu0 eu0Var) {
        this.a = i;
        this.b = eu0Var.b;
        this.c = eu0Var.c;
        this.d = eu0Var.d;
        this.e = eu0Var.e;
        this.f = eu0Var.f;
        this.g = eu0Var.g;
        this.h = eu0Var.h;
    }
}
