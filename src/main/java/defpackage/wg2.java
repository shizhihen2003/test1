package defpackage;

import okhttp3.HttpUrl;

/* loaded from: classes.dex */
public class wg2 {
    public static final wg2 e = new wg2(0, null, 1443168256, 1);
    public static final wg2 f = new wg2(1, null, 1509950721, 1);
    public static final wg2 g = new wg2(2, null, 1124075009, 1);
    public static final wg2 h = new wg2(3, null, 1107297537, 1);
    public static final wg2 i = new wg2(4, null, 1392510721, 1);
    public static final wg2 j = new wg2(5, null, 1224736769, 1);
    public static final wg2 k = new wg2(6, null, 1174536705, 1);
    public static final wg2 l = new wg2(7, null, 1241579778, 1);
    public static final wg2 m = new wg2(8, null, 1141048066, 1);
    public final int a;
    public final char[] b;
    public final int c;
    public final int d;

    public wg2(int i2, char[] cArr, int i3, int i4) {
        this.a = i2;
        this.b = cArr;
        this.c = i3;
        this.d = i4;
    }

    public static wg2[] a(String str) {
        char[] charArray = str.toCharArray();
        int i2 = 1;
        int i3 = 1;
        int i4 = 0;
        while (true) {
            int i5 = i3 + 1;
            char c = charArray[i3];
            if (c == ')') {
                break;
            }
            if (c == 'L') {
                while (true) {
                    i3 = i5 + 1;
                    if (charArray[i5] == ';') {
                        break;
                    }
                    i5 = i3;
                }
                i4++;
            } else {
                if (c != '[') {
                    i4++;
                }
                i3 = i5;
            }
        }
        wg2[] wg2VarArr = new wg2[i4];
        int i6 = 0;
        while (charArray[i2] != ')') {
            wg2 wg2VarH = h(charArray, i2);
            wg2VarArr[i6] = wg2VarH;
            i2 += wg2VarH.d + (wg2VarH.a == 10 ? 2 : 0);
            i6++;
        }
        return wg2VarArr;
    }

    public static int b(String str) {
        int i2;
        int i3 = 1;
        int i4 = 1;
        int i5 = 1;
        while (true) {
            i2 = i4 + 1;
            char cCharAt = str.charAt(i4);
            if (cCharAt == ')') {
                break;
            }
            if (cCharAt == 'L') {
                while (true) {
                    i4 = i2 + 1;
                    if (str.charAt(i2) == ';') {
                        break;
                    }
                    i2 = i4;
                }
                i5++;
            } else {
                i5 = (cCharAt == 'D' || cCharAt == 'J') ? i5 + 2 : i5 + 1;
                i4 = i2;
            }
        }
        char cCharAt2 = str.charAt(i2);
        int i6 = i5 << 2;
        if (cCharAt2 == 'V') {
            i3 = 0;
        } else if (cCharAt2 == 'D' || cCharAt2 == 'J') {
            i3 = 2;
        }
        return i6 | i3;
    }

    public static wg2 g(String str) {
        return h(str.toCharArray(), 0);
    }

    public static wg2 h(char[] cArr, int i2) {
        char c;
        char c2 = cArr[i2];
        if (c2 == 'F') {
            return k;
        }
        if (c2 == 'S') {
            return i;
        }
        if (c2 == 'V') {
            return e;
        }
        if (c2 == 'I') {
            return j;
        }
        if (c2 == 'J') {
            return l;
        }
        if (c2 == 'Z') {
            return f;
        }
        if (c2 != '[') {
            switch (c2) {
                case 'B':
                    return h;
                case 'C':
                    return g;
                case 'D':
                    return m;
                default:
                    int i3 = 1;
                    while (cArr[i2 + i3] != ';') {
                        i3++;
                    }
                    return new wg2(10, cArr, i2 + 1, i3 - 1);
            }
        }
        int i4 = 1;
        while (true) {
            c = cArr[i2 + i4];
            if (c != '[') {
                break;
            }
            i4++;
        }
        if (c == 'L') {
            do {
                i4++;
            } while (cArr[i2 + i4] != ';');
        }
        return new wg2(9, cArr, i2, i4 + 1);
    }

    public String c() {
        switch (this.a) {
            case 0:
                return "void";
            case 1:
                return "boolean";
            case 2:
                return "char";
            case 3:
                return "byte";
            case 4:
                return "short";
            case 5:
                return "int";
            case 6:
                return "float";
            case 7:
                return "long";
            case 8:
                return "double";
            case 9:
                StringBuilder sb = new StringBuilder(h(this.b, this.c + e()).c());
                for (int iE = e(); iE > 0; iE--) {
                    sb.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                }
                return sb.toString();
            default:
                return new String(this.b, this.c, this.d).replace('/', '.');
        }
    }

    public String d() {
        return new String(this.b, this.c, this.d);
    }

    public final int e() {
        int i2 = 1;
        while (this.b[this.c + i2] == '[') {
            i2++;
        }
        return i2;
    }

    public String f() {
        return new String(this.b, this.c, this.d);
    }
}
