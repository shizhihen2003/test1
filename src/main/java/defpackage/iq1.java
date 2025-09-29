package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public abstract class iq1 {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static void A(InputStream inputStream) {
        a90.h(inputStream);
        int iJ = a90.j(inputStream);
        if (iJ == 6 || iJ == 7) {
            return;
        }
        while (iJ > 0) {
            a90.j(inputStream);
            for (int iJ2 = a90.j(inputStream); iJ2 > 0; iJ2--) {
                a90.h(inputStream);
            }
            iJ--;
        }
    }

    public static boolean B(OutputStream outputStream, byte[] bArr, u30[] u30VarArr) throws IOException {
        if (Arrays.equals(bArr, jq1.a)) {
            N(outputStream, u30VarArr);
            return true;
        }
        if (Arrays.equals(bArr, jq1.b)) {
            M(outputStream, u30VarArr);
            return true;
        }
        if (Arrays.equals(bArr, jq1.d)) {
            K(outputStream, u30VarArr);
            return true;
        }
        if (Arrays.equals(bArr, jq1.c)) {
            L(outputStream, u30VarArr);
            return true;
        }
        if (!Arrays.equals(bArr, jq1.e)) {
            return false;
        }
        J(outputStream, u30VarArr);
        return true;
    }

    public static void C(OutputStream outputStream, u30 u30Var) throws IOException {
        int iIntValue = 0;
        for (int i : u30Var.h) {
            Integer numValueOf = Integer.valueOf(i);
            a90.p(outputStream, numValueOf.intValue() - iIntValue);
            iIntValue = numValueOf.intValue();
        }
    }

    public static pq2 D(u30[] u30VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            a90.p(byteArrayOutputStream, u30VarArr.length);
            int i = 2;
            for (u30 u30Var : u30VarArr) {
                a90.q(byteArrayOutputStream, u30Var.c);
                a90.q(byteArrayOutputStream, u30Var.d);
                a90.q(byteArrayOutputStream, u30Var.g);
                String strJ = j(u30Var.a, u30Var.b, jq1.a);
                int iK = a90.k(strJ);
                a90.p(byteArrayOutputStream, iK);
                i = i + 14 + iK;
                a90.n(byteArrayOutputStream, strJ);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i == byteArray.length) {
                pq2 pq2Var = new pq2(yd0.DEX_FILES, i, byteArray, false);
                byteArrayOutputStream.close();
                return pq2Var;
            }
            throw a90.c("Expected size " + i + ", does not match actual size " + byteArray.length);
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void E(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(a);
        outputStream.write(bArr);
    }

    public static void F(OutputStream outputStream, u30 u30Var) throws IOException {
        I(outputStream, u30Var);
        C(outputStream, u30Var);
        H(outputStream, u30Var);
    }

    public static void G(OutputStream outputStream, u30 u30Var, String str) throws IOException {
        a90.p(outputStream, a90.k(str));
        a90.p(outputStream, u30Var.e);
        a90.q(outputStream, u30Var.f);
        a90.q(outputStream, u30Var.c);
        a90.q(outputStream, u30Var.g);
        a90.n(outputStream, str);
    }

    public static void H(OutputStream outputStream, u30 u30Var) throws IOException {
        byte[] bArr = new byte[k(u30Var.g)];
        for (Map.Entry entry : u30Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                z(bArr, 2, iIntValue, u30Var);
            }
            if ((iIntValue2 & 4) != 0) {
                z(bArr, 4, iIntValue, u30Var);
            }
        }
        outputStream.write(bArr);
    }

    public static void I(OutputStream outputStream, u30 u30Var) throws IOException {
        int i = 0;
        for (Map.Entry entry : u30Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                a90.p(outputStream, iIntValue - i);
                a90.p(outputStream, 0);
                i = iIntValue;
            }
        }
    }

    public static void J(OutputStream outputStream, u30[] u30VarArr) throws IOException {
        a90.p(outputStream, u30VarArr.length);
        for (u30 u30Var : u30VarArr) {
            String strJ = j(u30Var.a, u30Var.b, jq1.e);
            a90.p(outputStream, a90.k(strJ));
            a90.p(outputStream, u30Var.i.size());
            a90.p(outputStream, u30Var.h.length);
            a90.q(outputStream, u30Var.c);
            a90.n(outputStream, strJ);
            Iterator it = u30Var.i.keySet().iterator();
            while (it.hasNext()) {
                a90.p(outputStream, ((Integer) it.next()).intValue());
            }
            for (int i : u30Var.h) {
                a90.p(outputStream, i);
            }
        }
    }

    public static void K(OutputStream outputStream, u30[] u30VarArr) throws IOException {
        a90.r(outputStream, u30VarArr.length);
        for (u30 u30Var : u30VarArr) {
            int size = u30Var.i.size() * 4;
            String strJ = j(u30Var.a, u30Var.b, jq1.d);
            a90.p(outputStream, a90.k(strJ));
            a90.p(outputStream, u30Var.h.length);
            a90.q(outputStream, size);
            a90.q(outputStream, u30Var.c);
            a90.n(outputStream, strJ);
            Iterator it = u30Var.i.keySet().iterator();
            while (it.hasNext()) {
                a90.p(outputStream, ((Integer) it.next()).intValue());
                a90.p(outputStream, 0);
            }
            for (int i : u30Var.h) {
                a90.p(outputStream, i);
            }
        }
    }

    public static void L(OutputStream outputStream, u30[] u30VarArr) throws IOException {
        byte[] bArrB = b(u30VarArr, jq1.c);
        a90.r(outputStream, u30VarArr.length);
        a90.m(outputStream, bArrB);
    }

    public static void M(OutputStream outputStream, u30[] u30VarArr) throws IOException {
        byte[] bArrB = b(u30VarArr, jq1.b);
        a90.r(outputStream, u30VarArr.length);
        a90.m(outputStream, bArrB);
    }

    public static void N(OutputStream outputStream, u30[] u30VarArr) throws IOException {
        O(outputStream, u30VarArr);
    }

    public static void O(OutputStream outputStream, u30[] u30VarArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(D(u30VarArr));
        arrayList.add(c(u30VarArr));
        arrayList.add(d(u30VarArr));
        long length2 = jq1.a.length + a.length + 4 + (arrayList.size() * 16);
        a90.q(outputStream, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            pq2 pq2Var = (pq2) arrayList.get(i);
            a90.q(outputStream, pq2Var.a.b());
            a90.q(outputStream, length2);
            if (pq2Var.d) {
                byte[] bArr = pq2Var.c;
                long length3 = bArr.length;
                byte[] bArrB = a90.b(bArr);
                arrayList2.add(bArrB);
                a90.q(outputStream, bArrB.length);
                a90.q(outputStream, length3);
                length = bArrB.length;
            } else {
                arrayList2.add(pq2Var.c);
                a90.q(outputStream, pq2Var.c.length);
                a90.q(outputStream, 0L);
                length = pq2Var.c.length;
            }
            length2 += length;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            outputStream.write((byte[]) arrayList2.get(i2));
        }
    }

    public static int a(u30 u30Var) {
        Iterator it = u30Var.i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
        }
        return iIntValue;
    }

    public static byte[] b(u30[] u30VarArr, byte[] bArr) throws IOException {
        int i = 0;
        int iK = 0;
        for (u30 u30Var : u30VarArr) {
            iK += a90.k(j(u30Var.a, u30Var.b, bArr)) + 16 + (u30Var.e * 2) + u30Var.f + k(u30Var.g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iK);
        if (Arrays.equals(bArr, jq1.c)) {
            int length = u30VarArr.length;
            while (i < length) {
                u30 u30Var2 = u30VarArr[i];
                G(byteArrayOutputStream, u30Var2, j(u30Var2.a, u30Var2.b, bArr));
                F(byteArrayOutputStream, u30Var2);
                i++;
            }
        } else {
            for (u30 u30Var3 : u30VarArr) {
                G(byteArrayOutputStream, u30Var3, j(u30Var3.a, u30Var3.b, bArr));
            }
            int length2 = u30VarArr.length;
            while (i < length2) {
                F(byteArrayOutputStream, u30VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == iK) {
            return byteArrayOutputStream.toByteArray();
        }
        throw a90.c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iK);
    }

    public static pq2 c(u30[] u30VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < u30VarArr.length; i2++) {
            try {
                u30 u30Var = u30VarArr[i2];
                a90.p(byteArrayOutputStream, i2);
                a90.p(byteArrayOutputStream, u30Var.e);
                i = i + 4 + (u30Var.e * 2);
                C(byteArrayOutputStream, u30Var);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            pq2 pq2Var = new pq2(yd0.CLASSES, i, byteArray, true);
            byteArrayOutputStream.close();
            return pq2Var;
        }
        throw a90.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    public static pq2 d(u30[] u30VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < u30VarArr.length; i2++) {
            try {
                u30 u30Var = u30VarArr[i2];
                int iA = a(u30Var);
                byte[] bArrE = e(u30Var);
                byte[] bArrF = f(u30Var);
                a90.p(byteArrayOutputStream, i2);
                int length = bArrE.length + 2 + bArrF.length;
                a90.q(byteArrayOutputStream, length);
                a90.p(byteArrayOutputStream, iA);
                byteArrayOutputStream.write(bArrE);
                byteArrayOutputStream.write(bArrF);
                i = i + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            pq2 pq2Var = new pq2(yd0.METHODS, i, byteArray, true);
            byteArrayOutputStream.close();
            return pq2Var;
        }
        throw a90.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    public static byte[] e(u30 u30Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            H(byteArrayOutputStream, u30Var);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static byte[] f(u30 u30Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            I(byteArrayOutputStream, u30Var);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String g(String str, String str2) {
        return "!".equals(str2) ? str.replace(":", "!") : ":".equals(str2) ? str.replace("!", ":") : str;
    }

    public static String h(String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(":");
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    public static u30 i(u30[] u30VarArr, String str) {
        if (u30VarArr.length <= 0) {
            return null;
        }
        String strH = h(str);
        for (int i = 0; i < u30VarArr.length; i++) {
            if (u30VarArr[i].b.equals(strH)) {
                return u30VarArr[i];
            }
        }
        return null;
    }

    public static String j(String str, String str2, byte[] bArr) {
        String strA = jq1.a(bArr);
        if (str.length() <= 0) {
            return g(str2, strA);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return g(str2, strA);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + jq1.a(bArr) + str2;
    }

    public static int k(int i) {
        return y(i * 2) / 8;
    }

    public static int l(int i, int i2, int i3) {
        if (i == 1) {
            throw a90.c("HOT methods are not stored in the bitmap");
        }
        if (i == 2) {
            return i2;
        }
        if (i == 4) {
            return i2 + i3;
        }
        throw a90.c("Unexpected flag: " + i);
    }

    public static int[] m(InputStream inputStream, int i) {
        int[] iArr = new int[i];
        int iH = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iH += a90.h(inputStream);
            iArr[i2] = iH;
        }
        return iArr;
    }

    public static int n(BitSet bitSet, int i, int i2) {
        int i3 = bitSet.get(l(2, i, i2)) ? 2 : 0;
        return bitSet.get(l(4, i, i2)) ? i3 | 4 : i3;
    }

    public static byte[] o(InputStream inputStream, byte[] bArr) {
        if (Arrays.equals(bArr, a90.d(inputStream, bArr.length))) {
            return a90.d(inputStream, jq1.b.length);
        }
        throw a90.c("Invalid magic");
    }

    public static void p(InputStream inputStream, u30 u30Var) {
        int iAvailable = inputStream.available() - u30Var.f;
        int iH = 0;
        while (inputStream.available() > iAvailable) {
            iH += a90.h(inputStream);
            u30Var.i.put(Integer.valueOf(iH), 1);
            for (int iH2 = a90.h(inputStream); iH2 > 0; iH2--) {
                A(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw a90.c("Read too much data during profile line parse");
        }
    }

    public static u30[] q(InputStream inputStream, byte[] bArr, byte[] bArr2, u30[] u30VarArr) {
        if (Arrays.equals(bArr, jq1.f)) {
            if (Arrays.equals(jq1.a, bArr2)) {
                throw a90.c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return r(inputStream, bArr, u30VarArr);
        }
        if (Arrays.equals(bArr, jq1.g)) {
            return t(inputStream, bArr2, u30VarArr);
        }
        throw a90.c("Unsupported meta version");
    }

    public static u30[] r(InputStream inputStream, byte[] bArr, u30[] u30VarArr) throws IOException {
        if (!Arrays.equals(bArr, jq1.f)) {
            throw a90.c("Unsupported meta version");
        }
        int iJ = a90.j(inputStream);
        byte[] bArrE = a90.e(inputStream, (int) a90.i(inputStream), (int) a90.i(inputStream));
        if (inputStream.read() > 0) {
            throw a90.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            u30[] u30VarArrS = s(byteArrayInputStream, iJ, u30VarArr);
            byteArrayInputStream.close();
            return u30VarArrS;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static u30[] s(InputStream inputStream, int i, u30[] u30VarArr) {
        if (inputStream.available() == 0) {
            return new u30[0];
        }
        if (i != u30VarArr.length) {
            throw a90.c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iH = a90.h(inputStream);
            iArr[i2] = a90.h(inputStream);
            strArr[i2] = a90.f(inputStream, iH);
        }
        for (int i3 = 0; i3 < i; i3++) {
            u30 u30Var = u30VarArr[i3];
            if (!u30Var.b.equals(strArr[i3])) {
                throw a90.c("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            u30Var.e = i4;
            u30Var.h = m(inputStream, i4);
        }
        return u30VarArr;
    }

    public static u30[] t(InputStream inputStream, byte[] bArr, u30[] u30VarArr) throws IOException {
        int iH = a90.h(inputStream);
        byte[] bArrE = a90.e(inputStream, (int) a90.i(inputStream), (int) a90.i(inputStream));
        if (inputStream.read() > 0) {
            throw a90.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            u30[] u30VarArrU = u(byteArrayInputStream, bArr, iH, u30VarArr);
            byteArrayInputStream.close();
            return u30VarArrU;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static u30[] u(InputStream inputStream, byte[] bArr, int i, u30[] u30VarArr) {
        if (inputStream.available() == 0) {
            return new u30[0];
        }
        if (i != u30VarArr.length) {
            throw a90.c("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            a90.h(inputStream);
            String strF = a90.f(inputStream, a90.h(inputStream));
            long jI = a90.i(inputStream);
            int iH = a90.h(inputStream);
            u30 u30VarI = i(u30VarArr, strF);
            if (u30VarI == null) {
                throw a90.c("Missing profile key: " + strF);
            }
            u30VarI.d = jI;
            int[] iArrM = m(inputStream, iH);
            if (Arrays.equals(bArr, jq1.e)) {
                u30VarI.e = iH;
                u30VarI.h = iArrM;
            }
        }
        return u30VarArr;
    }

    public static void v(InputStream inputStream, u30 u30Var) {
        BitSet bitSetValueOf = BitSet.valueOf(a90.d(inputStream, a90.a(u30Var.g * 2)));
        int i = 0;
        while (true) {
            int i2 = u30Var.g;
            if (i >= i2) {
                return;
            }
            int iN = n(bitSetValueOf, i, i2);
            if (iN != 0) {
                Integer num = (Integer) u30Var.i.get(Integer.valueOf(i));
                if (num == null) {
                    num = 0;
                }
                u30Var.i.put(Integer.valueOf(i), Integer.valueOf(iN | num.intValue()));
            }
            i++;
        }
    }

    public static u30[] w(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, jq1.b)) {
            throw a90.c("Unsupported version");
        }
        int iJ = a90.j(inputStream);
        byte[] bArrE = a90.e(inputStream, (int) a90.i(inputStream), (int) a90.i(inputStream));
        if (inputStream.read() > 0) {
            throw a90.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            u30[] u30VarArrX = x(byteArrayInputStream, str, iJ);
            byteArrayInputStream.close();
            return u30VarArrX;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static u30[] x(InputStream inputStream, String str, int i) {
        if (inputStream.available() == 0) {
            return new u30[0];
        }
        u30[] u30VarArr = new u30[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iH = a90.h(inputStream);
            int iH2 = a90.h(inputStream);
            u30VarArr[i2] = new u30(str, a90.f(inputStream, iH), a90.i(inputStream), 0L, iH2, (int) a90.i(inputStream), (int) a90.i(inputStream), new int[iH2], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            u30 u30Var = u30VarArr[i3];
            p(inputStream, u30Var);
            u30Var.h = m(inputStream, u30Var.e);
            v(inputStream, u30Var);
        }
        return u30VarArr;
    }

    public static int y(int i) {
        return (i + 7) & (-8);
    }

    public static void z(byte[] bArr, int i, int i2, u30 u30Var) {
        int iL = l(i, i2, u30Var.g);
        int i3 = iL / 8;
        bArr[i3] = (byte) ((1 << (iL % 8)) | bArr[i3]);
    }
}
