package defpackage;

import cn.leancloud.LCException;
import cn.leancloud.Messages;
import com.alibaba.idst.nui.FileUtil;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.imageutils.JfifUtil;
import defpackage.r00;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public class h {
    public static final String c = j.g(r00.class);
    public static final String d = j.g(ru0.class);
    public final g a;
    public final AtomicLong b = new AtomicLong();

    public static class a {
        public int a;
        public final Map b = new HashMap();
        public final Class c;
        public final lv0 d;
        public final String e;
        public pc0[] f;

        public a(String str, wj1 wj1Var, lv0 lv0Var, int i) {
            this.a = -1;
            this.e = str;
            this.c = lv0Var.a;
            this.a = i;
            this.d = lv0Var;
            this.f = lv0Var.h;
        }

        public String g(pc0 pc0Var) {
            if (j(pc0Var.a)) {
                return pc0Var.a + "_asm_deser__";
            }
            return "_asm_deser__" + bh2.J(pc0Var.a);
        }

        public String h(pc0 pc0Var) {
            if (j(pc0Var.a)) {
                return pc0Var.a + "_asm_prefix__";
            }
            return "asm_field_" + bh2.J(pc0Var.a);
        }

        public Class i() {
            Class cls = this.d.b;
            return cls == null ? this.c : cls;
        }

        public boolean j(String str) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt == 0) {
                    if (!pn0.d(cCharAt)) {
                        return false;
                    }
                } else if (!pn0.h(cCharAt)) {
                    return false;
                }
            }
            return true;
        }

        public int k(String str) {
            if (((Integer) this.b.get(str)) == null) {
                Map map = this.b;
                int i = this.a;
                this.a = i + 1;
                map.put(str, Integer.valueOf(i));
            }
            return ((Integer) this.b.get(str)).intValue();
        }

        public int l(String str, int i) {
            if (((Integer) this.b.get(str)) == null) {
                this.b.put(str, Integer.valueOf(this.a));
                this.a += i;
            }
            return ((Integer) this.b.get(str)).intValue();
        }

        public int m(pc0 pc0Var) {
            return k(pc0Var.a + "_asm");
        }

        public int n(pc0 pc0Var, int i) {
            return l(pc0Var.a + "_asm", i);
        }
    }

    public h(ClassLoader classLoader) {
        this.a = classLoader instanceof g ? (g) classLoader : new g(classLoader);
    }

    public final void a(a aVar, jb1 jb1Var) {
        b(aVar, jb1Var, true);
    }

    public final void b(a aVar, jb1 jb1Var, boolean z) {
        int length = aVar.f.length;
        for (int i = 0; i < length; i++) {
            r01 r01Var = new r01();
            if (z) {
                n(jb1Var, aVar, i, r01Var);
            }
            o(aVar, jb1Var, aVar.f[i]);
            if (z) {
                jb1Var.k(r01Var);
            }
        }
    }

    public final void c(a aVar, jb1 jb1Var) {
        Constructor constructor = aVar.d.c;
        if (Modifier.isPublic(constructor.getModifiers())) {
            jb1Var.b(Messages.OpType.unshutuped_VALUE, j.g(aVar.i()));
            jb1Var.e(89);
            jb1Var.i(Messages.OpType.shutup_added_VALUE, j.g(constructor.getDeclaringClass()), "<init>", "()V");
            jb1Var.h(58, aVar.k("instance"));
            return;
        }
        jb1Var.h(25, 0);
        jb1Var.h(25, 1);
        jb1Var.h(25, 0);
        jb1Var.c(180, j.g(kv0.class), "clazz", "Ljava/lang/Class;");
        jb1Var.i(Messages.OpType.shutup_added_VALUE, j.g(kv0.class), "createInstance", "(L" + c + ";Ljava/lang/reflect/Type;)Ljava/lang/Object;");
        jb1Var.b(JfifUtil.MARKER_SOFn, j.g(aVar.i()));
        jb1Var.h(58, aVar.k("instance"));
    }

    public final void d(ls lsVar, a aVar) {
        if (Modifier.isPublic(aVar.d.c.getModifiers())) {
            kb1 kb1Var = new kb1(lsVar, 1, "createInstance", "(L" + c + ";Ljava/lang/reflect/Type;)Ljava/lang/Object;", null, null);
            kb1Var.b(Messages.OpType.unshutuped_VALUE, j.g(aVar.i()));
            kb1Var.e(89);
            kb1Var.i(Messages.OpType.shutup_added_VALUE, j.g(aVar.i()), "<init>", "()V");
            kb1Var.e(Messages.OpType.check_block_VALUE);
            kb1Var.f(3, 3);
            kb1Var.j();
        }
    }

    public final void e(a aVar, jb1 jb1Var, pc0 pc0Var, Class cls, int i) {
        l(aVar, jb1Var, pc0Var);
        r01 r01Var = new r01();
        r01 r01Var2 = new r01();
        if ((pc0Var.m & cc0.SupportArrayToBean.a) != 0) {
            jb1Var.e(89);
            jb1Var.b(193, j.g(kv0.class));
            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
            jb1Var.b(JfifUtil.MARKER_SOFn, j.g(kv0.class));
            jb1Var.h(25, 1);
            if (pc0Var.f instanceof Class) {
                jb1Var.l(wg2.g(j.b(pc0Var.e)));
            } else {
                jb1Var.h(25, 0);
                jb1Var.l(Integer.valueOf(i));
                jb1Var.i(Messages.OpType.query_shutup_VALUE, j.g(kv0.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
            }
            jb1Var.l(pc0Var.a);
            jb1Var.l(Integer.valueOf(pc0Var.m));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, j.g(kv0.class), "deserialze", "(L" + c + ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;");
            jb1Var.b(JfifUtil.MARKER_SOFn, j.g(cls));
            jb1Var.h(58, aVar.m(pc0Var));
            jb1Var.g(167, r01Var2);
            jb1Var.k(r01Var);
        }
        jb1Var.h(25, 1);
        if (pc0Var.f instanceof Class) {
            jb1Var.l(wg2.g(j.b(pc0Var.e)));
        } else {
            jb1Var.h(25, 0);
            jb1Var.l(Integer.valueOf(i));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, j.g(kv0.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
        }
        jb1Var.l(pc0Var.a);
        jb1Var.i(Messages.OpType.shutup_result_VALUE, j.g(vf1.class), "deserialze", "(L" + c + ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
        jb1Var.b(JfifUtil.MARKER_SOFn, j.g(cls));
        jb1Var.h(58, aVar.m(pc0Var));
        jb1Var.k(r01Var2);
    }

    public final void f(a aVar, jb1 jb1Var, r01 r01Var) {
        jb1Var.d(21, aVar.k("matchedCount"));
        jb1Var.g(158, r01Var);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, d, "token", "()I");
        jb1Var.l(13);
        jb1Var.g(160, r01Var);
        r(aVar, jb1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0ab8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(defpackage.ls r31, h.a r32) {
        /*
            Method dump skipped, instructions count: 3255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h.g(ls, h$a):void");
    }

    public final void h(ls lsVar, a aVar) {
        int i;
        Class<kv0> cls;
        int i2;
        char c2;
        char c3;
        boolean z;
        char c4;
        int i3;
        int i4;
        char c5;
        StringBuilder sb = new StringBuilder();
        sb.append("(L");
        String str = c;
        sb.append(str);
        sb.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
        kb1 kb1Var = new kb1(lsVar, 1, "deserialzeArrayMapping", sb.toString(), null, null);
        w(aVar, kb1Var);
        kb1Var.h(25, aVar.k("lexer"));
        kb1Var.h(25, 1);
        kb1Var.i(Messages.OpType.query_shutup_VALUE, str, "getSymbolTable", "()" + j.b(ia2.class));
        kb1Var.i(Messages.OpType.query_shutup_VALUE, d, "scanTypeName", "(" + j.b(ia2.class) + ")Ljava/lang/String;");
        kb1Var.h(58, aVar.k("typeName"));
        r01 r01Var = new r01();
        kb1Var.h(25, aVar.k("typeName"));
        kb1Var.g(198, r01Var);
        kb1Var.h(25, 1);
        kb1Var.i(Messages.OpType.query_shutup_VALUE, str, "getConfig", "()" + j.b(wj1.class));
        kb1Var.h(25, 0);
        Class<kv0> cls2 = kv0.class;
        kb1Var.c(180, j.g(cls2), "beanInfo", j.b(lv0.class));
        kb1Var.h(25, aVar.k("typeName"));
        kb1Var.i(Messages.OpType.shutup_removed_VALUE, j.g(cls2), "getSeeAlso", "(" + j.b(wj1.class) + j.b(lv0.class) + "Ljava/lang/String;)" + j.b(cls2));
        kb1Var.h(58, aVar.k("userTypeDeser"));
        kb1Var.h(25, aVar.k("userTypeDeser"));
        kb1Var.b(193, j.g(cls2));
        kb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
        kb1Var.h(25, aVar.k("userTypeDeser"));
        kb1Var.h(25, 1);
        kb1Var.h(25, 2);
        kb1Var.h(25, 3);
        kb1Var.h(25, 4);
        kb1Var.i(Messages.OpType.query_shutup_VALUE, j.g(cls2), "deserialzeArrayMapping", "(L" + str + ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
        kb1Var.e(Messages.OpType.check_block_VALUE);
        kb1Var.k(r01Var);
        c(aVar, kb1Var);
        pc0[] pc0VarArr = aVar.d.i;
        int length = pc0VarArr.length;
        int i5 = 0;
        while (i5 < length) {
            boolean z2 = i5 == length + (-1);
            int i6 = z2 ? 93 : 44;
            pc0 pc0Var = pc0VarArr[i5];
            Class cls3 = pc0Var.e;
            Type type = pc0Var.f;
            int i7 = length;
            pc0[] pc0VarArr2 = pc0VarArr;
            if (cls3 == Byte.TYPE || cls3 == Short.TYPE || cls3 == Integer.TYPE) {
                i = i5;
                cls = cls2;
                i2 = i7;
                c2 = 184;
                c3 = ':';
                z = true;
                c4 = 180;
                kb1Var.h(25, aVar.k("lexer"));
                kb1Var.h(16, i6);
                kb1Var.i(Messages.OpType.query_shutup_VALUE, d, "scanInt", "(C)I");
                kb1Var.h(54, aVar.m(pc0Var));
            } else {
                boolean z3 = z2;
                int i8 = i5;
                if (cls3 == Byte.class) {
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.h(16, i6);
                    String str2 = d;
                    kb1Var.i(Messages.OpType.query_shutup_VALUE, str2, "scanInt", "(C)I");
                    kb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                    kb1Var.h(58, aVar.m(pc0Var));
                    r01 r01Var2 = new r01();
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.c(180, str2, "matchStat", "I");
                    kb1Var.l(5);
                    kb1Var.g(160, r01Var2);
                    kb1Var.e(1);
                    kb1Var.h(58, aVar.m(pc0Var));
                    kb1Var.k(r01Var2);
                } else if (cls3 == Short.class) {
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.h(16, i6);
                    String str3 = d;
                    kb1Var.i(Messages.OpType.query_shutup_VALUE, str3, "scanInt", "(C)I");
                    kb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                    kb1Var.h(58, aVar.m(pc0Var));
                    r01 r01Var3 = new r01();
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.c(180, str3, "matchStat", "I");
                    kb1Var.l(5);
                    kb1Var.g(160, r01Var3);
                    kb1Var.e(1);
                    kb1Var.h(58, aVar.m(pc0Var));
                    kb1Var.k(r01Var3);
                } else if (cls3 == Integer.class) {
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.h(16, i6);
                    String str4 = d;
                    kb1Var.i(Messages.OpType.query_shutup_VALUE, str4, "scanInt", "(C)I");
                    kb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                    kb1Var.h(58, aVar.m(pc0Var));
                    r01 r01Var4 = new r01();
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.c(180, str4, "matchStat", "I");
                    kb1Var.l(5);
                    kb1Var.g(160, r01Var4);
                    kb1Var.e(1);
                    kb1Var.h(58, aVar.m(pc0Var));
                    kb1Var.k(r01Var4);
                } else if (cls3 == Long.TYPE) {
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.h(16, i6);
                    kb1Var.i(Messages.OpType.query_shutup_VALUE, d, "scanLong", "(C)J");
                    kb1Var.h(55, aVar.n(pc0Var, 2));
                } else if (cls3 == Long.class) {
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.h(16, i6);
                    String str5 = d;
                    kb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "scanLong", "(C)J");
                    kb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
                    kb1Var.h(58, aVar.m(pc0Var));
                    r01 r01Var5 = new r01();
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.c(180, str5, "matchStat", "I");
                    kb1Var.l(5);
                    kb1Var.g(160, r01Var5);
                    kb1Var.e(1);
                    kb1Var.h(58, aVar.m(pc0Var));
                    kb1Var.k(r01Var5);
                } else if (cls3 == Boolean.TYPE) {
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.h(16, i6);
                    kb1Var.i(Messages.OpType.query_shutup_VALUE, d, "scanBoolean", "(C)Z");
                    kb1Var.h(54, aVar.m(pc0Var));
                } else if (cls3 == Float.TYPE) {
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.h(16, i6);
                    kb1Var.i(Messages.OpType.query_shutup_VALUE, d, "scanFloat", "(C)F");
                    kb1Var.h(56, aVar.m(pc0Var));
                } else if (cls3 == Float.class) {
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.h(16, i6);
                    String str6 = d;
                    kb1Var.i(Messages.OpType.query_shutup_VALUE, str6, "scanFloat", "(C)F");
                    kb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
                    kb1Var.h(58, aVar.m(pc0Var));
                    r01 r01Var6 = new r01();
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.c(180, str6, "matchStat", "I");
                    kb1Var.l(5);
                    kb1Var.g(160, r01Var6);
                    kb1Var.e(1);
                    kb1Var.h(58, aVar.m(pc0Var));
                    kb1Var.k(r01Var6);
                } else if (cls3 == Double.TYPE) {
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.h(16, i6);
                    kb1Var.i(Messages.OpType.query_shutup_VALUE, d, "scanDouble", "(C)D");
                    kb1Var.h(57, aVar.n(pc0Var, 2));
                } else if (cls3 == Double.class) {
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.h(16, i6);
                    String str7 = d;
                    kb1Var.i(Messages.OpType.query_shutup_VALUE, str7, "scanDouble", "(C)D");
                    kb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
                    kb1Var.h(58, aVar.m(pc0Var));
                    r01 r01Var7 = new r01();
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.c(180, str7, "matchStat", "I");
                    kb1Var.l(5);
                    kb1Var.g(160, r01Var7);
                    kb1Var.e(1);
                    kb1Var.h(58, aVar.m(pc0Var));
                    kb1Var.k(r01Var7);
                } else if (cls3 == Character.TYPE) {
                    kb1Var.h(25, aVar.k("lexer"));
                    kb1Var.h(16, i6);
                    kb1Var.i(Messages.OpType.query_shutup_VALUE, d, "scanString", "(C)Ljava/lang/String;");
                    kb1Var.e(3);
                    kb1Var.i(Messages.OpType.query_shutup_VALUE, "java/lang/String", "charAt", "(I)C");
                    kb1Var.h(54, aVar.m(pc0Var));
                } else {
                    if (cls3 == String.class) {
                        kb1Var.h(25, aVar.k("lexer"));
                        kb1Var.h(16, i6);
                        kb1Var.i(Messages.OpType.query_shutup_VALUE, d, "scanString", "(C)Ljava/lang/String;");
                        c5 = ':';
                        kb1Var.h(58, aVar.m(pc0Var));
                    } else if (cls3 == BigDecimal.class) {
                        kb1Var.h(25, aVar.k("lexer"));
                        kb1Var.h(16, i6);
                        kb1Var.i(Messages.OpType.query_shutup_VALUE, d, "scanDecimal", "(C)Ljava/math/BigDecimal;");
                        c5 = ':';
                        kb1Var.h(58, aVar.m(pc0Var));
                    } else if (cls3 == Date.class) {
                        kb1Var.h(25, aVar.k("lexer"));
                        kb1Var.h(16, i6);
                        kb1Var.i(Messages.OpType.query_shutup_VALUE, d, "scanDate", "(C)Ljava/util/Date;");
                        c5 = ':';
                        kb1Var.h(58, aVar.m(pc0Var));
                    } else if (cls3 == UUID.class) {
                        kb1Var.h(25, aVar.k("lexer"));
                        kb1Var.h(16, i6);
                        kb1Var.i(Messages.OpType.query_shutup_VALUE, d, "scanUUID", "(C)Ljava/util/UUID;");
                        c5 = ':';
                        kb1Var.h(58, aVar.m(pc0Var));
                    } else if (cls3.isEnum()) {
                        r01 r01Var8 = new r01();
                        r01 r01Var9 = new r01();
                        r01 r01Var10 = new r01();
                        r01 r01Var11 = new r01();
                        cls = cls2;
                        kb1Var.h(25, aVar.k("lexer"));
                        String str8 = d;
                        kb1Var.i(Messages.OpType.query_shutup_VALUE, str8, "getCurrent", "()C");
                        kb1Var.e(89);
                        kb1Var.h(54, aVar.k("ch"));
                        kb1Var.l(Integer.valueOf(Messages.GenericCommand.CONVMESSAGE_FIELD_NUMBER));
                        kb1Var.g(159, r01Var11);
                        kb1Var.h(21, aVar.k("ch"));
                        kb1Var.l(34);
                        kb1Var.g(160, r01Var8);
                        kb1Var.k(r01Var11);
                        kb1Var.h(25, aVar.k("lexer"));
                        kb1Var.l(wg2.g(j.b(cls3)));
                        kb1Var.h(25, 1);
                        kb1Var.i(Messages.OpType.query_shutup_VALUE, c, "getSymbolTable", "()" + j.b(ia2.class));
                        kb1Var.h(16, i6);
                        kb1Var.i(Messages.OpType.query_shutup_VALUE, str8, "scanEnum", "(Ljava/lang/Class;" + j.b(ia2.class) + "C)Ljava/lang/Enum;");
                        kb1Var.g(167, r01Var10);
                        kb1Var.k(r01Var8);
                        kb1Var.h(21, aVar.k("ch"));
                        kb1Var.l(48);
                        kb1Var.g(161, r01Var9);
                        kb1Var.h(21, aVar.k("ch"));
                        kb1Var.l(57);
                        kb1Var.g(163, r01Var9);
                        l(aVar, kb1Var, pc0Var);
                        kb1Var.b(JfifUtil.MARKER_SOFn, j.g(j90.class));
                        kb1Var.h(25, aVar.k("lexer"));
                        kb1Var.h(16, i6);
                        kb1Var.i(Messages.OpType.query_shutup_VALUE, str8, "scanInt", "(C)I");
                        kb1Var.i(Messages.OpType.query_shutup_VALUE, j.g(j90.class), "valueOf", "(I)Ljava/lang/Enum;");
                        kb1Var.g(167, r01Var10);
                        kb1Var.k(r01Var9);
                        kb1Var.h(25, 0);
                        kb1Var.h(25, aVar.k("lexer"));
                        kb1Var.h(16, i6);
                        kb1Var.i(Messages.OpType.query_shutup_VALUE, j.g(cls), "scanEnum", "(L" + str8 + ";C)Ljava/lang/Enum;");
                        kb1Var.k(r01Var10);
                        kb1Var.b(JfifUtil.MARKER_SOFn, j.g(cls3));
                        kb1Var.h(58, aVar.m(pc0Var));
                        c3 = ':';
                        i2 = i7;
                        i = i8;
                        c2 = 184;
                        z = true;
                        c4 = 180;
                    } else {
                        cls = cls2;
                        if (Collection.class.isAssignableFrom(cls3)) {
                            Class clsR = bh2.R(type);
                            if (clsR == String.class) {
                                if (cls3 == List.class || cls3 == Collections.class || cls3 == ArrayList.class) {
                                    kb1Var.b(Messages.OpType.unshutuped_VALUE, j.g(ArrayList.class));
                                    kb1Var.e(89);
                                    kb1Var.i(Messages.OpType.shutup_added_VALUE, j.g(ArrayList.class), "<init>", "()V");
                                } else {
                                    kb1Var.l(wg2.g(j.b(cls3)));
                                    kb1Var.i(Messages.OpType.shutup_removed_VALUE, j.g(bh2.class), "createCollection", "(Ljava/lang/Class;)Ljava/util/Collection;");
                                }
                                kb1Var.h(58, aVar.m(pc0Var));
                                kb1Var.h(25, aVar.k("lexer"));
                                kb1Var.h(25, aVar.m(pc0Var));
                                kb1Var.h(16, i6);
                                String str9 = d;
                                kb1Var.i(Messages.OpType.query_shutup_VALUE, str9, "scanStringArray", "(Ljava/util/Collection;C)V");
                                r01 r01Var12 = new r01();
                                kb1Var.h(25, aVar.k("lexer"));
                                kb1Var.c(180, str9, "matchStat", "I");
                                kb1Var.l(5);
                                kb1Var.g(160, r01Var12);
                                kb1Var.e(1);
                                kb1Var.h(58, aVar.m(pc0Var));
                                kb1Var.k(r01Var12);
                                i4 = i8;
                                c2 = 184;
                            } else {
                                r01 r01Var13 = new r01();
                                kb1Var.h(25, aVar.k("lexer"));
                                String str10 = d;
                                kb1Var.i(Messages.OpType.query_shutup_VALUE, str10, "token", "()I");
                                kb1Var.h(54, aVar.k("token"));
                                kb1Var.h(21, aVar.k("token"));
                                int i9 = i8 == 0 ? 14 : 16;
                                kb1Var.l(Integer.valueOf(i9));
                                kb1Var.g(159, r01Var13);
                                kb1Var.h(25, 1);
                                kb1Var.l(Integer.valueOf(i9));
                                String str11 = c;
                                kb1Var.i(Messages.OpType.query_shutup_VALUE, str11, "throwException", "(I)V");
                                kb1Var.k(r01Var13);
                                r01 r01Var14 = new r01();
                                r01 r01Var15 = new r01();
                                kb1Var.h(25, aVar.k("lexer"));
                                kb1Var.i(Messages.OpType.query_shutup_VALUE, str10, "getCurrent", "()C");
                                kb1Var.h(16, 91);
                                kb1Var.g(160, r01Var14);
                                kb1Var.h(25, aVar.k("lexer"));
                                kb1Var.i(Messages.OpType.query_shutup_VALUE, str10, "next", "()C");
                                kb1Var.e(87);
                                kb1Var.h(25, aVar.k("lexer"));
                                kb1Var.l(14);
                                kb1Var.i(Messages.OpType.query_shutup_VALUE, str10, "setToken", "(I)V");
                                kb1Var.g(167, r01Var15);
                                kb1Var.k(r01Var14);
                                kb1Var.h(25, aVar.k("lexer"));
                                kb1Var.l(14);
                                kb1Var.i(Messages.OpType.query_shutup_VALUE, str10, "nextToken", "(I)V");
                                kb1Var.k(r01Var15);
                                i4 = i8;
                                p(kb1Var, cls3, i4, false);
                                kb1Var.e(89);
                                kb1Var.h(58, aVar.m(pc0Var));
                                k(aVar, kb1Var, pc0Var, clsR);
                                kb1Var.h(25, 1);
                                kb1Var.l(wg2.g(j.b(clsR)));
                                kb1Var.h(25, 3);
                                c2 = 184;
                                kb1Var.i(Messages.OpType.shutup_removed_VALUE, j.g(cls), "parseArray", "(Ljava/util/Collection;" + j.b(vf1.class) + "L" + str11 + ";Ljava/lang/reflect/Type;Ljava/lang/Object;)V");
                            }
                            i = i4;
                            i2 = i7;
                            c3 = ':';
                            z = true;
                            c4 = 180;
                        } else {
                            c2 = 184;
                            if (cls3.isArray()) {
                                kb1Var.h(25, aVar.k("lexer"));
                                kb1Var.l(14);
                                kb1Var.i(Messages.OpType.query_shutup_VALUE, d, "nextToken", "(I)V");
                                z = true;
                                kb1Var.h(25, 1);
                                kb1Var.h(25, 0);
                                kb1Var.l(Integer.valueOf(i8));
                                kb1Var.i(Messages.OpType.query_shutup_VALUE, j.g(cls), "getFieldType", "(I)Ljava/lang/reflect/Type;");
                                kb1Var.i(Messages.OpType.query_shutup_VALUE, c, "parseObject", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;");
                                kb1Var.b(JfifUtil.MARKER_SOFn, j.g(cls3));
                                kb1Var.h(58, aVar.m(pc0Var));
                                c3 = ':';
                                i = i8;
                                i2 = i7;
                                c4 = 180;
                            } else {
                                z = true;
                                r01 r01Var16 = new r01();
                                r01 r01Var17 = new r01();
                                if (cls3 == Date.class) {
                                    kb1Var.h(25, aVar.k("lexer"));
                                    String str12 = d;
                                    kb1Var.i(Messages.OpType.query_shutup_VALUE, str12, "getCurrent", "()C");
                                    kb1Var.l(49);
                                    kb1Var.g(160, r01Var16);
                                    kb1Var.b(Messages.OpType.unshutuped_VALUE, j.g(Date.class));
                                    kb1Var.e(89);
                                    kb1Var.h(25, aVar.k("lexer"));
                                    i3 = 16;
                                    kb1Var.h(16, i6);
                                    kb1Var.i(Messages.OpType.query_shutup_VALUE, str12, "scanLong", "(C)J");
                                    kb1Var.i(Messages.OpType.shutup_added_VALUE, j.g(Date.class), "<init>", "(J)V");
                                    c3 = ':';
                                    kb1Var.h(58, aVar.m(pc0Var));
                                    kb1Var.g(167, r01Var17);
                                } else {
                                    i3 = 16;
                                    c3 = ':';
                                }
                                kb1Var.k(r01Var16);
                                q(aVar, kb1Var, 14);
                                i = i8;
                                i2 = i7;
                                c4 = 180;
                                e(aVar, kb1Var, pc0Var, cls3, i);
                                kb1Var.h(25, aVar.k("lexer"));
                                kb1Var.i(Messages.OpType.query_shutup_VALUE, d, "token", "()I");
                                kb1Var.l(15);
                                kb1Var.g(159, r01Var17);
                                kb1Var.h(25, 0);
                                kb1Var.h(25, aVar.k("lexer"));
                                if (z3) {
                                    kb1Var.l(15);
                                } else {
                                    kb1Var.l(Integer.valueOf(i3));
                                }
                                kb1Var.i(Messages.OpType.shutup_added_VALUE, j.g(cls), "check", "(" + j.b(qu0.class) + "I)V");
                                kb1Var.k(r01Var17);
                            }
                        }
                    }
                    c3 = c5;
                    cls = cls2;
                    i2 = i7;
                    i = i8;
                    c2 = 184;
                    z = true;
                    c4 = 180;
                }
                cls = cls2;
                i2 = i7;
                i = i8;
                c2 = 184;
                c3 = ':';
                z = true;
                c4 = 180;
            }
            i5 = i + 1;
            length = i2;
            pc0VarArr = pc0VarArr2;
            cls2 = cls;
        }
        b(aVar, kb1Var, false);
        r01 r01Var18 = new r01();
        r01 r01Var19 = new r01();
        r01 r01Var20 = new r01();
        r01 r01Var21 = new r01();
        kb1Var.h(25, aVar.k("lexer"));
        String str13 = d;
        kb1Var.i(Messages.OpType.query_shutup_VALUE, str13, "getCurrent", "()C");
        kb1Var.e(89);
        kb1Var.h(54, aVar.k("ch"));
        kb1Var.h(16, 44);
        kb1Var.g(160, r01Var19);
        kb1Var.h(25, aVar.k("lexer"));
        kb1Var.i(Messages.OpType.query_shutup_VALUE, str13, "next", "()C");
        kb1Var.e(87);
        kb1Var.h(25, aVar.k("lexer"));
        kb1Var.l(16);
        kb1Var.i(Messages.OpType.query_shutup_VALUE, str13, "setToken", "(I)V");
        kb1Var.g(167, r01Var21);
        kb1Var.k(r01Var19);
        kb1Var.h(21, aVar.k("ch"));
        kb1Var.h(16, 93);
        kb1Var.g(160, r01Var20);
        kb1Var.h(25, aVar.k("lexer"));
        kb1Var.i(Messages.OpType.query_shutup_VALUE, str13, "next", "()C");
        kb1Var.e(87);
        kb1Var.h(25, aVar.k("lexer"));
        kb1Var.l(15);
        kb1Var.i(Messages.OpType.query_shutup_VALUE, str13, "setToken", "(I)V");
        kb1Var.g(167, r01Var21);
        kb1Var.k(r01Var20);
        kb1Var.h(21, aVar.k("ch"));
        kb1Var.h(16, 26);
        kb1Var.g(160, r01Var18);
        kb1Var.h(25, aVar.k("lexer"));
        kb1Var.i(Messages.OpType.query_shutup_VALUE, str13, "next", "()C");
        kb1Var.e(87);
        kb1Var.h(25, aVar.k("lexer"));
        kb1Var.l(20);
        kb1Var.i(Messages.OpType.query_shutup_VALUE, str13, "setToken", "(I)V");
        kb1Var.g(167, r01Var21);
        kb1Var.k(r01Var18);
        kb1Var.h(25, aVar.k("lexer"));
        kb1Var.l(16);
        kb1Var.i(Messages.OpType.query_shutup_VALUE, str13, "nextToken", "(I)V");
        kb1Var.k(r01Var21);
        kb1Var.h(25, aVar.k("instance"));
        kb1Var.e(Messages.OpType.check_block_VALUE);
        kb1Var.f(5, aVar.a);
        kb1Var.j();
    }

    public final void i(a aVar, jb1 jb1Var, r01 r01Var, pc0 pc0Var, Class cls, Class cls2, int i) {
        String str;
        String str2;
        String str3;
        String str4;
        r01 r01Var2;
        int i2;
        int i3;
        int i4;
        r01 r01Var3 = new r01();
        String str5 = d;
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "matchField", "([C)Z");
        jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var3);
        u(jb1Var, aVar, i);
        r01 r01Var4 = new r01();
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "token", "()I");
        jb1Var.l(8);
        jb1Var.g(160, r01Var4);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.l(16);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "nextToken", "(I)V");
        jb1Var.g(167, r01Var3);
        jb1Var.k(r01Var4);
        r01 r01Var5 = new r01();
        r01 r01Var6 = new r01();
        r01 r01Var7 = new r01();
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "token", "()I");
        jb1Var.l(21);
        jb1Var.g(160, r01Var6);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.l(14);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "nextToken", "(I)V");
        p(jb1Var, cls, i, true);
        jb1Var.g(167, r01Var5);
        jb1Var.k(r01Var6);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "token", "()I");
        jb1Var.l(14);
        jb1Var.g(159, r01Var7);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "token", "()I");
        jb1Var.l(12);
        jb1Var.g(160, r01Var);
        p(jb1Var, cls, i, false);
        jb1Var.h(58, aVar.m(pc0Var));
        k(aVar, jb1Var, pc0Var, cls2);
        jb1Var.h(25, 1);
        jb1Var.l(wg2.g(j.b(cls2)));
        jb1Var.e(3);
        jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        String strG = j.g(vf1.class);
        StringBuilder sb = new StringBuilder();
        sb.append("(L");
        String str6 = c;
        sb.append(str6);
        sb.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
        jb1Var.i(Messages.OpType.shutup_result_VALUE, strG, "deserialze", sb.toString());
        jb1Var.h(58, aVar.k("list_item_value"));
        jb1Var.h(25, aVar.m(pc0Var));
        jb1Var.h(25, aVar.k("list_item_value"));
        if (cls.isInterface()) {
            str = "list_item_value";
            jb1Var.i(Messages.OpType.shutup_result_VALUE, j.g(cls), "add", "(Ljava/lang/Object;)Z");
        } else {
            str = "list_item_value";
            jb1Var.i(Messages.OpType.query_shutup_VALUE, j.g(cls), "add", "(Ljava/lang/Object;)Z");
        }
        jb1Var.e(87);
        jb1Var.g(167, r01Var3);
        jb1Var.k(r01Var7);
        p(jb1Var, cls, i, false);
        jb1Var.k(r01Var5);
        jb1Var.h(58, aVar.m(pc0Var));
        boolean zV = wj1.v(pc0Var.e);
        k(aVar, jb1Var, pc0Var, cls2);
        if (zV) {
            jb1Var.i(Messages.OpType.shutup_result_VALUE, j.g(vf1.class), "getFastMatchToken", "()I");
            jb1Var.h(54, aVar.k("fastMatchToken"));
            jb1Var.h(25, aVar.k("lexer"));
            jb1Var.h(21, aVar.k("fastMatchToken"));
            str2 = str5;
            str3 = "nextToken";
            str4 = "(I)V";
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str2, str3, str4);
            r01Var2 = r01Var3;
        } else {
            str2 = str5;
            str3 = "nextToken";
            str4 = "(I)V";
            jb1Var.e(87);
            jb1Var.l(12);
            r01Var2 = r01Var3;
            jb1Var.h(54, aVar.k("fastMatchToken"));
            q(aVar, jb1Var, 12);
        }
        jb1Var.h(25, 1);
        String str7 = str4;
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str6, "getContext", "()" + j.b(tj1.class));
        jb1Var.h(58, aVar.k("listContext"));
        jb1Var.h(25, 1);
        jb1Var.h(25, aVar.m(pc0Var));
        jb1Var.l(pc0Var.a);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str6, "setContext", "(Ljava/lang/Object;Ljava/lang/Object;)" + j.b(tj1.class));
        jb1Var.e(87);
        r01 r01Var8 = new r01();
        r01 r01Var9 = new r01();
        jb1Var.e(3);
        String str8 = str3;
        jb1Var.h(54, aVar.k(ContextChain.TAG_INFRA));
        jb1Var.k(r01Var8);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str2, "token", "()I");
        jb1Var.l(15);
        jb1Var.g(159, r01Var9);
        jb1Var.h(25, 0);
        jb1Var.c(180, aVar.e, pc0Var.a + "_asm_list_item_deser__", j.b(vf1.class));
        jb1Var.h(25, 1);
        jb1Var.l(wg2.g(j.b(cls2)));
        jb1Var.h(21, aVar.k(ContextChain.TAG_INFRA));
        jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        jb1Var.i(Messages.OpType.shutup_result_VALUE, j.g(vf1.class), "deserialze", "(L" + str6 + ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
        String str9 = str;
        jb1Var.h(58, aVar.k(str9));
        jb1Var.a(aVar.k(ContextChain.TAG_INFRA), 1);
        jb1Var.h(25, aVar.m(pc0Var));
        jb1Var.h(25, aVar.k(str9));
        if (cls.isInterface()) {
            jb1Var.i(Messages.OpType.shutup_result_VALUE, j.g(cls), "add", "(Ljava/lang/Object;)Z");
            i3 = 87;
            i2 = Messages.OpType.query_shutup_VALUE;
        } else {
            String strG2 = j.g(cls);
            i2 = Messages.OpType.query_shutup_VALUE;
            jb1Var.i(Messages.OpType.query_shutup_VALUE, strG2, "add", "(Ljava/lang/Object;)Z");
            i3 = 87;
        }
        jb1Var.e(i3);
        jb1Var.h(25, 1);
        jb1Var.h(25, aVar.m(pc0Var));
        jb1Var.i(i2, str6, "checkListResolve", "(Ljava/util/Collection;)V");
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.i(i2, str2, "token", "()I");
        jb1Var.l(16);
        jb1Var.g(160, r01Var8);
        if (zV) {
            jb1Var.h(25, aVar.k("lexer"));
            jb1Var.h(21, aVar.k("fastMatchToken"));
            jb1Var.i(i2, str2, str8, str7);
            i4 = 167;
        } else {
            q(aVar, jb1Var, 12);
            i4 = 167;
        }
        jb1Var.g(i4, r01Var8);
        jb1Var.k(r01Var9);
        jb1Var.h(25, 1);
        jb1Var.h(25, aVar.k("listContext"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str6, "setContext", "(" + j.b(tj1.class) + ")V");
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str2, "token", "()I");
        jb1Var.l(15);
        jb1Var.g(160, r01Var);
        r(aVar, jb1Var);
        jb1Var.k(r01Var2);
    }

    public final void j(a aVar, jb1 jb1Var, r01 r01Var, pc0 pc0Var, Class cls, int i) {
        r01 r01Var2 = new r01();
        r01 r01Var3 = new r01();
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.h(25, 0);
        jb1Var.c(180, aVar.e, aVar.h(pc0Var), "[C");
        jb1Var.i(Messages.OpType.query_shutup_VALUE, d, "matchField", "([C)Z");
        jb1Var.g(154, r01Var2);
        jb1Var.e(1);
        jb1Var.h(58, aVar.m(pc0Var));
        jb1Var.g(167, r01Var3);
        jb1Var.k(r01Var2);
        u(jb1Var, aVar, i);
        jb1Var.h(21, aVar.k("matchedCount"));
        jb1Var.e(4);
        jb1Var.e(96);
        jb1Var.h(54, aVar.k("matchedCount"));
        e(aVar, jb1Var, pc0Var, cls, i);
        jb1Var.h(25, 1);
        String str = c;
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "getResolveStatus", "()I");
        jb1Var.l(1);
        jb1Var.g(160, r01Var3);
        jb1Var.h(25, 1);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "getLastResolveTask", "()" + j.b(r00.a.class));
        jb1Var.h(58, aVar.k("resolveTask"));
        jb1Var.h(25, aVar.k("resolveTask"));
        jb1Var.h(25, 1);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "getContext", "()" + j.b(tj1.class));
        jb1Var.c(Messages.OpType.remove_shutup_VALUE, j.g(r00.a.class), "ownerContext", j.b(tj1.class));
        jb1Var.h(25, aVar.k("resolveTask"));
        jb1Var.h(25, 0);
        jb1Var.l(pc0Var.a);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, j.g(kv0.class), "getFieldDeserializer", "(Ljava/lang/String;)" + j.b(oc0.class));
        jb1Var.c(Messages.OpType.remove_shutup_VALUE, j.g(r00.a.class), "fieldDeserializer", j.b(oc0.class));
        jb1Var.h(25, 1);
        jb1Var.l(0);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "setResolveStatus", "(I)V");
        jb1Var.k(r01Var3);
    }

    public final void k(a aVar, jb1 jb1Var, pc0 pc0Var, Class cls) {
        r01 r01Var = new r01();
        jb1Var.h(25, 0);
        jb1Var.c(180, aVar.e, pc0Var.a + "_asm_list_item_deser__", j.b(vf1.class));
        jb1Var.g(199, r01Var);
        jb1Var.h(25, 0);
        jb1Var.h(25, 1);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "getConfig", "()" + j.b(wj1.class));
        jb1Var.l(wg2.g(j.b(cls)));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, j.g(wj1.class), "getDeserializer", "(Ljava/lang/reflect/Type;)" + j.b(vf1.class));
        jb1Var.c(Messages.OpType.remove_shutup_VALUE, aVar.e, pc0Var.a + "_asm_list_item_deser__", j.b(vf1.class));
        jb1Var.k(r01Var);
        jb1Var.h(25, 0);
        jb1Var.c(180, aVar.e, pc0Var.a + "_asm_list_item_deser__", j.b(vf1.class));
    }

    public final void l(a aVar, jb1 jb1Var, pc0 pc0Var) {
        r01 r01Var = new r01();
        jb1Var.h(25, 0);
        jb1Var.c(180, aVar.e, aVar.g(pc0Var), j.b(vf1.class));
        jb1Var.g(199, r01Var);
        jb1Var.h(25, 0);
        jb1Var.h(25, 1);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "getConfig", "()" + j.b(wj1.class));
        jb1Var.l(wg2.g(j.b(pc0Var.e)));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, j.g(wj1.class), "getDeserializer", "(Ljava/lang/reflect/Type;)" + j.b(vf1.class));
        jb1Var.c(Messages.OpType.remove_shutup_VALUE, aVar.e, aVar.g(pc0Var), j.b(vf1.class));
        jb1Var.k(r01Var);
        jb1Var.h(25, 0);
        jb1Var.c(180, aVar.e, aVar.g(pc0Var), j.b(vf1.class));
    }

    public final void m(ls lsVar, a aVar) {
        int length = aVar.f.length;
        for (int i = 0; i < length; i++) {
            new sc0(lsVar, 1, aVar.h(aVar.f[i]), "[C").c();
        }
        int length2 = aVar.f.length;
        for (int i2 = 0; i2 < length2; i2++) {
            pc0 pc0Var = aVar.f[i2];
            Class cls = pc0Var.e;
            if (!cls.isPrimitive()) {
                if (Collection.class.isAssignableFrom(cls)) {
                    new sc0(lsVar, 1, pc0Var.a + "_asm_list_item_deser__", j.b(vf1.class)).c();
                } else {
                    new sc0(lsVar, 1, aVar.g(pc0Var), j.b(vf1.class)).c();
                }
            }
        }
        kb1 kb1Var = new kb1(lsVar, 1, "<init>", "(" + j.b(wj1.class) + j.b(lv0.class) + ")V", null, null);
        kb1Var.h(25, 0);
        kb1Var.h(25, 1);
        kb1Var.h(25, 2);
        kb1Var.i(Messages.OpType.shutup_added_VALUE, j.g(kv0.class), "<init>", "(" + j.b(wj1.class) + j.b(lv0.class) + ")V");
        int length3 = aVar.f.length;
        for (int i3 = 0; i3 < length3; i3++) {
            pc0 pc0Var2 = aVar.f[i3];
            kb1Var.h(25, 0);
            kb1Var.l("\"" + pc0Var2.a + "\":");
            kb1Var.i(Messages.OpType.query_shutup_VALUE, "java/lang/String", "toCharArray", "()[C");
            kb1Var.c(Messages.OpType.remove_shutup_VALUE, aVar.e, aVar.h(pc0Var2), "[C");
        }
        kb1Var.e(Messages.OpType.check_result_VALUE);
        kb1Var.f(4, 4);
        kb1Var.j();
    }

    public final void n(jb1 jb1Var, a aVar, int i, r01 r01Var) {
        jb1Var.h(21, aVar.k("_asm_flag_" + (i / 32)));
        jb1Var.l(Integer.valueOf(1 << i));
        jb1Var.e(126);
        jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
    }

    public final void o(a aVar, jb1 jb1Var, pc0 pc0Var) {
        Class cls = pc0Var.e;
        Type type = pc0Var.f;
        if (cls == Boolean.TYPE) {
            jb1Var.h(25, aVar.k("instance"));
            jb1Var.h(21, aVar.m(pc0Var));
            s(aVar, jb1Var, pc0Var);
            return;
        }
        if (cls == Byte.TYPE || cls == Short.TYPE || cls == Integer.TYPE || cls == Character.TYPE) {
            jb1Var.h(25, aVar.k("instance"));
            jb1Var.h(21, aVar.m(pc0Var));
            s(aVar, jb1Var, pc0Var);
            return;
        }
        if (cls == Long.TYPE) {
            jb1Var.h(25, aVar.k("instance"));
            jb1Var.h(22, aVar.n(pc0Var, 2));
            if (pc0Var.b == null) {
                jb1Var.c(Messages.OpType.remove_shutup_VALUE, j.g(pc0Var.g), pc0Var.c.getName(), j.b(pc0Var.e));
                return;
            }
            jb1Var.i(Messages.OpType.query_shutup_VALUE, j.g(aVar.i()), pc0Var.b.getName(), j.c(pc0Var.b));
            if (pc0Var.b.getReturnType().equals(Void.TYPE)) {
                return;
            }
            jb1Var.e(87);
            return;
        }
        if (cls == Float.TYPE) {
            jb1Var.h(25, aVar.k("instance"));
            jb1Var.h(23, aVar.m(pc0Var));
            s(aVar, jb1Var, pc0Var);
            return;
        }
        if (cls == Double.TYPE) {
            jb1Var.h(25, aVar.k("instance"));
            jb1Var.h(24, aVar.n(pc0Var, 2));
            s(aVar, jb1Var, pc0Var);
            return;
        }
        if (cls == String.class) {
            jb1Var.h(25, aVar.k("instance"));
            jb1Var.h(25, aVar.m(pc0Var));
            s(aVar, jb1Var, pc0Var);
            return;
        }
        if (cls.isEnum()) {
            jb1Var.h(25, aVar.k("instance"));
            jb1Var.h(25, aVar.m(pc0Var));
            s(aVar, jb1Var, pc0Var);
        } else if (!Collection.class.isAssignableFrom(cls)) {
            jb1Var.h(25, aVar.k("instance"));
            jb1Var.h(25, aVar.m(pc0Var));
            s(aVar, jb1Var, pc0Var);
        } else {
            jb1Var.h(25, aVar.k("instance"));
            if (bh2.R(type) == String.class) {
                jb1Var.h(25, aVar.m(pc0Var));
                jb1Var.b(JfifUtil.MARKER_SOFn, j.g(cls));
            } else {
                jb1Var.h(25, aVar.m(pc0Var));
            }
            s(aVar, jb1Var, pc0Var);
        }
    }

    public final void p(jb1 jb1Var, Class cls, int i, boolean z) {
        if (cls.isAssignableFrom(ArrayList.class) && !z) {
            jb1Var.b(Messages.OpType.unshutuped_VALUE, "java/util/ArrayList");
            jb1Var.e(89);
            jb1Var.i(Messages.OpType.shutup_added_VALUE, "java/util/ArrayList", "<init>", "()V");
        } else if (cls.isAssignableFrom(LinkedList.class) && !z) {
            jb1Var.b(Messages.OpType.unshutuped_VALUE, j.g(LinkedList.class));
            jb1Var.e(89);
            jb1Var.i(Messages.OpType.shutup_added_VALUE, j.g(LinkedList.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(HashSet.class)) {
            jb1Var.b(Messages.OpType.unshutuped_VALUE, j.g(HashSet.class));
            jb1Var.e(89);
            jb1Var.i(Messages.OpType.shutup_added_VALUE, j.g(HashSet.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(TreeSet.class)) {
            jb1Var.b(Messages.OpType.unshutuped_VALUE, j.g(TreeSet.class));
            jb1Var.e(89);
            jb1Var.i(Messages.OpType.shutup_added_VALUE, j.g(TreeSet.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(LinkedHashSet.class)) {
            jb1Var.b(Messages.OpType.unshutuped_VALUE, j.g(LinkedHashSet.class));
            jb1Var.e(89);
            jb1Var.i(Messages.OpType.shutup_added_VALUE, j.g(LinkedHashSet.class), "<init>", "()V");
        } else if (z) {
            jb1Var.b(Messages.OpType.unshutuped_VALUE, j.g(HashSet.class));
            jb1Var.e(89);
            jb1Var.i(Messages.OpType.shutup_added_VALUE, j.g(HashSet.class), "<init>", "()V");
        } else {
            jb1Var.h(25, 0);
            jb1Var.l(Integer.valueOf(i));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, j.g(kv0.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, j.g(bh2.class), "createCollection", "(Ljava/lang/reflect/Type;)Ljava/util/Collection;");
        }
        jb1Var.b(JfifUtil.MARKER_SOFn, j.g(cls));
    }

    public final void q(a aVar, jb1 jb1Var, int i) {
        r01 r01Var = new r01();
        r01 r01Var2 = new r01();
        jb1Var.h(25, aVar.k("lexer"));
        String str = d;
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "getCurrent", "()C");
        if (i == 12) {
            jb1Var.h(16, 123);
        } else {
            if (i != 14) {
                throw new IllegalStateException();
            }
            jb1Var.h(16, 91);
        }
        jb1Var.g(160, r01Var);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "next", "()C");
        jb1Var.e(87);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.l(Integer.valueOf(i));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "setToken", "(I)V");
        jb1Var.g(167, r01Var2);
        jb1Var.k(r01Var);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.l(Integer.valueOf(i));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "nextToken", "(I)V");
        jb1Var.k(r01Var2);
    }

    public final void r(a aVar, jb1 jb1Var) {
        r01 r01Var = new r01();
        r01 r01Var2 = new r01();
        r01 r01Var3 = new r01();
        r01 r01Var4 = new r01();
        r01 r01Var5 = new r01();
        jb1Var.h(25, aVar.k("lexer"));
        String str = d;
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "getCurrent", "()C");
        jb1Var.e(89);
        jb1Var.h(54, aVar.k("ch"));
        jb1Var.h(16, 44);
        jb1Var.g(160, r01Var2);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "next", "()C");
        jb1Var.e(87);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.l(16);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "setToken", "(I)V");
        jb1Var.g(167, r01Var5);
        jb1Var.k(r01Var2);
        jb1Var.h(21, aVar.k("ch"));
        jb1Var.h(16, LCException.INVALID_EMAIL_ADDRESS);
        jb1Var.g(160, r01Var3);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "next", "()C");
        jb1Var.e(87);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.l(13);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "setToken", "(I)V");
        jb1Var.g(167, r01Var5);
        jb1Var.k(r01Var3);
        jb1Var.h(21, aVar.k("ch"));
        jb1Var.h(16, 93);
        jb1Var.g(160, r01Var4);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "next", "()C");
        jb1Var.e(87);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.l(15);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "setToken", "(I)V");
        jb1Var.g(167, r01Var5);
        jb1Var.k(r01Var4);
        jb1Var.h(21, aVar.k("ch"));
        jb1Var.h(16, 26);
        jb1Var.g(160, r01Var);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.l(20);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "setToken", "(I)V");
        jb1Var.g(167, r01Var5);
        jb1Var.k(r01Var);
        jb1Var.h(25, aVar.k("lexer"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "nextToken", "()V");
        jb1Var.k(r01Var5);
    }

    public final void s(a aVar, jb1 jb1Var, pc0 pc0Var) {
        Method method = pc0Var.b;
        if (method == null) {
            jb1Var.c(Messages.OpType.remove_shutup_VALUE, j.g(pc0Var.g), pc0Var.c.getName(), j.b(pc0Var.e));
            return;
        }
        jb1Var.i(method.getDeclaringClass().isInterface() ? Messages.OpType.shutup_result_VALUE : Messages.OpType.query_shutup_VALUE, j.g(pc0Var.g), method.getName(), j.c(method));
        if (pc0Var.b.getReturnType().equals(Void.TYPE)) {
            return;
        }
        jb1Var.e(87);
    }

    public final void t(a aVar, jb1 jb1Var) {
        jb1Var.h(25, 1);
        jb1Var.h(25, aVar.k("context"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "setContext", "(" + j.b(tj1.class) + ")V");
        r01 r01Var = new r01();
        jb1Var.h(25, aVar.k("childContext"));
        jb1Var.g(198, r01Var);
        jb1Var.h(25, aVar.k("childContext"));
        jb1Var.h(25, aVar.k("instance"));
        jb1Var.c(Messages.OpType.remove_shutup_VALUE, j.g(tj1.class), "object", "Ljava/lang/Object;");
        jb1Var.k(r01Var);
    }

    public final void u(jb1 jb1Var, a aVar, int i) {
        String str = "_asm_flag_" + (i / 32);
        jb1Var.h(21, aVar.k(str));
        jb1Var.l(Integer.valueOf(1 << i));
        jb1Var.e(128);
        jb1Var.h(54, aVar.k(str));
    }

    public vf1 v(wj1 wj1Var, lv0 lv0Var) {
        String str;
        Class cls = lv0Var.a;
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("not support type :" + cls.getName());
        }
        String str2 = "FastjsonASMDeserializer_" + this.b.incrementAndGet() + "_" + cls.getSimpleName();
        Package r1 = h.class.getPackage();
        if (r1 != null) {
            String name = r1.getName();
            String str3 = name.replace('.', '/') + "/" + str2;
            str = name + FileUtil.FILE_EXTENSION_SEPARATOR + str2;
            str2 = str3;
        } else {
            str = str2;
        }
        ls lsVar = new ls();
        lsVar.k(49, 33, str2, j.g(kv0.class), null);
        m(lsVar, new a(str2, wj1Var, lv0Var, 3));
        d(lsVar, new a(str2, wj1Var, lv0Var, 3));
        g(lsVar, new a(str2, wj1Var, lv0Var, 5));
        h(lsVar, new a(str2, wj1Var, lv0Var, 4));
        byte[] bArrJ = lsVar.j();
        return (vf1) this.a.a(str, bArrJ, 0, bArrJ.length).getConstructor(wj1.class, lv0.class).newInstance(wj1Var, lv0Var);
    }

    public final void w(a aVar, jb1 jb1Var) {
        jb1Var.h(25, 1);
        jb1Var.c(180, c, "lexer", j.b(qu0.class));
        jb1Var.b(JfifUtil.MARKER_SOFn, d);
        jb1Var.h(58, aVar.k("lexer"));
    }
}
