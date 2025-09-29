package defpackage;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.hyphenate.util.HanziToPinyin;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class ls0 implements hs0 {
    public static final Pattern i = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern j = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);
    public static final Pattern k = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern l = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);
    public static final Pattern m = Pattern.compile("`+");
    public static final Pattern n = Pattern.compile("^`+");
    public static final Pattern o = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");
    public static final Pattern p = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");
    public static final Pattern q = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern r = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern s = Pattern.compile("\\s+");
    public static final Pattern t = Pattern.compile(" *$");
    public final BitSet a;
    public final BitSet b;
    public final Map c;
    public final is0 d;
    public String e;
    public int f;
    public d20 g;
    public pf h;

    public static class a {
        public final int a;
        public final boolean b;
        public final boolean c;

        public a(int i, boolean z, boolean z2) {
            this.a = i;
            this.c = z;
            this.b = z2;
        }
    }

    public ls0(is0 is0Var) {
        Map mapF = f(is0Var.b());
        this.c = mapF;
        BitSet bitSetE = e(mapF.keySet());
        this.b = bitSetE;
        this.a = g(bitSetE);
        this.d = is0Var;
    }

    public static void c(char c, e20 e20Var, Map map) {
        if (((e20) map.put(Character.valueOf(c), e20Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void d(Iterable iterable, Map map) {
        l62 l62Var;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            e20 e20Var = (e20) it.next();
            char cE = e20Var.e();
            char c = e20Var.c();
            if (cE == c) {
                e20 e20Var2 = (e20) map.get(Character.valueOf(cE));
                if (e20Var2 == null || e20Var2.e() != e20Var2.c()) {
                    c(cE, e20Var, map);
                } else {
                    if (e20Var2 instanceof l62) {
                        l62Var = (l62) e20Var2;
                    } else {
                        l62 l62Var2 = new l62(cE);
                        l62Var2.f(e20Var2);
                        l62Var = l62Var2;
                    }
                    l62Var.f(e20Var);
                    map.put(Character.valueOf(cE), l62Var);
                }
            } else {
                c(cE, e20Var, map);
                c(c, e20Var, map);
            }
        }
    }

    public static BitSet e(Set set) {
        BitSet bitSet = new BitSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            bitSet.set(((Character) it.next()).charValue());
        }
        return bitSet;
    }

    public static Map f(List list) {
        HashMap map = new HashMap();
        d(Arrays.asList(new r9(), new ki2()), map);
        d(list, map);
        return map;
    }

    public static BitSet g(BitSet bitSet) {
        BitSet bitSet2 = new BitSet();
        bitSet2.or(bitSet);
        bitSet2.set(10);
        bitSet2.set(96);
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(92);
        bitSet2.set(33);
        bitSet2.set(60);
        bitSet2.set(38);
        return bitSet2;
    }

    public final oe1 A() {
        int i2 = this.f;
        int length = this.e.length();
        while (true) {
            int i3 = this.f;
            if (i3 == length || this.a.get(this.e.charAt(i3))) {
                break;
            }
            this.f++;
        }
        int i4 = this.f;
        if (i2 != i4) {
            return M(this.e, i2, i4);
        }
        return null;
    }

    public final char B() {
        if (this.f < this.e.length()) {
            return this.e.charAt(this.f);
        }
        return (char) 0;
    }

    public final void C(d20 d20Var) {
        boolean z;
        HashMap map = new HashMap();
        d20 d20Var2 = this.g;
        while (d20Var2 != null) {
            d20 d20Var3 = d20Var2.e;
            if (d20Var3 == d20Var) {
                break;
            } else {
                d20Var2 = d20Var3;
            }
        }
        while (d20Var2 != null) {
            char c = d20Var2.b;
            e20 e20Var = (e20) this.c.get(Character.valueOf(c));
            if (!d20Var2.d || e20Var == null) {
                d20Var2 = d20Var2.f;
            } else {
                char cE = e20Var.e();
                d20 d20Var4 = d20Var2.e;
                int iA = 0;
                boolean z2 = false;
                while (d20Var4 != null && d20Var4 != d20Var && d20Var4 != map.get(Character.valueOf(c))) {
                    if (d20Var4.c && d20Var4.b == cE) {
                        iA = e20Var.a(d20Var4, d20Var2);
                        z2 = true;
                        if (iA > 0) {
                            z = true;
                            break;
                        }
                    }
                    d20Var4 = d20Var4.e;
                }
                z = z2;
                z2 = false;
                if (z2) {
                    kc2 kc2Var = d20Var4.a;
                    kc2 kc2Var2 = d20Var2.a;
                    d20Var4.g -= iA;
                    d20Var2.g -= iA;
                    kc2Var.n(kc2Var.m().substring(0, kc2Var.m().length() - iA));
                    kc2Var2.n(kc2Var2.m().substring(0, kc2Var2.m().length() - iA));
                    G(d20Var4, d20Var2);
                    k(kc2Var, kc2Var2);
                    e20Var.b(kc2Var, kc2Var2, iA);
                    if (d20Var4.g == 0) {
                        E(d20Var4);
                    }
                    if (d20Var2.g == 0) {
                        d20 d20Var5 = d20Var2.f;
                        E(d20Var2);
                        d20Var2 = d20Var5;
                    }
                } else {
                    if (!z) {
                        map.put(Character.valueOf(c), d20Var2.e);
                        if (!d20Var2.c) {
                            F(d20Var2);
                        }
                    }
                    d20Var2 = d20Var2.f;
                }
            }
        }
        while (true) {
            d20 d20Var6 = this.g;
            if (d20Var6 == null || d20Var6 == d20Var) {
                return;
            } else {
                F(d20Var6);
            }
        }
    }

    public final void D(d20 d20Var) {
        d20 d20Var2 = d20Var.e;
        if (d20Var2 != null) {
            d20Var2.f = d20Var.f;
        }
        d20 d20Var3 = d20Var.f;
        if (d20Var3 == null) {
            this.g = d20Var2;
        } else {
            d20Var3.e = d20Var2;
        }
    }

    public final void E(d20 d20Var) {
        d20Var.a.l();
        D(d20Var);
    }

    public final void F(d20 d20Var) {
        D(d20Var);
    }

    public final void G(d20 d20Var, d20 d20Var2) {
        d20 d20Var3 = d20Var2.e;
        while (d20Var3 != null && d20Var3 != d20Var) {
            d20 d20Var4 = d20Var3.e;
            F(d20Var3);
            d20Var3 = d20Var4;
        }
    }

    public final void H() {
        this.h = this.h.d;
    }

    public void I(String str) {
        this.e = str;
        this.f = 0;
        this.g = null;
        this.h = null;
    }

    public final a J(e20 e20Var, char c) {
        boolean z;
        int i2 = this.f;
        boolean z2 = false;
        int i3 = 0;
        while (B() == c) {
            i3++;
            this.f++;
        }
        if (i3 < e20Var.d()) {
            this.f = i2;
            return null;
        }
        String strValueOf = ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE;
        String strSubstring = i2 == 0 ? ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE : this.e.substring(i2 - 1, i2);
        char cB = B();
        if (cB != 0) {
            strValueOf = String.valueOf(cB);
        }
        Pattern pattern = i;
        boolean zMatches = pattern.matcher(strSubstring).matches();
        Pattern pattern2 = r;
        boolean zMatches2 = pattern2.matcher(strSubstring).matches();
        boolean zMatches3 = pattern.matcher(strValueOf).matches();
        boolean zMatches4 = pattern2.matcher(strValueOf).matches();
        boolean z3 = !zMatches4 && (!zMatches3 || zMatches2 || zMatches);
        boolean z4 = !zMatches2 && (!zMatches || zMatches4 || zMatches3);
        if (c == '_') {
            z = z3 && (!z4 || zMatches);
            if (z4 && (!z3 || zMatches3)) {
                z2 = true;
            }
        } else {
            boolean z5 = z3 && c == e20Var.e();
            if (z4 && c == e20Var.c()) {
                z2 = true;
            }
            z = z5;
        }
        this.f = i2;
        return new a(i3, z, z2);
    }

    public final void K() {
        h(q);
    }

    public final kc2 L(String str) {
        return new kc2(str);
    }

    public final kc2 M(String str, int i2, int i3) {
        return new kc2(str.substring(i2, i3));
    }

    @Override // defpackage.hs0
    public void a(String str, oe1 oe1Var) {
        I(str.trim());
        oe1 oe1VarU = null;
        while (true) {
            oe1VarU = u(oe1VarU);
            if (oe1VarU == null) {
                C(null);
                i(oe1Var);
                return;
            }
            oe1Var.b(oe1VarU);
        }
    }

    public final void b(pf pfVar) {
        pf pfVar2 = this.h;
        if (pfVar2 != null) {
            pfVar2.g = true;
        }
        this.h = pfVar;
    }

    public final String h(Pattern pattern) {
        if (this.f >= this.e.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.e);
        matcher.region(this.f, this.e.length());
        if (!matcher.find()) {
            return null;
        }
        this.f = matcher.end();
        return matcher.group();
    }

    public final void i(oe1 oe1Var) {
        if (oe1Var.c() == oe1Var.d()) {
            return;
        }
        l(oe1Var.c(), oe1Var.d());
    }

    public final void j(kc2 kc2Var, kc2 kc2Var2, int i2) {
        if (kc2Var == null || kc2Var2 == null || kc2Var == kc2Var2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(kc2Var.m());
        oe1 oe1VarE = kc2Var.e();
        oe1 oe1VarE2 = kc2Var2.e();
        while (oe1VarE != oe1VarE2) {
            sb.append(((kc2) oe1VarE).m());
            oe1 oe1VarE3 = oe1VarE.e();
            oe1VarE.l();
            oe1VarE = oe1VarE3;
        }
        kc2Var.n(sb.toString());
    }

    public final void k(oe1 oe1Var, oe1 oe1Var2) {
        if (oe1Var == oe1Var2 || oe1Var.e() == oe1Var2) {
            return;
        }
        l(oe1Var.e(), oe1Var2.g());
    }

    public final void l(oe1 oe1Var, oe1 oe1Var2) {
        kc2 kc2Var = null;
        kc2 kc2Var2 = null;
        int length = 0;
        while (oe1Var != null) {
            if (oe1Var instanceof kc2) {
                kc2Var2 = (kc2) oe1Var;
                if (kc2Var == null) {
                    kc2Var = kc2Var2;
                }
                length += kc2Var2.m().length();
            } else {
                j(kc2Var, kc2Var2, length);
                kc2Var = null;
                kc2Var2 = null;
                length = 0;
            }
            if (oe1Var == oe1Var2) {
                break;
            } else {
                oe1Var = oe1Var.e();
            }
        }
        j(kc2Var, kc2Var2, length);
    }

    public final oe1 m() {
        String strH = h(o);
        if (strH != null) {
            String strSubstring = strH.substring(1, strH.length() - 1);
            a21 a21Var = new a21("mailto:" + strSubstring, null);
            a21Var.b(new kc2(strSubstring));
            return a21Var;
        }
        String strH2 = h(p);
        if (strH2 == null) {
            return null;
        }
        String strSubstring2 = strH2.substring(1, strH2.length() - 1);
        a21 a21Var2 = new a21(strSubstring2, null);
        a21Var2.b(new kc2(strSubstring2));
        return a21Var2;
    }

    public final oe1 n() {
        this.f++;
        if (B() == '\n') {
            hl0 hl0Var = new hl0();
            this.f++;
            return hl0Var;
        }
        if (this.f < this.e.length()) {
            Pattern pattern = k;
            String str = this.e;
            int i2 = this.f;
            if (pattern.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.e;
                int i3 = this.f;
                kc2 kc2VarM = M(str2, i3, i3 + 1);
                this.f++;
                return kc2VarM;
            }
        }
        return L("\\");
    }

    public final oe1 o() {
        String strH;
        String strH2 = h(n);
        if (strH2 == null) {
            return null;
        }
        int i2 = this.f;
        do {
            strH = h(m);
            if (strH == null) {
                this.f = i2;
                return L(strH2);
            }
        } while (!strH.equals(strH2));
        ys ysVar = new ys();
        String strReplace = this.e.substring(i2, this.f - strH2.length()).replace('\n', ' ');
        if (strReplace.length() >= 3 && strReplace.charAt(0) == ' ' && strReplace.charAt(strReplace.length() - 1) == ' ' && yj1.e(strReplace)) {
            strReplace = strReplace.substring(1, strReplace.length() - 1);
        }
        ysVar.n(strReplace);
        return ysVar;
    }

    public final oe1 p() {
        int i2 = this.f;
        this.f = i2 + 1;
        if (B() != '[') {
            return L("!");
        }
        this.f++;
        kc2 kc2VarL = L("![");
        b(pf.a(kc2VarL, i2 + 1, this.h, this.g));
        return kc2VarL;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.oe1 q() {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls0.q():oe1");
    }

    public final oe1 r(e20 e20Var, char c) {
        a aVarJ = J(e20Var, c);
        if (aVarJ == null) {
            return null;
        }
        int i2 = aVarJ.a;
        int i3 = this.f;
        int i4 = i3 + i2;
        this.f = i4;
        kc2 kc2VarM = M(this.e, i3, i4);
        d20 d20Var = new d20(kc2VarM, c, aVarJ.c, aVarJ.b, this.g);
        this.g = d20Var;
        d20Var.g = i2;
        d20Var.h = i2;
        d20 d20Var2 = d20Var.e;
        if (d20Var2 != null) {
            d20Var2.f = d20Var;
        }
        return kc2VarM;
    }

    public final oe1 s() {
        String strH = h(l);
        if (strH != null) {
            return L(im0.a(strH));
        }
        return null;
    }

    public final oe1 t() {
        String strH = h(j);
        if (strH == null) {
            return null;
        }
        lm0 lm0Var = new lm0();
        lm0Var.m(strH);
        return lm0Var;
    }

    public final oe1 u(oe1 oe1Var) {
        oe1 oe1VarY;
        char cB = B();
        if (cB == 0) {
            return null;
        }
        if (cB == '\n') {
            oe1VarY = y(oe1Var);
        } else if (cB == '!') {
            oe1VarY = p();
        } else if (cB == '&') {
            oe1VarY = s();
        } else if (cB == '<') {
            oe1VarY = m();
            if (oe1VarY == null) {
                oe1VarY = t();
            }
        } else if (cB != '`') {
            switch (cB) {
                case '[':
                    oe1VarY = z();
                    break;
                case '\\':
                    oe1VarY = n();
                    break;
                case ']':
                    oe1VarY = q();
                    break;
                default:
                    if (!this.b.get(cB)) {
                        oe1VarY = A();
                        break;
                    } else {
                        oe1VarY = r((e20) this.c.get(Character.valueOf(cB)), cB);
                        break;
                    }
            }
        } else {
            oe1VarY = o();
        }
        if (oe1VarY != null) {
            return oe1VarY;
        }
        this.f++;
        return L(String.valueOf(cB));
    }

    public final String v() {
        int iA = f21.a(this.e, this.f);
        if (iA == -1) {
            return null;
        }
        String strSubstring = B() == '<' ? this.e.substring(this.f + 1, iA - 1) : this.e.substring(this.f, iA);
        this.f = iA;
        return r90.e(strSubstring);
    }

    public int w() {
        if (this.f < this.e.length() && this.e.charAt(this.f) == '[') {
            int i2 = this.f + 1;
            int iC = f21.c(this.e, i2);
            int i3 = iC - i2;
            if (iC != -1 && i3 <= 999 && iC < this.e.length() && this.e.charAt(iC) == ']') {
                this.f = iC + 1;
                return i3 + 2;
            }
        }
        return 0;
    }

    public final String x() {
        int iD = f21.d(this.e, this.f);
        if (iD == -1) {
            return null;
        }
        String strSubstring = this.e.substring(this.f + 1, iD - 1);
        this.f = iD;
        return r90.e(strSubstring);
    }

    public final oe1 y(oe1 oe1Var) {
        this.f++;
        if (oe1Var instanceof kc2) {
            kc2 kc2Var = (kc2) oe1Var;
            if (kc2Var.m().endsWith(HanziToPinyin.Token.SEPARATOR)) {
                String strM = kc2Var.m();
                Matcher matcher = t.matcher(strM);
                int iEnd = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (iEnd > 0) {
                    kc2Var.n(strM.substring(0, strM.length() - iEnd));
                }
                return iEnd >= 2 ? new hl0() : new j52();
            }
        }
        return new j52();
    }

    public final oe1 z() {
        int i2 = this.f;
        this.f = i2 + 1;
        kc2 kc2VarL = L("[");
        b(pf.b(kc2VarL, i2, this.h, this.g));
        return kc2VarL;
    }
}
