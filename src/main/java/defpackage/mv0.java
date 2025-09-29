package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class mv0 extends b22 implements zf1 {
    public final qc0[] j;
    public final qc0[] k;
    public final y12 l;
    public volatile transient long[] m;
    public volatile transient short[] n;

    public mv0(y12 y12Var) {
        qc0[] qc0VarArr;
        this.l = y12Var;
        this.k = new qc0[y12Var.f.length];
        int i = 0;
        while (true) {
            qc0VarArr = this.k;
            if (i >= qc0VarArr.length) {
                break;
            }
            qc0VarArr[i] = new qc0(y12Var.a, y12Var.f[i]);
            i++;
        }
        pc0[] pc0VarArr = y12Var.e;
        if (pc0VarArr == y12Var.f) {
            this.j = qc0VarArr;
        } else {
            this.j = new qc0[pc0VarArr.length];
            int i2 = 0;
            while (true) {
                if (i2 >= this.j.length) {
                    break;
                }
                qc0 qc0VarK = k(y12Var.e[i2].a);
                if (qc0VarK == null) {
                    qc0[] qc0VarArr2 = this.k;
                    System.arraycopy(qc0VarArr2, 0, this.j, 0, qc0VarArr2.length);
                    break;
                } else {
                    this.j[i2] = qc0VarK;
                    i2++;
                }
            }
        }
        hv0 hv0Var = y12Var.d;
        if (hv0Var != null) {
            for (Class cls : hv0Var.serialzeFilters()) {
                try {
                    df2.a(cls.getConstructor(new Class[0]).newInstance(new Object[0]));
                    b(null);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws Throwable {
        r(ev0Var, obj, obj2, type, i, false);
    }

    public boolean h(ev0 ev0Var, String str) {
        List list = ev0Var.g;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                df2.a(it.next());
                throw null;
            }
        }
        List list2 = this.g;
        if (list2 == null) {
            return true;
        }
        Iterator it2 = list2.iterator();
        if (!it2.hasNext()) {
            return true;
        }
        df2.a(it2.next());
        throw null;
    }

    public Set i(Object obj) {
        HashSet hashSet = new HashSet();
        for (qc0 qc0Var : this.k) {
            if (qc0Var.c(obj) != null) {
                hashSet.add(qc0Var.a.a);
            }
        }
        return hashSet;
    }

    public qc0 j(long j) {
        rq1[] rq1VarArrValues;
        int iBinarySearch;
        if (this.m == null) {
            rq1VarArrValues = rq1.values();
            long[] jArr = new long[this.k.length * rq1VarArrValues.length];
            int i = 0;
            int i2 = 0;
            while (true) {
                qc0[] qc0VarArr = this.k;
                if (i >= qc0VarArr.length) {
                    break;
                }
                String str = qc0VarArr[i].a.a;
                jArr[i2] = bh2.I(str);
                i2++;
                for (rq1 rq1Var : rq1VarArrValues) {
                    String strA = rq1Var.a(str);
                    if (!str.equals(strA)) {
                        jArr[i2] = bh2.I(strA);
                        i2++;
                    }
                }
                i++;
            }
            Arrays.sort(jArr, 0, i2);
            this.m = new long[i2];
            System.arraycopy(jArr, 0, this.m, 0, i2);
        } else {
            rq1VarArrValues = null;
        }
        int iBinarySearch2 = Arrays.binarySearch(this.m, j);
        if (iBinarySearch2 < 0) {
            return null;
        }
        if (this.n == null) {
            if (rq1VarArrValues == null) {
                rq1VarArrValues = rq1.values();
            }
            short[] sArr = new short[this.m.length];
            Arrays.fill(sArr, (short) -1);
            int i3 = 0;
            while (true) {
                qc0[] qc0VarArr2 = this.k;
                if (i3 >= qc0VarArr2.length) {
                    break;
                }
                String str2 = qc0VarArr2[i3].a.a;
                int iBinarySearch3 = Arrays.binarySearch(this.m, bh2.I(str2));
                if (iBinarySearch3 >= 0) {
                    sArr[iBinarySearch3] = (short) i3;
                }
                for (rq1 rq1Var2 : rq1VarArrValues) {
                    String strA2 = rq1Var2.a(str2);
                    if (!str2.equals(strA2) && (iBinarySearch = Arrays.binarySearch(this.m, bh2.I(strA2))) >= 0) {
                        sArr[iBinarySearch] = (short) i3;
                    }
                }
                i3++;
            }
            this.n = sArr;
        }
        short s = this.n[iBinarySearch2];
        if (s != -1) {
            return this.k[s];
        }
        return null;
    }

    public qc0 k(String str) {
        if (str == null) {
            return null;
        }
        int length = this.k.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int iCompareTo = this.k[i2].a.a.compareTo(str);
            if (iCompareTo < 0) {
                i = i2 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return this.k[i2];
                }
                length = i2 - 1;
            }
        }
        return null;
    }

    public Object l(Object obj, String str, long j, boolean z) {
        qc0 qc0VarJ = j(j);
        if (qc0VarJ == null) {
            if (!z) {
                return null;
            }
            throw new ou0("field not found. " + str);
        }
        try {
            return qc0VarJ.b(obj);
        } catch (IllegalAccessException e) {
            throw new ou0("getFieldValue error." + str, e);
        } catch (InvocationTargetException e2) {
            throw new ou0("getFieldValue error." + str, e2);
        }
    }

    public List m(Object obj) {
        ArrayList arrayList = new ArrayList(this.k.length);
        for (qc0 qc0Var : this.k) {
            arrayList.add(qc0Var.b(obj));
        }
        return arrayList;
    }

    public Map n(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.k.length);
        for (qc0 qc0Var : this.k) {
            boolean zC = d22.c(qc0Var.c, d22.SkipTransientField);
            pc0 pc0Var = qc0Var.a;
            if (!zC || pc0Var == null || !pc0Var.s) {
                if (pc0Var.w) {
                    Object objP = ju0.p(qc0Var.b(obj));
                    if (objP instanceof Map) {
                        linkedHashMap.putAll((Map) objP);
                    } else {
                        linkedHashMap.put(qc0Var.a.a, qc0Var.b(obj));
                    }
                } else {
                    linkedHashMap.put(pc0Var.a, qc0Var.b(obj));
                }
            }
        }
        return linkedHashMap;
    }

    public hv0 o() {
        return this.l.d;
    }

    public int p(Object obj) {
        int i = 0;
        for (qc0 qc0Var : this.k) {
            if (qc0Var.c(obj) != null) {
                i++;
            }
        }
        return i;
    }

    public boolean q(ev0 ev0Var, int i) {
        int i2 = d22.BeanToArray.a;
        return ((this.l.g & i2) == 0 && !ev0Var.k.j && (i & i2) == 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02cb A[Catch: all -> 0x01c7, Exception -> 0x01ce, TryCatch #20 {Exception -> 0x01ce, all -> 0x01c7, blocks: (B:117:0x01a9, B:120:0x01b1, B:122:0x01bd, B:131:0x01db, B:133:0x01e5, B:136:0x01ef, B:138:0x01fb, B:140:0x01ff, B:143:0x020d, B:145:0x0211, B:146:0x0215, B:148:0x021a, B:150:0x021d, B:152:0x0223, B:154:0x022f, B:156:0x0233, B:159:0x0239, B:162:0x0240, B:164:0x0245, B:167:0x0249, B:169:0x0251, B:171:0x025d, B:173:0x0261, B:176:0x0267, B:178:0x026b, B:179:0x0270, B:181:0x0275, B:183:0x0278, B:184:0x027d, B:186:0x0285, B:188:0x0291, B:190:0x0295, B:193:0x029c, B:195:0x02a0, B:196:0x02a5, B:198:0x02aa, B:200:0x02ad, B:202:0x02b4, B:204:0x02b8, B:206:0x02c2, B:210:0x02cb, B:212:0x02cf, B:214:0x02d8, B:216:0x02df, B:218:0x02e5, B:220:0x02e9, B:223:0x02f4, B:225:0x02f8, B:227:0x02fc, B:230:0x0307, B:232:0x030b, B:234:0x030f, B:237:0x031a, B:239:0x031e, B:241:0x0322, B:244:0x0331, B:246:0x0335, B:248:0x0339, B:251:0x0347, B:253:0x034b, B:255:0x034f, B:258:0x035e, B:260:0x0362, B:262:0x0366, B:266:0x0373, B:268:0x0377, B:270:0x037b, B:273:0x0386, B:275:0x0393, B:279:0x039d), top: B:444:0x01a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02df A[Catch: all -> 0x01c7, Exception -> 0x01ce, TryCatch #20 {Exception -> 0x01ce, all -> 0x01c7, blocks: (B:117:0x01a9, B:120:0x01b1, B:122:0x01bd, B:131:0x01db, B:133:0x01e5, B:136:0x01ef, B:138:0x01fb, B:140:0x01ff, B:143:0x020d, B:145:0x0211, B:146:0x0215, B:148:0x021a, B:150:0x021d, B:152:0x0223, B:154:0x022f, B:156:0x0233, B:159:0x0239, B:162:0x0240, B:164:0x0245, B:167:0x0249, B:169:0x0251, B:171:0x025d, B:173:0x0261, B:176:0x0267, B:178:0x026b, B:179:0x0270, B:181:0x0275, B:183:0x0278, B:184:0x027d, B:186:0x0285, B:188:0x0291, B:190:0x0295, B:193:0x029c, B:195:0x02a0, B:196:0x02a5, B:198:0x02aa, B:200:0x02ad, B:202:0x02b4, B:204:0x02b8, B:206:0x02c2, B:210:0x02cb, B:212:0x02cf, B:214:0x02d8, B:216:0x02df, B:218:0x02e5, B:220:0x02e9, B:223:0x02f4, B:225:0x02f8, B:227:0x02fc, B:230:0x0307, B:232:0x030b, B:234:0x030f, B:237:0x031a, B:239:0x031e, B:241:0x0322, B:244:0x0331, B:246:0x0335, B:248:0x0339, B:251:0x0347, B:253:0x034b, B:255:0x034f, B:258:0x035e, B:260:0x0362, B:262:0x0366, B:266:0x0373, B:268:0x0377, B:270:0x037b, B:273:0x0386, B:275:0x0393, B:279:0x039d), top: B:444:0x01a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x049e A[EDGE_INSN: B:359:0x049e->B:342:0x0466 BREAK  A[LOOP:1: B:355:0x0492->B:454:?]] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x053f A[Catch: all -> 0x0552, TRY_ENTER, TryCatch #10 {all -> 0x0552, blocks: (B:394:0x051b, B:397:0x053f, B:407:0x058f, B:409:0x0595, B:410:0x05ad, B:412:0x05b1, B:416:0x05ba, B:417:0x05bf, B:401:0x0556, B:403:0x055a, B:405:0x055e, B:406:0x0579), top: B:432:0x051b }] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0595 A[Catch: all -> 0x0552, TryCatch #10 {all -> 0x0552, blocks: (B:394:0x051b, B:397:0x053f, B:407:0x058f, B:409:0x0595, B:410:0x05ad, B:412:0x05b1, B:416:0x05ba, B:417:0x05bf, B:401:0x0556, B:403:0x055a, B:405:0x055e, B:406:0x0579), top: B:432:0x051b }] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x05b1 A[Catch: all -> 0x0552, TryCatch #10 {all -> 0x0552, blocks: (B:394:0x051b, B:397:0x053f, B:407:0x058f, B:409:0x0595, B:410:0x05ad, B:412:0x05b1, B:416:0x05ba, B:417:0x05bf, B:401:0x0556, B:403:0x055a, B:405:0x055e, B:406:0x0579), top: B:432:0x051b }] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(defpackage.ev0 r32, java.lang.Object r33, java.lang.Object r34, java.lang.reflect.Type r35, int r36, boolean r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv0.r(ev0, java.lang.Object, java.lang.Object, java.lang.reflect.Type, int, boolean):void");
    }

    public char s(ev0 ev0Var, Object obj, char c) {
        List list = ev0Var.b;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                df2.a(it.next());
                throw null;
            }
        }
        List list2 = this.b;
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            if (it2.hasNext()) {
                df2.a(it2.next());
                throw null;
            }
        }
        return c;
    }

    public char t(ev0 ev0Var, Object obj, char c) {
        List list = ev0Var.a;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                df2.a(it.next());
                throw null;
            }
        }
        List list2 = this.a;
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            if (it2.hasNext()) {
                df2.a(it2.next());
                throw null;
            }
        }
        return c;
    }

    public void u(ev0 ev0Var, String str, Object obj) {
        if (str == null) {
            str = ev0Var.j.c;
        }
        ev0Var.k.p(str, false);
        String name = this.l.b;
        if (name == null) {
            Class<?> superclass = obj.getClass();
            if (bh2.w0(superclass)) {
                superclass = superclass.getSuperclass();
            }
            name = superclass.getName();
        }
        ev0Var.y(name);
    }

    public void v(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws Throwable {
        r(ev0Var, obj, obj2, type, i, false);
    }

    public boolean w(ev0 ev0Var, Object obj, int i) {
        IdentityHashMap identityHashMap;
        x12 x12Var = ev0Var.r;
        int i2 = d22.DisableCircularReferenceDetect.a;
        if (x12Var == null || (x12Var.d & i2) != 0 || (i & i2) != 0 || (identityHashMap = ev0Var.q) == null || !identityHashMap.containsKey(obj)) {
            return false;
        }
        ev0Var.A(obj);
        return true;
    }
}
