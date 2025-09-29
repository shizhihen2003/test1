package defpackage;

import java.io.Closeable;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: classes.dex */
public class r00 implements Closeable {
    public static final Set t;
    public final Object a;
    public final ia2 b;
    public wj1 c;
    public String d;
    public DateFormat e;
    public final qu0 f;
    public tj1 g;
    public tj1[] i;
    public int j;
    public List m;
    public int n;
    public List p;
    public List q;
    public int r;
    public String[] s;

    public static class a {
        public final tj1 a;
        public final String b;
        public oc0 c;
        public tj1 d;

        public a(tj1 tj1Var, String str) {
            this.a = tj1Var;
            this.b = str;
        }
    }

    static {
        HashSet hashSet = new HashSet();
        t = hashSet;
        hashSet.addAll(Arrays.asList(Boolean.TYPE, Byte.TYPE, Short.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, BigInteger.class, BigDecimal.class, String.class));
    }

    public r00(String str) {
        this(str, wj1.s(), ju0.f);
    }

    public void A(Type type, Collection collection, Object obj) {
        vf1 vf1VarO;
        int iA = this.f.A();
        if (iA == 21 || iA == 22) {
            this.f.i();
            iA = this.f.A();
        }
        if (iA != 14) {
            throw new ou0("field " + obj + " expect '[', but " + gv0.a(iA) + ", " + this.f.d());
        }
        if (Integer.TYPE == type) {
            vf1VarO = mt0.a;
            this.f.o(2);
        } else if (String.class == type) {
            vf1VarO = l72.a;
            this.f.o(4);
        } else {
            vf1VarO = this.c.o(type);
            this.f.o(vf1VarO.c());
        }
        tj1 tj1Var = this.g;
        P(collection, obj);
        int i = 0;
        while (true) {
            try {
                if (this.f.B(cc0.AllowArbitraryCommas)) {
                    while (this.f.A() == 16) {
                        this.f.i();
                    }
                }
                if (this.f.A() == 15) {
                    Q(tj1Var);
                    this.f.o(16);
                    return;
                }
                Object objB = null;
                if (Integer.TYPE == type) {
                    collection.add(mt0.a.b(this, null, null));
                } else if (String.class == type) {
                    if (this.f.A() == 4) {
                        objB = this.f.t();
                        this.f.o(16);
                    } else {
                        Object objU = u();
                        if (objU != null) {
                            objB = objU.toString();
                        }
                    }
                    collection.add(objB);
                } else {
                    if (this.f.A() == 8) {
                        this.f.i();
                    } else {
                        objB = vf1VarO.b(this, type, Integer.valueOf(i));
                    }
                    collection.add(objB);
                    f(collection);
                }
                if (this.f.A() == 16) {
                    this.f.o(vf1VarO.c());
                }
                i++;
            } catch (Throwable th) {
                Q(tj1Var);
                throw th;
            }
        }
    }

    public final void B(Collection collection) {
        C(collection, null);
    }

    public final void C(Collection collection, Object obj) {
        Object objP;
        qu0 qu0Var = this.f;
        if (qu0Var.A() == 21 || qu0Var.A() == 22) {
            qu0Var.i();
        }
        if (qu0Var.A() != 14) {
            throw new ou0("syntax error, expect [, actual " + gv0.a(qu0Var.A()) + ", pos " + qu0Var.a() + ", fieldName " + obj);
        }
        qu0Var.o(4);
        tj1 tj1Var = this.g;
        if (tj1Var != null && tj1Var.d > 512) {
            throw new ou0("array level > 512");
        }
        P(collection, obj);
        int i = 0;
        while (true) {
            try {
                try {
                    if (qu0Var.B(cc0.AllowArbitraryCommas)) {
                        while (qu0Var.A() == 16) {
                            qu0Var.i();
                        }
                    }
                    int iA = qu0Var.A();
                    if (iA == 2) {
                        Number numberY = qu0Var.y();
                        qu0Var.o(16);
                        objP = numberY;
                    } else if (iA == 3) {
                        objP = qu0Var.B(cc0.UseBigDecimal) ? qu0Var.P(true) : qu0Var.P(false);
                        qu0Var.o(16);
                    } else if (iA == 4) {
                        String strT = qu0Var.t();
                        qu0Var.o(16);
                        objP = strT;
                        if (qu0Var.B(cc0.AllowISO8601DateFormat)) {
                            bv0 bv0Var = new bv0(strT);
                            Object time = strT;
                            if (bv0Var.M0()) {
                                time = bv0Var.Z().getTime();
                            }
                            bv0Var.close();
                            objP = time;
                        }
                    } else if (iA == 6) {
                        Boolean bool = Boolean.TRUE;
                        qu0Var.o(16);
                        objP = bool;
                    } else if (iA != 7) {
                        objP = null;
                        objP = null;
                        if (iA == 8) {
                            qu0Var.o(4);
                        } else if (iA == 12) {
                            objP = K(new su0(qu0Var.B(cc0.OrderedField)), Integer.valueOf(i));
                        } else {
                            if (iA == 20) {
                                throw new ou0("unclosed jsonArray");
                            }
                            if (iA == 23) {
                                qu0Var.o(4);
                            } else if (iA == 14) {
                                ku0 ku0Var = new ku0();
                                C(ku0Var, Integer.valueOf(i));
                                objP = ku0Var;
                                if (qu0Var.B(cc0.UseObjectArray)) {
                                    objP = ku0Var.toArray();
                                }
                            } else {
                                if (iA == 15) {
                                    qu0Var.o(16);
                                    Q(tj1Var);
                                    return;
                                }
                                objP = u();
                            }
                        }
                    } else {
                        Boolean bool2 = Boolean.FALSE;
                        qu0Var.o(16);
                        objP = bool2;
                    }
                    collection.add(objP);
                    f(collection);
                    if (qu0Var.A() == 16) {
                        qu0Var.o(4);
                    }
                    i++;
                } catch (ClassCastException e) {
                    throw new ou0("unkown error", e);
                }
            } catch (Throwable th) {
                Q(tj1Var);
                throw th;
            }
        }
    }

