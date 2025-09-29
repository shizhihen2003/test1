package defpackage;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: classes2.dex */
public abstract class z72 extends y72 {
    public static /* synthetic */ boolean A(String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return y(str, str2, i, z);
    }

    public static /* synthetic */ boolean B(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return z(str, str2, z);
    }

    public static String k(char[] cArr) {
        rt0.f(cArr, "<this>");
        return new String(cArr);
    }

    public static String l(char[] cArr, int i, int i2) {
        rt0.f(cArr, "<this>");
        v.Companion.a(i, i2, cArr.length);
        return new String(cArr, i, i2 - i);
    }

    public static boolean m(String str, String str2, boolean z) {
        rt0.f(str, "<this>");
        rt0.f(str2, "suffix");
        return !z ? str.endsWith(str2) : r(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean n(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m(str, str2, z);
    }

    public static boolean o(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static Comparator p(m72 m72Var) {
        rt0.f(m72Var, "<this>");
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        rt0.e(comparator, "CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    public static final boolean q(CharSequence charSequence) {
        rt0.f(charSequence, "<this>");
        if (charSequence.length() != 0) {
            Iterable iterableK = a82.K(charSequence);
            if (!(iterableK instanceof Collection) || !((Collection) iterableK).isEmpty()) {
                Iterator it = iterableK.iterator();
                while (it.hasNext()) {
                    if (!kr.c(charSequence.charAt(((gt0) it).a()))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static final boolean r(String str, int i, String str2, int i2, int i3, boolean z) {
        rt0.f(str, "<this>");
        rt0.f(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static /* synthetic */ boolean s(String str, int i, String str2, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            z = false;
        }
        return r(str, i, str2, i2, i3, z);
    }

    public static String t(CharSequence charSequence, int i) {
        rt0.f(charSequence, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        }
        if (i == 0) {
            return "";
        }
        if (i == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i];
            for (int i2 = 0; i2 < i; i2++) {
                cArr[i2] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i);
        gt0 gt0VarH = new jt0(1, i).iterator();
        while (gt0VarH.hasNext()) {
            gt0VarH.a();
            sb.append(charSequence);
        }
        String string = sb.toString();
        rt0.c(string);
        return string;
    }

    public static final String u(String str, char c, char c2, boolean z) {
        rt0.f(str, "<this>");
        if (!z) {
            String strReplace = str.replace(c, c2);
            rt0.e(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (lr.d(cCharAt, c, z)) {
                cCharAt = c2;
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        rt0.e(string, "toString(...)");
        return string;
    }

    public static final String v(String str, String str2, String str3, boolean z) {
        rt0.f(str, "<this>");
        rt0.f(str2, "oldValue");
        rt0.f(str3, "newValue");
        int i = 0;
        int iN = a82.N(str, str2, 0, z);
        if (iN < 0) {
            return str;
        }
        int length = str2.length();
        int iC = xr1.c(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, iN);
            sb.append(str3);
            i = iN + length;
            if (iN >= str.length()) {
                break;
            }
            iN = a82.N(str, str2, iN + iC, z);
        } while (iN > 0);
        sb.append((CharSequence) str, i, str.length());
        String string = sb.toString();
        rt0.e(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String w(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return u(str, c, c2, z);
    }

    public static /* synthetic */ String x(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return v(str, str2, str3, z);
    }

    public static boolean y(String str, String str2, int i, boolean z) {
        rt0.f(str, "<this>");
        rt0.f(str2, "prefix");
        return !z ? str.startsWith(str2, i) : r(str, i, str2, 0, str2.length(), z);
    }

    public static boolean z(String str, String str2, boolean z) {
        rt0.f(str, "<this>");
        rt0.f(str2, "prefix");
        return !z ? str.startsWith(str2) : r(str, 0, str2, 0, str2.length(), z);
    }
}
