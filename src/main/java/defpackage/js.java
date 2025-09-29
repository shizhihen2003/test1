package defpackage;

import okio.Utf8;

/* loaded from: classes.dex */
public class js {
    public final byte[] a;
    public final int[] b;
    public final String[] c;
    public final int d;
    public final int e;
    public boolean f;

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public js(java.io.InputStream r9, boolean r10) throws java.io.IOException {
        /*
            r8 = this;
            r8.<init>()
            r8.f = r10
            java.io.ByteArrayOutputStream r10 = new java.io.ByteArrayOutputStream
            r10.<init>()
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r0 = new byte[r0]
        Le:
            int r1 = r9.read(r0)
            r2 = -1
            r3 = 0
            if (r1 != r2) goto L71
            r9.close()
            byte[] r9 = r10.toByteArray()
            r8.a = r9
            r9 = 8
            int r9 = r8.g(r9)
            int[] r9 = new int[r9]
            r8.b = r9
            int r9 = r9.length
            java.lang.String[] r10 = new java.lang.String[r9]
            r8.c = r10
            r10 = 1
            r0 = 10
            r1 = r10
        L32:
            if (r1 >= r9) goto L6c
            int[] r2 = r8.b
            int r4 = r0 + 1
            r2[r1] = r4
            byte[] r2 = r8.a
            r2 = r2[r0]
            r5 = 3
            if (r2 == r10) goto L61
            r4 = 15
            r6 = 4
            if (r2 == r4) goto L5f
            r4 = 18
            r7 = 5
            if (r2 == r4) goto L5d
            if (r2 == r5) goto L5d
            if (r2 == r6) goto L5d
            if (r2 == r7) goto L58
            r4 = 6
            if (r2 == r4) goto L58
            switch(r2) {
                case 9: goto L5d;
                case 10: goto L5d;
                case 11: goto L5d;
                case 12: goto L5d;
                default: goto L57;
            }
        L57:
            goto L69
        L58:
            int r1 = r1 + 1
            r5 = 9
            goto L69
        L5d:
            r5 = r7
            goto L69
        L5f:
            r5 = r6
            goto L69
        L61:
            int r2 = r8.g(r4)
            int r5 = r5 + r2
            if (r5 <= r3) goto L69
            r3 = r5
        L69:
            int r0 = r0 + r5
            int r1 = r1 + r10
            goto L32
        L6c:
            r8.d = r3
            r8.e = r0
            return
        L71:
            if (r1 <= 0) goto Le
            r10.write(r0, r3, r1)
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js.<init>(java.io.InputStream, boolean):void");
    }

    public void a(xg2 xg2Var) {
        int i;
        char[] cArr = new char[this.d];
        if (this.f) {
            int iB = b();
            for (int iG = g(iB); iG > 0; iG--) {
                if ("RuntimeVisibleAnnotations".equals(f(iB + 2, cArr))) {
                    i = iB + 8;
                    break;
                }
                iB += c(iB + 4) + 6;
            }
            i = 0;
        } else {
            i = 0;
        }
        int i2 = this.e;
        int iG2 = g(i2 + 6);
        int i3 = i2 + 8;
        for (int i4 = 0; i4 < iG2; i4++) {
            i3 += 2;
        }
        int iC = i3 + 2;
        int iC2 = iC;
        for (int iG3 = g(i3); iG3 > 0; iG3--) {
            iC2 += 8;
            for (int iG4 = g(iC2 + 6); iG4 > 0; iG4--) {
                iC2 += c(iC2 + 2) + 6;
            }
        }
        int iC3 = iC2 + 2;
        for (int iG5 = g(iC2); iG5 > 0; iG5--) {
            iC3 += 8;
            for (int iG6 = g(iC3 + 6); iG6 > 0; iG6--) {
                iC3 += c(iC3 + 2) + 6;
            }
        }
        int iC4 = iC3 + 2;
        for (int iG7 = g(iC3); iG7 > 0; iG7--) {
            iC4 += c(iC4 + 2) + 6;
        }
        if (i != 0) {
            int i5 = i + 2;
            for (int iG8 = g(i); iG8 > 0; iG8--) {
                xg2Var.d(f(i5, cArr));
            }
        }
        for (int iG9 = g(i3); iG9 > 0; iG9--) {
            iC += 8;
            for (int iG10 = g(iC + 6); iG10 > 0; iG10--) {
                iC += c(iC + 2) + 6;
            }
        }
        int iD = iC + 2;
        for (int iG11 = g(iC); iG11 > 0; iG11--) {
            iD = d(xg2Var, cArr, iD);
        }
    }

    public final int b() {
        int i = this.e;
        int iG = i + 8 + (g(i + 6) * 2);
        for (int iG2 = g(iG); iG2 > 0; iG2--) {
            for (int iG3 = g(iG + 8); iG3 > 0; iG3--) {
                iG += c(iG + 12) + 6;
            }
            iG += 8;
        }
        int iC = iG + 2;
        for (int iG4 = g(iC); iG4 > 0; iG4--) {
            for (int iG5 = g(iC + 8); iG5 > 0; iG5--) {
                iC += c(iC + 12) + 6;
            }
            iC += 8;
        }
        return iC + 2;
    }

    public final int c(int i) {
        byte[] bArr = this.a;
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public final int d(xg2 xg2Var, char[] cArr, int i) {
        int iG = g(i);
        String strF = f(i + 2, cArr);
        String strF2 = f(i + 4, cArr);
        int i2 = i + 8;
        int i3 = 0;
        int i4 = 0;
        for (int iG2 = g(i + 6); iG2 > 0; iG2--) {
            String strF3 = f(i2, cArr);
            int iC = c(i2 + 2);
            int i5 = i2 + 6;
            if (strF3.equals("Code")) {
                i4 = i5;
            }
            i2 = i5 + iC;
        }
        ib1 ib1VarE = xg2Var.e(iG, strF, strF2);
        if (ib1VarE != null && i4 != 0) {
            int iC2 = i4 + 8 + c(i4 + 4);
            int i6 = iC2 + 2;
            for (int iG3 = g(iC2); iG3 > 0; iG3--) {
                i6 += 8;
            }
            int iC3 = i6 + 2;
            int i7 = 0;
            for (int iG4 = g(i6); iG4 > 0; iG4--) {
                String strF4 = f(iC3, cArr);
                if (strF4.equals("LocalVariableTable")) {
                    i3 = iC3 + 6;
                } else if (strF4.equals("LocalVariableTypeTable")) {
                    i7 = iC3 + 6;
                }
                iC3 += c(iC3 + 2) + 6;
            }
            if (i3 != 0) {
                if (i7 != 0) {
                    int iG5 = g(i7) * 3;
                    int i8 = i7 + 2;
                    int[] iArr = new int[iG5];
                    while (iG5 > 0) {
                        iArr[iG5 - 1] = i8 + 6;
                        iArr[iG5 - 2] = g(i8 + 8);
                        iG5 -= 3;
                        iArr[iG5] = g(i8);
                        i8 += 10;
                    }
                }
                int i9 = i3 + 2;
                for (int iG6 = g(i3); iG6 > 0; iG6--) {
                    ib1VarE.b(f(i9 + 4, cArr), g(i9 + 8));
                    i9 += 10;
                }
            }
        }
        return i2;
    }

    public final String e(int i, int i2, char[] cArr) {
        int i3;
        int i4 = i2 + i;
        byte[] bArr = this.a;
        int i5 = 0;
        char c = 0;
        char c2 = 0;
        while (i < i4) {
            int i6 = i + 1;
            byte b = bArr[i];
            if (c == 0) {
                int i7 = b & 255;
                if (i7 < 128) {
                    cArr[i5] = (char) i7;
                    i5++;
                } else if (i7 >= 224 || i7 <= 191) {
                    c2 = (char) (b & 15);
                    c = 2;
                } else {
                    i3 = b & 31;
                    c2 = (char) i3;
                    c = 1;
                }
            } else if (c == 1) {
                cArr[i5] = (char) ((b & Utf8.REPLACEMENT_BYTE) | (c2 << 6));
                i5++;
                c = 0;
            } else if (c == 2) {
                i3 = (b & Utf8.REPLACEMENT_BYTE) | (c2 << 6);
                c2 = (char) i3;
                c = 1;
            }
            i = i6;
        }
        return new String(cArr, 0, i5);
    }

    public final String f(int i, char[] cArr) {
        int iG = g(i);
        String[] strArr = this.c;
        String str = strArr[iG];
        if (str != null) {
            return str;
        }
        int i2 = this.b[iG];
        String strE = e(i2 + 2, g(i2), cArr);
        strArr[iG] = strE;
        return strE;
    }

    public final int g(int i) {
        byte[] bArr = this.a;
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }
}