    public void D(Object obj, String str) {
        this.f.N();
        List list = this.p;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                df2.a(it.next());
                throw null;
            }
        }
        u();
        List list2 = this.q;
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            if (it2.hasNext()) {
                df2.a(it2.next());
                throw null;
            }
        }
        if (this.n == 1) {
            this.n = 0;
        }
    }

    public su0 E() {
        Object objJ = J(new su0(this.f.B(cc0.OrderedField)));
        if (objJ instanceof su0) {
            return (su0) objJ;
        }
        if (objJ == null) {
            return null;
        }
        return new su0((Map) objJ);
    }

    public Object F(Class cls) {
        return I(cls, null);
    }

    public Object G(Type type) {
        return I(type, null);
    }

    public Object I(Type type, Object obj) {
        int iA = this.f.A();
        if (iA == 8) {
            this.f.i();
            return bh2.I0(type);
        }
        if (iA == 4) {
            if (type == byte[].class) {
                byte[] bArrR = this.f.r();
                this.f.i();
                return bArrR;
            }
            if (type == char[].class) {
                String strT = this.f.t();
                this.f.i();
                return strT.toCharArray();
            }
        }
        vf1 vf1VarO = this.c.o(type);
        try {
            if (vf1VarO.getClass() != kv0.class) {
                return vf1VarO.b(this, type, obj);
            }
            if (this.f.A() != 12 && this.f.A() != 14) {
                throw new ou0("syntax error,except start with { or [,but actually start with " + this.f.O());
            }
            return ((kv0) vf1VarO).g(this, type, obj, 0);
        } catch (ou0 e) {
            throw e;
        } catch (Throwable th) {
            throw new ou0(th.getMessage(), th);
        }
    }

    public Object J(Map map) {
        return K(map, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x02a6, code lost:
    
        r5.o(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02b1, code lost:
    
        if (r5.A() != 13) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02b3, code lost:
    
        r5.o(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02be, code lost:
    
        if ((r17.c.o(r8) instanceof defpackage.kv0) == false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02c0, code lost:
    
        r13 = defpackage.bh2.f(r18, r8, r17.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02c8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02ca, code lost:
    
        if (r13 != null) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02ce, code lost:
    
        if (r8 != java.lang.Cloneable.class) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02d0, code lost:
    
        r13 = new java.util.HashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02dc, code lost:
    
        if ("java.util.Collections$EmptyMap".equals(r7) == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02de, code lost:
    
        r13 = java.util.Collections.emptyMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02e9, code lost:
    
        if ("java.util.Collections$UnmodifiableMap".equals(r7) == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02eb, code lost:
    
        r13 = java.util.Collections.unmodifiableMap(new java.util.HashMap());
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02f5, code lost:
    
        r13 = r8.newInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02f9, code lost:
    
        Q(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02fc, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0304, code lost:
    
        throw new defpackage.ou0("create instance error", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0305, code lost:
    
        T(2);
        r3 = r17.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x030b, code lost:
    
        if (r3 == null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x030d, code lost:
    
        if (r19 == null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0311, code lost:
    
        if ((r19 instanceof java.lang.Integer) != false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0317, code lost:
    
        if ((r3.c instanceof java.lang.Integer) != false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0319, code lost:
    
        M();
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0320, code lost:
    
        if (r18.size() <= 0) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0322, code lost:
    
        r0 = defpackage.bh2.f(r18, r8, r17.c);
        T(0);
        L(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x032f, code lost:
    
        Q(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0332, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0333, code lost:
    
        r0 = r17.c.o(r8);
        r3 = r0.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0343, code lost:
    
        if (defpackage.kv0.class.isAssignableFrom(r3) == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0347, code lost:
    
        if (r3 == defpackage.kv0.class) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x034b, code lost:
    
        if (r3 == defpackage.be2.class) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x034d, code lost:
    
        T(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0354, code lost:
    
        if ((r0 instanceof defpackage.f81) == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0356, code lost:
    
        T(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x035a, code lost:
    
        r0 = r0.b(r17, r8, r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x035e, code lost:
    
        Q(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0361, code lost:
    
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x021e A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:24:0x0074, B:26:0x0078, B:31:0x0085, B:34:0x0098, B:38:0x00ad, B:117:0x021e, B:118:0x0224, B:120:0x022f, B:122:0x0237, B:126:0x024d, B:128:0x025b, B:148:0x029e, B:149:0x02a6, B:151:0x02b3, B:152:0x02b6, B:154:0x02c0, B:160:0x02d0, B:161:0x02d6, B:163:0x02de, B:164:0x02e3, B:166:0x02eb, B:167:0x02f5, B:170:0x02fd, B:171:0x0304, B:172:0x0305, B:175:0x030f, B:177:0x0313, B:179:0x0319, B:180:0x031c, B:182:0x0322, B:185:0x0333, B:191:0x034d, B:195:0x035a, B:192:0x0352, B:194:0x0356, B:130:0x0261, B:133:0x026c, B:137:0x0278, B:139:0x027e, B:144:0x028b, B:145:0x028e, B:203:0x036b, B:207:0x0377, B:209:0x037f, B:211:0x0389, B:213:0x039a, B:215:0x03a4, B:217:0x03ac, B:219:0x03b0, B:221:0x03b6, B:224:0x03bb, B:226:0x03bf, B:249:0x0424, B:251:0x042c, B:254:0x0435, B:255:0x044f, B:228:0x03c5, B:230:0x03cd, B:233:0x03d3, B:234:0x03e0, B:237:0x03e9, B:240:0x03ef, B:243:0x03f4, B:244:0x0401, B:246:0x040b, B:248:0x0419, B:256:0x0450, B:257:0x046e, B:259:0x0471, B:261:0x0475, B:263:0x0479, B:266:0x047f, B:270:0x0488, B:276:0x0498, B:278:0x04a7, B:280:0x04b2, B:281:0x04ba, B:282:0x04bd, B:294:0x04e9, B:296:0x04f4, B:300:0x0501, B:303:0x0511, B:304:0x0531, B:289:0x04cd, B:291:0x04d7, B:293:0x04e6, B:292:0x04dc, B:307:0x0536, B:309:0x0540, B:311:0x0548, B:312:0x054b, B:314:0x0556, B:315:0x055a, B:317:0x0565, B:320:0x056c, B:323:0x0578, B:324:0x057d, B:327:0x0582, B:329:0x0587, B:333:0x0593, B:335:0x059b, B:337:0x05ae, B:341:0x05c9, B:343:0x05d1, B:346:0x05d9, B:348:0x05dd, B:349:0x05e4, B:351:0x05e9, B:352:0x05ec, B:354:0x05f4, B:357:0x05fe, B:360:0x0608, B:361:0x060d, B:362:0x0612, B:363:0x062c, B:338:0x05b7, B:339:0x05bc, B:364:0x062d, B:366:0x063f, B:369:0x0646, B:372:0x0654, B:373:0x0674, B:41:0x00c1, B:42:0x00df, B:45:0x00e4, B:47:0x00ef, B:49:0x00f3, B:51:0x00f7, B:54:0x00fd, B:61:0x010c, B:63:0x0114, B:66:0x0126, B:67:0x013e, B:68:0x013f, B:69:0x0144, B:80:0x0159, B:81:0x015f, B:83:0x0166, B:85:0x0171, B:92:0x0183, B:95:0x018d, B:96:0x01a5, B:90:0x017e, B:84:0x016b, B:97:0x01a6, B:98:0x01be, B:104:0x01c8, B:106:0x01d0, B:109:0x01e3, B:110:0x0203, B:111:0x0204, B:112:0x0209, B:113:0x020a, B:115:0x0214, B:374:0x0675, B:375:0x067c, B:376:0x067d, B:377:0x0682, B:378:0x0683, B:379:0x0688), top: B:382:0x0074, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x029e A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:24:0x0074, B:26:0x0078, B:31:0x0085, B:34:0x0098, B:38:0x00ad, B:117:0x021e, B:118:0x0224, B:120:0x022f, B:122:0x0237, B:126:0x024d, B:128:0x025b, B:148:0x029e, B:149:0x02a6, B:151:0x02b3, B:152:0x02b6, B:154:0x02c0, B:160:0x02d0, B:161:0x02d6, B:163:0x02de, B:164:0x02e3, B:166:0x02eb, B:167:0x02f5, B:170:0x02fd, B:171:0x0304, B:172:0x0305, B:175:0x030f, B:177:0x0313, B:179:0x0319, B:180:0x031c, B:182:0x0322, B:185:0x0333, B:191:0x034d, B:195:0x035a, B:192:0x0352, B:194:0x0356, B:130:0x0261, B:133:0x026c, B:137:0x0278, B:139:0x027e, B:144:0x028b, B:145:0x028e, B:203:0x036b, B:207:0x0377, B:209:0x037f, B:211:0x0389, B:213:0x039a, B:215:0x03a4, B:217:0x03ac, B:219:0x03b0, B:221:0x03b6, B:224:0x03bb, B:226:0x03bf, B:249:0x0424, B:251:0x042c, B:254:0x0435, B:255:0x044f, B:228:0x03c5, B:230:0x03cd, B:233:0x03d3, B:234:0x03e0, B:237:0x03e9, B:240:0x03ef, B:243:0x03f4, B:244:0x0401, B:246:0x040b, B:248:0x0419, B:256:0x0450, B:257:0x046e, B:259:0x0471, B:261:0x0475, B:263:0x0479, B:266:0x047f, B:270:0x0488, B:276:0x0498, B:278:0x04a7, B:280:0x04b2, B:281:0x04ba, B:282:0x04bd, B:294:0x04e9, B:296:0x04f4, B:300:0x0501, B:303:0x0511, B:304:0x0531, B:289:0x04cd, B:291:0x04d7, B:293:0x04e6, B:292:0x04dc, B:307:0x0536, B:309:0x0540, B:311:0x0548, B:312:0x054b, B:314:0x0556, B:315:0x055a, B:317:0x0565, B:320:0x056c, B:323:0x0578, B:324:0x057d, B:327:0x0582, B:329:0x0587, B:333:0x0593, B:335:0x059b, B:337:0x05ae, B:341:0x05c9, B:343:0x05d1, B:346:0x05d9, B:348:0x05dd, B:349:0x05e4, B:351:0x05e9, B:352:0x05ec, B:354:0x05f4, B:357:0x05fe, B:360:0x0608, B:361:0x060d, B:362:0x0612, B:363:0x062c, B:338:0x05b7, B:339:0x05bc, B:364:0x062d, B:366:0x063f, B:369:0x0646, B:372:0x0654, B:373:0x0674, B:41:0x00c1, B:42:0x00df, B:45:0x00e4, B:47:0x00ef, B:49:0x00f3, B:51:0x00f7, B:54:0x00fd, B:61:0x010c, B:63:0x0114, B:66:0x0126, B:67:0x013e, B:68:0x013f, B:69:0x0144, B:80:0x0159, B:81:0x015f, B:83:0x0166, B:85:0x0171, B:92:0x0183, B:95:0x018d, B:96:0x01a5, B:90:0x017e, B:84:0x016b, B:97:0x01a6, B:98:0x01be, B:104:0x01c8, B:106:0x01d0, B:109:0x01e3, B:110:0x0203, B:111:0x0204, B:112:0x0209, B:113:0x020a, B:115:0x0214, B:374:0x0675, B:375:0x067c, B:376:0x067d, B:377:0x0682, B:378:0x0683, B:379:0x0688), top: B:382:0x0074, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0471 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:24:0x0074, B:26:0x0078, B:31:0x0085, B:34:0x0098, B:38:0x00ad, B:117:0x021e, B:118:0x0224, B:120:0x022f, B:122:0x0237, B:126:0x024d, B:128:0x025b, B:148:0x029e, B:149:0x02a6, B:151:0x02b3, B:152:0x02b6, B:154:0x02c0, B:160:0x02d0, B:161:0x02d6, B:163:0x02de, B:164:0x02e3, B:166:0x02eb, B:167:0x02f5, B:170:0x02fd, B:171:0x0304, B:172:0x0305, B:175:0x030f, B:177:0x0313, B:179:0x0319, B:180:0x031c, B:182:0x0322, B:185:0x0333, B:191:0x034d, B:195:0x035a, B:192:0x0352, B:194:0x0356, B:130:0x0261, B:133:0x026c, B:137:0x0278, B:139:0x027e, B:144:0x028b, B:145:0x028e, B:203:0x036b, B:207:0x0377, B:209:0x037f, B:211:0x0389, B:213:0x039a, B:215:0x03a4, B:217:0x03ac, B:219:0x03b0, B:221:0x03b6, B:224:0x03bb, B:226:0x03bf, B:249:0x0424, B:251:0x042c, B:254:0x0435, B:255:0x044f, B:228:0x03c5, B:230:0x03cd, B:233:0x03d3, B:234:0x03e0, B:237:0x03e9, B:240:0x03ef, B:243:0x03f4, B:244:0x0401, B:246:0x040b, B:248:0x0419, B:256:0x0450, B:257:0x046e, B:259:0x0471, B:261:0x0475, B:263:0x0479, B:266:0x047f, B:270:0x0488, B:276:0x0498, B:278:0x04a7, B:280:0x04b2, B:281:0x04ba, B:282:0x04bd, B:294:0x04e9, B:296:0x04f4, B:300:0x0501, B:303:0x0511, B:304:0x0531, B:289:0x04cd, B:291:0x04d7, B:293:0x04e6, B:292:0x04dc, B:307:0x0536, B:309:0x0540, B:311:0x0548, B:312:0x054b, B:314:0x0556, B:315:0x055a, B:317:0x0565, B:320:0x056c, B:323:0x0578, B:324:0x057d, B:327:0x0582, B:329:0x0587, B:333:0x0593, B:335:0x059b, B:337:0x05ae, B:341:0x05c9, B:343:0x05d1, B:346:0x05d9, B:348:0x05dd, B:349:0x05e4, B:351:0x05e9, B:352:0x05ec, B:354:0x05f4, B:357:0x05fe, B:360:0x0608, B:361:0x060d, B:362:0x0612, B:363:0x062c, B:338:0x05b7, B:339:0x05bc, B:364:0x062d, B:366:0x063f, B:369:0x0646, B:372:0x0654, B:373:0x0674, B:41:0x00c1, B:42:0x00df, B:45:0x00e4, B:47:0x00ef, B:49:0x00f3, B:51:0x00f7, B:54:0x00fd, B:61:0x010c, B:63:0x0114, B:66:0x0126, B:67:0x013e, B:68:0x013f, B:69:0x0144, B:80:0x0159, B:81:0x015f, B:83:0x0166, B:85:0x0171, B:92:0x0183, B:95:0x018d, B:96:0x01a5, B:90:0x017e, B:84:0x016b, B:97:0x01a6, B:98:0x01be, B:104:0x01c8, B:106:0x01d0, B:109:0x01e3, B:110:0x0203, B:111:0x0204, B:112:0x0209, B:113:0x020a, B:115:0x0214, B:374:0x0675, B:375:0x067c, B:376:0x067d, B:377:0x0682, B:378:0x0683, B:379:0x0688), top: B:382:0x0074, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0498 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:24:0x0074, B:26:0x0078, B:31:0x0085, B:34:0x0098, B:38:0x00ad, B:117:0x021e, B:118:0x0224, B:120:0x022f, B:122:0x0237, B:126:0x024d, B:128:0x025b, B:148:0x029e, B:149:0x02a6, B:151:0x02b3, B:152:0x02b6, B:154:0x02c0, B:160:0x02d0, B:161:0x02d6, B:163:0x02de, B:164:0x02e3, B:166:0x02eb, B:167:0x02f5, B:170:0x02fd, B:171:0x0304, B:172:0x0305, B:175:0x030f, B:177:0x0313, B:179:0x0319, B:180:0x031c, B:182:0x0322, B:185:0x0333, B:191:0x034d, B:195:0x035a, B:192:0x0352, B:194:0x0356, B:130:0x0261, B:133:0x026c, B:137:0x0278, B:139:0x027e, B:144:0x028b, B:145:0x028e, B:203:0x036b, B:207:0x0377, B:209:0x037f, B:211:0x0389, B:213:0x039a, B:215:0x03a4, B:217:0x03ac, B:219:0x03b0, B:221:0x03b6, B:224:0x03bb, B:226:0x03bf, B:249:0x0424, B:251:0x042c, B:254:0x0435, B:255:0x044f, B:228:0x03c5, B:230:0x03cd, B:233:0x03d3, B:234:0x03e0, B:237:0x03e9, B:240:0x03ef, B:243:0x03f4, B:244:0x0401, B:246:0x040b, B:248:0x0419, B:256:0x0450, B:257:0x046e, B:259:0x0471, B:261:0x0475, B:263:0x0479, B:266:0x047f, B:270:0x0488, B:276:0x0498, B:278:0x04a7, B:280:0x04b2, B:281:0x04ba, B:282:0x04bd, B:294:0x04e9, B:296:0x04f4, B:300:0x0501, B:303:0x0511, B:304:0x0531, B:289:0x04cd, B:291:0x04d7, B:293:0x04e6, B:292:0x04dc, B:307:0x0536, B:309:0x0540, B:311:0x0548, B:312:0x054b, B:314:0x0556, B:315:0x055a, B:317:0x0565, B:320:0x056c, B:323:0x0578, B:324:0x057d, B:327:0x0582, B:329:0x0587, B:333:0x0593, B:335:0x059b, B:337:0x05ae, B:341:0x05c9, B:343:0x05d1, B:346:0x05d9, B:348:0x05dd, B:349:0x05e4, B:351:0x05e9, B:352:0x05ec, B:354:0x05f4, B:357:0x05fe, B:360:0x0608, B:361:0x060d, B:362:0x0612, B:363:0x062c, B:338:0x05b7, B:339:0x05bc, B:364:0x062d, B:366:0x063f, B:369:0x0646, B:372:0x0654, B:373:0x0674, B:41:0x00c1, B:42:0x00df, B:45:0x00e4, B:47:0x00ef, B:49:0x00f3, B:51:0x00f7, B:54:0x00fd, B:61:0x010c, B:63:0x0114, B:66:0x0126, B:67:0x013e, B:68:0x013f, B:69:0x0144, B:80:0x0159, B:81:0x015f, B:83:0x0166, B:85:0x0171, B:92:0x0183, B:95:0x018d, B:96:0x01a5, B:90:0x017e, B:84:0x016b, B:97:0x01a6, B:98:0x01be, B:104:0x01c8, B:106:0x01d0, B:109:0x01e3, B:110:0x0203, B:111:0x0204, B:112:0x0209, B:113:0x020a, B:115:0x0214, B:374:0x0675, B:375:0x067c, B:376:0x067d, B:377:0x0682, B:378:0x0683, B:379:0x0688), top: B:382:0x0074, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04f4 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:24:0x0074, B:26:0x0078, B:31:0x0085, B:34:0x0098, B:38:0x00ad, B:117:0x021e, B:118:0x0224, B:120:0x022f, B:122:0x0237, B:126:0x024d, B:128:0x025b, B:148:0x029e, B:149:0x02a6, B:151:0x02b3, B:152:0x02b6, B:154:0x02c0, B:160:0x02d0, B:161:0x02d6, B:163:0x02de, B:164:0x02e3, B:166:0x02eb, B:167:0x02f5, B:170:0x02fd, B:171:0x0304, B:172:0x0305, B:175:0x030f, B:177:0x0313, B:179:0x0319, B:180:0x031c, B:182:0x0322, B:185:0x0333, B:191:0x034d, B:195:0x035a, B:192:0x0352, B:194:0x0356, B:130:0x0261, B:133:0x026c, B:137:0x0278, B:139:0x027e, B:144:0x028b, B:145:0x028e, B:203:0x036b, B:207:0x0377, B:209:0x037f, B:211:0x0389, B:213:0x039a, B:215:0x03a4, B:217:0x03ac, B:219:0x03b0, B:221:0x03b6, B:224:0x03bb, B:226:0x03bf, B:249:0x0424, B:251:0x042c, B:254:0x0435, B:255:0x044f, B:228:0x03c5, B:230:0x03cd, B:233:0x03d3, B:234:0x03e0, B:237:0x03e9, B:240:0x03ef, B:243:0x03f4, B:244:0x0401, B:246:0x040b, B:248:0x0419, B:256:0x0450, B:257:0x046e, B:259:0x0471, B:261:0x0475, B:263:0x0479, B:266:0x047f, B:270:0x0488, B:276:0x0498, B:278:0x04a7, B:280:0x04b2, B:281:0x04ba, B:282:0x04bd, B:294:0x04e9, B:296:0x04f4, B:300:0x0501, B:303:0x0511, B:304:0x0531, B:289:0x04cd, B:291:0x04d7, B:293:0x04e6, B:292:0x04dc, B:307:0x0536, B:309:0x0540, B:311:0x0548, B:312:0x054b, B:314:0x0556, B:315:0x055a, B:317:0x0565, B:320:0x056c, B:323:0x0578, B:324:0x057d, B:327:0x0582, B:329:0x0587, B:333:0x0593, B:335:0x059b, B:337:0x05ae, B:341:0x05c9, B:343:0x05d1, B:346:0x05d9, B:348:0x05dd, B:349:0x05e4, B:351:0x05e9, B:352:0x05ec, B:354:0x05f4, B:357:0x05fe, B:360:0x0608, B:361:0x060d, B:362:0x0612, B:363:0x062c, B:338:0x05b7, B:339:0x05bc, B:364:0x062d, B:366:0x063f, B:369:0x0646, B:372:0x0654, B:373:0x0674, B:41:0x00c1, B:42:0x00df, B:45:0x00e4, B:47:0x00ef, B:49:0x00f3, B:51:0x00f7, B:54:0x00fd, B:61:0x010c, B:63:0x0114, B:66:0x0126, B:67:0x013e, B:68:0x013f, B:69:0x0144, B:80:0x0159, B:81:0x015f, B:83:0x0166, B:85:0x0171, B:92:0x0183, B:95:0x018d, B:96:0x01a5, B:90:0x017e, B:84:0x016b, B:97:0x01a6, B:98:0x01be, B:104:0x01c8, B:106:0x01d0, B:109:0x01e3, B:110:0x0203, B:111:0x0204, B:112:0x0209, B:113:0x020a, B:115:0x0214, B:374:0x0675, B:375:0x067c, B:376:0x067d, B:377:0x0682, B:378:0x0683, B:379:0x0688), top: B:382:0x0074, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:396:0x02a6 A[EDGE_INSN: B:396:0x02a6->B:149:0x02a6 BREAK  A[LOOP:0: B:31:0x0085->B:412:0x0085], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x04fd A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object K(java.util.Map r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 1677
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r00.K(java.util.Map, java.lang.Object):java.lang.Object");
    }

    public void L(Object obj) {
        Object objB;
        Class<?> cls = obj.getClass();
        vf1 vf1VarO = this.c.o(cls);
        kv0 kv0Var = vf1VarO instanceof kv0 ? (kv0) vf1VarO : null;
        if (this.f.A() != 12 && this.f.A() != 16) {
            throw new ou0("syntax error, expect {, actual " + this.f.O());
        }
        while (true) {
            String strI = this.f.I(this.b);
            if (strI == null) {
                if (this.f.A() == 13) {
                    this.f.o(16);
                    return;
                } else if (this.f.A() != 16 || !this.f.B(cc0.AllowArbitraryCommas)) {
                }
            }
            oc0 oc0VarJ = kv0Var != null ? kv0Var.j(strI) : null;
            if (oc0VarJ != null) {
                pc0 pc0Var = oc0VarJ.a;
                Class cls2 = pc0Var.e;
                Type type = pc0Var.f;
                if (cls2 == Integer.TYPE) {
                    this.f.s(2);
                    objB = mt0.a.b(this, type, null);
                } else if (cls2 == String.class) {
                    this.f.s(4);
                    objB = l72.e(this);
                } else if (cls2 == Long.TYPE) {
                    this.f.s(2);
                    objB = k41.a.b(this, type, null);
                } else {
                    vf1 vf1VarN = this.c.n(cls2, type);
                    this.f.s(vf1VarN.c());
                    objB = vf1VarN.b(this, type, null);
                }
                oc0VarJ.h(obj, objB);
                if (this.f.A() != 16 && this.f.A() == 13) {
                    this.f.o(16);
                    return;
                }
            } else {
                if (!this.f.B(cc0.IgnoreNotMatch)) {
                    throw new ou0("setter not found, class " + cls.getName() + ", property " + strI);
                }
                this.f.N();
                u();
                if (this.f.A() == 13) {
                    this.f.i();
                    return;
                }
            }
        }
    }

    public void M() {
        if (this.f.B(cc0.DisableCircularReferenceDetect)) {
            return;
        }
        this.g = this.g.b;
        int i = this.j;
        if (i <= 0) {
            return;
        }
        int i2 = i - 1;
        this.j = i2;
        this.i[i2] = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0022, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object N(java.lang.String r5) {
        /*
            r4 = this;
            tj1[] r0 = r4.i
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            r0 = 0
        L7:
            tj1[] r2 = r4.i
            int r3 = r2.length
            if (r0 >= r3) goto L22
            int r3 = r4.j
            if (r0 >= r3) goto L22
            r2 = r2[r0]
            java.lang.String r3 = r2.toString()
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L1f
            java.lang.Object r5 = r2.a
            return r5
        L1f:
            int r0 = r0 + 1
            goto L7
        L22:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r00.N(java.lang.String):java.lang.Object");
    }

    public tj1 O(tj1 tj1Var, Object obj, Object obj2) {
        if (this.f.B(cc0.DisableCircularReferenceDetect)) {
            return null;
        }
        tj1 tj1Var2 = new tj1(tj1Var, obj, obj2);
        this.g = tj1Var2;
        d(tj1Var2);
        return this.g;
    }

    public tj1 P(Object obj, Object obj2) {
        if (this.f.B(cc0.DisableCircularReferenceDetect)) {
            return null;
        }
        return O(this.g, obj, obj2);
    }

    public void Q(tj1 tj1Var) {
        if (this.f.B(cc0.DisableCircularReferenceDetect)) {
            return;
        }
        this.g = tj1Var;
    }

    public void R(String str) {
        this.d = str;
        this.e = null;
    }

    public void T(int i) {
        this.n = i;
    }

    public final void a(int i) {
        qu0 qu0Var = this.f;
        if (qu0Var.A() == i) {
            qu0Var.i();
            return;
        }
        throw new ou0("syntax error, expect " + gv0.a(i) + ", actual " + gv0.a(qu0Var.A()));
    }

    public void b(String str) {
        qu0 qu0Var = this.f;
        qu0Var.N();
        if (qu0Var.A() != 4) {
            throw new ou0("type not match error");
        }
        if (!str.equals(qu0Var.t())) {
            throw new ou0("type not match error");
        }
        qu0Var.i();
        if (qu0Var.A() == 16) {
            qu0Var.i();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        qu0 qu0Var = this.f;
        try {
            if (qu0Var.B(cc0.AutoCloseSource) && qu0Var.A() != 20) {
                throw new ou0("not close json text, token : " + gv0.a(qu0Var.A()));
            }
        } finally {
            qu0Var.close();
        }
    }

    public final void d(tj1 tj1Var) {
        int i = this.j;
        this.j = i + 1;
        tj1[] tj1VarArr = this.i;
        if (tj1VarArr == null) {
            this.i = new tj1[8];
        } else if (i >= tj1VarArr.length) {
            tj1[] tj1VarArr2 = new tj1[(tj1VarArr.length * 3) / 2];
            System.arraycopy(tj1VarArr, 0, tj1VarArr2, 0, tj1VarArr.length);
            this.i = tj1VarArr2;
        }
        this.i[i] = tj1Var;
    }

    public void e(a aVar) {
        if (this.m == null) {
            this.m = new ArrayList(2);
        }
        this.m.add(aVar);
    }

    public void f(Collection collection) {
        if (this.n == 1) {
            if (!(collection instanceof List)) {
                a aVarN = n();
                aVarN.c = new ox1(collection);
                aVarN.d = this.g;
                T(0);
                return;
            }
            int size = collection.size() - 1;
            a aVarN2 = n();
            aVarN2.c = new ox1(this, (List) collection, size);
            aVarN2.d = this.g;
            T(0);
        }
    }

    public void g(Map map, Object obj) {
        if (this.n == 1) {
            ox1 ox1Var = new ox1(map, obj);
            a aVarN = n();
            aVarN.c = ox1Var;
            aVarN.d = this.g;
            T(0);
        }
    }

    public wj1 h() {
        return this.c;
    }

    public tj1 i() {
        return this.g;
    }

    public String k() {
        return this.d;
    }

    public DateFormat l() {
        if (this.e == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.d, this.f.getLocale());
            this.e = simpleDateFormat;
            simpleDateFormat.setTimeZone(this.f.u());
        }
        return this.e;
    }

    public rc0 m() {
        return null;
    }

    public a n() {
        return (a) this.m.get(r0.size() - 1);
    }

    public qu0 o() {
        return this.f;
    }

    public Object p(String str) {
        for (int i = 0; i < this.j; i++) {
            if (str.equals(this.i[i].toString())) {
                return this.i[i].a;
            }
        }
        return null;
    }

    public int q() {
        return this.n;
    }

    public ia2 r() {
        return this.b;
    }

    public void s(Object obj) {
        Object objF;
        tj1 tj1Var;
        pc0 pc0Var;
        List list = this.m;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            a aVar = (a) this.m.get(i);
            String str = aVar.b;
            tj1 tj1Var2 = aVar.d;
            Object obj2 = tj1Var2 != null ? tj1Var2.a : null;
            if (str.startsWith("$")) {
                objF = p(str);
                if (objF == null) {
                    try {
                        xu0 xu0VarB = xu0.b(str);
                        if (xu0VarB.o()) {
                            objF = xu0VarB.f(obj);
                        }
                    } catch (yu0 unused) {
                    }
                }
            } else {
                objF = aVar.a.a;
            }
            oc0 oc0Var = aVar.c;
            if (oc0Var != null) {
                if (objF != null && objF.getClass() == su0.class && (pc0Var = oc0Var.a) != null && !Map.class.isAssignableFrom(pc0Var.e)) {
                    Object obj3 = this.i[0].a;
                    xu0 xu0VarB2 = xu0.b(str);
                    if (xu0VarB2.o()) {
                        objF = xu0VarB2.f(obj3);
                    }
                }
                if (oc0Var.c() != null && !oc0Var.c().isInstance(obj2) && (tj1Var = aVar.d.b) != null) {
                    while (true) {
                        if (tj1Var == null) {
                            break;
                        }
                        if (oc0Var.c().isInstance(tj1Var.a)) {
                            obj2 = tj1Var.a;
                            break;
                        }
                        tj1Var = tj1Var.b;
                    }
                }
                oc0Var.h(obj2, objF);
            }
        }
    }

    public boolean t(cc0 cc0Var) {
        return this.f.B(cc0Var);
    }

    public Object u() {
        return y(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0239, code lost:
    
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object v(defpackage.tq1 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r00.v(tq1, java.lang.Object):java.lang.Object");
    }

    public Object y(Object obj) {
        qu0 qu0Var = this.f;
        int iA = qu0Var.A();
        if (iA == 2) {
            Number numberY = qu0Var.y();
            qu0Var.i();
            return numberY;
        }
        if (iA == 3) {
            Number numberP = qu0Var.P(qu0Var.B(cc0.UseBigDecimal));
            qu0Var.i();
            return numberP;
        }
        if (iA == 4) {
            String strT = qu0Var.t();
            qu0Var.o(16);
            if (qu0Var.B(cc0.AllowISO8601DateFormat)) {
                bv0 bv0Var = new bv0(strT);
                try {
                    if (bv0Var.M0()) {
                        return bv0Var.Z().getTime();
                    }
                } finally {
                    bv0Var.close();
                }
            }
            return strT;
        }
        if (iA == 12) {
            return K(new su0(qu0Var.B(cc0.OrderedField)), obj);
        }
        if (iA == 14) {
            ku0 ku0Var = new ku0();
            C(ku0Var, obj);
            return qu0Var.B(cc0.UseObjectArray) ? ku0Var.toArray() : ku0Var;
        }
        if (iA == 18) {
            if ("NaN".equals(qu0Var.t())) {
                qu0Var.i();
                return null;
            }
            throw new ou0("syntax error, " + qu0Var.d());
        }
        if (iA == 26) {
            byte[] bArrR = qu0Var.r();
            qu0Var.i();
            return bArrR;
        }
        switch (iA) {
            case 6:
                qu0Var.i();
                return Boolean.TRUE;
            case 7:
                qu0Var.i();
                return Boolean.FALSE;
            case 8:
                qu0Var.i();
                return null;
            case 9:
                qu0Var.o(18);
                if (qu0Var.A() != 18) {
                    throw new ou0("syntax error");
                }
                qu0Var.o(10);
                a(10);
                long jLongValue = qu0Var.y().longValue();
                a(2);
                a(11);
                return new Date(jLongValue);
            default:
                switch (iA) {
                    case 20:
                        if (qu0Var.f()) {
                            return null;
                        }
                        throw new ou0("unterminated json string, " + qu0Var.d());
                    case 21:
                        qu0Var.i();
                        HashSet hashSet = new HashSet();
                        C(hashSet, obj);
                        return hashSet;
                    case 22:
                        qu0Var.i();
                        TreeSet treeSet = new TreeSet();
                        C(treeSet, obj);
                        return treeSet;
                    case 23:
                        qu0Var.i();
                        return null;
                    default:
                        throw new ou0("syntax error, " + qu0Var.d());
                }
        }
    }

    public void z(Type type, Collection collection) {
        A(type, collection, null);
    }

    public r00(String str, wj1 wj1Var) {
        this(str, new bv0(str, ju0.f), wj1Var);
    }

    public r00(String str, wj1 wj1Var, int i) {
        this(str, new bv0(str, i), wj1Var);
    }

    public r00(Object obj, qu0 qu0Var, wj1 wj1Var) {
        this.d = ju0.e;
        this.j = 0;
        this.n = 0;
        this.p = null;
        this.q = null;
        this.r = 0;
        this.s = null;
        this.f = qu0Var;
        this.a = obj;
        this.c = wj1Var;
        this.b = wj1Var.e;
        char cF = qu0Var.F();
        if (cF == '{') {
            qu0Var.next();
            ((ru0) qu0Var).a = 12;
        } else if (cF == '[') {
            qu0Var.next();
            ((ru0) qu0Var).a = 14;
        } else {
            qu0Var.i();
        }
    }
}
