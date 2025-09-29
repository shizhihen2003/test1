package defpackage;

import com.hyphenate.chat.MessageEncoder;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class xu0 implements lu0 {
    public static ConcurrentMap g = new ConcurrentHashMap(128, 0.75f, 1);
    public final String a;
    public b0[] b;
    public boolean c;
    public z12 d;
    public wj1 e;
    public boolean f;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[u.values().length];
            a = iArr;
            try {
                iArr[u.EQ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[u.NE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[u.GE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[u.GT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[u.LE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[u.LT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class a0 extends v {
        public final Pattern f;
        public final boolean g;

        public a0(String str, boolean z, String str2, boolean z2) {
            super(str, z);
            this.f = Pattern.compile(str2);
            this.g = z2;
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            Object objB = b(xu0Var, obj, obj3);
            if (objB == null) {
                return false;
            }
            boolean zMatches = this.f.matcher(objB.toString()).matches();
            return this.g ? !zMatches : zMatches;
        }
    }

    public static class b implements b0 {
        public final int a;

        public b(int i) {
            this.a = i;
        }

        @Override // xu0.b0
        public Object a(xu0 xu0Var, Object obj, Object obj2) {
            return xu0Var.i(obj2, this.a);
        }
    }

    public interface b0 {
        Object a(xu0 xu0Var, Object obj, Object obj2);
    }

    public static class c extends v {
        public final double f;
        public final u g;

        public c(String str, boolean z, double d, u uVar) {
            super(str, z);
            this.f = d;
            this.g = uVar;
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            Object objB = b(xu0Var, obj, obj3);
            if (objB == null || !(objB instanceof Number)) {
                return false;
            }
            double dDoubleValue = ((Number) objB).doubleValue();
            switch (a.a[this.g.ordinal()]) {
                case 1:
                    if (dDoubleValue == this.f) {
                        break;
                    }
                    break;
                case 2:
                    if (dDoubleValue != this.f) {
                        break;
                    }
                    break;
                case 3:
                    if (dDoubleValue >= this.f) {
                        break;
                    }
                    break;
                case 4:
                    if (dDoubleValue > this.f) {
                        break;
                    }
                    break;
                case 5:
                    if (dDoubleValue <= this.f) {
                        break;
                    }
                    break;
                case 6:
                    if (dDoubleValue < this.f) {
                        break;
                    }
                    break;
            }
            return false;
        }
    }

    public static class c0 implements b0 {
        public static final c0 a = new c0();

        @Override // xu0.b0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer a(xu0 xu0Var, Object obj, Object obj2) {
            return Integer.valueOf(xu0Var.h(obj2));
        }
    }

    public interface d {
        boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3);
    }

    public static class d0 extends v {
        public final String[] f;
        public final boolean g;

        public d0(String str, boolean z, String[] strArr, boolean z2) {
            super(str, z);
            this.f = strArr;
            this.g = z2;
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            Object objB = b(xu0Var, obj, obj3);
            for (String str : this.f) {
                if (str == objB) {
                    return !this.g;
                }
                if (str != null && str.equals(objB)) {
                    return !this.g;
                }
            }
            return this.g;
        }
    }

    public static class e implements d {
        public boolean a;
        public List b;

        public e(d dVar, d dVar2, boolean z) {
            ArrayList arrayList = new ArrayList(2);
            this.b = arrayList;
            arrayList.add(dVar);
            this.b.add(dVar2);
            this.a = z;
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            if (this.a) {
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    if (!((d) it.next()).a(xu0Var, obj, obj2, obj3)) {
                        return false;
                    }
                }
                return true;
            }
            Iterator it2 = this.b.iterator();
            while (it2.hasNext()) {
                if (((d) it2.next()).a(xu0Var, obj, obj2, obj3)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static class e0 extends v {
        public final String f;
        public final u g;

        public e0(String str, boolean z, String str2, u uVar) {
            super(str, z);
            this.f = str2;
            this.g = uVar;
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            Object objB = b(xu0Var, obj, obj3);
            u uVar = this.g;
            if (uVar == u.EQ) {
                return this.f.equals(objB);
            }
            if (uVar == u.NE) {
                return !this.f.equals(objB);
            }
            if (objB == null) {
                return false;
            }
            int iCompareTo = this.f.compareTo(objB.toString());
            u uVar2 = this.g;
            return uVar2 == u.GE ? iCompareTo <= 0 : uVar2 == u.GT ? iCompareTo < 0 : uVar2 == u.LE ? iCompareTo >= 0 : uVar2 == u.LT && iCompareTo > 0;
        }
    }

    public static class f implements b0 {
        public final d a;

        public f(d dVar) {
            this.a = dVar;
        }

        @Override // xu0.b0
        public Object a(xu0 xu0Var, Object obj, Object obj2) {
            if (obj2 == null) {
                return null;
            }
            ku0 ku0Var = new ku0();
            if (!(obj2 instanceof Iterable)) {
                if (this.a.a(xu0Var, obj, obj2, obj2)) {
                    return obj2;
                }
                return null;
            }
            for (Object obj3 : (Iterable) obj2) {
                if (this.a.a(xu0Var, obj, obj2, obj3)) {
                    ku0Var.add(obj3);
                }
            }
            return ku0Var;
        }
    }

    public static class f0 implements b0 {
        public static final f0 a = new f0();

        @Override // xu0.b0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String a(xu0 xu0Var, Object obj, Object obj2) {
            return obj2 == null ? "null" : obj2 instanceof Collection ? "array" : obj2 instanceof Number ? "number" : obj2 instanceof Boolean ? "boolean" : ((obj2 instanceof String) || (obj2 instanceof UUID) || (obj2 instanceof Enum)) ? "string" : "object";
        }
    }

    public static class g implements b0 {
        public static final g a = new g();

        public static Object b(Object obj) {
            if (obj == null) {
                return null;
            }
            if (obj instanceof Float) {
                return Double.valueOf(Math.floor(((Float) obj).floatValue()));
            }
            if (obj instanceof Double) {
                return Double.valueOf(Math.floor(((Double) obj).doubleValue()));
            }
            if (obj instanceof BigDecimal) {
                return ((BigDecimal) obj).setScale(0, RoundingMode.FLOOR);
            }
            if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof BigInteger)) {
                return obj;
            }
            throw new UnsupportedOperationException();
        }

        @Override // xu0.b0
        public Object a(xu0 xu0Var, Object obj, Object obj2) {
            if (!(obj2 instanceof ku0)) {
                return b(obj2);
            }
            ku0 ku0Var = (ku0) ((ku0) obj2).clone();
            for (int i = 0; i < ku0Var.size(); i++) {
                Object obj3 = ku0Var.get(i);
                Object objB = b(obj3);
                if (objB != obj3) {
                    ku0Var.set(i, objB);
                }
            }
            return ku0Var;
        }
    }

    public static class g0 extends v {
        public final Object f;
        public boolean g;

        public g0(String str, boolean z, Object obj, boolean z2) {
            super(str, z);
            this.g = true;
            if (obj == null) {
                throw new IllegalArgumentException("value is null");
            }
            this.f = obj;
            this.g = z2;
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            boolean zEquals = this.f.equals(b(xu0Var, obj, obj3));
            return !this.g ? !zEquals : zEquals;
        }
    }

    public static class h extends v {
        public final long f;
        public final long g;
        public final boolean h;

        public h(String str, boolean z, long j, long j2, boolean z2) {
            super(str, z);
            this.f = j;
            this.g = j2;
            this.h = z2;
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            Object objB = b(xu0Var, obj, obj3);
            if (objB == null) {
                return false;
            }
            if (objB instanceof Number) {
                long jC0 = bh2.C0((Number) objB);
                if (jC0 >= this.f && jC0 <= this.g) {
                    return !this.h;
                }
            }
            return this.h;
        }
    }

    public static class h0 implements b0 {
        public static final h0 c = new h0(false, false);
        public static final h0 d = new h0(true, false);
        public static final h0 e = new h0(true, true);
        public boolean a;
        public boolean b;

        public h0(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        @Override // xu0.b0
        public Object a(xu0 xu0Var, Object obj, Object obj2) {
            if (!this.a) {
                return xu0Var.l(obj2);
            }
            ArrayList arrayList = new ArrayList();
            xu0Var.c(obj2, arrayList);
            return arrayList;
        }
    }

    public static class i extends v {
        public final long[] f;
        public final boolean g;

        public i(String str, boolean z, long[] jArr, boolean z2) {
            super(str, z);
            this.f = jArr;
            this.g = z2;
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            Object objB = b(xu0Var, obj, obj3);
            if (objB == null) {
                return false;
            }
            if (objB instanceof Number) {
                long jC0 = bh2.C0((Number) objB);
                for (long j : this.f) {
                    if (j == jC0) {
                        return !this.g;
                    }
                }
            }
            return this.g;
        }
    }

    public static class j extends v {
        public final Long[] f;
        public final boolean g;

        public j(String str, boolean z, Long[] lArr, boolean z2) {
            super(str, z);
            this.f = lArr;
            this.g = z2;
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            Object objB = b(xu0Var, obj, obj3);
            int i = 0;
            if (objB == null) {
                Long[] lArr = this.f;
                int length = lArr.length;
                while (i < length) {
                    if (lArr[i] == null) {
                        return !this.g;
                    }
                    i++;
                }
                return this.g;
            }
            if (objB instanceof Number) {
                long jC0 = bh2.C0((Number) objB);
                Long[] lArr2 = this.f;
                int length2 = lArr2.length;
                while (i < length2) {
                    Long l = lArr2[i];
                    if (l != null && l.longValue() == jC0) {
                        return !this.g;
                    }
                    i++;
                }
            }
            return this.g;
        }
    }

    public static class k extends v {
        public final long f;
        public final u g;
        public BigDecimal h;
        public Float i;
        public Double j;

        public k(String str, boolean z, long j, u uVar) {
            super(str, z);
            this.f = j;
            this.g = uVar;
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            Object objB = b(xu0Var, obj, obj3);
            if (objB == null || !(objB instanceof Number)) {
                return false;
            }
            if (objB instanceof BigDecimal) {
                if (this.h == null) {
                    this.h = BigDecimal.valueOf(this.f);
                }
                int iCompareTo = this.h.compareTo((BigDecimal) objB);
                switch (a.a[this.g.ordinal()]) {
                    case 1:
                        if (iCompareTo == 0) {
                            break;
                        }
                        break;
                    case 2:
                        if (iCompareTo != 0) {
                            break;
                        }
                        break;
                    case 3:
                        if (iCompareTo <= 0) {
                            break;
                        }
                        break;
                    case 4:
                        if (iCompareTo < 0) {
                            break;
                        }
                        break;
                    case 5:
                        if (iCompareTo >= 0) {
                            break;
                        }
                        break;
                    case 6:
                        if (iCompareTo > 0) {
                            break;
                        }
                        break;
                }
                return false;
            }
            if (objB instanceof Float) {
                if (this.i == null) {
                    this.i = Float.valueOf(this.f);
                }
                int iCompareTo2 = this.i.compareTo((Float) objB);
                switch (a.a[this.g.ordinal()]) {
                    case 1:
                        if (iCompareTo2 == 0) {
                            break;
                        }
                        break;
                    case 2:
                        if (iCompareTo2 != 0) {
                            break;
                        }
                        break;
                    case 3:
                        if (iCompareTo2 <= 0) {
                            break;
                        }
                        break;
                    case 4:
                        if (iCompareTo2 < 0) {
                            break;
                        }
                        break;
                    case 5:
                        if (iCompareTo2 >= 0) {
                            break;
                        }
                        break;
                    case 6:
                        if (iCompareTo2 > 0) {
                            break;
                        }
                        break;
                }
                return false;
            }
            if (!(objB instanceof Double)) {
                long jC0 = bh2.C0((Number) objB);
                switch (a.a[this.g.ordinal()]) {
                    case 1:
                        if (jC0 == this.f) {
                            break;
                        }
                        break;
                    case 2:
                        if (jC0 != this.f) {
                            break;
                        }
                        break;
                    case 3:
                        if (jC0 >= this.f) {
                            break;
                        }
                        break;
                    case 4:
                        if (jC0 > this.f) {
                            break;
                        }
                        break;
                    case 5:
                        if (jC0 <= this.f) {
                            break;
                        }
                        break;
                    case 6:
                        if (jC0 < this.f) {
                            break;
                        }
                        break;
                }
                return false;
            }
            if (this.j == null) {
                this.j = Double.valueOf(this.f);
            }
            int iCompareTo3 = this.j.compareTo((Double) objB);
            switch (a.a[this.g.ordinal()]) {
                case 1:
                    if (iCompareTo3 == 0) {
                        break;
                    }
                    break;
                case 2:
                    if (iCompareTo3 != 0) {
                        break;
                    }
                    break;
                case 3:
                    if (iCompareTo3 <= 0) {
                        break;
                    }
                    break;
                case 4:
                    if (iCompareTo3 < 0) {
                        break;
                    }
                    break;
                case 5:
                    if (iCompareTo3 >= 0) {
                        break;
                    }
                    break;
                case 6:
                    if (iCompareTo3 > 0) {
                        break;
                    }
                    break;
            }
            return false;
        }
    }

    public static class l {
        public static final Pattern f = Pattern.compile("'\\s*,\\s*'");
        public final String a;
        public int b;
        public char c;
        public int d;
        public boolean e;

        public l(String str) {
            this.a = str;
            i();
        }

        public static boolean g(char c) {
            return c == '-' || c == '+' || (c >= '0' && c <= '9');
        }

        public void a(char c) {
            if (this.c == ' ') {
                i();
            }
            if (this.c == c) {
                if (h()) {
                    return;
                }
                i();
            } else {
                throw new yu0("expect '" + c + ", but '" + this.c + "'");
            }
        }

        public b0 c(String str) {
            int length = str.length();
            char cCharAt = str.charAt(0);
            int i = length - 1;
            char cCharAt2 = str.charAt(i);
            int iIndexOf = str.indexOf(44);
            if (str.length() > 2 && cCharAt == '\'' && cCharAt2 == '\'') {
                String strSubstring = str.substring(1, i);
                return (iIndexOf == -1 || !f.matcher(str).find()) ? new w(strSubstring, false) : new r(strSubstring.split("'\\s*,\\s*'"));
            }
            int iIndexOf2 = str.indexOf(58);
            if (iIndexOf == -1 && iIndexOf2 == -1) {
                if (bh2.u0(str)) {
                    try {
                        return new b(Integer.parseInt(str));
                    } catch (NumberFormatException unused) {
                        return new w(str, false);
                    }
                }
                if (str.charAt(0) == '\"' && str.charAt(str.length() - 1) == '\"') {
                    str = str.substring(1, str.length() - 1);
                }
                return new w(str, false);
            }
            if (iIndexOf != -1) {
                String[] strArrSplit = str.split(",");
                int[] iArr = new int[strArrSplit.length];
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    iArr[i2] = Integer.parseInt(strArrSplit[i2]);
                }
                return new q(iArr);
            }
            if (iIndexOf2 == -1) {
                throw new UnsupportedOperationException();
            }
            String[] strArrSplit2 = str.split(":");
            int length2 = strArrSplit2.length;
            int[] iArr2 = new int[length2];
            for (int i3 = 0; i3 < strArrSplit2.length; i3++) {
                String str2 = strArrSplit2[i3];
                if (str2.length() != 0) {
                    iArr2[i3] = Integer.parseInt(str2);
                } else {
                    if (i3 != 0) {
                        throw new UnsupportedOperationException();
                    }
                    iArr2[i3] = 0;
                }
            }
            int i4 = iArr2[0];
            int i5 = length2 > 1 ? iArr2[1] : -1;
            int i6 = length2 == 3 ? iArr2[2] : 1;
            if (i5 < 0 || i5 >= i4) {
                if (i6 > 0) {
                    return new x(i4, i5, i6);
                }
                throw new UnsupportedOperationException("step must greater than zero : " + i6);
            }
            throw new UnsupportedOperationException("end must greater than or equals start. start " + i4 + ",  end " + i5);
        }

        public b0[] d() {
            String str = this.a;
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException();
            }
            b0[] b0VarArr = new b0[8];
            while (true) {
                b0 b0VarP = p();
                if (b0VarP == null) {
                    break;
                }
                if (b0VarP instanceof w) {
                    w wVar = (w) b0VarP;
                    if (wVar.c || !wVar.a.equals("*")) {
                    }
                }
                int i = this.d;
                if (i == b0VarArr.length) {
                    b0[] b0VarArr2 = new b0[(i * 3) / 2];
                    System.arraycopy(b0VarArr, 0, b0VarArr2, 0, i);
                    b0VarArr = b0VarArr2;
                }
                int i2 = this.d;
                this.d = i2 + 1;
                b0VarArr[i2] = b0VarP;
            }
            int i3 = this.d;
            if (i3 == b0VarArr.length) {
                return b0VarArr;
            }
            b0[] b0VarArr3 = new b0[i3];
            System.arraycopy(b0VarArr, 0, b0VarArr3, 0, i3);
            return b0VarArr3;
        }

        public d e(d dVar) {
            char c = this.c;
            boolean z = true;
            boolean z2 = c == '&';
            if ((c != '&' || f() != '&') && (this.c != '|' || f() != '|')) {
                return dVar;
            }
            i();
            i();
            if (this.c == '(') {
                i();
            } else {
                z = false;
            }
            while (this.c == ' ') {
                i();
            }
            e eVar = new e(dVar, (d) k(false), z2);
            if (z && this.c == ')') {
                i();
            }
            return eVar;
        }

        public char f() {
            return this.a.charAt(this.b);
        }

        public boolean h() {
            return this.b >= this.a.length();
        }

        public void i() {
            String str = this.a;
            int i = this.b;
            this.b = i + 1;
            this.c = str.charAt(i);
        }

        public b0 j(boolean z) {
            Object objK = k(z);
            return objK instanceof b0 ? (b0) objK : new f((d) objK);
        }

        /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x00d8  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0119  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object k(boolean r27) {
            /*
                Method dump skipped, instructions count: 1834
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: xu0.l.k(boolean):java.lang.Object");
        }

        public double l(long j) {
            int i = this.b - 1;
            i();
            while (true) {
                char c = this.c;
                if (c < '0' || c > '9') {
                    break;
                }
                i();
            }
            return Double.parseDouble(this.a.substring(i, this.b - 1)) + j;
        }

        public long m() {
            int i = this.b - 1;
            char c = this.c;
            if (c == '+' || c == '-') {
                i();
            }
            while (true) {
                char c2 = this.c;
                if (c2 < '0' || c2 > '9') {
                    break;
                }
                i();
            }
            return Long.parseLong(this.a.substring(i, this.b - 1));
        }

        public String n() {
            s();
            char c = this.c;
            if (c != '\\' && !Character.isJavaIdentifierStart(c)) {
                throw new yu0("illeal jsonpath syntax. " + this.a);
            }
            StringBuilder sb = new StringBuilder();
            while (!h()) {
                char c2 = this.c;
                if (c2 == '\\') {
                    i();
                    sb.append(this.c);
                    if (h()) {
                        return sb.toString();
                    }
                    i();
                } else {
                    if (!Character.isJavaIdentifierPart(c2)) {
                        break;
                    }
                    sb.append(this.c);
                    i();
                }
            }
            if (h() && Character.isJavaIdentifierPart(this.c)) {
                sb.append(this.c);
            }
            return sb.toString();
        }

        public u o() {
            u uVar;
            char c = this.c;
            if (c == '=') {
                i();
                char c2 = this.c;
                if (c2 == '~') {
                    i();
                    uVar = u.REG_MATCH;
                } else if (c2 == '=') {
                    i();
                    uVar = u.EQ;
                } else {
                    uVar = u.EQ;
                }
            } else if (c == '!') {
                i();
                a('=');
                uVar = u.NE;
            } else if (c == '<') {
                i();
                if (this.c == '=') {
                    i();
                    uVar = u.LE;
                } else {
                    uVar = u.LT;
                }
            } else if (c == '>') {
                i();
                if (this.c == '=') {
                    i();
                    uVar = u.GE;
                } else {
                    uVar = u.GT;
                }
            } else {
                uVar = null;
            }
            if (uVar != null) {
                return uVar;
            }
            String strN = n();
            if ("not".equalsIgnoreCase(strN)) {
                s();
                String strN2 = n();
                if ("like".equalsIgnoreCase(strN2)) {
                    return u.NOT_LIKE;
                }
                if ("rlike".equalsIgnoreCase(strN2)) {
                    return u.NOT_RLIKE;
                }
                if ("in".equalsIgnoreCase(strN2)) {
                    return u.NOT_IN;
                }
                if ("between".equalsIgnoreCase(strN2)) {
                    return u.NOT_BETWEEN;
                }
                throw new UnsupportedOperationException();
            }
            if ("nin".equalsIgnoreCase(strN)) {
                return u.NOT_IN;
            }
            if ("like".equalsIgnoreCase(strN)) {
                return u.LIKE;
            }
            if ("rlike".equalsIgnoreCase(strN)) {
                return u.RLIKE;
            }
            if ("in".equalsIgnoreCase(strN)) {
                return u.IN;
            }
            if ("between".equalsIgnoreCase(strN)) {
                return u.BETWEEN;
            }
            throw new UnsupportedOperationException();
        }

        public b0 p() {
            boolean z;
            if (this.d == 0 && this.a.length() == 1) {
                if (g(this.c)) {
                    return new b(this.c - '0');
                }
                char c = this.c;
                if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                    return new w(Character.toString(c), false);
                }
            }
            while (!h()) {
                s();
                char c2 = this.c;
                if (c2 != '$') {
                    if (c2 != '.' && c2 != '/') {
                        if (c2 == '[') {
                            return j(true);
                        }
                        if (this.d == 0) {
                            return new w(n(), false);
                        }
                        if (c2 == '?') {
                            return new f((d) k(false));
                        }
                        throw new yu0("not support jsonpath : " + this.a);
                    }
                    i();
                    if (c2 == '.' && this.c == '.') {
                        i();
                        int length = this.a.length();
                        int i = this.b;
                        if (length > i + 3 && this.c == '[' && this.a.charAt(i) == '*' && this.a.charAt(this.b + 1) == ']' && this.a.charAt(this.b + 2) == '.') {
                            i();
                            i();
                            i();
                            i();
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                    char c3 = this.c;
                    if (c3 == '*' || (z && c3 == '[')) {
                        boolean z2 = c3 == '[';
                        if (!h()) {
                            i();
                        }
                        return z ? z2 ? h0.e : h0.d : h0.c;
                    }
                    if (g(c3)) {
                        return j(false);
                    }
                    String strN = n();
                    if (this.c != '(') {
                        return new w(strN, z);
                    }
                    i();
                    if (this.c != ')') {
                        throw new yu0("not support jsonpath : " + this.a);
                    }
                    if (!h()) {
                        i();
                    }
                    if (MessageEncoder.ATTR_SIZE.equals(strN) || MessageEncoder.ATTR_LENGTH.equals(strN)) {
                        return c0.a;
                    }
                    if ("max".equals(strN)) {
                        return o.a;
                    }
                    if ("min".equals(strN)) {
                        return p.a;
                    }
                    if ("keySet".equals(strN)) {
                        return m.a;
                    }
                    if ("type".equals(strN)) {
                        return f0.a;
                    }
                    if ("floor".equals(strN)) {
                        return g.a;
                    }
                    throw new yu0("not support jsonpath : " + this.a);
                }
                i();
                s();
                if (this.c == '?') {
                    return new f((d) k(false));
                }
            }
            return null;
        }

        public String q() {
            char c = this.c;
            i();
            int i = this.b - 1;
            while (this.c != c && !h()) {
                i();
            }
            String strSubstring = this.a.substring(i, h() ? this.b : this.b - 1);
            a(c);
            return strSubstring;
        }

        public Object r() {
            s();
            if (g(this.c)) {
                return Long.valueOf(m());
            }
            char c = this.c;
            if (c == '\"' || c == '\'') {
                return q();
            }
            if (c != 'n') {
                throw new UnsupportedOperationException();
            }
            if ("null".equals(n())) {
                return null;
            }
            throw new yu0(this.a);
        }

        public final void s() {
            while (true) {
                char c = this.c;
                if (c > ' ') {
                    return;
                }
                if (c != ' ' && c != '\r' && c != '\n' && c != '\t' && c != '\f' && c != '\b') {
                    return;
                } else {
                    i();
                }
            }
        }
    }

    public static class m implements b0 {
        public static final m a = new m();

        @Override // xu0.b0
        public Object a(xu0 xu0Var, Object obj, Object obj2) {
            return xu0Var.g(obj2);
        }
    }

    public static class n extends v {
        public final String f;
        public final String g;
        public final String[] h;
        public final int i;
        public final boolean j;

        public n(String str, boolean z, String str2, String str3, String[] strArr, boolean z2) {
            super(str, z);
            this.f = str2;
            this.g = str3;
            this.h = strArr;
            this.j = z2;
            int length = str2 != null ? str2.length() : 0;
            length = str3 != null ? length + str3.length() : length;
            if (strArr != null) {
                for (String str4 : strArr) {
                    length += str4.length();
                }
            }
            this.i = length;
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            int length;
            Object objB = b(xu0Var, obj, obj3);
            if (objB == null) {
                return false;
            }
            String string = objB.toString();
            if (string.length() < this.i) {
                return this.j;
            }
            String str = this.f;
            if (str == null) {
                length = 0;
            } else {
                if (!string.startsWith(str)) {
                    return this.j;
                }
                length = this.f.length();
            }
            String[] strArr = this.h;
            if (strArr != null) {
                for (String str2 : strArr) {
                    int iIndexOf = string.indexOf(str2, length);
                    if (iIndexOf == -1) {
                        return this.j;
                    }
                    length = iIndexOf + str2.length();
                }
            }
            String str3 = this.g;
            return (str3 == null || string.endsWith(str3)) ? !this.j : this.j;
        }
    }

    public static class o implements b0 {
        public static final o a = new o();

        @Override // xu0.b0
        public Object a(xu0 xu0Var, Object obj, Object obj2) {
            if (!(obj2 instanceof Collection)) {
                throw new UnsupportedOperationException();
            }
            Object obj3 = null;
            for (Object obj4 : (Collection) obj2) {
                if (obj4 != null && (obj3 == null || xu0.a(obj3, obj4) < 0)) {
                    obj3 = obj4;
                }
            }
            return obj3;
        }
    }

    public static class p implements b0 {
        public static final p a = new p();

        @Override // xu0.b0
        public Object a(xu0 xu0Var, Object obj, Object obj2) {
            if (!(obj2 instanceof Collection)) {
                throw new UnsupportedOperationException();
            }
            Object obj3 = null;
            for (Object obj4 : (Collection) obj2) {
                if (obj4 != null && (obj3 == null || xu0.a(obj3, obj4) > 0)) {
                    obj3 = obj4;
                }
            }
            return obj3;
        }
    }

    public static class q implements b0 {
        public final int[] a;

        public q(int[] iArr) {
            this.a = iArr;
        }

        @Override // xu0.b0
        public Object a(xu0 xu0Var, Object obj, Object obj2) {
            ku0 ku0Var = new ku0(this.a.length);
            int i = 0;
            while (true) {
                int[] iArr = this.a;
                if (i >= iArr.length) {
                    return ku0Var;
                }
                ku0Var.add(xu0Var.i(obj2, iArr[i]));
                i++;
            }
        }
    }

    public static class r implements b0 {
        public final String[] a;
        public final long[] b;

        public r(String[] strArr) {
            this.a = strArr;
            this.b = new long[strArr.length];
            int i = 0;
            while (true) {
                long[] jArr = this.b;
                if (i >= jArr.length) {
                    return;
                }
                jArr[i] = bh2.I(strArr[i]);
                i++;
            }
        }

        @Override // xu0.b0
        public Object a(xu0 xu0Var, Object obj, Object obj2) {
            ArrayList arrayList = new ArrayList(this.a.length);
            int i = 0;
            while (true) {
                String[] strArr = this.a;
                if (i >= strArr.length) {
                    return arrayList;
                }
                arrayList.add(xu0Var.k(obj2, strArr[i], this.b[i]));
                i++;
            }
        }
    }

    public static class s extends v {
        public s(String str, boolean z) {
            super(str, z);
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            return xu0Var.k(obj3, this.a, this.b) != null;
        }
    }

    public static class t extends v {
        public t(String str, boolean z) {
            super(str, z);
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            return b(xu0Var, obj, obj3) == null;
        }
    }

    public enum u {
        EQ,
        NE,
        GT,
        GE,
        LT,
        LE,
        LIKE,
        NOT_LIKE,
        RLIKE,
        NOT_RLIKE,
        IN,
        NOT_IN,
        BETWEEN,
        NOT_BETWEEN,
        And,
        Or,
        REG_MATCH
    }

    public static abstract class v implements d {
        public static long e = bh2.I("type");
        public final String a;
        public final long b;
        public final boolean c;
        public b0 d;

        public v(String str, boolean z) {
            this.a = str;
            long jI = bh2.I(str);
            this.b = jI;
            this.c = z;
            if (z) {
                if (jI == e) {
                    this.d = f0.a;
                } else {
                    if (jI == 5614464919154503228L) {
                        this.d = c0.a;
                        return;
                    }
                    throw new yu0("unsupported funciton : " + str);
                }
            }
        }

        public Object b(xu0 xu0Var, Object obj, Object obj2) {
            b0 b0Var = this.d;
            return b0Var != null ? b0Var.a(xu0Var, obj, obj2) : xu0Var.k(obj2, this.a, this.b);
        }
    }

    public static class w implements b0 {
        public final String a;
        public final long b;
        public final boolean c;

        public w(String str, boolean z) {
            this.a = str;
            this.b = bh2.I(str);
            this.c = z;
        }

        @Override // xu0.b0
        public Object a(xu0 xu0Var, Object obj, Object obj2) {
            if (!this.c) {
                return xu0Var.k(obj2, this.a, this.b);
            }
            ArrayList arrayList = new ArrayList();
            xu0Var.d(obj2, this.a, arrayList);
            return arrayList;
        }
    }

    public static class x implements b0 {
        public final int a;
        public final int b;
        public final int c;

        public x(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        @Override // xu0.b0
        public Object a(xu0 xu0Var, Object obj, Object obj2) {
            int iIntValue = c0.a.a(xu0Var, obj, obj2).intValue();
            int i = this.a;
            if (i < 0) {
                i += iIntValue;
            }
            int i2 = this.b;
            if (i2 < 0) {
                i2 += iIntValue;
            }
            int i3 = ((i2 - i) / this.c) + 1;
            if (i3 == -1) {
                return null;
            }
            ArrayList arrayList = new ArrayList(i3);
            while (i <= i2 && i < iIntValue) {
                arrayList.add(xu0Var.i(obj2, i));
                i += this.c;
            }
            return arrayList;
        }
    }

    public static class y extends v {
        public final b0 f;
        public final u g;

        public y(String str, boolean z, b0 b0Var, u uVar) {
            super(str, z);
            this.f = b0Var;
            this.g = uVar;
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            Object objB = b(xu0Var, obj, obj3);
            if (objB == null || !(objB instanceof Number)) {
                return false;
            }
            Object objA = this.f.a(xu0Var, obj, obj);
            if ((objA instanceof Integer) || (objA instanceof Long) || (objA instanceof Short) || (objA instanceof Byte)) {
                long jC0 = bh2.C0((Number) objA);
                if ((objB instanceof Integer) || (objB instanceof Long) || (objB instanceof Short) || (objB instanceof Byte)) {
                    long jC02 = bh2.C0((Number) objB);
                    switch (a.a[this.g.ordinal()]) {
                        case 1:
                            return jC02 == jC0;
                        case 2:
                            return jC02 != jC0;
                        case 3:
                            return jC02 >= jC0;
                        case 4:
                            return jC02 > jC0;
                        case 5:
                            return jC02 <= jC0;
                        case 6:
                            return jC02 < jC0;
                    }
                }
                if (objB instanceof BigDecimal) {
                    int iCompareTo = BigDecimal.valueOf(jC0).compareTo((BigDecimal) objB);
                    switch (a.a[this.g.ordinal()]) {
                        case 1:
                            return iCompareTo == 0;
                        case 2:
                            return iCompareTo != 0;
                        case 3:
                            return iCompareTo <= 0;
                        case 4:
                            return iCompareTo < 0;
                        case 5:
                            return iCompareTo >= 0;
                        case 6:
                            return iCompareTo > 0;
                        default:
                            return false;
                    }
                }
            }
            throw new UnsupportedOperationException();
        }
    }

    public static class z extends v {
        public final Pattern f;
        public final u g;

        public z(String str, boolean z, Pattern pattern, u uVar) {
            super(str, z);
            this.f = pattern;
            this.g = uVar;
        }

        @Override // xu0.d
        public boolean a(xu0 xu0Var, Object obj, Object obj2, Object obj3) {
            Object objB = b(xu0Var, obj, obj3);
            if (objB == null) {
                return false;
            }
            return this.f.matcher(objB.toString()).matches();
        }
    }

    public xu0(String str) {
        this(str, z12.g(), wj1.s(), true);
    }

    public static int a(Object obj, Object obj2) {
        Object d2;
        Object f2;
        if (obj.getClass() == obj2.getClass()) {
            return ((Comparable) obj).compareTo(obj2);
        }
        Class<?> cls = obj.getClass();
        Class<?> cls2 = obj2.getClass();
        if (cls == BigDecimal.class) {
            if (cls2 == Integer.class) {
                f2 = new BigDecimal(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                f2 = new BigDecimal(((Long) obj2).longValue());
            } else if (cls2 == Float.class) {
                f2 = new BigDecimal(((Float) obj2).floatValue());
            } else if (cls2 == Double.class) {
                f2 = new BigDecimal(((Double) obj2).doubleValue());
            }
            obj2 = f2;
        } else if (cls == Long.class) {
            if (cls2 == Integer.class) {
                f2 = new Long(((Integer) obj2).intValue());
                obj2 = f2;
            } else {
                if (cls2 == BigDecimal.class) {
                    d2 = new BigDecimal(((Long) obj).longValue());
                } else if (cls2 == Float.class) {
                    d2 = new Float(((Long) obj).longValue());
                } else if (cls2 == Double.class) {
                    d2 = new Double(((Long) obj).longValue());
                }
                obj = d2;
            }
        } else if (cls == Integer.class) {
            if (cls2 == Long.class) {
                d2 = new Long(((Integer) obj).intValue());
            } else if (cls2 == BigDecimal.class) {
                d2 = new BigDecimal(((Integer) obj).intValue());
            } else if (cls2 == Float.class) {
                d2 = new Float(((Integer) obj).intValue());
            } else if (cls2 == Double.class) {
                d2 = new Double(((Integer) obj).intValue());
            }
            obj = d2;
        } else if (cls == Double.class) {
            if (cls2 == Integer.class) {
                f2 = new Double(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                f2 = new Double(((Long) obj2).longValue());
            } else if (cls2 == Float.class) {
                f2 = new Double(((Float) obj2).floatValue());
            }
            obj2 = f2;
        } else if (cls == Float.class) {
            if (cls2 == Integer.class) {
                f2 = new Float(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                f2 = new Float(((Long) obj2).longValue());
            } else if (cls2 == Double.class) {
                d2 = new Double(((Float) obj).floatValue());
                obj = d2;
            }
            obj2 = f2;
        }
        return ((Comparable) obj).compareTo(obj2);
    }

    public static xu0 b(String str) {
        if (str == null) {
            throw new yu0("jsonpath can not be null");
        }
        xu0 xu0Var = (xu0) g.get(str);
        if (xu0Var != null) {
            return xu0Var;
        }
        xu0 xu0Var2 = new xu0(str);
        if (g.size() >= 1024) {
            return xu0Var2;
        }
        g.putIfAbsent(str, xu0Var2);
        return (xu0) g.get(str);
    }

    public static boolean n(Class cls) {
        return cls == Byte.class || cls == Short.class || cls == Integer.class || cls == Long.class;
    }

    public void c(Object obj, List list) {
        Collection collectionM;
        Class<?> cls = obj.getClass();
        mv0 mv0VarJ = j(cls);
        if (mv0VarJ != null) {
            try {
                collectionM = mv0VarJ.m(obj);
            } catch (Exception e2) {
                throw new yu0("jsonpath error, path " + this.a, e2);
            }
        } else {
            collectionM = obj instanceof Map ? ((Map) obj).values() : obj instanceof Collection ? (Collection) obj : null;
        }
        if (collectionM == null) {
            throw new UnsupportedOperationException(cls.getName());
        }
        for (Object obj2 : collectionM) {
            if (obj2 == null || wj1.v(obj2.getClass())) {
                list.add(obj2);
            } else {
                c(obj2, list);
            }
        }
    }

    public void d(Object obj, String str, List list) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object value = entry.getValue();
                if (str.equals(entry.getKey())) {
                    if (value instanceof Collection) {
                        list.addAll((Collection) value);
                    } else {
                        list.add(value);
                    }
                } else if (value != null && !wj1.v(value.getClass())) {
                    d(value, str, list);
                }
            }
            return;
        }
        if (obj instanceof Collection) {
            for (Object obj2 : (Collection) obj) {
                if (!wj1.v(obj2.getClass())) {
                    d(obj2, str, list);
                }
            }
            return;
        }
        mv0 mv0VarJ = j(obj.getClass());
        if (mv0VarJ == null) {
            if (obj instanceof List) {
                List list2 = (List) obj;
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    d(list2.get(i2), str, list);
                }
                return;
            }
            return;
        }
        try {
            qc0 qc0VarK = mv0VarJ.k(str);
            if (qc0VarK == null) {
                Iterator it = mv0VarJ.m(obj).iterator();
                while (it.hasNext()) {
                    d(it.next(), str, list);
                }
                return;
            }
            try {
                try {
                    list.add(qc0VarK.c(obj));
                } catch (InvocationTargetException e2) {
                    throw new ou0("getFieldValue error." + str, e2);
                }
            } catch (IllegalAccessException e3) {
                throw new ou0("getFieldValue error." + str, e3);
            }
        } catch (Exception e4) {
            throw new yu0("jsonpath error, path " + this.a + ", segement " + str, e4);
        }
    }

    @Override // defpackage.lu0
    public String e() {
        return ju0.r(this.a);
    }

    public Object f(Object obj) {
        if (obj == null) {
            return null;
        }
        m();
        int i2 = 0;
        Object objA = obj;
        while (true) {
            b0[] b0VarArr = this.b;
            if (i2 >= b0VarArr.length) {
                return objA;
            }
            objA = b0VarArr[i2].a(this, obj, objA);
            i2++;
        }
    }

    public Set g(Object obj) {
        mv0 mv0VarJ;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Map) {
            return ((Map) obj).keySet();
        }
        if ((obj instanceof Collection) || (obj instanceof Object[]) || obj.getClass().isArray() || (mv0VarJ = j(obj.getClass())) == null) {
            return null;
        }
        try {
            return mv0VarJ.i(obj);
        } catch (Exception e2) {
            throw new yu0("evalKeySet error : " + this.a, e2);
        }
    }

    public int h(Object obj) {
        if (obj == null) {
            return -1;
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).size();
        }
        if (obj instanceof Object[]) {
            return ((Object[]) obj).length;
        }
        if (obj.getClass().isArray()) {
            return Array.getLength(obj);
        }
        if (obj instanceof Map) {
            Iterator it = ((Map) obj).values().iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (it.next() != null) {
                    i2++;
                }
            }
            return i2;
        }
        mv0 mv0VarJ = j(obj.getClass());
        if (mv0VarJ == null) {
            return -1;
        }
        try {
            return mv0VarJ.p(obj);
        } catch (Exception e2) {
            throw new yu0("evalSize error : " + this.a, e2);
        }
    }

    public Object i(Object obj, int i2) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (i2 >= 0) {
                if (i2 < list.size()) {
                    return list.get(i2);
                }
                return null;
            }
            if (Math.abs(i2) <= list.size()) {
                return list.get(list.size() + i2);
            }
            return null;
        }
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            if (i2 >= 0) {
                if (i2 < length) {
                    return Array.get(obj, i2);
                }
                return null;
            }
            if (Math.abs(i2) <= length) {
                return Array.get(obj, length + i2);
            }
            return null;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj2 = map.get(Integer.valueOf(i2));
            return obj2 == null ? map.get(Integer.toString(i2)) : obj2;
        }
        if (!(obj instanceof Collection)) {
            if (i2 == 0) {
                return obj;
            }
            throw new UnsupportedOperationException();
        }
        int i3 = 0;
        for (Object obj3 : (Collection) obj) {
            if (i3 == i2) {
                return obj3;
            }
            i3++;
        }
        return null;
    }

    public mv0 j(Class cls) {
        zf1 zf1VarH = this.d.h(cls);
        if (zf1VarH instanceof mv0) {
            return (mv0) zf1VarH;
        }
        return null;
    }

    public Object k(Object obj, String str, long j2) {
        ku0 ku0Var = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            try {
                obj = ju0.l((String) obj);
            } catch (Exception unused) {
            }
        }
        Object obj2 = obj;
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get(str);
            return obj3 == null ? (5614464919154503228L == j2 || -1580386065683472715L == j2) ? Integer.valueOf(map.size()) : obj3 : obj3;
        }
        mv0 mv0VarJ = j(obj2.getClass());
        if (mv0VarJ != null) {
            try {
                return mv0VarJ.l(obj2, str, j2, false);
            } catch (Exception e2) {
                throw new yu0("jsonpath error, path " + this.a + ", segement " + str, e2);
            }
        }
        int i2 = 0;
        if (obj2 instanceof List) {
            List list = (List) obj2;
            if (5614464919154503228L == j2 || -1580386065683472715L == j2) {
                return Integer.valueOf(list.size());
            }
            while (i2 < list.size()) {
                Object obj4 = list.get(i2);
                if (obj4 == list) {
                    if (ku0Var == null) {
                        ku0Var = new ku0(list.size());
                    }
                    ku0Var.add(obj4);
                } else {
                    Object objK = k(obj4, str, j2);
                    if (objK instanceof Collection) {
                        Collection collection = (Collection) objK;
                        if (ku0Var == null) {
                            ku0Var = new ku0(list.size());
                        }
                        ku0Var.addAll(collection);
                    } else if (objK != null || !this.f) {
                        if (ku0Var == null) {
                            ku0Var = new ku0(list.size());
                        }
                        ku0Var.add(objK);
                    }
                }
                i2++;
            }
            return ku0Var == null ? Collections.emptyList() : ku0Var;
        }
        if (obj2 instanceof Object[]) {
            Object[] objArr = (Object[]) obj2;
            if (5614464919154503228L == j2 || -1580386065683472715L == j2) {
                return Integer.valueOf(objArr.length);
            }
            ku0 ku0Var2 = new ku0(objArr.length);
            while (i2 < objArr.length) {
                Object[] objArr2 = objArr[i2];
                if (objArr2 == objArr) {
                    ku0Var2.add(objArr2);
                } else {
                    Object objK2 = k(objArr2, str, j2);
                    if (objK2 instanceof Collection) {
                        ku0Var2.addAll((Collection) objK2);
                    } else if (objK2 != null || !this.f) {
                        ku0Var2.add(objK2);
                    }
                }
                i2++;
            }
            return ku0Var2;
        }
        if (obj2 instanceof Enum) {
            Enum r8 = (Enum) obj2;
            if (-4270347329889690746L == j2) {
                return r8.name();
            }
            if (-1014497654951707614L == j2) {
                return Integer.valueOf(r8.ordinal());
            }
        }
        if (obj2 instanceof Calendar) {
            Calendar calendar = (Calendar) obj2;
            if (8963398325558730460L == j2) {
                return Integer.valueOf(calendar.get(1));
            }
            if (-811277319855450459L == j2) {
                return Integer.valueOf(calendar.get(2));
            }
            if (-3851359326990528739L == j2) {
                return Integer.valueOf(calendar.get(5));
            }
            if (4647432019745535567L == j2) {
                return Integer.valueOf(calendar.get(11));
            }
            if (6607618197526598121L == j2) {
                return Integer.valueOf(calendar.get(12));
            }
            if (-6586085717218287427L == j2) {
                return Integer.valueOf(calendar.get(13));
            }
        }
        return null;
    }

    public Collection l(Object obj) {
        if (obj == null) {
            return null;
        }
        mv0 mv0VarJ = j(obj.getClass());
        if (mv0VarJ == null) {
            if (obj instanceof Map) {
                return ((Map) obj).values();
            }
            if (obj instanceof Collection) {
                return (Collection) obj;
            }
            throw new UnsupportedOperationException();
        }
        try {
            return mv0VarJ.m(obj);
        } catch (Exception e2) {
            throw new yu0("jsonpath error, path " + this.a, e2);
        }
    }

    public void m() {
        if (this.b != null) {
            return;
        }
        if ("*".equals(this.a)) {
            this.b = new b0[]{h0.c};
            return;
        }
        l lVar = new l(this.a);
        this.b = lVar.d();
        this.c = lVar.e;
    }

    public boolean o() {
        try {
            m();
            int i2 = 0;
            while (true) {
                b0[] b0VarArr = this.b;
                if (i2 >= b0VarArr.length) {
                    return true;
                }
                Class<?> cls = b0VarArr[i2].getClass();
                if (cls != b.class && cls != w.class) {
                    return false;
                }
                i2++;
            }
        } catch (yu0 unused) {
            return false;
        }
    }

    public xu0(String str, z12 z12Var, wj1 wj1Var, boolean z2) {
        if (str == null || str.length() == 0) {
            throw new yu0("json-path can not be null or empty");
        }
        this.a = str;
        this.d = z12Var;
        this.e = wj1Var;
        this.f = z2;
    }
}
