package defpackage;

import cn.leancloud.LCException;
import cn.leancloud.Messages;
import cn.leancloud.utils.NotificationCompat;
import com.facebook.hermes.intl.Constants;
import com.facebook.soloader.Elf64_Ehdr;
import com.google.protobuf.DescriptorProtos;
import java.io.Closeable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import okio.internal._BufferKt;

/* loaded from: classes.dex */
public abstract class ru0 implements qu0, Closeable {
    public static final ThreadLocal u = new ThreadLocal();
    public static final char[] v = ("\"" + ju0.c + "\":\"").toCharArray();
    public static final int[] w = new int[103];
    public int a;
    public int b;
    public int c;
    public char d;
    public int e;
    public int f;
    public char[] g;
    public int i;
    public int j;
    public boolean m;
    public String s;
    public Calendar n = null;
    public TimeZone p = ju0.a;
    public Locale q = ju0.b;
    public int r = 0;
    public int t = 0;

    static {
        for (int i = 48; i <= 57; i++) {
            w[i] = i - 48;
        }
        for (int i2 = 97; i2 <= 102; i2++) {
            w[i2] = i2 - 87;
        }
        for (int i3 = 65; i3 <= 70; i3++) {
            w[i3] = i3 - 55;
        }
    }

    public ru0(int i) {
        this.s = null;
        this.c = i;
        if ((i & cc0.InitStringFieldAsEmpty.a) != 0) {
            this.s = "";
        }
        char[] cArr = (char[]) u.get();
        this.g = cArr;
        if (cArr == null) {
            this.g = new char[NotificationCompat.FLAG_GROUP_SUMMARY];
        }
    }

    public static boolean c0(char c) {
        return c <= ' ' && (c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == '\f' || c == '\b');
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String i0(char[] r12, int r13) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru0.i0(char[], int):java.lang.String");
    }

    @Override // defpackage.qu0
    public final int A() {
        return this.a;
    }

    public final void A0(boolean z) {
        if (this.d != 'n') {
            throw new ou0("error parse null or new");
        }
        next();
        char c = this.d;
        if (c != 'u') {
            if (c != 'e') {
                throw new ou0("error parse new");
            }
            next();
            if (this.d != 'w') {
                throw new ou0("error parse new");
            }
            next();
            char c2 = this.d;
            if (c2 != ' ' && c2 != ',' && c2 != '}' && c2 != ']' && c2 != '\n' && c2 != '\r' && c2 != '\t' && c2 != 26 && c2 != '\f' && c2 != '\b') {
                throw new ou0("scan new error");
            }
            this.a = 9;
            return;
        }
        next();
        if (this.d != 'l') {
            throw new ou0("error parse null");
        }
        next();
        if (this.d != 'l') {
            throw new ou0("error parse null");
        }
        next();
        char c3 = this.d;
        if (c3 != ' ' && c3 != ',' && c3 != '}' && c3 != ']' && c3 != '\n' && c3 != '\r' && c3 != '\t' && c3 != 26 && ((c3 != ':' || !z) && c3 != '\f' && c3 != '\b')) {
            throw new ou0("scan null error");
        }
        this.a = 8;
    }

    @Override // defpackage.qu0
    public final boolean B(cc0 cc0Var) {
        return isEnabled(cc0Var.a);
    }

