package defpackage;

import com.facebook.hermes.intl.Constants;
import defpackage.zy0;
import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* loaded from: classes.dex */
public final class bz0 extends zy0 {
    public static final ByteString r = ByteString.encodeUtf8("'\\");
    public static final ByteString s = ByteString.encodeUtf8("\"\\");
    public static final ByteString t = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
    public static final ByteString u = ByteString.encodeUtf8("\n\r");
    public static final ByteString v = ByteString.encodeUtf8("*/");
    public final BufferedSource i;
    public final Buffer j;
    public int m = 0;
    public long n;
    public int p;
    public String q;

    public bz0(BufferedSource bufferedSource) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.i = bufferedSource;
        this.j = bufferedSource.buffer();
        q(6);
    }

    public final int A(String str, zy0.a aVar) {
        int length = aVar.a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(aVar.a[i])) {
                this.m = 0;
                this.c[this.a - 1] = str;
                return i;
            }
        }
        return -1;
    }

    public final boolean B(int i) throws yy0 {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        y();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        r6.j.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r2 != 47) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r6.i.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        y();
        r3 = r6.j.getByte(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r3 == 42) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r6.j.readByte();
        r6.j.readByte();
        L();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r6.j.readByte();
        r6.j.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (K() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        throw v("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (r2 != 35) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        y();
        L();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007d, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int C(boolean r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
        L1:
            r1 = r0
        L2:
            okio.BufferedSource r2 = r6.i
            int r3 = r1 + 1
            long r4 = (long) r3
            boolean r2 = r2.request(r4)
            if (r2 == 0) goto L80
            okio.Buffer r2 = r6.j
            long r4 = (long) r1
            byte r2 = r2.getByte(r4)
            r4 = 10
            if (r2 == r4) goto L7e
            r4 = 32
            if (r2 == r4) goto L7e
            r4 = 13
            if (r2 == r4) goto L7e
            r4 = 9
            if (r2 != r4) goto L25
            goto L7e
        L25:
            okio.Buffer r3 = r6.j
            long r4 = (long) r1
            r3.skip(r4)
            r1 = 47
            if (r2 != r1) goto L72
            okio.BufferedSource r3 = r6.i
            r4 = 2
            boolean r3 = r3.request(r4)
            if (r3 != 0) goto L3a
            return r2
        L3a:
            r6.y()
            okio.Buffer r3 = r6.j
            r4 = 1
            byte r3 = r3.getByte(r4)
            r4 = 42
            if (r3 == r4) goto L5a
            if (r3 == r1) goto L4c
            return r2
        L4c:
            okio.Buffer r1 = r6.j
            r1.readByte()
            okio.Buffer r1 = r6.j
            r1.readByte()
            r6.L()
            goto L1
        L5a:
            okio.Buffer r1 = r6.j
            r1.readByte()
            okio.Buffer r1 = r6.j
            r1.readByte()
            boolean r1 = r6.K()
            if (r1 == 0) goto L6b
            goto L1
        L6b:
            java.lang.String r7 = "Unterminated comment"
            yy0 r7 = r6.v(r7)
            throw r7
        L72:
            r1 = 35
            if (r2 != r1) goto L7d
            r6.y()
            r6.L()
            goto L1
        L7d:
            return r2
        L7e:
            r1 = r3
            goto L2
        L80:
            if (r7 != 0) goto L84
            r7 = -1
            return r7
        L84:
            java.io.EOFException r7 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz0.C(boolean):int");
    }

    public final String D(ByteString byteString) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jIndexOfElement = this.i.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw v("Unterminated string");
            }
            if (this.j.getByte(jIndexOfElement) != 92) {
                if (sb == null) {
                    String utf8 = this.j.readUtf8(jIndexOfElement);
                    this.j.readByte();
                    return utf8;
                }
                sb.append(this.j.readUtf8(jIndexOfElement));
                this.j.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.j.readUtf8(jIndexOfElement));
            this.j.readByte();
            sb.append(I());
        }
    }

    public final String E() throws IOException {
        long jIndexOfElement = this.i.indexOfElement(t);
        return jIndexOfElement != -1 ? this.j.readUtf8(jIndexOfElement) : this.j.readUtf8();
    }

    public final int F() throws EOFException {
        String str;
        String str2;
        int i;
        byte b = this.j.getByte(0L);
        if (b == 116 || b == 84) {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (b == 102 || b == 70) {
            str = Constants.CASEFIRST_FALSE;
            str2 = "FALSE";
            i = 6;
        } else {
            if (b != 110 && b != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (!this.i.request(i3)) {
                return 0;
            }
            byte b2 = this.j.getByte(i2);
            if (b2 != str.charAt(i2) && b2 != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.i.request(length + 1) && B(this.j.getByte(length))) {
            return 0;
        }
        this.j.skip(length);
        this.m = i;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0081, code lost:
    
        if (B(r11) != false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0083, code lost:
    
        if (r6 != 2) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0085, code lost:
    
        if (r7 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008b, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008d, code lost:
    
        if (r10 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0091, code lost:
    
        if (r8 != 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0093, code lost:
    
        if (r10 != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0095, code lost:
    
        if (r10 == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0098, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0099, code lost:
    
        r16.n = r8;
        r16.j.skip(r5);
        r16.m = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a5, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a6, code lost:
    
        if (r6 == 2) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a9, code lost:
    
        if (r6 == 4) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ac, code lost:
    
        if (r6 != 7) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00af, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b0, code lost:
    
        r16.p = r5;
        r16.m = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b6, code lost:
    
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b7, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int G() throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz0.G():int");
    }

    public final char I() throws yy0, EOFException {
        int i;
        if (!this.i.request(1L)) {
            throw v("Unterminated escape sequence");
        }
        byte b = this.j.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            if (this.e) {
                return (char) b;
            }
            throw v("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.i.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + g());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte b2 = this.j.getByte(i2);
            char c2 = (char) (c << 4);
            if (b2 >= 48 && b2 <= 57) {
                i = b2 - 48;
            } else if (b2 >= 97 && b2 <= 102) {
                i = b2 - 87;
            } else {
                if (b2 < 65 || b2 > 70) {
                    throw v("\\u" + this.j.readUtf8(4L));
                }
                i = b2 - 55;
            }
            c = (char) (c2 + i);
        }
        this.j.skip(4L);
        return c;
    }

    public final void J(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.i.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw v("Unterminated string");
            }
            if (this.j.getByte(jIndexOfElement) != 92) {
                this.j.skip(jIndexOfElement + 1);
                return;
            } else {
                this.j.skip(jIndexOfElement + 1);
                I();
            }
        }
    }

    public final boolean K() throws IOException {
        long jIndexOf = this.i.indexOf(v);
        boolean z = jIndexOf != -1;
        Buffer buffer = this.j;
        buffer.skip(z ? jIndexOf + r1.size() : buffer.size());
        return z;
    }

    public final void L() throws IOException {
        long jIndexOfElement = this.i.indexOfElement(u);
        Buffer buffer = this.j;
        buffer.skip(jIndexOfElement != -1 ? jIndexOfElement + 1 : buffer.size());
    }

    public final void M() throws IOException {
        long jIndexOfElement = this.i.indexOfElement(t);
        Buffer buffer = this.j;
        if (jIndexOfElement == -1) {
            jIndexOfElement = buffer.size();
        }
        buffer.skip(jIndexOfElement);
    }

    @Override // defpackage.zy0
    public void b() throws IOException {
        int iZ = this.m;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 3) {
            q(1);
            this.d[this.a - 1] = 0;
            this.m = 0;
        } else {
            throw new xy0("Expected BEGIN_ARRAY but was " + p() + " at path " + g());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.m = 0;
        this.b[0] = 8;
        this.a = 1;
        this.j.clear();
        this.i.close();
    }

    @Override // defpackage.zy0
    public void d() throws IOException {
        int iZ = this.m;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 1) {
            q(3);
            this.m = 0;
            return;
        }
        throw new xy0("Expected BEGIN_OBJECT but was " + p() + " at path " + g());
    }

    @Override // defpackage.zy0
    public void e() throws IOException {
        int iZ = this.m;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ != 4) {
            throw new xy0("Expected END_ARRAY but was " + p() + " at path " + g());
        }
        int i = this.a;
        this.a = i - 1;
        int[] iArr = this.d;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.m = 0;
    }

    @Override // defpackage.zy0
    public void f() throws IOException {
        int iZ = this.m;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ != 2) {
            throw new xy0("Expected END_OBJECT but was " + p() + " at path " + g());
        }
        int i = this.a;
        int i2 = i - 1;
        this.a = i2;
        this.c[i2] = null;
        int[] iArr = this.d;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.m = 0;
    }

    @Override // defpackage.zy0
    public boolean h() throws IOException {
        int iZ = this.m;
        if (iZ == 0) {
            iZ = z();
        }
        return (iZ == 2 || iZ == 4 || iZ == 18) ? false : true;
    }

    @Override // defpackage.zy0
    public boolean i() throws IOException {
        int iZ = this.m;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 5) {
            this.m = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iZ == 6) {
            this.m = 0;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new xy0("Expected a boolean but was " + p() + " at path " + g());
    }

    @Override // defpackage.zy0
    public double k() throws IOException, NumberFormatException {
        int iZ = this.m;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 16) {
            this.m = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.n;
        }
        if (iZ == 17) {
            this.q = this.j.readUtf8(this.p);
        } else if (iZ == 9) {
            this.q = D(s);
        } else if (iZ == 8) {
            this.q = D(r);
        } else if (iZ == 10) {
            this.q = E();
        } else if (iZ != 11) {
            throw new xy0("Expected a double but was " + p() + " at path " + g());
        }
        this.m = 11;
        try {
            double d = Double.parseDouble(this.q);
            if (this.e || !(Double.isNaN(d) || Double.isInfinite(d))) {
                this.q = null;
                this.m = 0;
                int[] iArr2 = this.d;
                int i2 = this.a - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return d;
            }
            throw new yy0("JSON forbids NaN and infinities: " + d + " at path " + g());
        } catch (NumberFormatException unused) {
            throw new xy0("Expected a double but was " + this.q + " at path " + g());
        }
    }

    @Override // defpackage.zy0
    public int l() throws IOException, NumberFormatException {
        int iZ = this.m;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 16) {
            long j = this.n;
            int i = (int) j;
            if (j == i) {
                this.m = 0;
                int[] iArr = this.d;
                int i2 = this.a - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new xy0("Expected an int but was " + this.n + " at path " + g());
        }
        if (iZ == 17) {
            this.q = this.j.readUtf8(this.p);
        } else if (iZ == 9 || iZ == 8) {
            String strD = iZ == 9 ? D(s) : D(r);
            this.q = strD;
            try {
                int i3 = Integer.parseInt(strD);
                this.m = 0;
                int[] iArr2 = this.d;
                int i4 = this.a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iZ != 11) {
            throw new xy0("Expected an int but was " + p() + " at path " + g());
        }
        this.m = 11;
        try {
            double d = Double.parseDouble(this.q);
            int i5 = (int) d;
            if (i5 == d) {
                this.q = null;
                this.m = 0;
                int[] iArr3 = this.d;
                int i6 = this.a - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new xy0("Expected an int but was " + this.q + " at path " + g());
        } catch (NumberFormatException unused2) {
            throw new xy0("Expected an int but was " + this.q + " at path " + g());
        }
    }

    @Override // defpackage.zy0
    public String m() throws IOException {
        String strD;
        int iZ = this.m;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 14) {
            strD = E();
        } else if (iZ == 13) {
            strD = D(s);
        } else if (iZ == 12) {
            strD = D(r);
        } else {
            if (iZ != 15) {
                throw new xy0("Expected a name but was " + p() + " at path " + g());
            }
            strD = this.q;
        }
        this.m = 0;
        this.c[this.a - 1] = strD;
        return strD;
    }

    @Override // defpackage.zy0
    public String n() throws IOException {
        String utf8;
        int iZ = this.m;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 10) {
            utf8 = E();
        } else if (iZ == 9) {
            utf8 = D(s);
        } else if (iZ == 8) {
            utf8 = D(r);
        } else if (iZ == 11) {
            utf8 = this.q;
            this.q = null;
        } else if (iZ == 16) {
            utf8 = Long.toString(this.n);
        } else {
            if (iZ != 17) {
                throw new xy0("Expected a string but was " + p() + " at path " + g());
            }
            utf8 = this.j.readUtf8(this.p);
        }
        this.m = 0;
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return utf8;
    }

    @Override // defpackage.zy0
    public zy0.b p() throws IOException {
        int iZ = this.m;
        if (iZ == 0) {
            iZ = z();
        }
        switch (iZ) {
            case 1:
                return zy0.b.BEGIN_OBJECT;
            case 2:
                return zy0.b.END_OBJECT;
            case 3:
                return zy0.b.BEGIN_ARRAY;
            case 4:
                return zy0.b.END_ARRAY;
            case 5:
            case 6:
                return zy0.b.BOOLEAN;
            case 7:
                return zy0.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return zy0.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return zy0.b.NAME;
            case 16:
            case 17:
                return zy0.b.NUMBER;
            case 18:
                return zy0.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // defpackage.zy0
    public int r(zy0.a aVar) throws IOException {
        int iZ = this.m;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ < 12 || iZ > 15) {
            return -1;
        }
        if (iZ == 15) {
            return A(this.q, aVar);
        }
        int iSelect = this.i.select(aVar.b);
        if (iSelect != -1) {
            this.m = 0;
            this.c[this.a - 1] = aVar.a[iSelect];
            return iSelect;
        }
        String str = this.c[this.a - 1];
        String strM = m();
        int iA = A(strM, aVar);
        if (iA == -1) {
            this.m = 15;
            this.q = strM;
            this.c[this.a - 1] = str;
        }
        return iA;
    }

    @Override // defpackage.zy0
    public void s() throws IOException {
        if (this.f) {
            throw new xy0("Cannot skip unexpected " + p() + " at " + g());
        }
        int iZ = this.m;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 14) {
            M();
        } else if (iZ == 13) {
            J(s);
        } else if (iZ == 12) {
            J(r);
        } else if (iZ != 15) {
            throw new xy0("Expected a name but was " + p() + " at path " + g());
        }
        this.m = 0;
        this.c[this.a - 1] = "null";
    }

    @Override // defpackage.zy0
    public void t() throws IOException {
        if (this.f) {
            throw new xy0("Cannot skip unexpected " + p() + " at " + g());
        }
        int i = 0;
        do {
            int iZ = this.m;
            if (iZ == 0) {
                iZ = z();
            }
            if (iZ == 3) {
                q(1);
            } else if (iZ == 1) {
                q(3);
            } else {
                if (iZ == 4) {
                    i--;
                    if (i < 0) {
                        throw new xy0("Expected a value but was " + p() + " at path " + g());
                    }
                    this.a--;
                } else if (iZ == 2) {
                    i--;
                    if (i < 0) {
                        throw new xy0("Expected a value but was " + p() + " at path " + g());
                    }
                    this.a--;
                } else if (iZ == 14 || iZ == 10) {
                    M();
                } else if (iZ == 9 || iZ == 13) {
                    J(s);
                } else if (iZ == 8 || iZ == 12) {
                    J(r);
                } else if (iZ == 17) {
                    this.j.skip(this.p);
                } else if (iZ == 18) {
                    throw new xy0("Expected a value but was " + p() + " at path " + g());
                }
                this.m = 0;
            }
            i++;
            this.m = 0;
        } while (i != 0);
        int[] iArr = this.d;
        int i2 = this.a;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.c[i2 - 1] = "null";
    }

    public String toString() {
        return "JsonReader(" + this.i + ")";
    }

    public final void y() throws yy0 {
        if (!this.e) {
            throw v("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    public final int z() throws IOException {
        int[] iArr = this.b;
        int i = this.a;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iC = C(true);
            this.j.readByte();
            if (iC != 44) {
                if (iC != 59) {
                    if (iC != 93) {
                        throw v("Unterminated array");
                    }
                    this.m = 4;
                    return 4;
                }
                y();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5) {
                    int iC2 = C(true);
                    this.j.readByte();
                    if (iC2 != 44) {
                        if (iC2 != 59) {
                            if (iC2 != 125) {
                                throw v("Unterminated object");
                            }
                            this.m = 2;
                            return 2;
                        }
                        y();
                    }
                }
                int iC3 = C(true);
                if (iC3 == 34) {
                    this.j.readByte();
                    this.m = 13;
                    return 13;
                }
                if (iC3 == 39) {
                    this.j.readByte();
                    y();
                    this.m = 12;
                    return 12;
                }
                if (iC3 != 125) {
                    y();
                    if (!B((char) iC3)) {
                        throw v("Expected name");
                    }
                    this.m = 14;
                    return 14;
                }
                if (i2 == 5) {
                    throw v("Expected name");
                }
                this.j.readByte();
                this.m = 2;
                return 2;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iC4 = C(true);
                this.j.readByte();
                if (iC4 != 58) {
                    if (iC4 != 61) {
                        throw v("Expected ':'");
                    }
                    y();
                    if (this.i.request(1L) && this.j.getByte(0L) == 62) {
                        this.j.readByte();
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (C(false) == -1) {
                    this.m = 18;
                    return 18;
                }
                y();
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iC5 = C(true);
        if (iC5 == 34) {
            this.j.readByte();
            this.m = 9;
            return 9;
        }
        if (iC5 == 39) {
            y();
            this.j.readByte();
            this.m = 8;
            return 8;
        }
        if (iC5 != 44 && iC5 != 59) {
            if (iC5 == 91) {
                this.j.readByte();
                this.m = 3;
                return 3;
            }
            if (iC5 != 93) {
                if (iC5 == 123) {
                    this.j.readByte();
                    this.m = 1;
                    return 1;
                }
                int iF = F();
                if (iF != 0) {
                    return iF;
                }
                int iG = G();
                if (iG != 0) {
                    return iG;
                }
                if (!B(this.j.getByte(0L))) {
                    throw v("Expected value");
                }
                y();
                this.m = 10;
                return 10;
            }
            if (i2 == 1) {
                this.j.readByte();
                this.m = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            throw v("Unexpected value");
        }
        y();
        this.m = 7;
        return 7;
    }
}
