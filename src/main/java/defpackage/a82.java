package defpackage;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract class a82 extends z72 {

    public static final class a extends u01 implements Function2 {
        public final /* synthetic */ char[] a;
        public final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(char[] cArr, boolean z) {
            super(2);
            this.a = cArr;
            this.b = z;
        }

        public final mj1 a(CharSequence charSequence, int i) {
            rt0.f(charSequence, "$this$$receiver");
            int iS = a82.S(charSequence, this.a, i, this.b);
            if (iS < 0) {
                return null;
            }
            return tg2.a(Integer.valueOf(iS), 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    public static final class b extends u01 implements Function2 {
        public final /* synthetic */ List a;
        public final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List list, boolean z) {
            super(2);
            this.a = list;
            this.b = z;
        }

        public final mj1 a(CharSequence charSequence, int i) {
            rt0.f(charSequence, "$this$$receiver");
            mj1 mj1VarJ = a82.J(charSequence, this.a, i, this.b, false);
            if (mj1VarJ != null) {
                return tg2.a(mj1VarJ.c(), Integer.valueOf(((String) mj1VarJ.d()).length()));
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    public static final class c extends u01 implements Function1 {
        public final /* synthetic */ CharSequence a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(CharSequence charSequence) {
            super(1);
            this.a = charSequence;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(jt0 jt0Var) {
            rt0.f(jt0Var, "it");
            return a82.t0(this.a, jt0Var);
        }
    }

    public static /* synthetic */ String A0(String str, char c2, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return y0(str, c2, str2);
    }

    public static /* synthetic */ String B0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return z0(str, str2, str3);
    }

    public static final String C0(String str, char c2, String str2) {
        rt0.f(str, "<this>");
        rt0.f(str2, "missingDelimiterValue");
        int iQ = Q(str, c2, 0, false, 6, null);
        if (iQ == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iQ);
        rt0.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean D(CharSequence charSequence, char c2, boolean z) {
        rt0.f(charSequence, "<this>");
        return Q(charSequence, c2, 0, z, 2, null) >= 0;
    }

    public static final String D0(String str, String str2, String str3) {
        rt0.f(str, "<this>");
        rt0.f(str2, "delimiter");
        rt0.f(str3, "missingDelimiterValue");
        int iR = R(str, str2, 0, false, 6, null);
        if (iR == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iR);
        rt0.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean E(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        rt0.f(charSequence, "<this>");
        rt0.f(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (R(charSequence, (String) charSequence2, 0, z, 2, null) < 0) {
                return false;
            }
        } else if (P(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) < 0) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ String E0(String str, char c2, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return C0(str, c2, str2);
    }

    public static /* synthetic */ boolean F(CharSequence charSequence, char c2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return D(charSequence, c2, z);
    }

    public static /* synthetic */ String F0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return D0(str, str2, str3);
    }

    public static /* synthetic */ boolean G(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return E(charSequence, charSequence2, z);
    }

    public static CharSequence G0(CharSequence charSequence) {
        rt0.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zC = kr.c(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static final boolean H(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        rt0.f(charSequence, "<this>");
        rt0.f(charSequence2, "suffix");
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? z72.n((String) charSequence, (String) charSequence2, false, 2, null) : e0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean I(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return H(charSequence, charSequence2, z);
    }

    public static final mj1 J(CharSequence charSequence, Collection collection, int i, boolean z, boolean z2) {
        Object next;
        Object next2;
        if (!z && collection.size() == 1) {
            String str = (String) vt.M(collection);
            int iR = !z2 ? R(charSequence, str, i, false, 4, null) : W(charSequence, str, i, false, 4, null);
            if (iR < 0) {
                return null;
            }
            return tg2.a(Integer.valueOf(iR), str);
        }
        ht0 jt0Var = !z2 ? new jt0(xr1.c(i, 0), charSequence.length()) : xr1.h(xr1.e(i, L(charSequence)), 0);
        if (charSequence instanceof String) {
            int iD = jt0Var.d();
            int iE = jt0Var.e();
            int iG = jt0Var.g();
            if ((iG > 0 && iD <= iE) || (iG < 0 && iE <= iD)) {
                while (true) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        if (z72.r(str2, 0, (String) charSequence, iD, str2.length(), z)) {
                            break;
                        }
                    }
                    String str3 = (String) next2;
                    if (str3 == null) {
                        if (iD == iE) {
                            break;
                        }
                        iD += iG;
                    } else {
                        return tg2.a(Integer.valueOf(iD), str3);
                    }
                }
            }
        } else {
            int iD2 = jt0Var.d();
            int iE2 = jt0Var.e();
            int iG2 = jt0Var.g();
            if ((iG2 > 0 && iD2 <= iE2) || (iG2 < 0 && iE2 <= iD2)) {
                while (true) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        if (e0(str4, 0, charSequence, iD2, str4.length(), z)) {
                            break;
                        }
                    }
                    String str5 = (String) next;
                    if (str5 == null) {
                        if (iD2 == iE2) {
                            break;
                        }
                        iD2 += iG2;
                    } else {
                        return tg2.a(Integer.valueOf(iD2), str5);
                    }
                }
            }
        }
        return null;
    }

    public static final jt0 K(CharSequence charSequence) {
        rt0.f(charSequence, "<this>");
        return new jt0(0, charSequence.length() - 1);
    }

    public static final int L(CharSequence charSequence) {
        rt0.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int M(CharSequence charSequence, char c2, int i, boolean z) {
        rt0.f(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? S(charSequence, new char[]{c2}, i, z) : ((String) charSequence).indexOf(c2, i);
    }

    public static final int N(CharSequence charSequence, String str, int i, boolean z) {
        rt0.f(charSequence, "<this>");
        rt0.f(str, "string");
        return (z || !(charSequence instanceof String)) ? P(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    public static final int O(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        ht0 jt0Var = !z2 ? new jt0(xr1.c(i, 0), xr1.e(i2, charSequence.length())) : xr1.h(xr1.e(i, L(charSequence)), xr1.c(i2, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iD = jt0Var.d();
            int iE = jt0Var.e();
            int iG = jt0Var.g();
            if ((iG <= 0 || iD > iE) && (iG >= 0 || iE > iD)) {
                return -1;
            }
            while (!z72.r((String) charSequence2, 0, (String) charSequence, iD, charSequence2.length(), z)) {
                if (iD == iE) {
                    return -1;
                }
                iD += iG;
            }
            return iD;
        }
        int iD2 = jt0Var.d();
        int iE2 = jt0Var.e();
        int iG2 = jt0Var.g();
        if ((iG2 <= 0 || iD2 > iE2) && (iG2 >= 0 || iE2 > iD2)) {
            return -1;
        }
        while (!e0(charSequence2, 0, charSequence, iD2, charSequence2.length(), z)) {
            if (iD2 == iE2) {
                return -1;
            }
            iD2 += iG2;
        }
        return iD2;
    }

    public static /* synthetic */ int P(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        return O(charSequence, charSequence2, i, i2, z, z2);
    }

    public static /* synthetic */ int Q(CharSequence charSequence, char c2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return M(charSequence, c2, i, z);
    }

    public static /* synthetic */ int R(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return N(charSequence, str, i, z);
    }

    public static final int S(CharSequence charSequence, char[] cArr, int i, boolean z) {
        rt0.f(charSequence, "<this>");
        rt0.f(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(c9.w(cArr), i);
        }
        gt0 gt0VarH = new jt0(xr1.c(i, 0), L(charSequence)).iterator();
        while (gt0VarH.hasNext()) {
            int iA = gt0VarH.a();
            char cCharAt = charSequence.charAt(iA);
            for (char c2 : cArr) {
                if (lr.d(c2, cCharAt, z)) {
                    return iA;
                }
            }
        }
        return -1;
    }

    public static final int T(CharSequence charSequence, char c2, int i, boolean z) {
        rt0.f(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? X(charSequence, new char[]{c2}, i, z) : ((String) charSequence).lastIndexOf(c2, i);
    }

    public static final int U(CharSequence charSequence, String str, int i, boolean z) {
        rt0.f(charSequence, "<this>");
        rt0.f(str, "string");
        return (z || !(charSequence instanceof String)) ? O(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    public static /* synthetic */ int V(CharSequence charSequence, char c2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = L(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return T(charSequence, c2, i, z);
    }

    public static /* synthetic */ int W(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = L(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return U(charSequence, str, i, z);
    }

    public static final int X(CharSequence charSequence, char[] cArr, int i, boolean z) {
        rt0.f(charSequence, "<this>");
        rt0.f(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(c9.w(cArr), i);
        }
        for (int iE = xr1.e(i, L(charSequence)); -1 < iE; iE--) {
            char cCharAt = charSequence.charAt(iE);
            for (char c2 : cArr) {
                if (lr.d(c2, cCharAt, z)) {
                    return iE;
                }
            }
        }
        return -1;
    }

    public static final n12 Y(CharSequence charSequence) {
        rt0.f(charSequence, "<this>");
        return q0(charSequence, new String[]{"\r\n", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\r"}, false, 0, 6, null);
    }

    public static final List Z(CharSequence charSequence) {
        rt0.f(charSequence, "<this>");
        return v12.p(Y(charSequence));
    }

    public static final n12 a0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2) {
        j0(i2);
        return new c20(charSequence, i, i2, new a(cArr, z));
    }

    public static final n12 b0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2) {
        j0(i2);
        return new c20(charSequence, i, i2, new b(b9.c(strArr), z));
    }

    public static /* synthetic */ n12 c0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return a0(charSequence, cArr, i, z, i2);
    }

    public static /* synthetic */ n12 d0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return b0(charSequence, strArr, i, z, i2);
    }

    public static final boolean e0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        rt0.f(charSequence, "<this>");
        rt0.f(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!lr.d(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String f0(String str, CharSequence charSequence) {
        rt0.f(str, "<this>");
        rt0.f(charSequence, "prefix");
        if (!s0(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length());
        rt0.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String g0(String str, CharSequence charSequence) {
        rt0.f(str, "<this>");
        rt0.f(charSequence, "suffix");
        if (!I(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - charSequence.length());
        rt0.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String h0(String str, CharSequence charSequence) {
        rt0.f(str, "<this>");
        rt0.f(charSequence, "delimiter");
        return i0(str, charSequence, charSequence);
    }

    public static final String i0(String str, CharSequence charSequence, CharSequence charSequence2) {
        rt0.f(str, "<this>");
        rt0.f(charSequence, "prefix");
        rt0.f(charSequence2, "suffix");
        if (str.length() < charSequence.length() + charSequence2.length() || !s0(str, charSequence, false, 2, null) || !I(str, charSequence2, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length(), str.length() - charSequence2.length());
        rt0.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void j0(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i).toString());
    }

    public static final List k0(CharSequence charSequence, char[] cArr, boolean z, int i) {
        rt0.f(charSequence, "<this>");
        rt0.f(cArr, "delimiters");
        if (cArr.length == 1) {
            return m0(charSequence, String.valueOf(cArr[0]), z, i);
        }
        Iterable iterableF = v12.f(c0(charSequence, cArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(ot.p(iterableF, 10));
        Iterator it = iterableF.iterator();
        while (it.hasNext()) {
            arrayList.add(t0(charSequence, (jt0) it.next()));
        }
        return arrayList;
    }

    public static final List l0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        rt0.f(charSequence, "<this>");
        rt0.f(strArr, "delimiters");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return m0(charSequence, str, z, i);
            }
        }
        Iterable iterableF = v12.f(d0(charSequence, strArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(ot.p(iterableF, 10));
        Iterator it = iterableF.iterator();
        while (it.hasNext()) {
            arrayList.add(t0(charSequence, (jt0) it.next()));
        }
        return arrayList;
    }

    public static final List m0(CharSequence charSequence, String str, boolean z, int i) {
        j0(i);
        int length = 0;
        int iN = N(charSequence, str, 0, z);
        if (iN == -1 || i == 1) {
            return mt.b(charSequence.toString());
        }
        boolean z2 = i > 0;
        ArrayList arrayList = new ArrayList(z2 ? xr1.e(i, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iN).toString());
            length = str.length() + iN;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iN = N(charSequence, str, length, z);
        } while (iN != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List n0(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return k0(charSequence, cArr, z, i);
    }

    public static /* synthetic */ List o0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return l0(charSequence, strArr, z, i);
    }

    public static final n12 p0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        rt0.f(charSequence, "<this>");
        rt0.f(strArr, "delimiters");
        return v12.n(d0(charSequence, strArr, 0, z, i, 2, null), new c(charSequence));
    }

    public static /* synthetic */ n12 q0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return p0(charSequence, strArr, z, i);
    }

    public static final boolean r0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        rt0.f(charSequence, "<this>");
        rt0.f(charSequence2, "prefix");
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? z72.B((String) charSequence, (String) charSequence2, false, 2, null) : e0(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean s0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return r0(charSequence, charSequence2, z);
    }

    public static final String t0(CharSequence charSequence, jt0 jt0Var) {
        rt0.f(charSequence, "<this>");
        rt0.f(jt0Var, "range");
        return charSequence.subSequence(jt0Var.k().intValue(), jt0Var.j().intValue() + 1).toString();
    }

    public static final String u0(String str, char c2, String str2) {
        rt0.f(str, "<this>");
        rt0.f(str2, "missingDelimiterValue");
        int iQ = Q(str, c2, 0, false, 6, null);
        if (iQ == -1) {
            return str2;
        }
        String strSubstring = str.substring(iQ + 1, str.length());
        rt0.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String v0(String str, String str2, String str3) {
        rt0.f(str, "<this>");
        rt0.f(str2, "delimiter");
        rt0.f(str3, "missingDelimiterValue");
        int iR = R(str, str2, 0, false, 6, null);
        if (iR == -1) {
            return str3;
        }
        String strSubstring = str.substring(iR + str2.length(), str.length());
        rt0.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String w0(String str, char c2, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return u0(str, c2, str2);
    }

    public static /* synthetic */ String x0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return v0(str, str2, str3);
    }

    public static final String y0(String str, char c2, String str2) {
        rt0.f(str, "<this>");
        rt0.f(str2, "missingDelimiterValue");
        int iV = V(str, c2, 0, false, 6, null);
        if (iV == -1) {
            return str2;
        }
        String strSubstring = str.substring(iV + 1, str.length());
        rt0.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String z0(String str, String str2, String str3) {
        rt0.f(str, "<this>");
        rt0.f(str2, "delimiter");
        rt0.f(str3, "missingDelimiterValue");
        int iW = W(str, str2, 0, false, 6, null);
        if (iW == -1) {
            return str3;
        }
        String strSubstring = str.substring(iW + str2.length(), str.length());
        rt0.e(strSubstring, "substring(...)");
        return strSubstring;
    }
}
