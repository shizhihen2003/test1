package defpackage;

import cn.leancloud.im.v2.Conversation;
import cn.leancloud.websocket.OKWebSocketClient;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Calendar;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class bv0 extends ru0 {
    public final String x;
    public final int y;

    public bv0(String str) {
        this(str, ju0.f);
    }

    public static boolean J0(String str, int i, char[] cArr) {
        int length = cArr.length;
        if (length + i > str.length()) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (cArr[i2] != str.charAt(i + i2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean K0(char c, char c2, char c3, char c4, char c5, char c6, int i, int i2) {
        if (c >= '0' && c <= '9' && c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
            if (c5 == '0') {
                if (c6 < '1' || c6 > '9') {
                    return false;
                }
            } else if (c5 != '1' || (c6 != '0' && c6 != '1' && c6 != '2')) {
                return false;
            }
            if (i == 48) {
                return i2 >= 49 && i2 <= 57;
            }
            if (i != 49 && i != 50) {
                return i == 51 && (i2 == 48 || i2 == 49);
            }
            if (i2 >= 48 && i2 <= 57) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.qu0
    public double E(char c) throws NumberFormatException {
        int i;
        char cW;
        long j;
        int i2;
        int i3;
        double d;
        char cW2;
        this.r = 0;
        int i4 = this.e;
        int i5 = i4 + 1;
        char cW3 = W(i4);
        boolean z = cW3 == '\"';
        if (z) {
            cW3 = W(i5);
            i5 = i4 + 2;
        }
        boolean z2 = cW3 == '-';
        if (z2) {
            cW3 = W(i5);
            i5++;
        }
        if (cW3 >= '0') {
            char c2 = '9';
            if (cW3 <= '9') {
                long j2 = cW3 - '0';
                while (true) {
                    i = i5 + 1;
                    cW = W(i5);
                    if (cW < '0' || cW > '9') {
                        break;
                    }
                    j2 = (j2 * 10) + (cW - '0');
                    i5 = i;
                }
                if (cW == '.') {
                    int i6 = i5 + 2;
                    char cW4 = W(i);
                    if (cW4 < '0' || cW4 > '9') {
                        this.r = -1;
                        return 0.0d;
                    }
                    j2 = (j2 * 10) + (cW4 - '0');
                    long j3 = 10;
                    while (true) {
                        i = i6 + 1;
                        cW2 = W(i6);
                        if (cW2 < '0' || cW2 > c2) {
                            break;
                        }
                        j2 = (j2 * 10) + (cW2 - '0');
                        j3 *= 10;
                        i6 = i;
                        c2 = '9';
                    }
                    long j4 = j3;
                    cW = cW2;
                    j = j4;
                } else {
                    j = 1;
                }
                boolean z3 = cW == 'e' || cW == 'E';
                if (z3) {
                    int i7 = i + 1;
                    char cW5 = W(i);
                    if (cW5 == '+' || cW5 == '-') {
                        i += 2;
                        cW = W(i7);
                    } else {
                        i = i7;
                        cW = cW5;
                    }
                    while (cW >= '0' && cW <= '9') {
                        int i8 = i + 1;
                        char cW6 = W(i);
                        i = i8;
                        cW = cW6;
                    }
                }
                if (!z) {
                    i2 = this.e;
                    i3 = (i - i2) - 1;
                } else {
                    if (cW != '\"') {
                        this.r = -1;
                        return 0.0d;
                    }
                    int i9 = i + 1;
                    char cW7 = W(i);
                    i2 = this.e + 1;
                    i3 = (i9 - i2) - 2;
                    i = i9;
                    cW = cW7;
                }
                if (z3 || i3 >= 18) {
                    d = Double.parseDouble(H0(i2, i3));
                } else {
                    d = j2 / j;
                    if (z2) {
                        d = -d;
                    }
                }
                if (cW != c) {
                    this.r = -1;
                    return d;
                }
                this.e = i;
                this.d = W(i);
                this.r = 3;
                this.a = 16;
                return d;
            }
        }
        if (cW3 == 'n') {
            int i10 = i5 + 1;
            if (W(i5) == 'u') {
                int i11 = i5 + 2;
                if (W(i10) == 'l') {
                    int i12 = i5 + 3;
                    if (W(i11) == 'l') {
                        this.r = 5;
                        int i13 = i5 + 4;
                        char cW8 = W(i12);
                        if (z && cW8 == '\"') {
                            cW8 = W(i13);
                            i13 = i5 + 5;
                        }
                        while (cW8 != ',') {
                            if (cW8 == ']') {
                                this.e = i13;
                                this.d = W(i13);
                                this.r = 5;
                                this.a = 15;
                                return 0.0d;
                            }
                            if (!ru0.c0(cW8)) {
                                this.r = -1;
                                return 0.0d;
                            }
                            char cW9 = W(i13);
                            i13++;
                            cW8 = cW9;
                        }
                        this.e = i13;
                        this.d = W(i13);
                        this.r = 5;
                        this.a = 16;
                        return 0.0d;
                    }
                }
            }
        }
        this.r = -1;
        return 0.0d;
    }

    @Override // defpackage.ru0
    public final String H0(int i, int i2) {
        if (!j.b) {
            return this.x.substring(i, i2 + i);
        }
        char[] cArr = this.g;
        if (i2 < cArr.length) {
            this.x.getChars(i, i + i2, cArr, 0);
            return new String(this.g, 0, i2);
        }
        char[] cArr2 = new char[i2];
        this.x.getChars(i, i2 + i, cArr2, 0);
        return new String(cArr2);
    }

    @Override // defpackage.ru0
    public final char[] I0(int i, int i2) {
        if (j.b) {
            char[] cArr = this.g;
            if (i2 < cArr.length) {
                this.x.getChars(i, i2 + i, cArr, 0);
                return this.g;
            }
        }
        char[] cArr2 = new char[i2];
        this.x.getChars(i, i2 + i, cArr2, 0);
        return cArr2;
    }

    @Override // defpackage.qu0
    public String K(ia2 ia2Var) {
        int iIndexOf;
        if (!this.x.startsWith("\"@type\":\"", this.e) || (iIndexOf = this.x.indexOf(34, this.e + 9)) == -1) {
            return null;
        }
        int i = this.e + 9;
        this.e = i;
        int iCharAt = 0;
        while (i < iIndexOf) {
            iCharAt = (iCharAt * 31) + this.x.charAt(i);
            i++;
        }
        int i2 = this.e;
        String strT = T(i2, iIndexOf - i2, iCharAt, ia2Var);
        char cCharAt = this.x.charAt(iIndexOf + 1);
        if (cCharAt != ',' && cCharAt != ']') {
            return null;
        }
        int i3 = iIndexOf + 2;
        this.e = i3;
        this.d = this.x.charAt(i3);
        return strT;
    }

    public final boolean L0(char c, char c2, char c3, char c4, char c5, char c6) {
        if (c == '0') {
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        } else {
            if (c != '1') {
                if (c == '2' && c2 >= '0' && c2 <= '4') {
                }
                return false;
            }
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        }
        if (c3 < '0' || c3 > '5') {
            if (c3 != '6' || c4 != '0') {
                return false;
            }
        } else if (c4 < '0' || c4 > '9') {
            return false;
        }
        return (c5 < '0' || c5 > '5') ? c5 == '6' && c6 == '0' : c6 >= '0' && c6 <= '9';
    }

    @Override // defpackage.qu0
    public long M(char c) {
        int i;
        char cW;
        this.r = 0;
        int i2 = this.e;
        int i3 = i2 + 1;
        char cW2 = W(i2);
        boolean z = cW2 == '\"';
        if (z) {
            cW2 = W(i3);
            i3 = i2 + 2;
        }
        boolean z2 = cW2 == '-';
        if (z2) {
            cW2 = W(i3);
            i3++;
        }
        if (cW2 >= '0' && cW2 <= '9') {
            long j = cW2 - '0';
            while (true) {
                i = i3 + 1;
                cW = W(i3);
                if (cW < '0' || cW > '9') {
                    break;
                }
                j = (j * 10) + (cW - '0');
                i3 = i;
            }
            if (cW == '.') {
                this.r = -1;
                return 0L;
            }
            if (z) {
                if (cW != '\"') {
                    this.r = -1;
                    return 0L;
                }
                cW = W(i);
                i = i3 + 2;
            }
            if (j < 0 && (j != Long.MIN_VALUE || !z2)) {
                this.r = -1;
                return 0L;
            }
            while (cW != c) {
                if (!ru0.c0(cW)) {
                    this.r = -1;
                    return j;
                }
                cW = W(i);
                i++;
            }
            this.e = i;
            this.d = W(i);
            this.r = 3;
            this.a = 16;
            return z2 ? -j : j;
        }
        if (cW2 == 'n') {
            int i4 = i3 + 1;
            if (W(i3) == 'u') {
                int i5 = i3 + 2;
                if (W(i4) == 'l') {
                    int i6 = i3 + 3;
                    if (W(i5) == 'l') {
                        this.r = 5;
                        int i7 = i3 + 4;
                        char cW3 = W(i6);
                        if (z && cW3 == '\"') {
                            cW3 = W(i7);
                            i7 = i3 + 5;
                        }
                        while (cW3 != ',') {
                            if (cW3 == ']') {
                                this.e = i7;
                                this.d = W(i7);
                                this.r = 5;
                                this.a = 15;
                                return 0L;
                            }
                            if (!ru0.c0(cW3)) {
                                this.r = -1;
                                return 0L;
                            }
                            char cW4 = W(i7);
                            i7++;
                            cW3 = cW4;
                        }
                        this.e = i7;
                        this.d = W(i7);
                        this.r = 5;
                        this.a = 16;
                        return 0L;
                    }
                }
            }
        }
        this.r = -1;
        return 0L;
    }

    public boolean M0() {
        return N0(true);
    }

    public boolean N0(boolean z) {
        return O0(z, this.y - this.e);
    }

    public final boolean O0(boolean z, int i) throws NumberFormatException {
        int i2;
        boolean z2;
        char c;
        char cW;
        char c2;
        char c3;
        char c4;
        int i3;
        int i4;
        int i5;
        int i6;
        char c5;
        char c6;
        char cW2;
        char c7;
        char c8;
        char c9;
        int i7;
        char c10;
        char c11;
        char c12;
        char c13;
        int i8;
        char c14;
        char c15;
        char c16;
        int i9;
        int i10;
        char cW3;
        char cW4;
        char cW5;
        char cW6;
        char cW7;
        char cW8;
        if (i < 8) {
            return false;
        }
        char cW9 = W(this.e);
        char cW10 = W(this.e + 1);
        char cW11 = W(this.e + 2);
        int i11 = 3;
        char cW12 = W(this.e + 3);
        char cW13 = W(this.e + 4);
        int i12 = 5;
        char cW14 = W(this.e + 5);
        char cW15 = W(this.e + 6);
        char cW16 = W(this.e + 7);
        if (!z) {
            if (i > 13) {
                char cW17 = W((this.e + i) - 1);
                char cW18 = W((this.e + i) - 2);
                if (cW9 == '/' && cW10 == 'D' && cW11 == 'a' && cW12 == 't' && cW13 == 'e' && cW14 == '(' && cW17 == '/' && cW18 == ')') {
                    int i13 = -1;
                    for (int i14 = 6; i14 < i; i14++) {
                        char cW19 = W(this.e + i14);
                        if (cW19 != '+') {
                            if (cW19 < '0' || cW19 > '9') {
                                break;
                            }
                        } else {
                            i13 = i14;
                        }
                    }
                    if (i13 == -1) {
                        return false;
                    }
                    int i15 = this.e;
                    int i16 = i15 + 6;
                    long j = Long.parseLong(H0(i16, (i15 + i13) - i16));
                    Calendar calendar = Calendar.getInstance(this.p, this.q);
                    this.n = calendar;
                    calendar.setTimeInMillis(j);
                    this.a = 5;
                    return true;
                }
            }
            i12 = 5;
        }
        if (i == 8 || i == 14) {
            i2 = i12;
            z2 = false;
            c = ':';
        } else {
            if (!(i == 16 && ((cW8 = W(this.e + 10)) == 'T' || cW8 == ' ')) && (i != 17 || W(this.e + 6) == '-')) {
                if (i < 9) {
                    return false;
                }
                char cW20 = W(this.e + 8);
                char cW21 = W(this.e + 9);
                if ((cW13 == '-' && cW16 == '-') || (cW13 == '/' && cW16 == '/')) {
                    if (cW21 == ' ') {
                        c10 = cW14;
                        c11 = cW12;
                        c12 = cW9;
                        c13 = cW10;
                        c14 = '0';
                        i8 = 9;
                        cW10 = cW20;
                        c16 = cW15;
                        c15 = cW11;
                    } else {
                        c11 = cW12;
                        c12 = cW9;
                        i8 = 10;
                        c14 = cW20;
                        c16 = cW15;
                        c15 = cW11;
                        c10 = cW14;
                        c13 = cW10;
                        cW10 = cW21;
                    }
                } else if (cW13 == '-' && cW15 == '-') {
                    if (cW20 == ' ') {
                        c15 = cW11;
                        c16 = cW14;
                        c12 = cW9;
                        c13 = cW10;
                        c10 = '0';
                        i8 = 8;
                        cW10 = cW16;
                        c11 = cW12;
                        c14 = '0';
                    } else {
                        c15 = cW11;
                        c12 = cW9;
                        c10 = '0';
                        i8 = 9;
                        c16 = cW14;
                        c13 = cW10;
                        cW10 = cW20;
                        c14 = cW16;
                        c11 = cW12;
                    }
                } else if ((cW11 == '.' && cW14 == '.') || (cW11 == '-' && cW14 == '-')) {
                    c13 = cW16;
                    c11 = cW21;
                    c10 = cW12;
                    c14 = cW9;
                    i8 = 10;
                    c16 = cW13;
                    c12 = cW15;
                    c15 = cW20;
                } else if (cW20 == 'T') {
                    c10 = cW13;
                    c16 = cW14;
                    c12 = cW9;
                    c13 = cW10;
                    i8 = 8;
                    cW10 = cW16;
                    c11 = cW12;
                    c14 = cW15;
                    c15 = cW11;
                } else {
                    if (cW13 != 24180 && cW13 != 45380) {
                        return false;
                    }
                    if (cW16 != 26376 && cW16 != 50900) {
                        if (cW15 != 26376 && cW15 != 50900) {
                            return false;
                        }
                        if (cW20 == 26085 || cW20 == 51068) {
                            c15 = cW11;
                            c16 = cW14;
                            c12 = cW9;
                            c13 = cW10;
                            i8 = 10;
                            c10 = '0';
                            cW10 = cW16;
                            c11 = cW12;
                            c14 = '0';
                        } else {
                            if (cW21 != 26085 && cW21 != 51068) {
                                return false;
                            }
                            c15 = cW11;
                            c12 = cW9;
                            i8 = 10;
                            c10 = '0';
                            c16 = cW14;
                            c13 = cW10;
                            cW10 = cW20;
                            c14 = cW16;
                            c11 = cW12;
                        }
                    } else if (cW21 == 26085 || cW21 == 51068) {
                        c10 = cW14;
                        c11 = cW12;
                        c12 = cW9;
                        c13 = cW10;
                        i8 = 10;
                        c14 = '0';
                        cW10 = cW20;
                        c16 = cW15;
                        c15 = cW11;
                    } else {
                        if (W(this.e + 10) != 26085 && W(this.e + 10) != 51068) {
                            return false;
                        }
                        c11 = cW12;
                        c12 = cW9;
                        i8 = 11;
                        c14 = cW20;
                        c16 = cW15;
                        c15 = cW11;
                        c10 = cW14;
                        c13 = cW10;
                        cW10 = cW21;
                    }
                }
                if (!K0(c12, c13, c15, c11, c10, c16, c14, cW10)) {
                    return false;
                }
                P0(c12, c13, c15, c11, c10, c16, c14, cW10);
                char cW22 = W(this.e + i8);
                char c17 = 'T';
                if (cW22 == 'T') {
                    if (i == 16 && i8 == 8 && W(this.e + 15) == 'Z') {
                        char cW23 = W(this.e + i8 + 1);
                        char cW24 = W(this.e + i8 + 2);
                        char cW25 = W(this.e + i8 + 3);
                        char cW26 = W(this.e + i8 + 4);
                        char cW27 = W(this.e + i8 + 5);
                        char cW28 = W(this.e + i8 + 6);
                        if (!L0(cW23, cW24, cW25, cW26, cW27, cW28)) {
                            return false;
                        }
                        Q0(cW23, cW24, cW25, cW26, cW27, cW28);
                        this.n.set(14, 0);
                        if (this.n.getTimeZone().getRawOffset() != 0) {
                            String[] availableIDs = TimeZone.getAvailableIDs(0);
                            if (availableIDs.length > 0) {
                                this.n.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
                            }
                        }
                        this.a = 5;
                        return true;
                    }
                    c17 = 'T';
                }
                if (cW22 != c17 && (cW22 != ' ' || z)) {
                    if (cW22 == '\"' || cW22 == 26 || cW22 == 26085 || cW22 == 51068) {
                        this.n.set(11, 0);
                        this.n.set(12, 0);
                        this.n.set(13, 0);
                        this.n.set(14, 0);
                        int i17 = this.e + i8;
                        this.e = i17;
                        this.d = W(i17);
                        this.a = 5;
                        return true;
                    }
                    if ((cW22 != '+' && cW22 != '-') || this.y != i8 + 6 || W(this.e + i8 + 3) != ':' || W(this.e + i8 + 4) != '0' || W(this.e + i8 + 5) != '0') {
                        return false;
                    }
                    Q0('0', '0', '0', '0', '0', '0');
                    this.n.set(14, 0);
                    R0(cW22, W(this.e + i8 + 1), W(this.e + i8 + 2));
                    return true;
                }
                if (i < i8 + 9 || W(this.e + i8 + 3) != ':' || W(this.e + i8 + 6) != ':') {
                    return false;
                }
                char cW29 = W(this.e + i8 + 1);
                char cW30 = W(this.e + i8 + 2);
                char cW31 = W(this.e + i8 + 4);
                char cW32 = W(this.e + i8 + 5);
                char cW33 = W(this.e + i8 + 7);
                char cW34 = W(this.e + i8 + 8);
                if (!L0(cW29, cW30, cW31, cW32, cW33, cW34)) {
                    return false;
                }
                Q0(cW29, cW30, cW31, cW32, cW33, cW34);
                if (W(this.e + i8 + 9) == '.') {
                    int i18 = i8 + 11;
                    if (i < i18 || (cW5 = W(this.e + i8 + 10)) < '0' || cW5 > '9') {
                        return false;
                    }
                    int i19 = cW5 - '0';
                    if (i <= i18 || (cW7 = W(this.e + i8 + 11)) < '0' || cW7 > '9') {
                        i9 = 1;
                    } else {
                        i19 = (i19 * 10) + (cW7 - '0');
                        i9 = 2;
                    }
                    if (i9 != 2 || (cW6 = W(this.e + i8 + 12)) < '0' || cW6 > '9') {
                        i10 = i19;
                    } else {
                        i10 = (cW6 - '0') + (i19 * 10);
                        i9 = 3;
                    }
                } else {
                    i9 = -1;
                    i10 = 0;
                }
                this.n.set(14, i10);
                char cW35 = W(this.e + i8 + 10 + i9);
                if (cW35 == ' ') {
                    i9++;
                    cW35 = W(this.e + i8 + 10 + i9);
                }
                char c18 = cW35;
                if (c18 == '+' || c18 == '-') {
                    char cW36 = W(this.e + i8 + 10 + i9 + 1);
                    if (cW36 < '0' || cW36 > '1' || (cW3 = W(this.e + i8 + 10 + i9 + 2)) < '0' || cW3 > '9') {
                        return false;
                    }
                    char cW37 = W(this.e + i8 + 10 + i9 + 3);
                    char c19 = '3';
                    if (cW37 == ':') {
                        char cW38 = W(this.e + i8 + 10 + i9 + 4);
                        cW4 = W(this.e + i8 + 10 + i9 + 5);
                        if (cW38 == '4' && cW4 == '5') {
                            if (cW36 != '1' || (cW3 != '2' && cW3 != '3')) {
                                if (cW36 != '0') {
                                    return false;
                                }
                                if (cW3 != '5' && cW3 != '8') {
                                    return false;
                                }
                            }
                        } else if ((cW38 != '0' && cW38 != '3') || cW4 != '0') {
                            return false;
                        }
                        c19 = cW38;
                        i11 = 6;
                    } else {
                        if (cW37 == '0') {
                            char cW39 = W(this.e + i8 + 10 + i9 + 4);
                            if (cW39 != '0' && cW39 != '3') {
                                return false;
                            }
                            c19 = cW39;
                        } else {
                            if (cW37 != '3' || W(this.e + i8 + 10 + i9 + 4) != '0') {
                                if (cW37 == '4' && W(this.e + i8 + 10 + i9 + 4) == '5') {
                                    cW4 = '5';
                                    i11 = 5;
                                    c19 = '4';
                                } else {
                                    c19 = '0';
                                }
                            }
                            cW4 = '0';
                        }
                        i11 = 5;
                        cW4 = '0';
                    }
                    S0(c18, cW36, cW3, c19, cW4);
                } else if (c18 == 'Z') {
                    if (this.n.getTimeZone().getRawOffset() != 0) {
                        String[] availableIDs2 = TimeZone.getAvailableIDs(0);
                        if (availableIDs2.length > 0) {
                            this.n.setTimeZone(TimeZone.getTimeZone(availableIDs2[0]));
                        }
                    }
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                int i20 = i8 + 10 + i9 + i11;
                char cW40 = W(this.e + i20);
                if (cW40 != 26 && cW40 != '\"') {
                    return false;
                }
                int i21 = this.e + i20;
                this.e = i21;
                this.d = W(i21);
                this.a = 5;
                return true;
            }
            z2 = false;
            c = ':';
            i2 = 5;
        }
        if (z) {
            return z2;
        }
        char cW41 = W(this.e + 8);
        boolean z3 = cW13 == '-' && cW16 == '-';
        boolean z4 = z3 && i == 16;
        boolean z5 = z3 && i == 17;
        if (z5 || z4) {
            cW = W(this.e + 9);
            c2 = cW14;
            c3 = cW15;
            c4 = cW41;
        } else if (cW13 == '-' && cW15 == '-') {
            c3 = cW14;
            cW = cW16;
            c2 = '0';
            c4 = '0';
        } else {
            c2 = cW13;
            c3 = cW14;
            c4 = cW15;
            cW = cW16;
        }
        if (!K0(cW9, cW10, cW11, cW12, c2, c3, c4, cW)) {
            return false;
        }
        P0(cW9, cW10, cW11, cW12, c2, c3, c4, cW);
        if (i != 8) {
            char cW42 = W(this.e + 9);
            char cW43 = W(this.e + 10);
            char cW44 = W(this.e + 11);
            char cW45 = W(this.e + 12);
            char cW46 = W(this.e + 13);
            if ((z5 && cW43 == 'T' && cW46 == c && W(this.e + 16) == 'Z') || (z4 && ((cW43 == ' ' || cW43 == 'T') && cW46 == c))) {
                char cW47 = W(this.e + 14);
                cW2 = W(this.e + 15);
                c6 = cW47;
                c8 = cW44;
                c5 = cW45;
                c9 = '0';
                c7 = '0';
            } else {
                c5 = cW42;
                c6 = cW43;
                cW2 = cW44;
                c7 = cW46;
                c8 = cW41;
                c9 = cW45;
            }
            if (!L0(c8, c5, c6, cW2, c9, c7)) {
                return false;
            }
            if (i != 17 || z5) {
                i7 = 0;
            } else {
                char cW48 = W(this.e + 14);
                char cW49 = W(this.e + 15);
                char cW50 = W(this.e + 16);
                if (cW48 < '0' || cW48 > '9' || cW49 < '0' || cW49 > '9' || cW50 < '0' || cW50 > '9') {
                    return false;
                }
                i7 = ((cW48 - '0') * 100) + ((cW49 - '0') * 10) + (cW50 - '0');
            }
            i4 = ((c9 - '0') * 10) + (c7 - '0');
            i6 = ((c8 - '0') * 10) + (c5 - '0');
            i5 = i7;
            i3 = ((c6 - '0') * 10) + (cW2 - '0');
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        this.n.set(11, i6);
        this.n.set(12, i3);
        this.n.set(13, i4);
        this.n.set(14, i5);
        this.a = i2;
        return true;
    }

    public final void P0(char c, char c2, char c3, char c4, char c5, char c6, char c7, char c8) {
        Calendar calendar = Calendar.getInstance(this.p, this.q);
        this.n = calendar;
        calendar.set(1, ((c - '0') * OKWebSocketClient.CODE.NORMAL_CLOSE) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0'));
        this.n.set(2, (((c5 - '0') * 10) + (c6 - '0')) - 1);
        this.n.set(5, ((c7 - '0') * 10) + (c8 - '0'));
    }

    public void Q0(char c, char c2, char c3, char c4, char c5, char c6) {
        this.n.set(11, ((c - '0') * 10) + (c2 - '0'));
        this.n.set(12, ((c3 - '0') * 10) + (c4 - '0'));
        this.n.set(13, ((c5 - '0') * 10) + (c6 - '0'));
    }

    @Override // defpackage.ru0, defpackage.qu0
    public final String R() {
        char cW = W((this.j + this.i) - 1);
        int i = this.i;
        if (cW == 'L' || cW == 'S' || cW == 'B' || cW == 'F' || cW == 'D') {
            i--;
        }
        return H0(this.j, i);
    }

    public void R0(char c, char c2, char c3) {
        S0(c, c2, c3, '0', '0');
    }

    public void S0(char c, char c2, char c3, char c4, char c5) {
        int i = ((((c2 - '0') * 10) + (c3 - '0')) * Conversation.DEFAULT_CONVERSATION_EXPIRE_TIME_IN_MILLS) + ((((c4 - '0') * 10) + (c5 - '0')) * 60000);
        if (c == '-') {
            i = -i;
        }
        if (this.n.getTimeZone().getRawOffset() != i) {
            this.n.setTimeZone(new SimpleTimeZone(i, Integer.toString(i)));
        }
    }

    @Override // defpackage.ru0
    public final String T(int i, int i2, int i3, ia2 ia2Var) {
        return ia2Var.a(this.x, i, i2, i3);
    }

    @Override // defpackage.ru0
    public final void U(int i, char[] cArr, int i2, int i3) {
        this.x.getChars(i, i3 + i, cArr, i2);
    }

    @Override // defpackage.ru0
    public final boolean V(char[] cArr) {
        return J0(this.x, this.e, cArr);
    }

    @Override // defpackage.ru0
    public final char W(int i) {
        if (i >= this.y) {
            return (char) 26;
        }
        return this.x.charAt(i);
    }

    @Override // defpackage.ru0
    public final void X(int i, int i2, char[] cArr) {
        this.x.getChars(i, i2 + i, cArr, 0);
    }

    @Override // defpackage.ru0
    public final int a0(char c, int i) {
        return this.x.indexOf(c, i);
    }

    @Override // defpackage.ru0
    public boolean b0() {
        int i = this.e;
        int i2 = this.y;
        if (i != i2) {
            return this.d == 26 && i + 1 >= i2;
        }
        return true;
    }

    @Override // defpackage.ru0, defpackage.qu0
    public String d() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        int i2 = 1;
        int i3 = 0;
        while (i3 < this.e) {
            if (this.x.charAt(i3) == '\n') {
                i++;
                i2 = 1;
            }
            i3++;
            i2++;
        }
        sb.append("pos ");
        sb.append(this.e);
        sb.append(", line ");
        sb.append(i);
        sb.append(", column ");
        sb.append(i2);
        if (this.x.length() < 65535) {
            sb.append(this.x);
        } else {
            sb.append(this.x.substring(0, 65535));
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0104  */
    @Override // defpackage.ru0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m0(char[] r12) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv0.m0(char[]):boolean");
    }

    @Override // defpackage.ru0
    public Date n0(char[] cArr) {
        long j;
        Date date;
        char cW;
        char cW2;
        boolean z = false;
        this.r = 0;
        int i = this.e;
        char c = this.d;
        if (!J0(this.x, i, cArr)) {
            this.r = -2;
            return null;
        }
        int length = this.e + cArr.length;
        int i2 = length + 1;
        char cW3 = W(length);
        if (cW3 == '\"') {
            int iA0 = a0('\"', i2);
            if (iA0 == -1) {
                throw new ou0("unclosed str");
            }
            this.e = i2;
            if (!O0(false, iA0 - i2)) {
                this.e = i;
                this.r = -1;
                return null;
            }
            date = this.n.getTime();
            cW = W(iA0 + 1);
            this.e = i;
            while (cW != ',' && cW != '}') {
                if (!ru0.c0(cW)) {
                    this.r = -1;
                    return null;
                }
                int i3 = iA0 + 1;
                char cW4 = W(iA0 + 2);
                iA0 = i3;
                cW = cW4;
            }
            this.e = iA0 + 1;
            this.d = cW;
        } else {
            char c2 = '9';
            char c3 = '0';
            if (cW3 != '-' && (cW3 < '0' || cW3 > '9')) {
                this.r = -1;
                return null;
            }
            if (cW3 == '-') {
                cW3 = W(i2);
                i2 = length + 2;
                z = true;
            }
            if (cW3 < '0' || cW3 > '9') {
                j = 0;
            } else {
                long j2 = cW3 - '0';
                while (true) {
                    int i4 = i2 + 1;
                    cW2 = W(i2);
                    if (cW2 < c3 || cW2 > c2) {
                        break;
                    }
                    j2 = (j2 * 10) + (cW2 - '0');
                    i2 = i4;
                    c2 = '9';
                    c3 = '0';
                }
                if (cW2 == ',' || cW2 == '}') {
                    this.e = i2;
                }
                long j3 = j2;
                cW3 = cW2;
                j = j3;
            }
            if (j < 0) {
                this.r = -1;
                return null;
            }
            if (z) {
                j = -j;
            }
            date = new Date(j);
            cW = cW3;
        }
        if (cW == ',') {
            int i5 = this.e + 1;
            this.e = i5;
            this.d = W(i5);
            this.r = 3;
            this.a = 16;
            return date;
        }
        int i6 = this.e + 1;
        this.e = i6;
        char cW5 = W(i6);
        if (cW5 == ',') {
            this.a = 16;
            int i7 = this.e + 1;
            this.e = i7;
            this.d = W(i7);
        } else if (cW5 == ']') {
            this.a = 15;
            int i8 = this.e + 1;
            this.e = i8;
            this.d = W(i8);
        } else if (cW5 == '}') {
            this.a = 13;
            int i9 = this.e + 1;
            this.e = i9;
            this.d = W(i9);
        } else {
            if (cW5 != 26) {
                this.e = i;
                this.d = c;
                this.r = -1;
                return null;
            }
            this.a = 20;
        }
        this.r = 4;
        return date;
    }

    @Override // defpackage.ru0, defpackage.qu0
    public final char next() {
        int i = this.e + 1;
        this.e = i;
        char cCharAt = i >= this.y ? (char) 26 : this.x.charAt(i);
        this.d = cCharAt;
        return cCharAt;
    }

    @Override // defpackage.ru0, defpackage.qu0
    public final BigDecimal p() {
        char cW = W((this.j + this.i) - 1);
        int i = this.i;
        if (cW == 'L' || cW == 'S' || cW == 'B' || cW == 'F' || cW == 'D') {
            i--;
        }
        if (i > 65535) {
            throw new ou0("decimal overflow");
        }
        int i2 = this.j;
        char[] cArr = this.g;
        if (i < cArr.length) {
            this.x.getChars(i2, i2 + i, cArr, 0);
            return new BigDecimal(this.g, 0, i, MathContext.UNLIMITED);
        }
        char[] cArr2 = new char[i];
        this.x.getChars(i2, i2 + i, cArr2, 0);
        return new BigDecimal(cArr2, 0, i, MathContext.UNLIMITED);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007e, code lost:
    
        if (r13 != '.') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0080, code lost:
    
        r16.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0082, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0083, code lost:
    
        if (r7 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
    
        if (r13 == '\"') goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        r16.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0089, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        r13 = W(r12);
        r12 = r3 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0091, code lost:
    
        if (r4 >= 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0093, code lost:
    
        r16.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0095, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0098, code lost:
    
        if (r13 != r17) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009a, code lost:
    
        r16.e = r12;
        r16.d = W(r12);
        r16.r = 3;
        r16.a = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a7, code lost:
    
        if (r6 == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00aa, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00af, code lost:
    
        if (defpackage.ru0.c0(r13) == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b1, code lost:
    
        r13 = W(r12);
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b9, code lost:
    
        r16.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bb, code lost:
    
        if (r6 == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00be, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:?, code lost:
    
        return r4;
     */
    @Override // defpackage.qu0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int q(char r17) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv0.q(char):int");
    }

    @Override // defpackage.qu0
    public byte[] r() {
        if (this.a != 26) {
            return !this.m ? pn0.c(this.x, this.j + 1, this.i) : pn0.b(new String(this.g, 0, this.i));
        }
        int i = this.j + 1;
        int i2 = this.i;
        if (i2 % 2 != 0) {
            throw new ou0("illegal state. " + i2);
        }
        int i3 = i2 / 2;
        byte[] bArr = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i4 * 2) + i;
            char cCharAt = this.x.charAt(i5);
            char cCharAt2 = this.x.charAt(i5 + 1);
            char c = '7';
            int i6 = cCharAt - (cCharAt <= '9' ? '0' : '7');
            if (cCharAt2 <= '9') {
                c = '0';
            }
            bArr[i4] = (byte) ((i6 << 4) | (cCharAt2 - c));
        }
        return bArr;
    }

    @Override // defpackage.ru0, defpackage.qu0
    public final String t() {
        return !this.m ? H0(this.j + 1, this.i) : new String(this.g, 0, this.i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0063, code lost:
    
        if (r12 != '.') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
    
        r14.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
    
        if (r4 >= 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006a, code lost:
    
        r14.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006c, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
    
        if (r7 == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006f, code lost:
    
        if (r12 == '\"') goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0071, code lost:
    
        r14.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0073, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0074, code lost:
    
        r15 = r15 + 2;
        r12 = W(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007a, code lost:
    
        r11 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x007f, code lost:
    
        if (r12 == ',') goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0081, code lost:
    
        if (r12 != '}') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0088, code lost:
    
        if (defpackage.ru0.c0(r12) == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008a, code lost:
    
        r15 = r11 + 1;
        r12 = W(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0091, code lost:
    
        r14.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0093, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0094, code lost:
    
        r14.e = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009a, code lost:
    
        if (r12 != ',') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009c, code lost:
    
        r14.e = r11;
        r14.d = W(r11);
        r14.r = 3;
        r14.a = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a9, code lost:
    
        if (r3 == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ac, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ad, code lost:
    
        if (r12 != '}') goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00af, code lost:
    
        r14.e = r11;
        r8 = W(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b5, code lost:
    
        if (r8 != ',') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b7, code lost:
    
        r14.a = 16;
        r15 = r14.e + 1;
        r14.e = r15;
        r14.d = W(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c7, code lost:
    
        if (r8 != ']') goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c9, code lost:
    
        r14.a = 15;
        r15 = r14.e + 1;
        r14.e = r15;
        r14.d = W(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d9, code lost:
    
        if (r8 != '}') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00db, code lost:
    
        r14.a = 13;
        r15 = r14.e + 1;
        r14.e = r15;
        r14.d = W(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ed, code lost:
    
        if (r8 != 26) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00ef, code lost:
    
        r14.a = 20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f3, code lost:
    
        r14.r = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00fb, code lost:
    
        if (defpackage.ru0.c0(r8) == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00fd, code lost:
    
        r8 = r14.e + 1;
        r14.e = r8;
        r8 = W(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0107, code lost:
    
        r14.e = r1;
        r14.d = r2;
        r14.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x010d, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x010e, code lost:
    
        if (r3 == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0111, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x007a, code lost:
    
        r11 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:?, code lost:
    
        return r4;
     */
    @Override // defpackage.ru0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int t0(char[] r15) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv0.t0(char[]):int");
    }

    @Override // defpackage.ru0
    public long v0(char[] cArr) {
        int i;
        char cW;
        boolean z = false;
        this.r = 0;
        int i2 = this.e;
        char c = this.d;
        if (!J0(this.x, i2, cArr)) {
            this.r = -2;
            return 0L;
        }
        int length = this.e + cArr.length;
        int i3 = length + 1;
        char cW2 = W(length);
        boolean z2 = cW2 == '\"';
        if (z2) {
            cW2 = W(i3);
            i3 = length + 2;
        }
        if (cW2 == '-') {
            cW2 = W(i3);
            i3++;
            z = true;
        }
        if (cW2 < '0' || cW2 > '9') {
            this.e = i2;
            this.d = c;
            this.r = -1;
            return 0L;
        }
        long j = cW2 - '0';
        while (true) {
            i = i3 + 1;
            cW = W(i3);
            if (cW < '0' || cW > '9') {
                break;
            }
            j = (j * 10) + (cW - '0');
            i3 = i;
        }
        if (cW == '.') {
            this.r = -1;
            return 0L;
        }
        if (z2) {
            if (cW != '\"') {
                this.r = -1;
                return 0L;
            }
            cW = W(i);
            i = i3 + 2;
        }
        if (cW == ',' || cW == '}') {
            this.e = i - 1;
        }
        if (j < 0 && (j != Long.MIN_VALUE || !z)) {
            this.e = i2;
            this.d = c;
            this.r = -1;
            return 0L;
        }
        while (cW != ',') {
            if (cW == '}') {
                int i4 = 1;
                int i5 = this.e + 1;
                this.e = i5;
                char cW3 = W(i5);
                while (true) {
                    if (cW3 == ',') {
                        this.a = 16;
                        int i6 = this.e + i4;
                        this.e = i6;
                        this.d = W(i6);
                        break;
                    }
                    if (cW3 == ']') {
                        this.a = 15;
                        int i7 = this.e + i4;
                        this.e = i7;
                        this.d = W(i7);
                        break;
                    }
                    if (cW3 == '}') {
                        this.a = 13;
                        int i8 = this.e + i4;
                        this.e = i8;
                        this.d = W(i8);
                        break;
                    }
                    if (cW3 == 26) {
                        this.a = 20;
                        break;
                    }
                    if (!ru0.c0(cW3)) {
                        this.e = i2;
                        this.d = c;
                        this.r = -1;
                        return 0L;
                    }
                    int i9 = this.e + 1;
                    this.e = i9;
                    cW3 = W(i9);
                    i4 = 1;
                }
                this.r = 4;
                return z ? -j : j;
            }
            if (!ru0.c0(cW)) {
                this.r = -1;
                return 0L;
            }
            this.e = i;
            cW = W(i);
            i++;
        }
        int i10 = this.e + 1;
        this.e = i10;
        this.d = W(i10);
        this.r = 3;
        this.a = 16;
        return z ? -j : j;
    }

    @Override // defpackage.ru0
    public String w0(char[] cArr) {
        this.r = 0;
        int i = this.e;
        char c = this.d;
        while (!J0(this.x, this.e, cArr)) {
            if (!ru0.c0(this.d)) {
                this.r = -2;
                return G0();
            }
            next();
            while (ru0.c0(this.d)) {
                next();
            }
        }
        int length = this.e + cArr.length;
        int i2 = length + 1;
        char cW = W(length);
        int i3 = 0;
        if (cW != '\"') {
            while (ru0.c0(cW)) {
                i3++;
                int i4 = i2 + 1;
                char cW2 = W(i2);
                i2 = i4;
                cW = cW2;
            }
            if (cW != '\"') {
                this.r = -1;
                return G0();
            }
        }
        int iA0 = a0('\"', i2);
        if (iA0 == -1) {
            throw new ou0("unclosed str");
        }
        String strH0 = H0(i2, iA0 - i2);
        if (strH0.indexOf(92) != -1) {
            while (true) {
                int i5 = 0;
                for (int i6 = iA0 - 1; i6 >= 0 && W(i6) == '\\'; i6--) {
                    i5++;
                }
                if (i5 % 2 == 0) {
                    break;
                }
                iA0 = a0('\"', iA0 + 1);
            }
            int i7 = this.e;
            int length2 = iA0 - (((cArr.length + i7) + 1) + i3);
            strH0 = ru0.i0(I0(i7 + cArr.length + 1 + i3, length2), length2);
        }
        if ((this.c & cc0.TrimStringFieldValue.a) != 0) {
            strH0 = strH0.trim();
        }
        char cW3 = W(iA0 + 1);
        while (cW3 != ',' && cW3 != '}') {
            if (!ru0.c0(cW3)) {
                this.r = -1;
                return G0();
            }
            char cW4 = W(iA0 + 2);
            iA0++;
            cW3 = cW4;
        }
        this.e = iA0 + 1;
        this.d = cW3;
        if (cW3 == ',') {
            int i8 = iA0 + 2;
            this.e = i8;
            this.d = W(i8);
            this.r = 3;
            return strH0;
        }
        int i9 = iA0 + 2;
        this.e = i9;
        char cW5 = W(i9);
        if (cW5 == ',') {
            this.a = 16;
            int i10 = this.e + 1;
            this.e = i10;
            this.d = W(i10);
        } else if (cW5 == ']') {
            this.a = 15;
            int i11 = this.e + 1;
            this.e = i11;
            this.d = W(i11);
        } else if (cW5 == '}') {
            this.a = 13;
            int i12 = this.e + 1;
            this.e = i12;
            this.d = W(i12);
        } else {
            if (cW5 != 26) {
                this.e = i;
                this.d = c;
                this.r = -1;
                return G0();
            }
            this.a = 20;
        }
        this.r = 4;
        return strH0;
    }

    public bv0(String str, int i) {
        super(i);
        this.x = str;
        this.y = str.length();
        this.e = -1;
        next();
        if (this.d == 65279) {
            next();
        }
    }
}
