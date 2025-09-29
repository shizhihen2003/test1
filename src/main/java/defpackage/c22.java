package defpackage;

import com.facebook.hermes.intl.Constants;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import okhttp3.HttpUrl;

/* loaded from: classes.dex */
public final class c22 extends Writer {
    public static int A;
    public static final int B;
    public static final ThreadLocal w = new ThreadLocal();
    public static final ThreadLocal x = new ThreadLocal();
    public static final char[] y = ":true".toCharArray();
    public static final char[] z = ":false".toCharArray();
    public char[] a;
    public int b;
    public int c;
    public final Writer d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean i;
    public boolean j;
    public boolean m;
    public boolean n;
    public boolean p;
    public boolean q;
    public boolean r;
    public char s;
    public int t;
    public boolean u;
    public long v;

    static {
        int i;
        A = 131072;
        try {
            String strG = pn0.g("fastjson.serializer_buffer_threshold");
            if (strG != null && strG.length() > 0 && (i = Integer.parseInt(strG)) >= 64 && i <= 65536) {
                A = i * 1024;
            }
        } catch (Throwable unused) {
        }
        B = d22.UseSingleQuotes.a | d22.BrowserCompatible.a | d22.PrettyFormat.a | d22.WriteEnumUsingToString.a | d22.WriteNonStringValueAsString.a | d22.WriteSlashAsSpecial.a | d22.IgnoreErrorGetter.a | d22.WriteClassName.a | d22.NotWriteDefaultValue.a;
    }

    public c22() {
        this(null);
    }

    public void A(int i) {
        if (i == Integer.MIN_VALUE) {
            write("-2147483648");
            return;
        }
        int iJ = i < 0 ? pn0.j(-i) + 1 : pn0.j(i);
        int i2 = this.b + iJ;
        if (i2 > this.a.length) {
            if (this.d != null) {
                char[] cArr = new char[iJ];
                pn0.e(i, iJ, cArr);
                write(cArr, 0, iJ);
                return;
            }
            g(i2);
        }
        pn0.e(i, i2, this.a);
        this.b = i2;
    }

    public final void B(String str) {
        byte[] bArr = pn0.g;
        int length = str.length();
        boolean z2 = true;
        int i = this.b + length + 1;
        int i2 = 0;
        if (i > this.a.length) {
            if (this.d != null) {
                if (length == 0) {
                    write(39);
                    write(39);
                    write(58);
                    return;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        char cCharAt = str.charAt(i3);
                        if (cCharAt < bArr.length && bArr[cCharAt] != 0) {
                            break;
                        } else {
                            i3++;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
                if (z2) {
                    write(39);
                }
                while (i2 < length) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 >= bArr.length || bArr[cCharAt2] == 0) {
                        write(cCharAt2);
                    } else {
                        write(92);
                        write(pn0.j[cCharAt2]);
                    }
                    i2++;
                }
                if (z2) {
                    write(39);
                }
                write(58);
                return;
            }
            g(i);
        }
        if (length == 0) {
            int i4 = this.b;
            if (i4 + 3 > this.a.length) {
                g(i4 + 3);
            }
            char[] cArr = this.a;
            int i5 = this.b;
            cArr[i5] = '\'';
            cArr[i5 + 1] = '\'';
            this.b = i5 + 3;
            cArr[i5 + 2] = ':';
            return;
        }
        int i6 = this.b;
        int i7 = i6 + length;
        str.getChars(0, length, this.a, i6);
        this.b = i;
        int i8 = i6;
        boolean z3 = false;
        while (i8 < i7) {
            char[] cArr2 = this.a;
            char c = cArr2[i8];
            if (c < bArr.length && bArr[c] != 0) {
                if (z3) {
                    i++;
                    if (i > cArr2.length) {
                        g(i);
                    }
                    this.b = i;
                    char[] cArr3 = this.a;
                    int i9 = i8 + 1;
                    System.arraycopy(cArr3, i9, cArr3, i8 + 2, i7 - i8);
                    char[] cArr4 = this.a;
                    cArr4[i8] = '\\';
                    cArr4[i9] = pn0.j[c];
                    i7++;
                    i8 = i9;
                } else {
                    i += 3;
                    if (i > cArr2.length) {
                        g(i);
                    }
                    this.b = i;
                    char[] cArr5 = this.a;
                    int i10 = i8 + 1;
                    System.arraycopy(cArr5, i10, cArr5, i8 + 3, (i7 - i8) - 1);
                    char[] cArr6 = this.a;
                    System.arraycopy(cArr6, i2, cArr6, 1, i8);
                    char[] cArr7 = this.a;
                    cArr7[i6] = '\'';
                    cArr7[i10] = '\\';
                    i8 += 2;
                    cArr7[i8] = pn0.j[c];
                    i7 += 2;
                    cArr7[this.b - 2] = '\'';
                    z3 = true;
                }
            }
            i8++;
            i2 = 0;
        }
        this.a[i - 1] = ':';
    }