    public final void B0() {
        char next;
        char next2;
        this.j = this.e;
        this.m = false;
        while (true) {
            char next3 = next();
            if (next3 == '\'') {
                this.a = 4;
                next();
                return;
            }
            if (next3 != 26) {
                boolean z = true;
                if (next3 == '\\') {
                    if (!this.m) {
                        this.m = true;
                        int i = this.i;
                        char[] cArr = this.g;
                        if (i > cArr.length) {
                            char[] cArr2 = new char[i * 2];
                            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                            this.g = cArr2;
                        }
                        X(this.j + 1, this.i, this.g);
                    }
                    char next4 = next();
                    if (next4 == '\"') {
                        h0('\"');
                    } else if (next4 != '\'') {
                        if (next4 != 'F') {
                            if (next4 == '\\') {
                                h0('\\');
                            } else if (next4 == 'b') {
                                h0('\b');
                            } else if (next4 != 'f') {
                                if (next4 == 'n') {
                                    h0('\n');
                                } else if (next4 == 'r') {
                                    h0('\r');
                                } else if (next4 != 'x') {
                                    switch (next4) {
                                        case mute_VALUE:
                                            h0('/');
                                            break;
                                        case '0':
                                            h0((char) 0);
                                            break;
                                        case status_VALUE:
                                            h0((char) 1);
                                            break;
                                        case '2':
                                            h0((char) 2);
                                            break;
                                        case max_read_VALUE:
                                            h0((char) 3);
                                            break;
                                        case '4':
                                            h0((char) 4);
                                            break;
                                        case member_info_update_VALUE:
                                            h0((char) 5);
                                            break;
                                        case '6':
                                            h0((char) 6);
                                            break;
                                        case member_info_changed_VALUE:
                                            h0((char) 7);
                                            break;
                                        default:
                                            switch (next4) {
                                                case 't':
                                                    h0('\t');
                                                    break;
                                                case Messages.GenericCommand.LOGGEDINMESSAGE_FIELD_NUMBER /* 117 */:
                                                    h0((char) Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16));
                                                    break;
                                                case 'v':
                                                    h0((char) 11);
                                                    break;
                                                default:
                                                    this.d = next4;
                                                    throw new ou0("unclosed single-quote string");
                                            }
                                    }
                                } else {
                                    next = next();
                                    next2 = next();
                                    boolean z2 = (next >= '0' && next <= '9') || (next >= 'a' && next <= 'f') || (next >= 'A' && next <= 'F');
                                    if ((next2 < '0' || next2 > '9') && ((next2 < 'a' || next2 > 'f') && (next2 < 'A' || next2 > 'F'))) {
                                        z = false;
                                    }
                                    if (z2 && z) {
                                        int[] iArr = w;
                                        h0((char) ((iArr[next] * 16) + iArr[next2]));
                                    }
                                }
                            }
                        }
                        h0('\f');
                    } else {
                        h0('\'');
                    }
                } else if (this.m) {
                    int i2 = this.i;
                    char[] cArr3 = this.g;
                    if (i2 == cArr3.length) {
                        h0(next3);
                    } else {
                        this.i = i2 + 1;
                        cArr3[i2] = next3;
                    }
                } else {
                    this.i++;
                }
            } else {
                if (b0()) {
                    throw new ou0("unclosed single-quote string");
                }
                h0((char) 26);
            }
        }
        throw new ou0("invalid escape character \\x" + next + next2);
    }

    @Override // defpackage.qu0
    public String C(char c) {
        this.r = 0;
        char cW = W(this.e);
        if (cW == 'n') {
            if (W(this.e + 1) != 'u' || W(this.e + 2) != 'l' || W(this.e + 3) != 'l') {
                this.r = -1;
                return null;
            }
            if (W(this.e + 4) != c) {
                this.r = -1;
                return null;
            }
            int i = this.e + 5;
            this.e = i;
            this.d = W(i);
            this.r = 3;
            return null;
        }
        int i2 = 1;
        while (cW != '\"') {
            if (!c0(cW)) {
                this.r = -1;
                return G0();
            }
            cW = W(this.e + i2);
            i2++;
        }
        int i3 = this.e + i2;
        int iA0 = a0('\"', i3);
        if (iA0 == -1) {
            throw new ou0("unclosed str");
        }
        String strH0 = H0(this.e + i2, iA0 - i3);
        if (strH0.indexOf(92) != -1) {
            while (true) {
                int i4 = 0;
                for (int i5 = iA0 - 1; i5 >= 0 && W(i5) == '\\'; i5--) {
                    i4++;
                }
                if (i4 % 2 == 0) {
                    break;
                }
                iA0 = a0('\"', iA0 + 1);
            }
            int i6 = iA0 - i3;
            strH0 = i0(I0(this.e + 1, i6), i6);
        }
        int i7 = i2 + (iA0 - i3) + 1;
        int i8 = i7 + 1;
        char cW2 = W(this.e + i7);
        while (cW2 != c) {
            if (!c0(cW2)) {
                if (cW2 == ']') {
                    int i9 = this.e + i8;
                    this.e = i9;
                    this.d = W(i9);
                    this.r = -1;
                }
                return strH0;
            }
            cW2 = W(this.e + i8);
            i8++;
        }
        int i10 = this.e + i8;
        this.e = i10;
        this.d = W(i10);
        this.r = 3;
        this.a = 16;
        return strH0;
    }

    public String C0(ia2 ia2Var, char c) {
        int i = 0;
        this.r = 0;
        char cW = W(this.e);
        if (cW == 'n') {
            if (W(this.e + 1) != 'u' || W(this.e + 2) != 'l' || W(this.e + 3) != 'l') {
                this.r = -1;
                return null;
            }
            if (W(this.e + 4) != c) {
                this.r = -1;
                return null;
            }
            int i2 = this.e + 5;
            this.e = i2;
            this.d = W(i2);
            this.r = 3;
            return null;
        }
        if (cW != '\"') {
            this.r = -1;
            return null;
        }
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cW2 = W(this.e + i3);
            if (cW2 == '\"') {
                int i5 = this.e;
                int i6 = i5 + 1;
                String strT = T(i6, ((i5 + i4) - i6) - 1, i, ia2Var);
                int i7 = i3 + 2;
                char cW3 = W(this.e + i4);
                while (cW3 != c) {
                    if (!c0(cW3)) {
                        this.r = -1;
                        return strT;
                    }
                    cW3 = W(this.e + i7);
                    i7++;
                }
                int i8 = this.e + i7;
                this.e = i8;
                this.d = W(i8);
                this.r = 3;
                return strT;
            }
            i = (i * 31) + cW2;
            if (cW2 == '\\') {
                this.r = -1;
                return null;
            }
            i3 = i4;
        }
    }

    @Override // defpackage.qu0
    public int D() {
        return this.c;
    }

    public final void D0() {
        if (this.d != 't') {
            throw new ou0("error parse true");
        }
        next();
        if (this.d != 'r') {
            throw new ou0("error parse true");
        }
        next();
        if (this.d != 'u') {
            throw new ou0("error parse true");
        }
        next();
        if (this.d != 'e') {
            throw new ou0("error parse true");
        }
        next();
        char c = this.d;
        if (c != ' ' && c != ',' && c != '}' && c != ']' && c != '\n' && c != '\r' && c != '\t' && c != 26 && c != '\f' && c != '\b' && c != ':' && c != '/') {
            throw new ou0("scan true error");
        }
        this.a = 6;
    }

    public void E0(TimeZone timeZone) {
        this.p = timeZone;
    }

    @Override // defpackage.qu0
    public final char F() {
        return this.d;
    }

    public void F0() {
        char c;
        next();
        char c2 = this.d;
        if (c2 == '/') {
            do {
                next();
                c = this.d;
                if (c == '\n') {
                    next();
                    return;
                }
            } while (c != 26);
            return;
        }
        if (c2 != '*') {
            throw new ou0("invalid comment");
        }
        next();
        while (true) {
            char c3 = this.d;
            if (c3 == 26) {
                return;
            }
            if (c3 == '*') {
                next();
                if (this.d == '/') {
                    next();
                    return;
                }
            } else {
                next();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0097 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0099 -> B:40:0x0089). Please report as a decompilation issue!!! */
    @Override // defpackage.qu0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.math.BigDecimal G(char r18) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru0.G(char):java.math.BigDecimal");
    }

    public final String G0() {
        return this.s;
    }

    public abstract String H0(int i, int i2);

    @Override // defpackage.qu0
    public final String I(ia2 ia2Var) {
        J();
        char c = this.d;
        if (c == '\"') {
            return n(ia2Var, '\"');
        }
        if (c == '\'') {
            if (B(cc0.AllowSingleQuotes)) {
                return n(ia2Var, '\'');
            }
            throw new ou0("syntax error");
        }
        if (c == '}') {
            next();
            this.a = 13;
            return null;
        }
        if (c == ',') {
            next();
            this.a = 16;
            return null;
        }
        if (c == 26) {
            this.a = 20;
            return null;
        }
        if (B(cc0.AllowUnQuotedFieldNames)) {
            return b(ia2Var);
        }
        throw new ou0("syntax error");
    }

    public abstract char[] I0(int i, int i2);

    @Override // defpackage.qu0
    public final void J() {
        while (true) {
            char c = this.d;
            if (c > '/') {
                return;
            }
            if (c == ' ' || c == '\r' || c == '\n' || c == '\t' || c == '\f' || c == '\b') {
                next();
            } else if (c != '/') {
                return;
            } else {
                F0();
            }
        }
    }

    @Override // defpackage.qu0
    public final void L() {
        this.i = 0;
    }

    @Override // defpackage.qu0
    public final void N() {
        g0(':');
    }

    @Override // defpackage.qu0
    public final String O() {
        return gv0.a(this.a);
    }

    @Override // defpackage.qu0
    public final Number P(boolean z) {
        char cW = W((this.j + this.i) - 1);
        try {
            return cW == 'F' ? Float.valueOf(Float.parseFloat(R())) : cW == 'D' ? Double.valueOf(Double.parseDouble(R())) : z ? p() : Double.valueOf(Y());
        } catch (NumberFormatException e) {
            throw new ou0(e.getMessage() + ", " + d());
        }
    }

    @Override // defpackage.qu0
    public final boolean Q() {
        return this.i == 4 && W(this.j + 1) == '$' && W(this.j + 2) == 'r' && W(this.j + 3) == 'e' && W(this.j + 4) == 'f';
    }

    @Override // defpackage.qu0
    public abstract String R();

    public abstract String T(int i, int i2, int i3, ia2 ia2Var);

    public abstract void U(int i, char[] cArr, int i2, int i3);

    public abstract boolean V(char[] cArr);

    public abstract char W(int i);

    public abstract void X(int i, int i2, char[] cArr);

    public double Y() {
        return Double.parseDouble(R());
    }

    public Calendar Z() {
        return this.n;
    }

    @Override // defpackage.qu0
    public final int a() {
        return this.b;
    }

    public abstract int a0(char c, int i);

    @Override // defpackage.qu0
    public final String b(ia2 ia2Var) {
        if (this.a == 1 && this.b == 0 && this.e == 1) {
            this.e = 0;
        }
        boolean[] zArr = pn0.d;
        int i = this.d;
        if (i < zArr.length && !zArr[i]) {
            throw new ou0("illegal identifier : " + this.d + d());
        }
        boolean[] zArr2 = pn0.e;
        this.j = this.e;
        this.i = 1;
        while (true) {
            char next = next();
            if (next < zArr2.length && !zArr2[next]) {
                break;
            }
            i = (i * 31) + next;
            this.i++;
        }
        this.d = W(this.e);
        this.a = 18;
        if (this.i == 4 && i == 3392903 && W(this.j) == 'n' && W(this.j + 1) == 'u' && W(this.j + 2) == 'l' && W(this.j + 3) == 'l') {
            return null;
        }
        return ia2Var == null ? H0(this.j, this.i) : T(this.j, this.i, i, ia2Var);
    }

    public abstract boolean b0();

    @Override // defpackage.qu0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        char[] cArr = this.g;
        if (cArr.length <= 8192) {
            u.set(cArr);
        }
        this.g = null;
    }

    @Override // defpackage.qu0
    public abstract String d();

    public void d0(String str, Object... objArr) {
        this.a = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005c -> B:11:0x002e). Please report as a decompilation issue!!! */
    @Override // defpackage.qu0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long e() {
        /*
            r13 = this;
            int r0 = r13.j
            r1 = -1
            r2 = 0
            if (r0 != r1) goto L8
            r13.j = r2
        L8:
            int r0 = r13.j
            int r1 = r13.i
            int r1 = r1 + r0
            char r3 = r13.W(r0)
            r4 = 45
            r5 = 1
            if (r3 != r4) goto L1d
            int r0 = r0 + 1
            r2 = -9223372036854775808
            r3 = r2
            r2 = r5
            goto L22
        L1d:
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L22:
            if (r0 >= r1) goto L30
            int r6 = r0 + 1
            char r0 = r13.W(r0)
            int r0 = r0 + (-48)
            int r0 = -r0
            long r7 = (long) r0
        L2e:
            r0 = r6
            goto L32
        L30:
            r7 = 0
        L32:
            if (r0 >= r1) goto L73
            int r6 = r0 + 1
            char r0 = r13.W(r0)
            r9 = 76
            if (r0 == r9) goto L72
            r9 = 83
            if (r0 == r9) goto L72
            r9 = 66
            if (r0 != r9) goto L47
            goto L72
        L47:
            int r0 = r0 + (-48)
            r9 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 < 0) goto L68
            r9 = 10
            long r7 = r7 * r9
            long r9 = (long) r0
            long r11 = r3 + r9
            int r0 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r0 < 0) goto L5e
            long r7 = r7 - r9
            goto L2e
        L5e:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r13.R()
            r0.<init>(r1)
            throw r0
        L68:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r13.R()
            r0.<init>(r1)
            throw r0
        L72:
            r0 = r6
        L73:
            if (r2 == 0) goto L85
            int r1 = r13.j
            int r1 = r1 + r5
            if (r0 <= r1) goto L7b
            return r7
        L7b:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r13.R()
            r0.<init>(r1)
            throw r0
        L85:
            long r0 = -r7
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru0.e():long");
    }

    public final boolean e0(char[] cArr) {
        while (!V(cArr)) {
            if (!c0(this.d)) {
                return false;
            }
            next();
        }
        int length = this.e + cArr.length;
        this.e = length;
        char cW = W(length);
        this.d = cW;
        if (cW == '{') {
            next();
            this.a = 12;
        } else if (cW == '[') {
            next();
            this.a = 14;
        } else if (cW == 'S' && W(this.e + 1) == 'e' && W(this.e + 2) == 't' && W(this.e + 3) == '[') {
            int i = this.e + 3;
            this.e = i;
            this.d = W(i);
            this.a = 21;
        } else {
            i();
        }
        return true;
    }

    @Override // defpackage.qu0
    public boolean f() {
        int i = 0;
        while (true) {
            char cW = W(i);
            if (cW == 26) {
                this.a = 20;
                return true;
            }
            if (!c0(cW)) {
                return false;
            }
            i++;
        }
    }

    public final void f0() {
        while (c0(this.d)) {
            next();
        }
        char c = this.d;
        if (c == '_' || c == '$' || Character.isLetter(c)) {
            y0();
        } else {
            i();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6  */
    @Override // defpackage.qu0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean g(char r10) {
        /*
            r9 = this;
            r0 = 0
            r9.r = r0
            int r1 = r9.e
            char r1 = r9.W(r1)
            r2 = 116(0x74, float:1.63E-43)
            r3 = 5
            r4 = 101(0x65, float:1.42E-43)
            r5 = -1
            r6 = 3
            r7 = 2
            r8 = 1
            if (r1 != r2) goto L40
            int r1 = r9.e
            int r1 = r1 + r8
            char r1 = r9.W(r1)
            r2 = 114(0x72, float:1.6E-43)
            if (r1 != r2) goto L3d
            int r1 = r9.e
            int r1 = r1 + r7
            char r1 = r9.W(r1)
            r2 = 117(0x75, float:1.64E-43)
            if (r1 != r2) goto L3d
            int r1 = r9.e
            int r1 = r1 + r6
            char r1 = r9.W(r1)
            if (r1 != r4) goto L3d
            int r0 = r9.e
            int r0 = r0 + 4
            char r1 = r9.W(r0)
        L3b:
            r0 = r8
            goto L96
        L3d:
            r9.r = r5
            return r0
        L40:
            r2 = 102(0x66, float:1.43E-43)
            if (r1 != r2) goto L7b
            int r1 = r9.e
            int r1 = r1 + r8
            char r1 = r9.W(r1)
            r2 = 97
            if (r1 != r2) goto L78
            int r1 = r9.e
            int r1 = r1 + r7
            char r1 = r9.W(r1)
            r2 = 108(0x6c, float:1.51E-43)
            if (r1 != r2) goto L78
            int r1 = r9.e
            int r1 = r1 + r6
            char r1 = r9.W(r1)
            r2 = 115(0x73, float:1.61E-43)
            if (r1 != r2) goto L78
            int r1 = r9.e
            int r1 = r1 + 4
            char r1 = r9.W(r1)
            if (r1 != r4) goto L78
            int r1 = r9.e
            int r1 = r1 + r3
            char r1 = r9.W(r1)
            r3 = 6
            goto L96
        L78:
            r9.r = r5
            return r0
        L7b:
            r2 = 49
            if (r1 != r2) goto L88
            int r0 = r9.e
            int r0 = r0 + r8
            char r1 = r9.W(r0)
            r3 = r7
            goto L3b
        L88:
            r2 = 48
            if (r1 != r2) goto L95
            int r1 = r9.e
            int r1 = r1 + r8
            char r1 = r9.W(r1)
            r3 = r7
            goto L96
        L95:
            r3 = r8
        L96:
            if (r1 != r10) goto La6
            int r10 = r9.e
            int r10 = r10 + r3
            r9.e = r10
            char r10 = r9.W(r10)
            r9.d = r10
            r9.r = r6
            return r0
        La6:
            boolean r1 = c0(r1)
            if (r1 == 0) goto Lb7
            int r1 = r9.e
            int r2 = r3 + 1
            int r1 = r1 + r3
            char r1 = r9.W(r1)
            r3 = r2
            goto L96
        Lb7:
            r9.r = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru0.g(char):boolean");
    }

    public final void g0(char c) {
        this.i = 0;
        while (true) {
            char c2 = this.d;
            if (c2 == c) {
                next();
                i();
                return;
            }
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t' && c2 != '\f' && c2 != '\b') {
                throw new ou0("not match " + c + " - " + this.d + ", info : " + d());
            }
            next();
        }
    }

    @Override // defpackage.qu0
    public Locale getLocale() {
        return this.q;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00c5 -> B:51:0x00b4). Please report as a decompilation issue!!! */
    @Override // defpackage.qu0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float h(char r21) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru0.h(char):float");
    }

    public final void h0(char c) {
        int i = this.i;
        char[] cArr = this.g;
        if (i >= cArr.length) {
            int length = cArr.length * 2;
            if (length < i) {
                length = i + 1;
            }
            char[] cArr2 = new char[length];
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
            this.g = cArr2;
        }
        char[] cArr3 = this.g;
        int i2 = this.i;
        this.i = i2 + 1;
        cArr3[i2] = c;
    }

    @Override // defpackage.qu0
    public final void i() {
        this.i = 0;
        while (true) {
            this.b = this.e;
            char c = this.d;
            if (c == '/') {
                F0();
            } else {
                if (c == '\"') {
                    k();
                    return;
                }
                if (c == ',') {
                    next();
                    this.a = 16;
                    return;
                }
                if (c >= '0' && c <= '9') {
                    m();
                    return;
                }
                if (c != '-') {
                    switch (c) {
                        case '\b':
                        case '\t':
                        case '\n':
                        case '\f':
                        case '\r':
                        case ' ':
                            next();
                            break;
                        case '\'':
                            if (!B(cc0.AllowSingleQuotes)) {
                                throw new ou0("Feature.AllowSingleQuotes is false");
                            }
                            B0();
                            return;
                        case '(':
                            next();
                            this.a = 10;
                            return;
                        case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                            next();
                            this.a = 11;
                            return;
                        case count_VALUE:
                            next();
                            m();
                            return;
                        case '.':
                            next();
                            this.a = 25;
                            return;
                        case Elf64_Ehdr.e_shentsize /* 58 */:
                            next();
                            this.a = 17;
                            return;
                        case ';':
                            next();
                            this.a = 24;
                            return;
                        case 'N':
                        case kick_VALUE:
                        case reject_VALUE:
                        case Messages.GenericCommand.LOGGEDINMESSAGE_FIELD_NUMBER /* 117 */:
                            y0();
                            return;
                        case '[':
                            next();
                            this.a = 14;
                            return;
                        case ']':
                            next();
                            this.a = 15;
                            return;
                        case 'f':
                            k0();
                            return;
                        case Messages.GenericCommand.CONVMESSAGE_FIELD_NUMBER /* 110 */:
                            z0();
                            return;
                        case 't':
                            D0();
                            return;
                        case 'x':
                            x0();
                            return;
                        case '{':
                            next();
                            this.a = 12;
                            return;
                        case LCException.INVALID_EMAIL_ADDRESS /* 125 */:
                            next();
                            this.a = 13;
                            return;
                        default:
                            if (b0()) {
                                if (this.a == 20) {
                                    throw new ou0("EOF error");
                                }
                                this.a = 20;
                                int i = this.e;
                                this.b = i;
                                this.f = i;
                                return;
                            }
                            char c2 = this.d;
                            if (c2 > 31 && c2 != 127) {
                                d0("illegal.char", String.valueOf((int) c2));
                                next();
                                return;
                            } else {
                                next();
                                break;
                            }
                            break;
                    }
                } else {
                    m();
                    return;
                }
            }
        }
    }

    @Override // defpackage.qu0
    public final boolean isEnabled(int i) {
        return (i & this.c) != 0;
    }

    public long j0(char[] cArr) {
        this.r = 0;
        if (!V(cArr)) {
            this.r = -2;
            return 0L;
        }
        int length = cArr.length;
        int i = length + 1;
        if (W(this.e + length) != '\"') {
            this.r = -1;
            return 0L;
        }
        long j = -3750763034362895579L;
        while (true) {
            int i2 = i + 1;
            char cW = W(this.e + i);
            if (cW == '\"') {
                int i3 = i + 2;
                char cW2 = W(this.e + i2);
                if (cW2 == ',') {
                    int i4 = this.e + i3;
                    this.e = i4;
                    this.d = W(i4);
                    this.r = 3;
                    return j;
                }
                if (cW2 != '}') {
                    this.r = -1;
                    return 0L;
                }
                int i5 = i + 3;
                char cW3 = W(this.e + i3);
                if (cW3 == ',') {
                    this.a = 16;
                    int i6 = this.e + i5;
                    this.e = i6;
                    this.d = W(i6);
                } else if (cW3 == ']') {
                    this.a = 15;
                    int i7 = this.e + i5;
                    this.e = i7;
                    this.d = W(i7);
                } else if (cW3 == '}') {
                    this.a = 13;
                    int i8 = this.e + i5;
                    this.e = i8;
                    this.d = W(i8);
                } else {
                    if (cW3 != 26) {
                        this.r = -1;
                        return 0L;
                    }
                    this.a = 20;
                    this.e += i + 2;
                    this.d = (char) 26;
                }
                this.r = 4;
                return j;
            }
            j = (j ^ ((cW < 'A' || cW > 'Z') ? cW : cW + ' ')) * 1099511628211L;
            if (cW == '\\') {
                this.r = -1;
                return 0L;
            }
            i = i2;
        }
    }

    @Override // defpackage.qu0
    public final void k() {
        char next;
        char next2;
        this.j = this.e;
        this.m = false;
        while (true) {
            char next3 = next();
            if (next3 == '\"') {
                this.a = 4;
                this.d = next();
                return;
            }
            if (next3 != 26) {
                boolean z = true;
                if (next3 == '\\') {
                    if (!this.m) {
                        this.m = true;
                        int i = this.i;
                        char[] cArr = this.g;
                        if (i >= cArr.length) {
                            int length = cArr.length * 2;
                            if (i <= length) {
                                i = length;
                            }
                            char[] cArr2 = new char[i];
                            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                            this.g = cArr2;
                        }
                        X(this.j + 1, this.i, this.g);
                    }
                    char next4 = next();
                    if (next4 == '\"') {
                        h0('\"');
                    } else if (next4 != '\'') {
                        if (next4 != 'F') {
                            if (next4 == '\\') {
                                h0('\\');
                            } else if (next4 == 'b') {
                                h0('\b');
                            } else if (next4 != 'f') {
                                if (next4 == 'n') {
                                    h0('\n');
                                } else if (next4 == 'r') {
                                    h0('\r');
                                } else if (next4 != 'x') {
                                    switch (next4) {
                                        case mute_VALUE:
                                            h0('/');
                                            break;
                                        case '0':
                                            h0((char) 0);
                                            break;
                                        case status_VALUE:
                                            h0((char) 1);
                                            break;
                                        case '2':
                                            h0((char) 2);
                                            break;
                                        case max_read_VALUE:
                                            h0((char) 3);
                                            break;
                                        case '4':
                                            h0((char) 4);
                                            break;
                                        case member_info_update_VALUE:
                                            h0((char) 5);
                                            break;
                                        case '6':
                                            h0((char) 6);
                                            break;
                                        case member_info_changed_VALUE:
                                            h0((char) 7);
                                            break;
                                        default:
                                            switch (next4) {
                                                case 't':
                                                    h0('\t');
                                                    break;
                                                case Messages.GenericCommand.LOGGEDINMESSAGE_FIELD_NUMBER /* 117 */:
                                                    h0((char) Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16));
                                                    break;
                                                case 'v':
                                                    h0((char) 11);
                                                    break;
                                                default:
                                                    this.d = next4;
                                                    throw new ou0("unclosed string : " + next4);
                                            }
                                    }
                                } else {
                                    next = next();
                                    next2 = next();
                                    boolean z2 = (next >= '0' && next <= '9') || (next >= 'a' && next <= 'f') || (next >= 'A' && next <= 'F');
                                    if ((next2 < '0' || next2 > '9') && ((next2 < 'a' || next2 > 'f') && (next2 < 'A' || next2 > 'F'))) {
                                        z = false;
                                    }
                                    if (z2 && z) {
                                        int[] iArr = w;
                                        h0((char) ((iArr[next] * 16) + iArr[next2]));
                                    }
                                }
                            }
                        }
                        h0('\f');
                    } else {
                        h0('\'');
                    }
                } else if (this.m) {
                    int i2 = this.i;
                    char[] cArr3 = this.g;
                    if (i2 == cArr3.length) {
                        h0(next3);
                    } else {
                        this.i = i2 + 1;
                        cArr3[i2] = next3;
                    }
                } else {
                    this.i++;
                }
            } else {
                if (b0()) {
                    throw new ou0("unclosed string : " + next3);
                }
                h0((char) 26);
            }
        }
        throw new ou0("invalid escape character \\x" + next + next2);
    }

    public final void k0() {
        if (this.d != 'f') {
            throw new ou0("error parse false");
        }
        next();
        if (this.d != 'a') {
            throw new ou0("error parse false");
        }
        next();
        if (this.d != 'l') {
            throw new ou0("error parse false");
        }
        next();
        if (this.d != 's') {
            throw new ou0("error parse false");
        }
        next();
        if (this.d != 'e') {
            throw new ou0("error parse false");
        }
        next();
        char c = this.d;
        if (c != ' ' && c != ',' && c != '}' && c != ']' && c != '\n' && c != '\r' && c != '\t' && c != 26 && c != '\f' && c != '\b' && c != ':' && c != '/') {
            throw new ou0("scan false error");
        }
        this.a = 7;
    }

    @Override // defpackage.qu0
    public final int l() {
        int i;
        boolean z;
        int i2 = 0;
        if (this.j == -1) {
            this.j = 0;
        }
        int i3 = this.j;
        int i4 = this.i + i3;
        if (W(i3) == '-') {
            i3++;
            i = Integer.MIN_VALUE;
            z = true;
        } else {
            i = -2147483647;
            z = false;
        }
        if (i3 < i4) {
            i2 = -(W(i3) - '0');
            i3++;
        }
        while (i3 < i4) {
            int i5 = i3 + 1;
            char cW = W(i3);
            if (cW == 'L' || cW == 'S' || cW == 'B') {
                i3 = i5;
                break;
            }
            int i6 = cW - '0';
            if (i2 < -214748364) {
                throw new NumberFormatException(R());
            }
            int i7 = i2 * 10;
            if (i7 < i + i6) {
                throw new NumberFormatException(R());
            }
            i2 = i7 - i6;
            i3 = i5;
        }
        if (!z) {
            return -i2;
        }
        if (i3 > this.j + 1) {
            return i2;
        }
        throw new NumberFormatException(R());
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        r2 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.math.BigInteger l0(char[] r20) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru0.l0(char[]):java.math.BigInteger");
    }

    @Override // defpackage.qu0
    public final void m() {
        char c;
        boolean z;
        char c2;
        this.j = this.e;
        if (this.d == '-') {
            this.i++;
            next();
        }
        while (true) {
            c = this.d;
            if (c < '0' || c > '9') {
                break;
            }
            this.i++;
            next();
        }
        if (c == '.') {
            this.i++;
            next();
            while (true) {
                char c3 = this.d;
                if (c3 < '0' || c3 > '9') {
                    break;
                }
                this.i++;
                next();
            }
            z = true;
        } else {
            z = false;
        }
        int i = this.i;
        if (i > 65535) {
            throw new ou0("scanNumber overflow");
        }
        char c4 = this.d;
        if (c4 != 'L' && c4 != 'S' && c4 != 'B') {
            if (c4 == 'F' || c4 == 'D') {
                this.i = i + 1;
                next();
            } else if (c4 == 'e' || c4 == 'E') {
                this.i = i + 1;
                next();
                char c5 = this.d;
                if (c5 == '+' || c5 == '-') {
                    this.i++;
                    next();
                }
                while (true) {
                    c2 = this.d;
                    if (c2 < '0' || c2 > '9') {
                        break;
                    }
                    this.i++;
                    next();
                }
                if (c2 == 'D' || c2 == 'F') {
                    this.i++;
                    next();
                }
            }
            this.a = 3;
        }
        this.i = i + 1;
        next();
        if (!z) {
            this.a = 2;
            return;
        }
        this.a = 3;
    }

    public abstract boolean m0(char[] cArr);

    @Override // defpackage.qu0
    public final String n(ia2 ia2Var, char c) throws NumberFormatException {
        String strC;
        this.j = this.e;
        this.i = 0;
        boolean z = false;
        int i = 0;
        while (true) {
            char next = next();
            if (next == c) {
                this.a = 4;
                if (z) {
                    strC = ia2Var.c(this.g, 0, this.i, i);
                } else {
                    int i2 = this.j;
                    strC = T(i2 == -1 ? 0 : i2 + 1, this.i, i, ia2Var);
                }
                this.i = 0;
                next();
                return strC;
            }
            if (next == 26) {
                throw new ou0("unclosed.str");
            }
            if (next == '\\') {
                if (!z) {
                    int i3 = this.i;
                    char[] cArr = this.g;
                    if (i3 >= cArr.length) {
                        int length = cArr.length * 2;
                        if (i3 <= length) {
                            i3 = length;
                        }
                        char[] cArr2 = new char[i3];
                        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                        this.g = cArr2;
                    }
                    U(this.j + 1, this.g, 0, this.i);
                    z = true;
                }
                char next2 = next();
                if (next2 == '\"') {
                    i = (i * 31) + 34;
                    h0('\"');
                } else if (next2 != '\'') {
                    if (next2 != 'F') {
                        if (next2 == '\\') {
                            i = (i * 31) + 92;
                            h0('\\');
                        } else if (next2 == 'b') {
                            i = (i * 31) + 8;
                            h0('\b');
                        } else if (next2 != 'f') {
                            if (next2 == 'n') {
                                i = (i * 31) + 10;
                                h0('\n');
                            } else if (next2 == 'r') {
                                i = (i * 31) + 13;
                                h0('\r');
                            } else if (next2 != 'x') {
                                switch (next2) {
                                    case mute_VALUE:
                                        i = (i * 31) + 47;
                                        h0('/');
                                        break;
                                    case '0':
                                        i = (i * 31) + next2;
                                        h0((char) 0);
                                        break;
                                    case status_VALUE:
                                        i = (i * 31) + next2;
                                        h0((char) 1);
                                        break;
                                    case '2':
                                        i = (i * 31) + next2;
                                        h0((char) 2);
                                        break;
                                    case max_read_VALUE:
                                        i = (i * 31) + next2;
                                        h0((char) 3);
                                        break;
                                    case '4':
                                        i = (i * 31) + next2;
                                        h0((char) 4);
                                        break;
                                    case member_info_update_VALUE:
                                        i = (i * 31) + next2;
                                        h0((char) 5);
                                        break;
                                    case '6':
                                        i = (i * 31) + next2;
                                        h0((char) 6);
                                        break;
                                    case member_info_changed_VALUE:
                                        i = (i * 31) + next2;
                                        h0((char) 7);
                                        break;
                                    default:
                                        switch (next2) {
                                            case 't':
                                                i = (i * 31) + 9;
                                                h0('\t');
                                                break;
                                            case Messages.GenericCommand.LOGGEDINMESSAGE_FIELD_NUMBER /* 117 */:
                                                int i4 = Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16);
                                                i = (i * 31) + i4;
                                                h0((char) i4);
                                                break;
                                            case 'v':
                                                i = (i * 31) + 11;
                                                h0((char) 11);
                                                break;
                                            default:
                                                this.d = next2;
                                                throw new ou0("unclosed.str.lit");
                                        }
                                }
                            } else {
                                char next3 = next();
                                this.d = next3;
                                char next4 = next();
                                this.d = next4;
                                int[] iArr = w;
                                char c2 = (char) ((iArr[next3] * 16) + iArr[next4]);
                                i = (i * 31) + c2;
                                h0(c2);
                            }
                        }
                    }
                    i = (i * 31) + 12;
                    h0('\f');
                } else {
                    i = (i * 31) + 39;
                    h0('\'');
                }
            } else {
                i = (i * 31) + next;
                if (z) {
                    int i5 = this.i;
                    char[] cArr3 = this.g;
                    if (i5 == cArr3.length) {
                        h0(next);
                    } else {
                        this.i = i5 + 1;
                        cArr3[i5] = next;
                    }
                } else {
                    this.i++;
                }
            }
        }
    }

    public abstract Date n0(char[] cArr);

    @Override // defpackage.qu0
    public abstract char next();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:108:0x007b A[SYNTHETIC] */
    @Override // defpackage.qu0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r11) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru0.o(int):void");
    }

    public BigDecimal o0(char[] cArr) {
        int i;
        char cW;
        int length;
        int i2;
        this.r = 0;
        if (!V(cArr)) {
            this.r = -2;
            return null;
        }
        int length2 = cArr.length;
        int i3 = length2 + 1;
        char cW2 = W(this.e + length2);
        boolean z = cW2 == '\"';
        if (z) {
            cW2 = W(this.e + i3);
            i3 = length2 + 2;
        }
        if (cW2 == '-') {
            cW2 = W(this.e + i3);
            i3++;
        }
        if (cW2 < '0' || cW2 > '9') {
            if (cW2 != 'n' || W(this.e + i3) != 'u' || W(this.e + i3 + 1) != 'l' || W(this.e + i3 + 2) != 'l') {
                this.r = -1;
                return null;
            }
            this.r = 5;
            int i4 = i3 + 4;
            char cW3 = W(this.e + i3 + 3);
            if (z && cW3 == '\"') {
                cW3 = W(this.e + i4);
                i4 = i3 + 5;
            }
            while (cW3 != ',') {
                if (cW3 == '}') {
                    int i5 = this.e + i4;
                    this.e = i5;
                    this.d = W(i5);
                    this.r = 5;
                    this.a = 13;
                    return null;
                }
                if (!c0(cW3)) {
                    this.r = -1;
                    return null;
                }
                cW3 = W(this.e + i4);
                i4++;
            }
            int i6 = this.e + i4;
            this.e = i6;
            this.d = W(i6);
            this.r = 5;
            this.a = 16;
            return null;
        }
        while (true) {
            i = i3 + 1;
            cW = W(this.e + i3);
            if (cW < '0' || cW > '9') {
                break;
            }
            i3 = i;
        }
        if (cW == '.') {
            int i7 = i3 + 2;
            char cW4 = W(this.e + i);
            if (cW4 < '0' || cW4 > '9') {
                this.r = -1;
                return null;
            }
            while (true) {
                i = i7 + 1;
                cW = W(this.e + i7);
                if (cW < '0' || cW > '9') {
                    break;
                }
                i7 = i;
            }
        }
        if (cW == 'e' || cW == 'E') {
            int i8 = i + 1;
            cW = W(this.e + i);
            if (cW == '+' || cW == '-') {
                i += 2;
                cW = W(this.e + i8);
            } else {
                i = i8;
            }
            while (cW >= '0' && cW <= '9') {
                char cW5 = W(this.e + i);
                i++;
                cW = cW5;
            }
        }
        if (!z) {
            int i9 = this.e;
            length = cArr.length + i9;
            i2 = ((i9 + i) - length) - 1;
        } else {
            if (cW != '\"') {
                this.r = -1;
                return null;
            }
            int i10 = i + 1;
            char cW6 = W(this.e + i);
            int i11 = this.e;
            length = cArr.length + i11 + 1;
            i2 = ((i11 + i10) - length) - 2;
            i = i10;
            cW = cW6;
        }
        if (i2 > 65535) {
            throw new ou0("scan decimal overflow");
        }
        char[] cArrI0 = I0(length, i2);
        BigDecimal bigDecimal = new BigDecimal(cArrI0, 0, cArrI0.length, MathContext.UNLIMITED);
        if (cW == ',') {
            int i12 = this.e + i;
            this.e = i12;
            this.d = W(i12);
            this.r = 3;
            this.a = 16;
            return bigDecimal;
        }
        if (cW != '}') {
            this.r = -1;
            return null;
        }
        int i13 = i + 1;
        char cW7 = W(this.e + i);
        if (cW7 == ',') {
            this.a = 16;
            int i14 = this.e + i13;
            this.e = i14;
            this.d = W(i14);
        } else if (cW7 == ']') {
            this.a = 15;
            int i15 = this.e + i13;
            this.e = i15;
            this.d = W(i15);
        } else if (cW7 == '}') {
            this.a = 13;
            int i16 = this.e + i13;
            this.e = i16;
            this.d = W(i16);
        } else {
            if (cW7 != 26) {
                this.r = -1;
                return null;
            }
            this.a = 20;
            this.e += i;
            this.d = (char) 26;
        }
        this.r = 4;
        return bigDecimal;
    }

    @Override // defpackage.qu0
    public abstract BigDecimal p();

    public final double p0(char[] cArr) throws NumberFormatException {
        int i;
        char cW;
        long j;
        int length;
        int i2;
        double d;
        this.r = 0;
        if (!V(cArr)) {
            this.r = -2;
            return 0.0d;
        }
        int length2 = cArr.length;
        int i3 = length2 + 1;
        char cW2 = W(this.e + length2);
        boolean z = cW2 == '\"';
        if (z) {
            cW2 = W(this.e + i3);
            i3 = length2 + 2;
        }
        boolean z2 = cW2 == '-';
        if (z2) {
            cW2 = W(this.e + i3);
            i3++;
        }
        if (cW2 < '0' || cW2 > '9') {
            if (cW2 != 'n' || W(this.e + i3) != 'u' || W(this.e + i3 + 1) != 'l' || W(this.e + i3 + 2) != 'l') {
                this.r = -1;
                return 0.0d;
            }
            this.r = 5;
            int i4 = i3 + 4;
            char cW3 = W(this.e + i3 + 3);
            if (z && cW3 == '\"') {
                cW3 = W(this.e + i4);
                i4 = i3 + 5;
            }
            while (cW3 != ',') {
                if (cW3 == '}') {
                    int i5 = this.e + i4;
                    this.e = i5;
                    this.d = W(i5);
                    this.r = 5;
                    this.a = 13;
                    return 0.0d;
                }
                if (!c0(cW3)) {
                    this.r = -1;
                    return 0.0d;
                }
                cW3 = W(this.e + i4);
                i4++;
            }
            int i6 = this.e + i4;
            this.e = i6;
            this.d = W(i6);
            this.r = 5;
            this.a = 16;
            return 0.0d;
        }
        long j2 = cW2 - '0';
        while (true) {
            i = i3 + 1;
            cW = W(this.e + i3);
            if (cW < '0' || cW > '9') {
                break;
            }
            j2 = (j2 * 10) + (cW - '0');
            i3 = i;
        }
        if (cW == '.') {
            int i7 = i3 + 2;
            char cW4 = W(this.e + i);
            if (cW4 < '0' || cW4 > '9') {
                this.r = -1;
                return 0.0d;
            }
            j2 = (j2 * 10) + (cW4 - '0');
            j = 10;
            while (true) {
                i = i7 + 1;
                cW = W(this.e + i7);
                if (cW < '0' || cW > '9') {
                    break;
                }
                j2 = (j2 * 10) + (cW - '0');
                j *= 10;
                i7 = i;
            }
        } else {
            j = 1;
        }
        boolean z3 = cW == 'e' || cW == 'E';
        if (z3) {
            int i8 = i + 1;
            cW = W(this.e + i);
            if (cW == '+' || cW == '-') {
                i += 2;
                cW = W(this.e + i8);
            } else {
                i = i8;
            }
            while (cW >= '0' && cW <= '9') {
                cW = W(this.e + i);
                i++;
            }
        }
        if (!z) {
            int i9 = this.e;
            length = cArr.length + i9;
            i2 = ((i9 + i) - length) - 1;
        } else {
            if (cW != '\"') {
                this.r = -1;
                return 0.0d;
            }
            int i10 = i + 1;
            cW = W(this.e + i);
            int i11 = this.e;
            length = cArr.length + i11 + 1;
            i2 = ((i11 + i10) - length) - 2;
            i = i10;
        }
        if (z3 || i2 >= 17) {
            d = Double.parseDouble(H0(length, i2));
        } else {
            d = j2 / j;
            if (z2) {
                d = -d;
            }
        }
        if (cW == ',') {
            int i12 = this.e + i;
            this.e = i12;
            this.d = W(i12);
            this.r = 3;
            this.a = 16;
            return d;
        }
        if (cW != '}') {
            this.r = -1;
            return 0.0d;
        }
        int i13 = i + 1;
        char cW5 = W(this.e + i);
        if (cW5 == ',') {
            this.a = 16;
            int i14 = this.e + i13;
            this.e = i14;
            this.d = W(i14);
        } else if (cW5 == ']') {
            this.a = 15;
            int i15 = this.e + i13;
            this.e = i15;
            this.d = W(i15);
        } else if (cW5 == '}') {
            this.a = 13;
            int i16 = this.e + i13;
            this.e = i16;
            this.d = W(i16);
        } else {
            if (cW5 != 26) {
                this.r = -1;
                return 0.0d;
            }
            this.a = 20;
            this.e += i;
            this.d = (char) 26;
        }
        this.r = 4;
        return d;
    }

    public final float q0(char[] cArr) throws NumberFormatException {
        int i;
        char cW;
        long j;
        int length;
        int i2;
        float f;
        this.r = 0;
        if (!V(cArr)) {
            this.r = -2;
            return 0.0f;
        }
        int length2 = cArr.length;
        int i3 = length2 + 1;
        char cW2 = W(this.e + length2);
        boolean z = cW2 == '\"';
        if (z) {
            cW2 = W(this.e + i3);
            i3 = length2 + 2;
        }
        boolean z2 = cW2 == '-';
        if (z2) {
            cW2 = W(this.e + i3);
            i3++;
        }
        if (cW2 < '0' || cW2 > '9') {
            if (cW2 != 'n' || W(this.e + i3) != 'u' || W(this.e + i3 + 1) != 'l' || W(this.e + i3 + 2) != 'l') {
                this.r = -1;
                return 0.0f;
            }
            this.r = 5;
            int i4 = i3 + 4;
            char cW3 = W(this.e + i3 + 3);
            if (z && cW3 == '\"') {
                cW3 = W(this.e + i4);
                i4 = i3 + 5;
            }
            while (cW3 != ',') {
                if (cW3 == '}') {
                    int i5 = this.e + i4;
                    this.e = i5;
                    this.d = W(i5);
                    this.r = 5;
                    this.a = 13;
                    return 0.0f;
                }
                if (!c0(cW3)) {
                    this.r = -1;
                    return 0.0f;
                }
                cW3 = W(this.e + i4);
                i4++;
            }
            int i6 = this.e + i4;
            this.e = i6;
            this.d = W(i6);
            this.r = 5;
            this.a = 16;
            return 0.0f;
        }
        long j2 = cW2 - '0';
        while (true) {
            i = i3 + 1;
            cW = W(this.e + i3);
            if (cW < '0' || cW > '9') {
                break;
            }
            j2 = (j2 * 10) + (cW - '0');
            i3 = i;
        }
        if (cW == '.') {
            int i7 = i3 + 2;
            char cW4 = W(this.e + i);
            if (cW4 < '0' || cW4 > '9') {
                this.r = -1;
                return 0.0f;
            }
            j2 = (j2 * 10) + (cW4 - '0');
            j = 10;
            while (true) {
                i = i7 + 1;
                cW = W(this.e + i7);
                if (cW < '0' || cW > '9') {
                    break;
                }
                j2 = (j2 * 10) + (cW - '0');
                j *= 10;
                i7 = i;
            }
        } else {
            j = 1;
        }
        boolean z3 = cW == 'e' || cW == 'E';
        if (z3) {
            int i8 = i + 1;
            cW = W(this.e + i);
            if (cW == '+' || cW == '-') {
                i += 2;
                cW = W(this.e + i8);
            } else {
                i = i8;
            }
            while (cW >= '0' && cW <= '9') {
                char cW5 = W(this.e + i);
                i++;
                cW = cW5;
            }
        }
        if (!z) {
            int i9 = this.e;
            length = cArr.length + i9;
            i2 = ((i9 + i) - length) - 1;
        } else {
            if (cW != '\"') {
                this.r = -1;
                return 0.0f;
            }
            int i10 = i + 1;
            cW = W(this.e + i);
            int i11 = this.e;
            length = cArr.length + i11 + 1;
            i2 = ((i11 + i10) - length) - 2;
            i = i10;
        }
        if (z3 || i2 >= 17) {
            f = Float.parseFloat(H0(length, i2));
        } else {
            f = (float) (j2 / j);
            if (z2) {
                f = -f;
            }
        }
        if (cW == ',') {
            int i12 = this.e + i;
            this.e = i12;
            this.d = W(i12);
            this.r = 3;
            this.a = 16;
            return f;
        }
        if (cW != '}') {
            this.r = -1;
            return 0.0f;
        }
        int i13 = i + 1;
        char cW6 = W(this.e + i);
        if (cW6 == ',') {
            this.a = 16;
            int i14 = this.e + i13;
            this.e = i14;
            this.d = W(i14);
        } else if (cW6 == ']') {
            this.a = 15;
            int i15 = this.e + i13;
            this.e = i15;
            this.d = W(i15);
        } else if (cW6 == '}') {
            this.a = 13;
            int i16 = this.e + i13;
            this.e = i16;
            this.d = W(i16);
        } else {
            if (cW6 != 26) {
                this.r = -1;
                return 0.0f;
            }
            this.e += i;
            this.a = 20;
            this.d = (char) 26;
        }
        this.r = 4;
        return f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x009d, code lost:
    
        r19.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009f, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01b6, code lost:
    
        r1 = r4;
        r19.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01b9, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float[] r0(char[] r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru0.r0(char[]):float[]");
    }

    @Override // defpackage.qu0
    public final void s(int i) {
        g0(':');
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b2, code lost:
    
        r21.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b4, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0135, code lost:
    
        r4 = r18 + 1;
        r1 = W(r21.e + r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0140, code lost:
    
        if (r2 == r3.length) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0142, code lost:
    
        r5 = new float[r2];
        r7 = 0;
        java.lang.System.arraycopy(r3, 0, r5, 0, r2);
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014a, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x014c, code lost:
    
        if (r8 < r6.length) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x014e, code lost:
    
        r5 = new float[(r6.length * 3) / 2][];
        java.lang.System.arraycopy(r3, r7, r5, r7, r2);
        r6 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0159, code lost:
    
        r5 = r8 + 1;
        r6[r8] = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x015f, code lost:
    
        if (r1 != ',') goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0161, code lost:
    
        r3 = W(r21.e + r4);
        r2 = r18 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0170, code lost:
    
        if (r1 != ']') goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0172, code lost:
    
        r2 = r18 + 2;
        r3 = W(r21.e + r4);
        r8 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x017d, code lost:
    
        r3 = r1;
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0193, code lost:
    
        r21.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0196, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float[][] s0(char[] r22) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru0.s0(char[]):float[][]");
    }

    @Override // defpackage.qu0
    public abstract String t();

    public abstract int t0(char[] cArr);

    @Override // defpackage.qu0
    public TimeZone u() {
        return this.p;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x011c, code lost:
    
        r2 = r4;
        r18.r = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011f, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int[] u0(char[] r19) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru0.u0(char[]):int[]");
    }

    @Override // defpackage.qu0
    public Enum v(Class cls, ia2 ia2Var, char c) {
        String strC0 = C0(ia2Var, c);
        if (strC0 == null) {
            return null;
        }
        return Enum.valueOf(cls, strC0);
    }

    public abstract long v0(char[] cArr);

    public abstract String w0(char[] cArr);

    public final void x0() {
        char next;
        if (this.d != 'x') {
            throw new ou0("illegal state. " + this.d);
        }
        next();
        if (this.d != '\'') {
            throw new ou0("illegal state. " + this.d);
        }
        this.j = this.e;
        next();
        if (this.d == '\'') {
            next();
            this.a = 26;
            return;
        }
        while (true) {
            next = next();
            if ((next < '0' || next > '9') && (next < 'A' || next > 'F')) {
                break;
            } else {
                this.i++;
            }
        }
        if (next == '\'') {
            this.i++;
            next();
            this.a = 26;
        } else {
            throw new ou0("illegal state. " + next);
        }
    }

    @Override // defpackage.qu0
    public final Number y() {
        char c;
        long j;
        long j2;
        boolean z = false;
        if (this.j == -1) {
            this.j = 0;
        }
        int i = this.j;
        int i2 = this.i + i;
        char cW = W(i2 - 1);
        if (cW == 'B') {
            i2--;
            c = 'B';
        } else if (cW == 'L') {
            i2--;
            c = 'L';
        } else if (cW != 'S') {
            c = ' ';
        } else {
            i2--;
            c = 'S';
        }
        if (W(this.j) == '-') {
            i++;
            j = Long.MIN_VALUE;
            z = true;
        } else {
            j = -9223372036854775807L;
        }
        if (i < i2) {
            j2 = -(W(i) - '0');
            i++;
        } else {
            j2 = 0;
        }
        while (i < i2) {
            int i3 = i + 1;
            int iW = W(i) - '0';
            if (j2 < _BufferKt.OVERFLOW_ZONE) {
                return new BigInteger(R(), 10);
            }
            long j3 = j2 * 10;
            long j4 = iW;
            if (j3 < j + j4) {
                return new BigInteger(R(), 10);
            }
            j2 = j3 - j4;
            i = i3;
        }
        if (!z) {
            long j5 = -j2;
            return (j5 > 2147483647L || c == 'L') ? Long.valueOf(j5) : c == 'S' ? Short.valueOf((short) j5) : c == 'B' ? Byte.valueOf((byte) j5) : Integer.valueOf((int) j5);
        }
        if (i > this.j + 1) {
            return (j2 < -2147483648L || c == 'L') ? Long.valueOf(j2) : c == 'S' ? Short.valueOf((short) j2) : c == 'B' ? Byte.valueOf((byte) j2) : Integer.valueOf((int) j2);
        }
        throw new ou0("illegal number format : " + R());
    }

    public final void y0() {
        this.j = this.e - 1;
        this.m = false;
        do {
            this.i++;
            next();
        } while (Character.isLetterOrDigit(this.d));
        String strT = t();
        if ("null".equalsIgnoreCase(strT)) {
            this.a = 8;
            return;
        }
        if ("new".equals(strT)) {
            this.a = 9;
            return;
        }
        if ("true".equals(strT)) {
            this.a = 6;
            return;
        }
        if (Constants.CASEFIRST_FALSE.equals(strT)) {
            this.a = 7;
            return;
        }
        if ("undefined".equals(strT)) {
            this.a = 23;
            return;
        }
        if ("Set".equals(strT)) {
            this.a = 21;
        } else if ("TreeSet".equals(strT)) {
            this.a = 22;
        } else {
            this.a = 18;
        }
    }

    @Override // defpackage.qu0
    public float z() throws NumberFormatException {
        char cCharAt;
        String strR = R();
        float f = Float.parseFloat(strR);
        if ((f != 0.0f && f != Float.POSITIVE_INFINITY) || (cCharAt = strR.charAt(0)) <= '0' || cCharAt > '9') {
            return f;
        }
        throw new ou0("float overflow : " + strR);
    }

    public final void z0() {
        A0(true);
    }
}
