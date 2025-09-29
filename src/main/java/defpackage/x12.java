package defpackage;

/* loaded from: classes.dex */
public class x12 {
    public final x12 a;
    public final Object b;
    public final Object c;
    public final int d;

    public x12(x12 x12Var, Object obj, Object obj2, int i, int i2) {
        this.a = x12Var;
        this.b = obj;
        this.c = obj2;
        this.d = i;
    }

    public void a(StringBuilder sb) {
        x12 x12Var = this.a;
        if (x12Var == null) {
            sb.append('$');
            return;
        }
        x12Var.a(sb);
        Object obj = this.c;
        if (obj == null) {
            sb.append(".null");
            return;
        }
        if (obj instanceof Integer) {
            sb.append('[');
            sb.append(((Integer) this.c).intValue());
            sb.append(']');
            return;
        }
        sb.append('.');
        String string = this.c.toString();
        for (int i = 0; i < string.length(); i++) {
            char cCharAt = string.charAt(i);
            if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'A' || cCharAt > 'Z') && ((cCharAt < 'a' || cCharAt > 'z') && cCharAt <= 128))) {
                for (int i2 = 0; i2 < string.length(); i2++) {
                    char cCharAt2 = string.charAt(i2);
                    if (cCharAt2 == '\\') {
                        sb.append('\\');
                        sb.append('\\');
                        sb.append('\\');
                    } else if ((cCharAt2 >= '0' && cCharAt2 <= '9') || ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || ((cCharAt2 >= 'a' && cCharAt2 <= 'z') || cCharAt2 > 128))) {
                        sb.append(cCharAt2);
                    } else if (cCharAt2 == '\"') {
                        sb.append('\\');
                        sb.append('\\');
                        sb.append('\\');
                    } else {
                        sb.append('\\');
                        sb.append('\\');
                    }
                    sb.append(cCharAt2);
                }
                return;
            }
        }
        sb.append(string);
    }

    public String toString() {
        if (this.a == null) {
            return "$";
        }
        StringBuilder sb = new StringBuilder();
        a(sb);
        return sb.toString();
    }
}