    public void C(long j) {
        boolean z2 = i(d22.BrowserCompatible) && !i(d22.WriteClassName) && (j > 9007199254740991L || j < -9007199254740991L);
        if (j == Long.MIN_VALUE) {
            if (z2) {
                write("\"-9223372036854775808\"");
                return;
            } else {
                write("-9223372036854775808");
                return;
            }
        }
        int iK = j < 0 ? pn0.k(-j) + 1 : pn0.k(j);
        int i = this.b + iK;
        if (z2) {
            i += 2;
        }
        if (i > this.a.length) {
            if (this.d != null) {
                char[] cArr = new char[iK];
                pn0.f(j, iK, cArr);
                if (!z2) {
                    write(cArr, 0, iK);
                    return;
                }
                write(34);
                write(cArr, 0, iK);
                write(34);
                return;
            }
            g(i);
        }
        if (z2) {
            char[] cArr2 = this.a;
            cArr2[this.b] = '\"';
            int i2 = i - 1;
            pn0.f(j, i2, cArr2);
            this.a[i2] = '\"';
        } else {
            pn0.f(j, i, this.a);
        }
        this.b = i;
    }

    public void D() {
        write("null");
    }

    public void E(int i, int i2) {
        if ((i & i2) == 0 && (this.c & i2) == 0) {
            D();
            return;
        }
        int i3 = d22.WriteMapNullValue.a;
        if ((i & i3) != 0 && (i & (~i3) & d22.K) == 0) {
            D();
            return;
        }
        if (i2 == d22.WriteNullListAsEmpty.a) {
            write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        if (i2 == d22.WriteNullStringAsEmpty.a) {
            G("");
            return;
        }
        if (i2 == d22.WriteNullBooleanAsFalse.a) {
            write(Constants.CASEFIRST_FALSE);
        } else if (i2 == d22.WriteNullNumberAsZero.a) {
            write(48);
        } else {
            D();
        }
    }

    public void F(d22 d22Var) {
        E(0, d22Var.a);
    }

    public void G(String str) {
        if (this.e) {
            K(str);
        } else {
            J(str, (char) 0);
        }
    }

    public void I(char[] cArr) {
        if (this.e) {
            L(cArr);
        } else {
            J(new String(cArr), (char) 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x02b3 A[PHI: r5 r9 r11 r15
      0x02b3: PHI (r5v29 int) = (r5v27 int), (r5v31 int) binds: [B:166:0x02ed, B:143:0x02af] A[DONT_GENERATE, DONT_INLINE]
      0x02b3: PHI (r9v22 int) = (r9v15 int), (r9v3 int) binds: [B:166:0x02ed, B:143:0x02af] A[DONT_GENERATE, DONT_INLINE]
      0x02b3: PHI (r11v14 int) = (r11v12 int), (r11v16 int) binds: [B:166:0x02ed, B:143:0x02af] A[DONT_GENERATE, DONT_INLINE]
      0x02b3: PHI (r15v13 int) = (r15v2 int), (r15v15 int) binds: [B:166:0x02ed, B:143:0x02af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void J(java.lang.String r23, char r24) {
        /*
            Method dump skipped, instructions count: 1345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c22.J(java.lang.String, char):void");
    }

    public void K(String str) {
        int i = 0;
        if (str == null) {
            int i2 = this.b + 4;
            if (i2 > this.a.length) {
                g(i2);
            }
            "null".getChars(0, 4, this.a, this.b);
            this.b = i2;
            return;
        }
        int length = str.length();
        int i3 = this.b + length + 2;
        if (i3 > this.a.length) {
            if (this.d != null) {
                write(39);
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt <= '\r' || cCharAt == '\\' || cCharAt == '\'' || (cCharAt == '/' && i(d22.WriteSlashAsSpecial))) {
                        write(92);
                        write(pn0.j[cCharAt]);
                    } else {
                        write(cCharAt);
                    }
                    i++;
                }
                write(39);
                return;
            }
            g(i3);
        }
        int i4 = this.b;
        int i5 = i4 + 1;
        int i6 = i5 + length;
        char[] cArr = this.a;
        cArr[i4] = '\'';
        str.getChars(0, length, cArr, i5);
        this.b = i3;
        int i7 = -1;
        char c = 0;
        for (int i8 = i5; i8 < i6; i8++) {
            char c2 = this.a[i8];
            if (c2 <= '\r' || c2 == '\\' || c2 == '\'' || (c2 == '/' && i(d22.WriteSlashAsSpecial))) {
                i++;
                i7 = i8;
                c = c2;
            }
        }
        int i9 = i3 + i;
        if (i9 > this.a.length) {
            g(i9);
        }
        this.b = i9;
        if (i == 1) {
            char[] cArr2 = this.a;
            int i10 = i7 + 1;
            System.arraycopy(cArr2, i10, cArr2, i7 + 2, (i6 - i7) - 1);
            char[] cArr3 = this.a;
            cArr3[i7] = '\\';
            cArr3[i10] = pn0.j[c];
        } else if (i > 1) {
            char[] cArr4 = this.a;
            int i11 = i7 + 1;
            System.arraycopy(cArr4, i11, cArr4, i7 + 2, (i6 - i7) - 1);
            char[] cArr5 = this.a;
            cArr5[i7] = '\\';
            cArr5[i11] = pn0.j[c];
            int i12 = i6 + 1;
            for (int i13 = i7 - 1; i13 >= i5; i13--) {
                char c3 = this.a[i13];
                if (c3 <= '\r' || c3 == '\\' || c3 == '\'' || (c3 == '/' && i(d22.WriteSlashAsSpecial))) {
                    char[] cArr6 = this.a;
                    int i14 = i13 + 1;
                    System.arraycopy(cArr6, i14, cArr6, i13 + 2, (i12 - i13) - 1);
                    char[] cArr7 = this.a;
                    cArr7[i13] = '\\';
                    cArr7[i14] = pn0.j[c3];
                    i12++;
                }
            }
        }
        this.a[this.b - 1] = '\'';
    }

    public void L(char[] cArr) {
        int i = 0;
        if (cArr == null) {
            int i2 = this.b + 4;
            if (i2 > this.a.length) {
                g(i2);
            }
            "null".getChars(0, 4, this.a, this.b);
            this.b = i2;
            return;
        }
        int length = cArr.length;
        int i3 = this.b + length + 2;
        if (i3 > this.a.length) {
            if (this.d != null) {
                write(39);
                while (i < cArr.length) {
                    char c = cArr[i];
                    if (c <= '\r' || c == '\\' || c == '\'' || (c == '/' && i(d22.WriteSlashAsSpecial))) {
                        write(92);
                        write(pn0.j[c]);
                    } else {
                        write(c);
                    }
                    i++;
                }
                write(39);
                return;
            }
            g(i3);
        }
        int i4 = this.b;
        int i5 = i4 + 1;
        int i6 = length + i5;
        char[] cArr2 = this.a;
        cArr2[i4] = '\'';
        System.arraycopy(cArr, 0, cArr2, i5, cArr.length);
        this.b = i3;
        int i7 = -1;
        char c2 = 0;
        for (int i8 = i5; i8 < i6; i8++) {
            char c3 = this.a[i8];
            if (c3 <= '\r' || c3 == '\\' || c3 == '\'' || (c3 == '/' && i(d22.WriteSlashAsSpecial))) {
                i++;
                i7 = i8;
                c2 = c3;
            }
        }
        int i9 = i3 + i;
        if (i9 > this.a.length) {
            g(i9);
        }
        this.b = i9;
        if (i == 1) {
            char[] cArr3 = this.a;
            int i10 = i7 + 1;
            System.arraycopy(cArr3, i10, cArr3, i7 + 2, (i6 - i7) - 1);
            char[] cArr4 = this.a;
            cArr4[i7] = '\\';
            cArr4[i10] = pn0.j[c2];
        } else if (i > 1) {
            char[] cArr5 = this.a;
            int i11 = i7 + 1;
            System.arraycopy(cArr5, i11, cArr5, i7 + 2, (i6 - i7) - 1);
            char[] cArr6 = this.a;
            cArr6[i7] = '\\';
            cArr6[i11] = pn0.j[c2];
            int i12 = i6 + 1;
            for (int i13 = i7 - 1; i13 >= i5; i13--) {
                char c4 = this.a[i13];
                if (c4 <= '\r' || c4 == '\\' || c4 == '\'' || (c4 == '/' && i(d22.WriteSlashAsSpecial))) {
                    char[] cArr7 = this.a;
                    int i14 = i13 + 1;
                    System.arraycopy(cArr7, i14, cArr7, i13 + 2, (i12 - i13) - 1);
                    char[] cArr8 = this.a;
                    cArr8[i13] = '\\';
                    cArr8[i14] = pn0.j[c4];
                    i12++;
                }
            }
        }
        this.a[this.b - 1] = '\'';
    }

    @Override // java.io.Writer, java.lang.Appendable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public c22 append(char c) {
        write(c);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c22 append(CharSequence charSequence) throws IOException {
        String string = charSequence == null ? "null" : charSequence.toString();
        write(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.d != null && this.b > 0) {
            flush();
        }
        char[] cArr = this.a;
        if (cArr.length <= A) {
            w.set(cArr);
        }
        this.a = null;
    }

    @Override // java.io.Writer, java.lang.Appendable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public c22 append(CharSequence charSequence, int i, int i2) throws IOException {
        if (charSequence == null) {
            charSequence = "null";
        }
        String string = charSequence.subSequence(i, i2).toString();
        write(string, 0, string.length());
        return this;
    }

    public void e() {
        int i = this.c;
        boolean z2 = (d22.QuoteFieldNames.a & i) != 0;
        this.f = z2;
        boolean z3 = (d22.UseSingleQuotes.a & i) != 0;
        this.e = z3;
        this.g = (d22.SortField.a & i) != 0;
        this.i = (d22.DisableCircularReferenceDetect.a & i) != 0;
        boolean z4 = (d22.BeanToArray.a & i) != 0;
        this.j = z4;
        this.m = (d22.WriteNonStringValueAsString.a & i) != 0;
        this.n = (d22.NotWriteDefaultValue.a & i) != 0;
        boolean z5 = (d22.WriteEnumUsingName.a & i) != 0;
        this.p = z5;
        this.q = (d22.WriteEnumUsingToString.a & i) != 0;
        this.r = z2 && (B & i) == 0 && (z4 || z5);
        this.s = z3 ? '\'' : '\"';
        boolean z6 = (d22.BrowserSecure.a & i) != 0;
        this.u = z6;
        this.v = z6 ? 5764610843043954687L : (i & d22.WriteSlashAsSpecial.a) != 0 ? 140758963191807L : 21474836479L;
    }

    public void f(d22 d22Var, boolean z2) {
        if (z2) {
            int iA = this.c | d22Var.a();
            this.c = iA;
            d22 d22Var2 = d22.WriteEnumUsingToString;
            if (d22Var == d22Var2) {
                this.c = (~d22.WriteEnumUsingName.a()) & iA;
            } else if (d22Var == d22.WriteEnumUsingName) {
                this.c = (~d22Var2.a()) & iA;
            }
        } else {
            this.c = (~d22Var.a()) & this.c;
        }
        e();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        Writer writer = this.d;
        if (writer == null) {
            return;
        }
        try {
            writer.write(this.a, 0, this.b);
            this.d.flush();
            this.b = 0;
        } catch (IOException e) {
            throw new ou0(e.getMessage(), e);
        }
    }

    public void g(int i) {
        int i2 = this.t;
        if (i2 != -1 && i >= i2) {
            throw new ou0("serialize exceeded MAX_OUTPUT_LENGTH=" + this.t + ", minimumCapacity=" + i);
        }
        char[] cArr = this.a;
        int length = cArr.length + (cArr.length >> 1) + 1;
        if (length >= i) {
            i = length;
        }
        char[] cArr2 = new char[i];
        System.arraycopy(cArr, 0, cArr2, 0, this.b);
        if (this.a.length < A) {
            ThreadLocal threadLocal = w;
            char[] cArr3 = (char[]) threadLocal.get();
            if (cArr3 == null || cArr3.length < this.a.length) {
                threadLocal.set(this.a);
            }
        }
        this.a = cArr2;
    }

    public boolean h(int i) {
        return (i & this.c) != 0;
    }

    public boolean i(d22 d22Var) {
        return (d22Var.a & this.c) != 0;
    }

    public void k(boolean z2) {
        if (z2) {
            write("true");
        } else {
            write(Constants.CASEFIRST_FALSE);
        }
    }

    public void l(byte[] bArr) {
        if (h(d22.WriteClassName.a)) {
            z(bArr);
            return;
        }
        int length = bArr.length;
        boolean z2 = this.e;
        char c = z2 ? '\'' : '\"';
        if (length == 0) {
            write(z2 ? "''" : "\"\"");
            return;
        }
        char[] cArr = pn0.p;
        int i = (length / 3) * 3;
        int i2 = length - 1;
        int i3 = this.b;
        int i4 = (((i2 / 3) + 1) << 2) + i3;
        int i5 = i4 + 2;
        if (i5 > this.a.length) {
            if (this.d != null) {
                write(c);
                int i6 = 0;
                while (i6 < i) {
                    int i7 = i6 + 2;
                    int i8 = ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6] & 255) << 16);
                    i6 += 3;
                    int i9 = i8 | (bArr[i7] & 255);
                    write(cArr[(i9 >>> 18) & 63]);
                    write(cArr[(i9 >>> 12) & 63]);
                    write(cArr[(i9 >>> 6) & 63]);
                    write(cArr[i9 & 63]);
                }
                int i10 = length - i;
                if (i10 > 0) {
                    int i11 = ((bArr[i] & 255) << 10) | (i10 == 2 ? (bArr[i2] & 255) << 2 : 0);
                    write(cArr[i11 >> 12]);
                    write(cArr[(i11 >>> 6) & 63]);
                    write(i10 == 2 ? cArr[i11 & 63] : '=');
                    write(61);
                }
                write(c);
                return;
            }
            g(i5);
        }
        this.b = i5;
        int i12 = i3 + 1;
        this.a[i3] = c;
        int i13 = 0;
        while (i13 < i) {
            int i14 = i13 + 2;
            int i15 = ((bArr[i13 + 1] & 255) << 8) | ((bArr[i13] & 255) << 16);
            i13 += 3;
            int i16 = i15 | (bArr[i14] & 255);
            char[] cArr2 = this.a;
            cArr2[i12] = cArr[(i16 >>> 18) & 63];
            cArr2[i12 + 1] = cArr[(i16 >>> 12) & 63];
            int i17 = i12 + 3;
            cArr2[i12 + 2] = cArr[(i16 >>> 6) & 63];
            i12 += 4;
            cArr2[i17] = cArr[i16 & 63];
        }
        int i18 = length - i;
        if (i18 > 0) {
            int i19 = ((bArr[i] & 255) << 10) | (i18 == 2 ? (bArr[i2] & 255) << 2 : 0);
            char[] cArr3 = this.a;
            cArr3[i4 - 3] = cArr[i19 >> 12];
            cArr3[i4 - 2] = cArr[(i19 >>> 6) & 63];
            cArr3[i4 - 1] = i18 == 2 ? cArr[i19 & 63] : '=';
            cArr3[i4] = '=';
        }
        this.a[i4 + 1] = c;
    }

    public void m(double d, boolean z2) throws IOException {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            D();
            return;
        }
        int i = this.b + 24;
        if (i > this.a.length) {
            if (this.d != null) {
                String strB = iz1.b(d);
                write(strB, 0, strB.length());
                if (z2 && i(d22.WriteClassName)) {
                    write(68);
                    return;
                }
                return;
            }
            g(i);
        }
        this.b += iz1.a(d, this.a, this.b);
        if (z2 && i(d22.WriteClassName)) {
            write(68);
        }
    }

    public void n(Enum r2) {
        if (r2 == null) {
            D();
            return;
        }
        String string = (!this.p || this.q) ? this.q ? r2.toString() : null : r2.name();
        if (string == null) {
            A(r2.ordinal());
            return;
        }
        int i = i(d22.UseSingleQuotes) ? 39 : 34;
        write(i);
        write(string);
        write(i);
    }

    public void o(String str) {
        p(str, false);
    }

    public void p(String str, boolean z2) {
        if (str == null) {
            write("null:");
            return;
        }
        if (this.e) {
            if (!this.f) {
                B(str);
                return;
            } else {
                K(str);
                write(58);
                return;
            }
        }
        if (this.f) {
            J(str, ':');
            return;
        }
        int i = 0;
        boolean z3 = str.length() == 0;
        while (true) {
            if (i < str.length()) {
                char cCharAt = str.charAt(i);
                if ((cCharAt < '@' && (this.v & (1 << cCharAt)) != 0) || cCharAt == '\\') {
                    break;
                } else {
                    i++;
                }
            } else if (!z3) {
                write(str);
                write(58);
                return;
            }
        }
        J(str, ':');
    }

    public void q(char c, String str, double d) throws IOException {
        write(c);
        o(str);
        m(d, false);
    }

    public void r(char c, String str, int i) {
        if (i == Integer.MIN_VALUE || !this.f) {
            write(c);
            o(str);
            A(i);
            return;
        }
        int iJ = i < 0 ? pn0.j(-i) + 1 : pn0.j(i);
        int length = str.length();
        int i2 = this.b + length + 4 + iJ;
        if (i2 > this.a.length) {
            if (this.d != null) {
                write(c);
                o(str);
                A(i);
                return;
            }
            g(i2);
        }
        int i3 = this.b;
        this.b = i2;
        char[] cArr = this.a;
        cArr[i3] = c;
        int i4 = i3 + length;
        cArr[i3 + 1] = this.s;
        str.getChars(0, length, cArr, i3 + 2);
        char[] cArr2 = this.a;
        cArr2[i4 + 2] = this.s;
        cArr2[i4 + 3] = ':';
        pn0.e(i, this.b, cArr2);
    }

    public void s(char c, String str, long j) {
        if (j == Long.MIN_VALUE || !this.f || h(d22.BrowserCompatible.a)) {
            write(c);
            o(str);
            C(j);
            return;
        }
        int iK = j < 0 ? pn0.k(-j) + 1 : pn0.k(j);
        int length = str.length();
        int i = this.b + length + 4 + iK;
        if (i > this.a.length) {
            if (this.d != null) {
                write(c);
                o(str);
                C(j);
                return;
            }
            g(i);
        }
        int i2 = this.b;
        this.b = i;
        char[] cArr = this.a;
        cArr[i2] = c;
        int i3 = i2 + length;
        cArr[i2 + 1] = this.s;
        str.getChars(0, length, cArr, i2 + 2);
        char[] cArr2 = this.a;
        cArr2[i3 + 2] = this.s;
        cArr2[i3 + 3] = ':';
        pn0.f(j, this.b, cArr2);
    }

    public void t(char c, String str, String str2) {
        if (!this.f) {
            write(c);
            o(str);
            if (str2 == null) {
                D();
                return;
            } else {
                G(str2);
                return;
            }
        }
        if (this.e) {
            write(c);
            o(str);
            if (str2 == null) {
                D();
                return;
            } else {
                G(str2);
                return;
            }
        }
        if (!i(d22.BrowserCompatible)) {
            v(c, str, str2);
            return;
        }
        write(c);
        J(str, ':');
        J(str2, (char) 0);
    }

    public String toString() {
        return new String(this.a, 0, this.b);
    }

    public void u(char c, String str, BigDecimal bigDecimal) {
        write(c);
        o(str);
        if (bigDecimal == null) {
            D();
        } else {
            int iScale = bigDecimal.scale();
            write((!i(d22.WriteBigDecimalAsPlain) || iScale < -100 || iScale >= 100) ? bigDecimal.toString() : bigDecimal.toPlainString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009d A[PHI: r1 r4 r6 r9 r10
      0x009d: PHI (r1v50 int) = (r1v41 int), (r1v3 int) binds: [B:53:0x00d6, B:30:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r4v21 int) = (r4v20 int), (r4v23 int) binds: [B:53:0x00d6, B:30:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r6v7 char) = (r6v6 char), (r6v9 char) binds: [B:53:0x00d6, B:30:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r9v11 int) = (r9v10 int), (r9v13 int) binds: [B:53:0x00d6, B:30:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r10v13 int) = (r10v3 int), (r10v15 int) binds: [B:53:0x00d6, B:30:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(char r22, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 783
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c22.v(char, java.lang.String, java.lang.String):void");
    }

    @Override // java.io.Writer
    public void write(int i) {
        int i2 = 1;
        int i3 = this.b + 1;
        if (i3 <= this.a.length) {
            i2 = i3;
        } else if (this.d == null) {
            g(i3);
            i2 = i3;
        } else {
            flush();
        }
        this.a[this.b] = (char) i;
        this.b = i2;
    }

    public void y(float f, boolean z2) throws IOException {
        if (f != f || f == Float.POSITIVE_INFINITY || f == Float.NEGATIVE_INFINITY) {
            D();
            return;
        }
        int i = this.b + 15;
        if (i > this.a.length) {
            if (this.d != null) {
                String strB = jz1.b(f);
                write(strB, 0, strB.length());
                if (z2 && i(d22.WriteClassName)) {
                    write(70);
                    return;
                }
                return;
            }
            g(i);
        }
        this.b += jz1.a(f, this.a, this.b);
        if (z2 && i(d22.WriteClassName)) {
            write(70);
        }
    }

    public void z(byte[] bArr) {
        int length = this.b + (bArr.length * 2) + 3;
        if (length > this.a.length) {
            g(length);
        }
        char[] cArr = this.a;
        int i = this.b;
        cArr[i] = 'x';
        this.b = i + 2;
        cArr[i + 1] = '\'';
        for (byte b : bArr) {
            int i2 = (b & 255) >> 4;
            int i3 = b & 15;
            char[] cArr2 = this.a;
            int i4 = this.b;
            int i5 = i4 + 1;
            this.b = i5;
            int i6 = 55;
            cArr2[i4] = (char) (i2 + (i2 < 10 ? 48 : 55));
            this.b = i4 + 2;
            if (i3 < 10) {
                i6 = 48;
            }
            cArr2[i5] = (char) (i3 + i6);
        }
        char[] cArr3 = this.a;
        int i7 = this.b;
        this.b = i7 + 1;
        cArr3[i7] = '\'';
    }

    public c22(Writer writer) {
        this(writer, ju0.g, d22.J);
    }

    public c22(Writer writer, int i, d22... d22VarArr) {
        this.t = -1;
        this.d = writer;
        ThreadLocal threadLocal = w;
        char[] cArr = (char[]) threadLocal.get();
        this.a = cArr;
        if (cArr != null) {
            threadLocal.set(null);
        } else {
            this.a = new char[2048];
        }
        for (d22 d22Var : d22VarArr) {
            i |= d22Var.a();
        }
        this.c = i;
        e();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        int i3;
        if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) > cArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return;
        }
        int i4 = this.b + i2;
        if (i4 > this.a.length) {
            if (this.d == null) {
                g(i4);
            } else {
                do {
                    char[] cArr2 = this.a;
                    int length = cArr2.length;
                    int i5 = this.b;
                    int i6 = length - i5;
                    System.arraycopy(cArr, i, cArr2, i5, i6);
                    this.b = this.a.length;
                    flush();
                    i2 -= i6;
                    i += i6;
                } while (i2 > this.a.length);
                i4 = i2;
            }
        }
        System.arraycopy(cArr, i, this.a, this.b, i2);
        this.b = i4;
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        int i3;
        int i4 = this.b + i2;
        if (i4 > this.a.length) {
            if (this.d == null) {
                g(i4);
            } else {
                while (true) {
                    char[] cArr = this.a;
                    int length = cArr.length;
                    int i5 = this.b;
                    int i6 = length - i5;
                    i3 = i + i6;
                    str.getChars(i, i3, cArr, i5);
                    this.b = this.a.length;
                    flush();
                    i2 -= i6;
                    if (i2 <= this.a.length) {
                        break;
                    } else {
                        i = i3;
                    }
                }
                i4 = i2;
                i = i3;
            }
        }
        str.getChars(i, i2 + i, this.a, this.b);
        this.b = i4;
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str == null) {
            D();
        } else {
            write(str, 0, str.length());
        }
    }
}
