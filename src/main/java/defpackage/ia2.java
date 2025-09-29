package defpackage;

/* loaded from: classes.dex */
public class ia2 {
    public final String[] a;
    public final int b;

    public ia2(int i) {
        this.b = i - 1;
        this.a = new String[i];
        a("$ref", 0, 4, 1185263);
        String str = ju0.c;
        a(str, 0, str.length(), ju0.c.hashCode());
    }

    public static String d(String str, int i, int i2) {
        char[] cArr = new char[i2];
        str.getChars(i, i2 + i, cArr, 0);
        return new String(cArr);
    }

    public String a(String str, int i, int i2, int i3) {
        return b(str, i, i2, i3, false);
    }

    public String b(String str, int i, int i2, int i3, boolean z) {
        int i4 = this.b & i3;
        String str2 = this.a[i4];
        if (str2 == null) {
            if (i2 != str.length()) {
                str = d(str, i, i2);
            }
            String strIntern = str.intern();
            this.a[i4] = strIntern;
            return strIntern;
        }
        if (i3 == str2.hashCode() && i2 == str2.length() && str.startsWith(str2, i)) {
            return str2;
        }
        String strD = d(str, i, i2);
        if (z) {
            this.a[i4] = strD;
        }
        return strD;
    }

    public String c(char[] cArr, int i, int i2, int i3) {
        int i4 = this.b & i3;
        String str = this.a[i4];
        if (str == null) {
            String strIntern = new String(cArr, i, i2).intern();
            this.a[i4] = strIntern;
            return strIntern;
        }
        if (i3 == str.hashCode() && i2 == str.length()) {
            for (int i5 = 0; i5 < i2; i5++) {
                if (cArr[i + i5] == str.charAt(i5)) {
                }
            }
            return str;
        }
        return new String(cArr, i, i2);
    }
}
