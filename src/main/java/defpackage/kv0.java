package defpackage;

import defpackage.wj1;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public class kv0 implements vf1 {
    public final oc0[] a;
    public final oc0[] b;
    public final Class c;
    public final lv0 d;
    public ConcurrentMap e;
    public final Map f;
    public Map g;
    public transient long[] h;
    public transient short[] i;

    public kv0(wj1 wj1Var, Class cls, Type type) {
        this(wj1Var, lv0.c(cls, type, wj1Var.f, wj1Var.m, wj1Var.o, wj1Var.u()));
    }

    public static kv0 l(wj1 wj1Var, lv0 lv0Var, String str) {
        hv0 hv0Var = lv0Var.k;
        if (hv0Var == null) {
            return null;
        }
        for (Class cls : hv0Var.seeAlso()) {
            vf1 vf1VarO = wj1Var.o(cls);
            if (vf1VarO instanceof kv0) {
                kv0 kv0Var = (kv0) vf1VarO;
                lv0 lv0Var2 = kv0Var.d;
                if (lv0Var2.l.equals(str)) {
                    return kv0Var;
                }
                kv0 kv0VarL = l(wj1Var, lv0Var2, str);
                if (kv0VarL != null) {
                    return kv0VarL;
                }
            }
        }
        return null;
    }

    public static boolean m(int i, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        int i2 = i / 32;
        int i3 = i % 32;
        if (i2 < iArr.length) {
            if (((1 << i3) & iArr[i2]) != 0) {
                return true;
            }
        }
        return false;
    }

    public void a(qu0 qu0Var, int i) {
        if (qu0Var.A() != i) {
            throw new ou0("syntax error");
        }
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        return g(r00Var, type, obj, 0);
    }

    @Override // defpackage.vf1
    public int c() {
        return 12;
    }

    public final Object d(wj1 wj1Var, Object obj) {
        return this.d.e.invoke(null, obj);
    }

    public Object e(r00 r00Var, Type type) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        if ((type instanceof Class) && this.c.isInterface()) {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new su0());
        }
        lv0 lv0Var = this.d;
        Constructor constructor = lv0Var.c;
        Object obj = null;
        if (constructor == null && lv0Var.e == null) {
            return null;
        }
        Method method = lv0Var.e;
        if (method != null && lv0Var.g > 0) {
            return null;
        }
        try {
            if (lv0Var.g == 0) {
                objNewInstance = constructor != null ? constructor.newInstance(new Object[0]) : method.invoke(null, new Object[0]);
            } else {
                tj1 tj1VarI = r00Var.i();
                if (tj1VarI == null || tj1VarI.a == null) {
                    throw new ou0("can't create non-static inner class instance.");
                }
                if (!(type instanceof Class)) {
                    throw new ou0("can't create non-static inner class instance.");
                }
                String name = ((Class) type).getName();
                String strSubstring = name.substring(0, name.lastIndexOf(36));
                Object obj2 = tj1VarI.a;
                String name2 = obj2.getClass().getName();
                if (!name2.equals(strSubstring)) {
                    tj1 tj1Var = tj1VarI.b;
                    if (tj1Var == null || tj1Var.a == null || !("java.util.ArrayList".equals(name2) || "java.util.List".equals(name2) || "java.util.Collection".equals(name2) || "java.util.Map".equals(name2) || "java.util.HashMap".equals(name2))) {
                        obj = obj2;
                    } else if (tj1Var.a.getClass().getName().equals(strSubstring)) {
                        obj = tj1Var.a;
                    }
                    obj2 = obj;
                }
                if (obj2 == null || ((obj2 instanceof Collection) && ((Collection) obj2).isEmpty())) {
                    throw new ou0("can't create non-static inner class instance.");
                }
                objNewInstance = constructor.newInstance(obj2);
            }
            if (r00Var != null && r00Var.f.B(cc0.InitStringFieldAsEmpty)) {
                for (pc0 pc0Var : this.d.h) {
                    if (pc0Var.e == String.class) {
                        try {
                            pc0Var.n(objNewInstance, "");
                        } catch (Exception e) {
                            throw new ou0("create instance error, class " + this.c.getName(), e);
                        }
                    }
                }
            }
            return objNewInstance;
        } catch (ou0 e2) {
            throw e2;
        } catch (Exception e3) {
            throw new ou0("create instance error, class " + this.c.getName(), e3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x02aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object f(java.util.Map r13, defpackage.wj1 r14) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 763
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv0.f(java.util.Map, wj1):java.lang.Object");
    }

    public Object g(r00 r00Var, Type type, Object obj, int i) {
        return h(r00Var, type, obj, null, i, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x01f2, code lost:
    
        if (r7 == (-2)) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0379, code lost:
    
        if (r7 == (-2)) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x03a8, code lost:
    
        r5 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0518, code lost:
    
        r2 = r1.b(r34, r2, r36);
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x051e, code lost:
    
        if ((r1 instanceof defpackage.kv0) == false) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0520, code lost:
    
        r1 = (defpackage.kv0) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0522, code lost:
    
        if (r14 == null) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x0524, code lost:
    
        r1 = r1.j(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0528, code lost:
    
        if (r1 == null) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x052a, code lost:
    
        r1.i(r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x052d, code lost:
    
        if (r3 == null) goto L401;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x052f, code lost:
    
        r3.a = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0533, code lost:
    
        r34.Q(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0536, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x0549, code lost:
    
        r29 = r5;
        r7 = r27;
        r13 = r30;
        r37 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x0833, code lost:
    
        if (r5[r4].e != r13) goto L628;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x0835, code lost:
    
        r2 = r2.r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:607:0x0837, code lost:
    
        if (r2 == null) goto L628;
     */
    /* JADX WARN: Code restructure failed: missing block: B:608:0x0839, code lost:
    
        r2 = r2.newInstance(new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:609:0x0840, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:611:0x0842, code lost:
    
        if (r4 >= r0.length) goto L750;
     */
    /* JADX WARN: Code restructure failed: missing block: B:612:0x0844, code lost:
    
        r5 = r0[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x0846, code lost:
    
        if (r5 == null) goto L751;
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x0848, code lost:
    
        r6 = r33.d.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:615:0x084c, code lost:
    
        if (r6 == null) goto L752;
     */
    /* JADX WARN: Code restructure failed: missing block: B:617:0x084f, code lost:
    
        if (r4 >= r6.length) goto L753;
     */
    /* JADX WARN: Code restructure failed: missing block: B:618:0x0851, code lost:
    
        r6[r4].n(r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x0857, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:622:0x085a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:624:0x085c, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:625:0x085f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:638:0x08bf, code lost:
    
        throw new defpackage.ou0("create instance error, " + r1 + ", " + r33.d.d.toGenericString(), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:675:0x0962, code lost:
    
        throw new defpackage.ou0("syntax error, unexpect token " + defpackage.gv0.a(r11.A()));
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0591 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:434:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0649 A[Catch: all -> 0x05fa, TryCatch #17 {all -> 0x05fa, blocks: (B:438:0x05e3, B:443:0x0604, B:468:0x0649, B:470:0x0659, B:446:0x060e, B:448:0x0612, B:450:0x0616, B:452:0x061a, B:454:0x061e, B:456:0x0622, B:459:0x062a, B:461:0x0632, B:463:0x0639, B:465:0x063e, B:466:0x0644, B:476:0x0680), top: B:715:0x05e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x06da A[Catch: all -> 0x06b8, TryCatch #16 {all -> 0x06b8, blocks: (B:673:0x0933, B:492:0x06cf, B:495:0x06da, B:497:0x06e0, B:668:0x091e, B:670:0x0926, B:674:0x0944, B:675:0x0962, B:480:0x06a8, B:482:0x06ae, B:484:0x06b4, B:490:0x06c7, B:676:0x0963, B:677:0x096a), top: B:714:0x0933 }] */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0871 A[Catch: all -> 0x0857, TRY_ENTER, TryCatch #13 {all -> 0x0857, blocks: (B:610:0x0841, B:612:0x0844, B:614:0x0848, B:616:0x084e, B:618:0x0851, B:631:0x0871, B:632:0x0879, B:634:0x087f, B:636:0x0891, B:650:0x08f0, B:652:0x08f5, B:659:0x0904, B:665:0x0913, B:666:0x091a, B:637:0x0899, B:638:0x08bf), top: B:709:0x0841, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:683:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x0660 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object h(defpackage.r00 r34, java.lang.reflect.Type r35, java.lang.Object r36, java.lang.Object r37, int r38, int[] r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv0.h(r00, java.lang.reflect.Type, java.lang.Object, java.lang.Object, int, int[]):java.lang.Object");
    }

    public Object i(r00 r00Var, Type type, Object obj, Object obj2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() != 14) {
            throw new ou0("error");
        }
        String strK = qu0Var.K(r00Var.b);
        if (strK != null) {
            vf1 vf1VarL = l(r00Var.h(), this.d, strK);
            if (vf1VarL == null) {
                vf1VarL = r00Var.h().o(r00Var.h().i(strK, bh2.P(type), qu0Var.D()));
            }
            if (vf1VarL instanceof kv0) {
                return ((kv0) vf1VarL).i(r00Var, type, obj, obj2);
            }
        }
        Object objE = e(r00Var, type);
        int length = this.b.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            char c = i == length + (-1) ? ']' : ',';
            oc0 oc0Var = this.b[i];
            Class cls = oc0Var.a.e;
            if (cls == Integer.TYPE) {
                oc0Var.f(objE, qu0Var.q(c));
            } else if (cls == String.class) {
                oc0Var.i(objE, qu0Var.C(c));
            } else if (cls == Long.TYPE) {
                oc0Var.g(objE, qu0Var.M(c));
            } else if (cls.isEnum()) {
                char cF = qu0Var.F();
                oc0Var.h(objE, (cF == '\"' || cF == 'n') ? qu0Var.v(cls, r00Var.r(), c) : (cF < '0' || cF > '9') ? o(qu0Var, c) : ((j90) ((n00) oc0Var).k(r00Var.h())).d(qu0Var.q(c)));
            } else if (cls == Boolean.TYPE) {
                oc0Var.j(objE, qu0Var.g(c));
            } else if (cls == Float.TYPE) {
                oc0Var.h(objE, Float.valueOf(qu0Var.h(c)));
            } else if (cls == Double.TYPE) {
                oc0Var.h(objE, Double.valueOf(qu0Var.E(c)));
            } else if (cls == Date.class && qu0Var.F() == '1') {
                oc0Var.h(objE, new Date(qu0Var.M(c)));
            } else if (cls == BigDecimal.class) {
                oc0Var.h(objE, qu0Var.G(c));
            } else {
                qu0Var.o(14);
                pc0 pc0Var = oc0Var.a;
                oc0Var.h(objE, r00Var.I(pc0Var.f, pc0Var.a));
                if (qu0Var.A() == 15) {
                    break;
                }
                a(qu0Var, c == ']' ? 15 : 16);
            }
            i++;
        }
        qu0Var.o(16);
        return objE;
    }

    public oc0 j(String str) {
        return k(str, null);
    }

    public oc0 k(String str, int[] iArr) {
        oc0 oc0Var;
        if (str == null) {
            return null;
        }
        Map map = this.g;
        if (map != null && (oc0Var = (oc0) map.get(str)) != null) {
            return oc0Var;
        }
        int length = this.b.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int iCompareTo = this.b[i2].a.a.compareTo(str);
            if (iCompareTo < 0) {
                i = i2 + 1;
            } else {
                if (iCompareTo <= 0) {
                    if (m(i2, iArr)) {
                        return null;
                    }
                    return this.b[i2];
                }
                length = i2 - 1;
            }
        }
        Map map2 = this.f;
        if (map2 != null) {
            return (oc0) map2.get(str);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012b  */
    /* JADX WARN: Type inference failed for: r17v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean n(defpackage.r00 r22, java.lang.String r23, java.lang.Object r24, java.lang.reflect.Type r25, java.util.Map r26, int[] r27) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv0.n(r00, java.lang.String, java.lang.Object, java.lang.reflect.Type, java.util.Map, int[]):boolean");
    }

    public Enum o(qu0 qu0Var, char c) {
        throw new ou0("illegal enum. " + qu0Var.d());
    }

    public Enum p(ru0 ru0Var, char[] cArr, vf1 vf1Var) {
        j90 j90Var = vf1Var instanceof j90 ? (j90) vf1Var : null;
        if (j90Var == null) {
            ru0Var.r = -1;
            return null;
        }
        long jJ0 = ru0Var.j0(cArr);
        if (ru0Var.r <= 0) {
            return null;
        }
        Enum enumA = j90Var.a(jJ0);
        if (enumA == null) {
            if (jJ0 == -3750763034362895579L) {
                return null;
            }
            if (ru0Var.B(cc0.ErrorOnEnumNotMatch)) {
                throw new ou0("not match enum value, " + j90Var.a);
            }
        }
        return enumA;
    }

    public oc0 q(String str) {
        return r(str, null);
    }

    public oc0 r(String str, int[] iArr) {
        boolean zStartsWith;
        if (str == null) {
            return null;
        }
        oc0 oc0VarK = k(str, iArr);
        if (oc0VarK == null) {
            int i = 0;
            if (this.h == null) {
                long[] jArr = new long[this.b.length];
                int i2 = 0;
                while (true) {
                    oc0[] oc0VarArr = this.b;
                    if (i2 >= oc0VarArr.length) {
                        break;
                    }
                    jArr[i2] = oc0VarArr[i2].a.z;
                    i2++;
                }
                Arrays.sort(jArr);
                this.h = jArr;
            }
            int iBinarySearch = Arrays.binarySearch(this.h, bh2.K(str));
            if (iBinarySearch < 0) {
                iBinarySearch = Arrays.binarySearch(this.h, bh2.J(str));
            }
            if (iBinarySearch < 0) {
                zStartsWith = str.startsWith("is");
                if (zStartsWith) {
                    iBinarySearch = Arrays.binarySearch(this.h, bh2.J(str.substring(2)));
                }
            } else {
                zStartsWith = false;
            }
            if (iBinarySearch >= 0) {
                if (this.i == null) {
                    short[] sArr = new short[this.h.length];
                    Arrays.fill(sArr, (short) -1);
                    while (true) {
                        oc0[] oc0VarArr2 = this.b;
                        if (i >= oc0VarArr2.length) {
                            break;
                        }
                        int iBinarySearch2 = Arrays.binarySearch(this.h, oc0VarArr2[i].a.z);
                        if (iBinarySearch2 >= 0) {
                            sArr[iBinarySearch2] = (short) i;
                        }
                        i++;
                    }
                    this.i = sArr;
                }
                short s = this.i[iBinarySearch];
                if (s != -1 && !m(s, iArr)) {
                    oc0VarK = this.b[s];
                }
            }
            if (oc0VarK != null) {
                pc0 pc0Var = oc0VarK.a;
                if ((pc0Var.m & cc0.DisableFieldSmartMatch.a) != 0) {
                    return null;
                }
                Class cls = pc0Var.e;
                if (zStartsWith && cls != Boolean.TYPE && cls != Boolean.class) {
                    return null;
                }
            }
        }
        return oc0VarK;
    }

    public kv0(wj1 wj1Var, lv0 lv0Var) {
        this.c = lv0Var.a;
        this.d = lv0Var;
        hv0 hv0Var = lv0Var.k;
        if (hv0Var != null && hv0Var.autoTypeCheckHandler() != wj1.a.class) {
            try {
                df2.a(lv0Var.k.autoTypeCheckHandler().newInstance());
            } catch (Exception unused) {
            }
        }
        pc0[] pc0VarArr = lv0Var.i;
        this.b = new oc0[pc0VarArr.length];
        int length = pc0VarArr.length;
        HashMap map = null;
        for (int i = 0; i < length; i++) {
            pc0 pc0Var = lv0Var.i[i];
            oc0 oc0VarJ = wj1Var.j(wj1Var, lv0Var, pc0Var);
            this.b[i] = oc0VarJ;
            if (length > 128) {
                if (this.g == null) {
                    this.g = new HashMap();
                }
                this.g.put(pc0Var.a, oc0VarJ);
            }
            for (String str : pc0Var.y) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(str, oc0VarJ);
            }
        }
        this.f = map;
        pc0[] pc0VarArr2 = lv0Var.h;
        this.a = new oc0[pc0VarArr2.length];
        int length2 = pc0VarArr2.length;
        for (int i2 = 0; i2 < length2; i2++) {
            this.a[i2] = j(lv0Var.h[i2].a);
        }
    }
}
