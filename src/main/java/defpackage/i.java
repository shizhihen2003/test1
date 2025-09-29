package defpackage;

import cn.leancloud.LCException;
import cn.leancloud.Messages;
import cn.leancloud.im.v2.Conversation;
import com.alibaba.idst.nui.FileUtil;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.imageutils.JfifUtil;
import com.hyphenate.chat.MessageEncoder;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import okhttp3.HttpUrl;

/* loaded from: classes.dex */
public class i {
    public static final String c = j.g(ev0.class);
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public final g a = new g();
    public final AtomicLong b = new AtomicLong();

    public static class a {
        public static int h = 6;
        public static int i = 7;
        public static int j = 8;
        public final pc0[] a;
        public final String b;
        public final y12 c;
        public final boolean d;
        public Map e = new HashMap();
        public int f = 9;
        public final boolean g;

        public a(pc0[] pc0VarArr, y12 y12Var, String str, boolean z, boolean z2) {
            this.a = pc0VarArr;
            this.b = str;
            this.c = y12Var;
            this.d = z;
            this.g = z2 || y12Var.a.isEnum();
        }

        public int f(String str) {
            int length = this.a.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (this.a[i2].a.equals(str)) {
                    return i2;
                }
            }
            return -1;
        }

        public int g(String str) {
            if (((Integer) this.e.get(str)) == null) {
                Map map = this.e;
                int i2 = this.f;
                this.f = i2 + 1;
                map.put(str, Integer.valueOf(i2));
            }
            return ((Integer) this.e.get(str)).intValue();
        }

        public int h(String str, int i2) {
            if (((Integer) this.e.get(str)) == null) {
                this.e.put(str, Integer.valueOf(this.f));
                this.f += i2;
            }
            return ((Integer) this.e.get(str)).intValue();
        }
    }

    static {
        String strG = j.g(zf1.class);
        d = strG;
        e = "L" + strG + ";";
        String strG2 = j.g(c22.class);
        f = strG2;
        g = "L" + strG2 + ";";
        h = j.g(mv0.class);
        i = "L" + j.g(mv0.class) + ";";
        j = j.b(x12.class);
        k = j.b(b22.class);
    }

    public final void A(Class cls, jb1 jb1Var, pc0[] pc0VarArr, a aVar) {
        String str;
        int i2;
        int i3;
        String str2;
        String str3;
        char c2;
        boolean z;
        i iVar;
        char c3;
        String str4;
        int i4;
        Class cls2;
        int i5;
        r01 r01Var;
        r01 r01Var2;
        r01 r01Var3;
        String str5;
        r01 r01Var4;
        int i6;
        int i7;
        String str6;
        int i8;
        r01 r01Var5;
        r01 r01Var6;
        char c4;
        i iVar2 = this;
        pc0[] pc0VarArr2 = pc0VarArr;
        r01 r01Var7 = new r01();
        jb1Var.h(25, 1);
        jb1Var.h(25, 0);
        String str7 = c;
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str7, "hasPropertyFilters", "(" + k + ")Z");
        jb1Var.g(154, r01Var7);
        jb1Var.h(25, 0);
        jb1Var.h(25, 1);
        jb1Var.h(25, 2);
        jb1Var.h(25, 3);
        jb1Var.h(25, 4);
        jb1Var.h(21, 5);
        String str8 = h;
        StringBuilder sb = new StringBuilder();
        String str9 = "(L";
        sb.append("(L");
        sb.append(str7);
        String str10 = ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V";
        sb.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        jb1Var.i(Messages.OpType.shutup_added_VALUE, str8, "writeNoneASM", sb.toString());
        jb1Var.e(Messages.OpType.check_result_VALUE);
        jb1Var.k(r01Var7);
        String str11 = "out";
        jb1Var.h(25, aVar.g("out"));
        jb1Var.h(16, 91);
        String str12 = f;
        String str13 = "(I)V";
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str12, "write", "(I)V");
        int length = pc0VarArr2.length;
        if (length == 0) {
            jb1Var.h(25, aVar.g("out"));
            jb1Var.h(16, 93);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str12, "write", "(I)V");
            return;
        }
        int i9 = 0;
        while (i9 < length) {
            int i10 = i9 == length + (-1) ? 93 : 44;
            pc0 pc0Var = pc0VarArr2[i9];
            Class cls3 = pc0Var.e;
            jb1Var.l(pc0Var.a);
            jb1Var.h(58, a.h);
            if (cls3 == Byte.TYPE || cls3 == Short.TYPE || cls3 == Integer.TYPE) {
                str = str11;
                i2 = length;
                i3 = i9;
                str2 = str9;
                str3 = str13;
                c2 = 25;
                z = false;
                jb1Var.h(25, aVar.g(str));
                jb1Var.e(89);
                iVar = this;
                iVar.i(jb1Var, aVar, pc0Var);
                String str14 = f;
                jb1Var.i(Messages.OpType.query_shutup_VALUE, str14, "writeInt", str3);
                c3 = 16;
                jb1Var.h(16, i10);
                jb1Var.i(Messages.OpType.query_shutup_VALUE, str14, "write", str3);
            } else {
                if (cls3 == Long.TYPE) {
                    jb1Var.h(25, aVar.g(str11));
                    jb1Var.e(89);
                    iVar2.i(jb1Var, aVar, pc0Var);
                    String str15 = f;
                    c4 = 182;
                    jb1Var.i(Messages.OpType.query_shutup_VALUE, str15, "writeLong", "(J)V");
                    jb1Var.h(16, i10);
                    jb1Var.i(Messages.OpType.query_shutup_VALUE, str15, "write", str13);
                } else if (cls3 == Float.TYPE) {
                    jb1Var.h(25, aVar.g(str11));
                    jb1Var.e(89);
                    iVar2.i(jb1Var, aVar, pc0Var);
                    jb1Var.e(4);
                    String str16 = f;
                    c4 = 182;
                    jb1Var.i(Messages.OpType.query_shutup_VALUE, str16, "writeFloat", "(FZ)V");
                    jb1Var.h(16, i10);
                    jb1Var.i(Messages.OpType.query_shutup_VALUE, str16, "write", str13);
                } else if (cls3 == Double.TYPE) {
                    jb1Var.h(25, aVar.g(str11));
                    jb1Var.e(89);
                    iVar2.i(jb1Var, aVar, pc0Var);
                    jb1Var.e(4);
                    String str17 = f;
                    c4 = 182;
                    jb1Var.i(Messages.OpType.query_shutup_VALUE, str17, "writeDouble", "(DZ)V");
                    jb1Var.h(16, i10);
                    jb1Var.i(Messages.OpType.query_shutup_VALUE, str17, "write", str13);
                } else {
                    if (cls3 == Boolean.TYPE) {
                        jb1Var.h(25, aVar.g(str11));
                        jb1Var.e(89);
                        iVar2.i(jb1Var, aVar, pc0Var);
                        String str18 = f;
                        jb1Var.i(Messages.OpType.query_shutup_VALUE, str18, "write", "(Z)V");
                        jb1Var.h(16, i10);
                        jb1Var.i(Messages.OpType.query_shutup_VALUE, str18, "write", str13);
                    } else if (cls3 == Character.TYPE) {
                        jb1Var.h(25, aVar.g(str11));
                        iVar2.i(jb1Var, aVar, pc0Var);
                        jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Character", "toString", "(C)Ljava/lang/String;");
                        jb1Var.h(16, i10);
                        jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "writeString", "(Ljava/lang/String;C)V");
                        i2 = length;
                        i3 = i9;
                        str2 = str9;
                        str3 = str13;
                        z = false;
                        c3 = 16;
                        iVar = iVar2;
                        str = str11;
                        c2 = 25;
                    } else if (cls3 == String.class) {
                        jb1Var.h(25, aVar.g(str11));
                        iVar2.i(jb1Var, aVar, pc0Var);
                        jb1Var.h(16, i10);
                        jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "writeString", "(Ljava/lang/String;C)V");
                        i2 = length;
                        i3 = i9;
                        str2 = str9;
                        str3 = str13;
                        z = false;
                        c3 = 16;
                        iVar = iVar2;
                        str = str11;
                        c2 = 25;
                    } else if (cls3.isEnum()) {
                        jb1Var.h(25, aVar.g(str11));
                        jb1Var.e(89);
                        iVar2.i(jb1Var, aVar, pc0Var);
                        String str19 = f;
                        jb1Var.i(Messages.OpType.query_shutup_VALUE, str19, "writeEnum", "(Ljava/lang/Enum;)V");
                        jb1Var.h(16, i10);
                        jb1Var.i(Messages.OpType.query_shutup_VALUE, str19, "write", str13);
                    } else if (List.class.isAssignableFrom(cls3)) {
                        Type type = pc0Var.f;
                        Type type2 = type instanceof Class ? Object.class : ((ParameterizedType) type).getActualTypeArguments()[0];
                        if (!(type2 instanceof Class) || (cls2 = (Class) type2) == Object.class) {
                            cls2 = null;
                        }
                        iVar2.i(jb1Var, aVar, pc0Var);
                        i2 = length;
                        jb1Var.b(JfifUtil.MARKER_SOFn, "java/util/List");
                        i3 = i9;
                        jb1Var.h(58, aVar.g("list"));
                        if (cls2 == String.class && aVar.d) {
                            jb1Var.h(25, aVar.g(str11));
                            jb1Var.h(25, aVar.g("list"));
                            jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "write", "(Ljava/util/List;)V");
                            str = str11;
                            i8 = 182;
                            i5 = i10;
                            str2 = str9;
                            str6 = str13;
                            i6 = 25;
                            i7 = 16;
                        } else {
                            r01 r01Var8 = new r01();
                            r01 r01Var9 = new r01();
                            i5 = i10;
                            jb1Var.h(25, aVar.g("list"));
                            jb1Var.g(199, r01Var9);
                            jb1Var.h(25, aVar.g(str11));
                            String str20 = f;
                            Type type3 = type2;
                            String str21 = str10;
                            jb1Var.i(Messages.OpType.query_shutup_VALUE, str20, "writeNull", "()V");
                            jb1Var.g(167, r01Var8);
                            jb1Var.k(r01Var9);
                            jb1Var.h(25, aVar.g("list"));
                            jb1Var.i(Messages.OpType.shutup_result_VALUE, "java/util/List", MessageEncoder.ATTR_SIZE, "()I");
                            jb1Var.h(54, aVar.g(MessageEncoder.ATTR_SIZE));
                            jb1Var.h(25, aVar.g(str11));
                            jb1Var.h(16, 91);
                            jb1Var.i(Messages.OpType.query_shutup_VALUE, str20, "write", str13);
                            r01 r01Var10 = new r01();
                            r01 r01Var11 = new r01();
                            r01 r01Var12 = new r01();
                            jb1Var.e(3);
                            String str22 = str9;
                            jb1Var.h(54, aVar.g(ContextChain.TAG_INFRA));
                            jb1Var.k(r01Var10);
                            jb1Var.h(21, aVar.g(ContextChain.TAG_INFRA));
                            jb1Var.h(21, aVar.g(MessageEncoder.ATTR_SIZE));
                            jb1Var.g(162, r01Var12);
                            jb1Var.h(21, aVar.g(ContextChain.TAG_INFRA));
                            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var11);
                            jb1Var.h(25, aVar.g(str11));
                            jb1Var.h(16, 44);
                            jb1Var.i(Messages.OpType.query_shutup_VALUE, str20, "write", str13);
                            jb1Var.k(r01Var11);
                            jb1Var.h(25, aVar.g("list"));
                            jb1Var.h(21, aVar.g(ContextChain.TAG_INFRA));
                            jb1Var.i(Messages.OpType.shutup_result_VALUE, "java/util/List", "get", "(I)Ljava/lang/Object;");
                            jb1Var.h(58, aVar.g("list_item"));
                            r01 r01Var13 = new r01();
                            r01 r01Var14 = new r01();
                            String str23 = str13;
                            jb1Var.h(25, aVar.g("list_item"));
                            jb1Var.g(199, r01Var14);
                            jb1Var.h(25, aVar.g(str11));
                            String str24 = str11;
                            jb1Var.i(Messages.OpType.query_shutup_VALUE, str20, "writeNull", "()V");
                            jb1Var.g(167, r01Var13);
                            jb1Var.k(r01Var14);
                            r01 r01Var15 = new r01();
                            r01 r01Var16 = new r01();
                            if (cls2 == null || !Modifier.isPublic(cls2.getModifiers())) {
                                r01Var = r01Var10;
                                r01Var2 = r01Var13;
                                r01Var3 = r01Var12;
                                str5 = str20;
                                str10 = str21;
                                str2 = str22;
                                r01Var4 = r01Var16;
                            } else {
                                jb1Var.h(25, aVar.g("list_item"));
                                str5 = str20;
                                r01Var3 = r01Var12;
                                jb1Var.i(Messages.OpType.query_shutup_VALUE, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                                jb1Var.l(wg2.g(j.b(cls2)));
                                jb1Var.g(166, r01Var16);
                                iVar2.k(aVar, jb1Var, pc0Var, cls2);
                                jb1Var.h(58, aVar.g("list_item_desc"));
                                r01 r01Var17 = new r01();
                                r01 r01Var18 = new r01();
                                if (aVar.d) {
                                    jb1Var.h(25, aVar.g("list_item_desc"));
                                    String str25 = h;
                                    jb1Var.b(193, str25);
                                    jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var17);
                                    r01Var = r01Var10;
                                    jb1Var.h(25, aVar.g("list_item_desc"));
                                    jb1Var.b(JfifUtil.MARKER_SOFn, str25);
                                    jb1Var.h(25, 1);
                                    jb1Var.h(25, aVar.g("list_item"));
                                    if (aVar.g) {
                                        jb1Var.e(1);
                                        r01Var2 = r01Var13;
                                        r01Var5 = r01Var16;
                                    } else {
                                        jb1Var.h(21, aVar.g(ContextChain.TAG_INFRA));
                                        r01Var2 = r01Var13;
                                        r01Var5 = r01Var16;
                                        jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                    }
                                    jb1Var.l(wg2.g(j.b(cls2)));
                                    jb1Var.l(Integer.valueOf(pc0Var.j));
                                    StringBuilder sb2 = new StringBuilder();
                                    str2 = str22;
                                    sb2.append(str2);
                                    sb2.append(c);
                                    str10 = str21;
                                    sb2.append(str10);
                                    r01Var6 = r01Var15;
                                    jb1Var.i(Messages.OpType.query_shutup_VALUE, str25, "writeAsArrayNonContext", sb2.toString());
                                    jb1Var.g(167, r01Var18);
                                    jb1Var.k(r01Var17);
                                } else {
                                    r01Var = r01Var10;
                                    r01Var2 = r01Var13;
                                    r01Var5 = r01Var16;
                                    str10 = str21;
                                    str2 = str22;
                                    r01Var6 = r01Var15;
                                }
                                jb1Var.h(25, aVar.g("list_item_desc"));
                                jb1Var.h(25, 1);
                                jb1Var.h(25, aVar.g("list_item"));
                                if (aVar.g) {
                                    jb1Var.e(1);
                                } else {
                                    jb1Var.h(21, aVar.g(ContextChain.TAG_INFRA));
                                    jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                }
                                jb1Var.l(wg2.g(j.b(cls2)));
                                jb1Var.l(Integer.valueOf(pc0Var.j));
                                jb1Var.i(Messages.OpType.shutup_result_VALUE, d, "write", str2 + c + str10);
                                jb1Var.k(r01Var18);
                                r01Var15 = r01Var6;
                                jb1Var.g(167, r01Var15);
                                r01Var4 = r01Var5;
                            }
                            jb1Var.k(r01Var4);
                            jb1Var.h(25, 1);
                            jb1Var.h(25, aVar.g("list_item"));
                            if (aVar.g) {
                                jb1Var.e(1);
                            } else {
                                jb1Var.h(21, aVar.g(ContextChain.TAG_INFRA));
                                jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                            }
                            if (cls2 == null || !Modifier.isPublic(cls2.getModifiers())) {
                                jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                            } else {
                                jb1Var.l(wg2.g(j.b((Class) type3)));
                                jb1Var.l(Integer.valueOf(pc0Var.j));
                                jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                            }
                            jb1Var.k(r01Var15);
                            jb1Var.k(r01Var2);
                            jb1Var.a(aVar.g(ContextChain.TAG_INFRA), 1);
                            jb1Var.g(167, r01Var);
                            jb1Var.k(r01Var3);
                            str = str24;
                            i6 = 25;
                            jb1Var.h(25, aVar.g(str));
                            i7 = 16;
                            jb1Var.h(16, 93);
                            str6 = str23;
                            i8 = Messages.OpType.query_shutup_VALUE;
                            jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "write", str6);
                            jb1Var.k(r01Var8);
                        }
                        jb1Var.h(i6, aVar.g(str));
                        jb1Var.h(i7, i5);
                        jb1Var.i(i8, f, "write", str6);
                        iVar = this;
                        str3 = str6;
                        c2 = 25;
                        z = false;
                        c3 = 16;
                    } else {
                        String str26 = str11;
                        i2 = length;
                        i3 = i9;
                        str2 = str9;
                        String str27 = str13;
                        r01 r01Var19 = new r01();
                        r01 r01Var20 = new r01();
                        i(jb1Var, aVar, pc0Var);
                        jb1Var.e(89);
                        jb1Var.h(58, aVar.g("field_" + pc0Var.e.getName()));
                        jb1Var.g(199, r01Var20);
                        jb1Var.h(25, aVar.g(str26));
                        String str28 = f;
                        int i11 = i10;
                        jb1Var.i(Messages.OpType.query_shutup_VALUE, str28, "writeNull", "()V");
                        jb1Var.g(167, r01Var19);
                        jb1Var.k(r01Var20);
                        r01 r01Var21 = new r01();
                        r01 r01Var22 = new r01();
                        jb1Var.h(25, aVar.g("field_" + pc0Var.e.getName()));
                        jb1Var.i(Messages.OpType.query_shutup_VALUE, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                        jb1Var.l(wg2.g(j.b(cls3)));
                        jb1Var.g(166, r01Var22);
                        j(aVar, jb1Var, pc0Var);
                        jb1Var.h(58, aVar.g("fied_ser"));
                        r01 r01Var23 = new r01();
                        r01 r01Var24 = new r01();
                        if (aVar.d && Modifier.isPublic(cls3.getModifiers())) {
                            jb1Var.h(25, aVar.g("fied_ser"));
                            String str29 = h;
                            jb1Var.b(193, str29);
                            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var23);
                            jb1Var.h(25, aVar.g("fied_ser"));
                            jb1Var.b(JfifUtil.MARKER_SOFn, str29);
                            jb1Var.h(25, 1);
                            jb1Var.h(25, aVar.g("field_" + pc0Var.e.getName()));
                            jb1Var.h(25, a.h);
                            jb1Var.l(wg2.g(j.b(cls3)));
                            jb1Var.l(Integer.valueOf(pc0Var.j));
                            str4 = "writeWithFieldName";
                            jb1Var.i(Messages.OpType.query_shutup_VALUE, str29, "writeAsArrayNonContext", str2 + c + str10);
                            jb1Var.g(167, r01Var24);
                            jb1Var.k(r01Var23);
                        } else {
                            str4 = "writeWithFieldName";
                        }
                        jb1Var.h(25, aVar.g("fied_ser"));
                        jb1Var.h(25, 1);
                        jb1Var.h(25, aVar.g("field_" + pc0Var.e.getName()));
                        jb1Var.h(25, a.h);
                        jb1Var.l(wg2.g(j.b(cls3)));
                        jb1Var.l(Integer.valueOf(pc0Var.j));
                        String str30 = d;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(str2);
                        String str31 = c;
                        sb3.append(str31);
                        sb3.append(str10);
                        jb1Var.i(Messages.OpType.shutup_result_VALUE, str30, "write", sb3.toString());
                        jb1Var.k(r01Var24);
                        jb1Var.g(167, r01Var21);
                        jb1Var.k(r01Var22);
                        String strJ = pc0Var.j();
                        jb1Var.h(25, 1);
                        jb1Var.h(25, aVar.g("field_" + pc0Var.e.getName()));
                        if (strJ != null) {
                            jb1Var.l(strJ);
                            i4 = Messages.OpType.query_shutup_VALUE;
                            jb1Var.i(Messages.OpType.query_shutup_VALUE, str31, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
                        } else {
                            i4 = Messages.OpType.query_shutup_VALUE;
                            jb1Var.h(25, a.h);
                            Type type4 = pc0Var.f;
                            if ((type4 instanceof Class) && ((Class) type4).isPrimitive()) {
                                jb1Var.i(Messages.OpType.query_shutup_VALUE, str31, str4, "(Ljava/lang/Object;Ljava/lang/Object;)V");
                            } else {
                                z = false;
                                jb1Var.h(25, 0);
                                jb1Var.c(180, aVar.b, pc0Var.a + "_asm_fieldType", "Ljava/lang/reflect/Type;");
                                jb1Var.l(Integer.valueOf(pc0Var.j));
                                i4 = Messages.OpType.query_shutup_VALUE;
                                jb1Var.i(Messages.OpType.query_shutup_VALUE, str31, str4, "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                jb1Var.k(r01Var21);
                                jb1Var.k(r01Var19);
                                str = str26;
                                c2 = 25;
                                jb1Var.h(25, aVar.g(str));
                                jb1Var.h(16, i11);
                                str3 = str27;
                                jb1Var.i(i4, str28, "write", str3);
                                iVar = this;
                                c3 = 16;
                            }
                        }
                        z = false;
                        jb1Var.k(r01Var21);
                        jb1Var.k(r01Var19);
                        str = str26;
                        c2 = 25;
                        jb1Var.h(25, aVar.g(str));
                        jb1Var.h(16, i11);
                        str3 = str27;
                        jb1Var.i(i4, str28, "write", str3);
                        iVar = this;
                        c3 = 16;
                    }
                    iVar = iVar2;
                    str = str11;
                    i2 = length;
                    i3 = i9;
                    str2 = str9;
                    str3 = str13;
                    c2 = 25;
                    z = false;
                    c3 = 16;
                }
                i2 = length;
                i3 = i9;
                str2 = str9;
                str3 = str13;
                z = false;
                c3 = 16;
                iVar = iVar2;
                str = str11;
                c2 = 25;
            }
            str13 = str3;
            i9 = i3 + 1;
            pc0VarArr2 = pc0VarArr;
            length = i2;
            str11 = str;
            iVar2 = iVar;
            str9 = str2;
        }
    }

    public final void B(Class cls, jb1 jb1Var, pc0[] pc0VarArr, a aVar) {
        r01 r01Var;
        String str;
        int i2;
        int i3;
        String str2;
        Class cls2;
        pc0[] pc0VarArr2 = pc0VarArr;
        r01 r01Var2 = new r01();
        int length = pc0VarArr2.length;
        String str3 = "out";
        if (aVar.d) {
            r01Var = r01Var2;
        } else {
            r01 r01Var3 = new r01();
            r01 r01Var4 = new r01();
            r01Var = r01Var2;
            jb1Var.h(25, aVar.g("out"));
            jb1Var.l(Integer.valueOf(d22.PrettyFormat.a));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "isEnabled", "(I)Z");
            jb1Var.g(154, r01Var4);
            int length2 = pc0VarArr2.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length2) {
                    jb1Var.g(167, r01Var3);
                    break;
                }
                int i5 = length2;
                if (pc0VarArr2[i4].b != null) {
                    jb1Var.h(25, aVar.g("out"));
                    jb1Var.l(Integer.valueOf(d22.IgnoreErrorGetter.a));
                    jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "isEnabled", "(I)Z");
                    jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var3);
                    break;
                }
                i4++;
                length2 = i5;
            }
            jb1Var.k(r01Var4);
            jb1Var.h(25, 0);
            jb1Var.h(25, 1);
            jb1Var.h(25, 2);
            jb1Var.h(25, 3);
            jb1Var.h(25, 4);
            jb1Var.h(21, 5);
            jb1Var.i(Messages.OpType.shutup_added_VALUE, h, "write", "(L" + c + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            jb1Var.e(Messages.OpType.check_result_VALUE);
            jb1Var.k(r01Var3);
        }
        if (!aVar.g) {
            r01 r01Var5 = new r01();
            jb1Var.h(25, 0);
            jb1Var.h(25, 1);
            jb1Var.h(25, 2);
            jb1Var.h(21, 5);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, h, "writeReference", "(L" + c + ";Ljava/lang/Object;I)Z");
            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var5);
            jb1Var.e(Messages.OpType.check_result_VALUE);
            jb1Var.k(r01Var5);
        }
        String str4 = aVar.d ? aVar.g ? "writeAsArrayNonContext" : "writeAsArray" : "writeAsArrayNormal";
        int i6 = aVar.c.g;
        d22 d22Var = d22.BeanToArray;
        if ((i6 & d22Var.a) == 0) {
            r01 r01Var6 = new r01();
            jb1Var.h(25, aVar.g("out"));
            jb1Var.l(Integer.valueOf(d22Var.a));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "isEnabled", "(I)Z");
            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var6);
            jb1Var.h(25, 0);
            jb1Var.h(25, 1);
            jb1Var.h(25, 2);
            jb1Var.h(25, 3);
            jb1Var.h(25, 4);
            jb1Var.h(21, 5);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, aVar.b, str4, "(L" + c + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            jb1Var.e(Messages.OpType.check_result_VALUE);
            jb1Var.k(r01Var6);
        } else {
            jb1Var.h(25, 0);
            jb1Var.h(25, 1);
            jb1Var.h(25, 2);
            jb1Var.h(25, 3);
            jb1Var.h(25, 4);
            jb1Var.h(21, 5);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, aVar.b, str4, "(L" + c + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            jb1Var.e(Messages.OpType.check_result_VALUE);
        }
        if (!aVar.g) {
            jb1Var.h(25, 1);
            String str5 = c;
            StringBuilder sb = new StringBuilder();
            sb.append("()");
            String str6 = j;
            sb.append(str6);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "getContext", sb.toString());
            jb1Var.h(58, aVar.g("parent"));
            jb1Var.h(25, 1);
            jb1Var.h(25, aVar.g("parent"));
            jb1Var.h(25, 2);
            jb1Var.h(25, 3);
            jb1Var.l(Integer.valueOf(aVar.c.g));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "setContext", "(" + str6 + "Ljava/lang/Object;Ljava/lang/Object;I)V");
        }
        boolean z = (aVar.c.g & d22.WriteClassName.a) != 0;
        if (z || !aVar.d) {
            r01 r01Var7 = new r01();
            r01 r01Var8 = new r01();
            r01 r01Var9 = new r01();
            if (z) {
                str = "parent";
                i2 = Messages.OpType.query_shutup_VALUE;
            } else {
                jb1Var.h(25, 1);
                jb1Var.h(25, 4);
                jb1Var.h(25, 2);
                String str7 = c;
                str = "parent";
                i2 = Messages.OpType.query_shutup_VALUE;
                jb1Var.i(Messages.OpType.query_shutup_VALUE, str7, "isWriteClassName", "(Ljava/lang/reflect/Type;Ljava/lang/Object;)Z");
                jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var8);
            }
            jb1Var.h(25, 4);
            jb1Var.h(25, 2);
            jb1Var.i(i2, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
            jb1Var.g(165, r01Var8);
            jb1Var.k(r01Var9);
            jb1Var.h(25, aVar.g("out"));
            jb1Var.h(16, 123);
            jb1Var.i(i2, f, "write", "(I)V");
            jb1Var.h(25, 0);
            jb1Var.h(25, 1);
            if (aVar.c.c != null) {
                jb1Var.l(aVar.c.c);
            } else {
                jb1Var.e(1);
            }
            jb1Var.h(25, 2);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, h, "writeClassName", "(L" + c + ";Ljava/lang/String;Ljava/lang/Object;)V");
            jb1Var.h(16, 44);
            jb1Var.g(167, r01Var7);
            jb1Var.k(r01Var8);
            jb1Var.h(16, 123);
            jb1Var.k(r01Var7);
        } else {
            jb1Var.h(16, 123);
            str = "parent";
        }
        jb1Var.h(54, aVar.g("seperator"));
        if (!aVar.d) {
            c(jb1Var, aVar);
        }
        if (aVar.d) {
            i3 = 0;
        } else {
            jb1Var.h(25, aVar.g("out"));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "isNotWriteDefaultValue", "()Z");
            jb1Var.h(54, aVar.g("notWriteDefaultValue"));
            jb1Var.h(25, 1);
            jb1Var.h(25, 0);
            String str8 = c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("(");
            String str9 = k;
            sb2.append(str9);
            sb2.append(")Z");
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str8, "checkValue", sb2.toString());
            jb1Var.h(54, aVar.g("checkValue"));
            jb1Var.h(25, 1);
            i3 = 0;
            jb1Var.h(25, 0);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str8, "hasNameFilters", "(" + str9 + ")Z");
            jb1Var.h(54, aVar.g("hasNameFilters"));
        }
        while (i3 < length) {
            pc0 pc0Var = pc0VarArr2[i3];
            Class cls3 = pc0Var.e;
            jb1Var.l(pc0Var.a);
            jb1Var.h(58, a.h);
            if (cls3 == Byte.TYPE || cls3 == Short.TYPE || cls3 == Integer.TYPE) {
                str2 = str3;
                m(cls, jb1Var, pc0Var, aVar, aVar.g(cls3.getName()), 'I');
            } else {
                if (cls3 == Long.TYPE) {
                    cls2 = cls;
                    p(cls2, jb1Var, pc0Var, aVar);
                } else {
                    cls2 = cls;
                    if (cls3 == Float.TYPE) {
                        h(cls2, jb1Var, pc0Var, aVar);
                    } else if (cls3 == Double.TYPE) {
                        e(cls2, jb1Var, pc0Var, aVar);
                    } else if (cls3 == Boolean.TYPE) {
                        str2 = str3;
                        m(cls, jb1Var, pc0Var, aVar, aVar.g("boolean"), 'Z');
                    } else {
                        str2 = str3;
                        if (cls3 == Character.TYPE) {
                            m(cls, jb1Var, pc0Var, aVar, aVar.g("char"), 'C');
                        } else if (cls3 == String.class) {
                            w(cls2, jb1Var, pc0Var, aVar);
                        } else if (cls3 == BigDecimal.class) {
                            d(cls2, jb1Var, pc0Var, aVar);
                        } else if (List.class.isAssignableFrom(cls3)) {
                            o(cls2, jb1Var, pc0Var, aVar);
                        } else if (cls3.isEnum()) {
                            f(cls2, jb1Var, pc0Var, aVar);
                        } else {
                            s(cls2, jb1Var, pc0Var, aVar);
                        }
                    }
                }
                str2 = str3;
            }
            i3++;
            pc0VarArr2 = pc0VarArr;
            str3 = str2;
        }
        String str10 = str3;
        if (!aVar.d) {
            a(jb1Var, aVar);
        }
        r01 r01Var10 = new r01();
        r01 r01Var11 = new r01();
        jb1Var.h(21, aVar.g("seperator"));
        jb1Var.d(16, 123);
        jb1Var.g(160, r01Var10);
        jb1Var.h(25, aVar.g(str10));
        jb1Var.h(16, 123);
        String str11 = f;
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str11, "write", "(I)V");
        jb1Var.k(r01Var10);
        jb1Var.h(25, aVar.g(str10));
        jb1Var.h(16, LCException.INVALID_EMAIL_ADDRESS);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str11, "write", "(I)V");
        jb1Var.k(r01Var11);
        jb1Var.k(r01Var);
        if (aVar.g) {
            return;
        }
        jb1Var.h(25, 1);
        jb1Var.h(25, aVar.g(str));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "setContext", "(" + j + ")V");
    }

    public final void a(jb1 jb1Var, a aVar) {
        jb1Var.h(25, 0);
        jb1Var.h(25, 1);
        jb1Var.h(25, 2);
        jb1Var.h(21, aVar.g("seperator"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, h, "writeAfter", "(L" + c + ";Ljava/lang/Object;C)C");
        jb1Var.h(54, aVar.g("seperator"));
    }

    public final void b(jb1 jb1Var, pc0 pc0Var, a aVar) {
        Class cls = pc0Var.e;
        jb1Var.h(25, 0);
        jb1Var.h(25, 1);
        jb1Var.h(25, 2);
        jb1Var.h(25, a.h);
        if (cls == Byte.TYPE) {
            jb1Var.h(21, aVar.g("byte"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
        } else if (cls == Short.TYPE) {
            jb1Var.h(21, aVar.g("short"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
        } else if (cls == Integer.TYPE) {
            jb1Var.h(21, aVar.g("int"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        } else if (cls == Character.TYPE) {
            jb1Var.h(21, aVar.g("char"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
        } else if (cls == Long.TYPE) {
            jb1Var.h(22, aVar.h("long", 2));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
        } else if (cls == Float.TYPE) {
            jb1Var.h(23, aVar.g("float"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
        } else if (cls == Double.TYPE) {
            jb1Var.h(24, aVar.h("double", 2));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
        } else if (cls == Boolean.TYPE) {
            jb1Var.h(21, aVar.g("boolean"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
        } else if (cls == BigDecimal.class) {
            jb1Var.h(25, aVar.g("decimal"));
        } else if (cls == String.class) {
            jb1Var.h(25, aVar.g("string"));
        } else if (cls.isEnum()) {
            jb1Var.h(25, aVar.g("enum"));
        } else if (List.class.isAssignableFrom(cls)) {
            jb1Var.h(25, aVar.g("list"));
        } else {
            jb1Var.h(25, aVar.g("object"));
        }
        jb1Var.i(Messages.OpType.query_shutup_VALUE, h, "apply", "(L" + c + ";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Z");
    }

    public final void c(jb1 jb1Var, a aVar) {
        jb1Var.h(25, 0);
        jb1Var.h(25, 1);
        jb1Var.h(25, 2);
        jb1Var.h(21, aVar.g("seperator"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, h, "writeBefore", "(L" + c + ";Ljava/lang/Object;C)C");
        jb1Var.h(54, aVar.g("seperator"));
    }

    public final void d(Class cls, jb1 jb1Var, pc0 pc0Var, a aVar) {
        r01 r01Var = new r01();
        q(jb1Var, pc0Var, aVar, r01Var);
        i(jb1Var, aVar, pc0Var);
        jb1Var.h(58, aVar.g("decimal"));
        g(jb1Var, pc0Var, aVar, r01Var);
        r01 r01Var2 = new r01();
        r01 r01Var3 = new r01();
        r01 r01Var4 = new r01();
        jb1Var.k(r01Var2);
        jb1Var.h(25, aVar.g("decimal"));
        jb1Var.g(199, r01Var3);
        l(jb1Var, pc0Var, aVar);
        jb1Var.g(167, r01Var4);
        jb1Var.k(r01Var3);
        jb1Var.h(25, aVar.g("out"));
        jb1Var.h(21, aVar.g("seperator"));
        jb1Var.h(25, a.h);
        jb1Var.h(25, aVar.g("decimal"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "writeFieldValue", "(CLjava/lang/String;Ljava/math/BigDecimal;)V");
        v(jb1Var, aVar);
        jb1Var.g(167, r01Var4);
        jb1Var.k(r01Var4);
        jb1Var.k(r01Var);
    }

    public final void e(Class cls, jb1 jb1Var, pc0 pc0Var, a aVar) {
        r01 r01Var = new r01();
        q(jb1Var, pc0Var, aVar, r01Var);
        i(jb1Var, aVar, pc0Var);
        jb1Var.h(57, aVar.h("double", 2));
        g(jb1Var, pc0Var, aVar, r01Var);
        jb1Var.h(25, aVar.g("out"));
        jb1Var.h(21, aVar.g("seperator"));
        jb1Var.h(25, a.h);
        jb1Var.h(24, aVar.h("double", 2));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "writeFieldValue", "(CLjava/lang/String;D)V");
        v(jb1Var, aVar);
        jb1Var.k(r01Var);
    }

    public final void f(Class cls, jb1 jb1Var, pc0 pc0Var, a aVar) {
        r01 r01Var = new r01();
        r01 r01Var2 = new r01();
        r01 r01Var3 = new r01();
        q(jb1Var, pc0Var, aVar, r01Var3);
        i(jb1Var, aVar, pc0Var);
        jb1Var.b(JfifUtil.MARKER_SOFn, "java/lang/Enum");
        jb1Var.h(58, aVar.g("enum"));
        g(jb1Var, pc0Var, aVar, r01Var3);
        jb1Var.h(25, aVar.g("enum"));
        jb1Var.g(199, r01Var);
        l(jb1Var, pc0Var, aVar);
        jb1Var.g(167, r01Var2);
        jb1Var.k(r01Var);
        if (aVar.d) {
            jb1Var.h(25, aVar.g("out"));
            jb1Var.h(21, aVar.g("seperator"));
            jb1Var.h(25, a.h);
            jb1Var.h(25, aVar.g("enum"));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, "java/lang/Enum", Conversation.NAME, "()Ljava/lang/String;");
            jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "writeFieldValueStringWithDoubleQuote", "(CLjava/lang/String;Ljava/lang/String;)V");
        } else {
            jb1Var.h(25, aVar.g("out"));
            jb1Var.h(21, aVar.g("seperator"));
            String str = f;
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "write", "(I)V");
            jb1Var.h(25, aVar.g("out"));
            jb1Var.h(25, a.h);
            jb1Var.e(3);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "writeFieldName", "(Ljava/lang/String;Z)V");
            jb1Var.h(25, 1);
            jb1Var.h(25, aVar.g("enum"));
            jb1Var.h(25, a.h);
            jb1Var.l(wg2.g(j.b(pc0Var.e)));
            jb1Var.l(Integer.valueOf(pc0Var.j));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        }
        v(jb1Var, aVar);
        jb1Var.k(r01Var2);
        jb1Var.k(r01Var3);
    }

    public final void g(jb1 jb1Var, pc0 pc0Var, a aVar, r01 r01Var) {
        if (pc0Var.s) {
            jb1Var.h(25, aVar.g("out"));
            jb1Var.l(Integer.valueOf(d22.SkipTransientField.a));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "isEnabled", "(I)Z");
            jb1Var.g(154, r01Var);
        }
        r(jb1Var, pc0Var, aVar, r01Var);
        if (aVar.d) {
            return;
        }
        b(jb1Var, pc0Var, aVar);
        jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
        t(jb1Var, pc0Var, aVar);
        u(jb1Var, pc0Var, aVar, r01Var);
    }

    public final void h(Class cls, jb1 jb1Var, pc0 pc0Var, a aVar) {
        r01 r01Var = new r01();
        q(jb1Var, pc0Var, aVar, r01Var);
        i(jb1Var, aVar, pc0Var);
        jb1Var.h(56, aVar.g("float"));
        g(jb1Var, pc0Var, aVar, r01Var);
        jb1Var.h(25, aVar.g("out"));
        jb1Var.h(21, aVar.g("seperator"));
        jb1Var.h(25, a.h);
        jb1Var.h(23, aVar.g("float"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "writeFieldValue", "(CLjava/lang/String;F)V");
        v(jb1Var, aVar);
        jb1Var.k(r01Var);
    }

    public final void i(jb1 jb1Var, a aVar, pc0 pc0Var) {
        Method method = pc0Var.b;
        if (method != null) {
            jb1Var.h(25, aVar.g("entity"));
            Class<?> declaringClass = method.getDeclaringClass();
            jb1Var.i(declaringClass.isInterface() ? Messages.OpType.shutup_result_VALUE : Messages.OpType.query_shutup_VALUE, j.g(declaringClass), method.getName(), j.c(method));
            if (method.getReturnType().equals(pc0Var.e)) {
                return;
            }
            jb1Var.b(JfifUtil.MARKER_SOFn, j.g(pc0Var.e));
            return;
        }
        jb1Var.h(25, aVar.g("entity"));
        Field field = pc0Var.c;
        jb1Var.c(180, j.g(pc0Var.g), field.getName(), j.b(field.getType()));
        if (field.getType().equals(pc0Var.e)) {
            return;
        }
        jb1Var.b(JfifUtil.MARKER_SOFn, j.g(pc0Var.e));
    }

    public final void j(a aVar, jb1 jb1Var, pc0 pc0Var) {
        r01 r01Var = new r01();
        jb1Var.h(25, 0);
        String str = aVar.b;
        String str2 = pc0Var.a + "_asm_ser_";
        String str3 = e;
        jb1Var.c(180, str, str2, str3);
        jb1Var.g(199, r01Var);
        jb1Var.h(25, 0);
        jb1Var.h(25, 1);
        jb1Var.l(wg2.g(j.b(pc0Var.e)));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "getObjectWriter", "(Ljava/lang/Class;)" + str3);
        jb1Var.c(Messages.OpType.remove_shutup_VALUE, aVar.b, pc0Var.a + "_asm_ser_", str3);
        jb1Var.k(r01Var);
        jb1Var.h(25, 0);
        jb1Var.c(180, aVar.b, pc0Var.a + "_asm_ser_", str3);
    }

    public final void k(a aVar, jb1 jb1Var, pc0 pc0Var, Class cls) {
        r01 r01Var = new r01();
        jb1Var.h(25, 0);
        String str = aVar.b;
        String str2 = pc0Var.a + "_asm_list_item_ser_";
        String str3 = e;
        jb1Var.c(180, str, str2, str3);
        jb1Var.g(199, r01Var);
        jb1Var.h(25, 0);
        jb1Var.h(25, 1);
        jb1Var.l(wg2.g(j.b(cls)));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "getObjectWriter", "(Ljava/lang/Class;)" + str3);
        jb1Var.c(Messages.OpType.remove_shutup_VALUE, aVar.b, pc0Var.a + "_asm_list_item_ser_", str3);
        jb1Var.k(r01Var);
        jb1Var.h(25, 0);
        jb1Var.c(180, aVar.b, pc0Var.a + "_asm_list_item_ser_", str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(defpackage.jb1 r18, defpackage.pc0 r19, i.a r20) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i.l(jb1, pc0, i$a):void");
    }

    public final void m(Class cls, jb1 jb1Var, pc0 pc0Var, a aVar, int i2, char c2) {
        r01 r01Var = new r01();
        q(jb1Var, pc0Var, aVar, r01Var);
        i(jb1Var, aVar, pc0Var);
        jb1Var.h(54, i2);
        g(jb1Var, pc0Var, aVar, r01Var);
        jb1Var.h(25, aVar.g("out"));
        jb1Var.h(21, aVar.g("seperator"));
        jb1Var.h(25, a.h);
        jb1Var.h(21, i2);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "writeFieldValue", "(CLjava/lang/String;" + c2 + ")V");
        v(jb1Var, aVar);
        jb1Var.k(r01Var);
    }

    public final void n(jb1 jb1Var, pc0 pc0Var, a aVar, r01 r01Var) {
        jb1Var.h(25, 0);
        jb1Var.h(25, 1);
        jb1Var.l(pc0Var.n);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, h, "applyLabel", "(L" + c + ";Ljava/lang/String;)Z");
        jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
    }

    public final void o(Class cls, jb1 jb1Var, pc0 pc0Var, a aVar) {
        r01 r01Var;
        r01 r01Var2;
        r01 r01Var3;
        String str;
        r01 r01Var4;
        String str2;
        r01 r01Var5;
        pc0 pc0Var2;
        r01 r01Var6;
        int i2;
        int i3;
        int i4;
        r01 r01Var7;
        r01 r01Var8;
        String str3;
        String str4;
        Type typeU = bh2.U(pc0Var.f);
        Class cls2 = null;
        Class cls3 = typeU instanceof Class ? (Class) typeU : null;
        if (cls3 != Object.class && cls3 != Serializable.class) {
            cls2 = cls3;
        }
        r01 r01Var9 = new r01();
        r01 r01Var10 = new r01();
        r01 r01Var11 = new r01();
        q(jb1Var, pc0Var, aVar, r01Var9);
        i(jb1Var, aVar, pc0Var);
        jb1Var.b(JfifUtil.MARKER_SOFn, "java/util/List");
        jb1Var.h(58, aVar.g("list"));
        g(jb1Var, pc0Var, aVar, r01Var9);
        jb1Var.h(25, aVar.g("list"));
        jb1Var.g(199, r01Var10);
        l(jb1Var, pc0Var, aVar);
        jb1Var.g(167, r01Var11);
        jb1Var.k(r01Var10);
        jb1Var.h(25, aVar.g("out"));
        jb1Var.h(21, aVar.g("seperator"));
        String str5 = f;
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "write", "(I)V");
        x(jb1Var, aVar);
        jb1Var.h(25, aVar.g("list"));
        jb1Var.i(Messages.OpType.shutup_result_VALUE, "java/util/List", MessageEncoder.ATTR_SIZE, "()I");
        jb1Var.h(54, aVar.g(MessageEncoder.ATTR_SIZE));
        r01 r01Var12 = new r01();
        r01 r01Var13 = new r01();
        jb1Var.h(21, aVar.g(MessageEncoder.ATTR_SIZE));
        jb1Var.e(3);
        jb1Var.g(160, r01Var12);
        jb1Var.h(25, aVar.g("out"));
        jb1Var.l(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "write", "(Ljava/lang/String;)V");
        jb1Var.g(167, r01Var13);
        jb1Var.k(r01Var12);
        if (aVar.g) {
            r01Var = r01Var13;
        } else {
            jb1Var.h(25, 1);
            jb1Var.h(25, aVar.g("list"));
            jb1Var.h(25, a.h);
            r01Var = r01Var13;
            jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "setContext", "(Ljava/lang/Object;Ljava/lang/Object;)V");
        }
        if (typeU == String.class && aVar.d) {
            jb1Var.h(25, aVar.g("out"));
            jb1Var.h(25, aVar.g("list"));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "write", "(Ljava/util/List;)V");
            i3 = 25;
            i4 = 182;
            i2 = 1;
        } else {
            jb1Var.h(25, aVar.g("out"));
            jb1Var.h(16, 91);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "write", "(I)V");
            r01 r01Var14 = new r01();
            r01 r01Var15 = new r01();
            r01 r01Var16 = new r01();
            jb1Var.e(3);
            jb1Var.h(54, aVar.g(ContextChain.TAG_INFRA));
            jb1Var.k(r01Var14);
            jb1Var.h(21, aVar.g(ContextChain.TAG_INFRA));
            jb1Var.h(21, aVar.g(MessageEncoder.ATTR_SIZE));
            jb1Var.g(162, r01Var16);
            jb1Var.h(21, aVar.g(ContextChain.TAG_INFRA));
            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var15);
            jb1Var.h(25, aVar.g("out"));
            jb1Var.h(16, 44);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "write", "(I)V");
            jb1Var.k(r01Var15);
            jb1Var.h(25, aVar.g("list"));
            jb1Var.h(21, aVar.g(ContextChain.TAG_INFRA));
            jb1Var.i(Messages.OpType.shutup_result_VALUE, "java/util/List", "get", "(I)Ljava/lang/Object;");
            jb1Var.h(58, aVar.g("list_item"));
            r01 r01Var17 = new r01();
            r01 r01Var18 = new r01();
            jb1Var.h(25, aVar.g("list_item"));
            jb1Var.g(199, r01Var18);
            jb1Var.h(25, aVar.g("out"));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, "writeNull", "()V");
            jb1Var.g(167, r01Var17);
            jb1Var.k(r01Var18);
            r01 r01Var19 = new r01();
            r01 r01Var20 = new r01();
            if (cls2 == null || !Modifier.isPublic(cls2.getModifiers())) {
                r01Var2 = r01Var14;
                r01Var3 = r01Var17;
                str = "out";
                r01Var4 = r01Var19;
                str2 = "write";
                r01Var5 = r01Var16;
                pc0Var2 = pc0Var;
                r01Var6 = r01Var20;
            } else {
                str = "out";
                jb1Var.h(25, aVar.g("list_item"));
                r01Var5 = r01Var16;
                r01Var2 = r01Var14;
                jb1Var.i(Messages.OpType.query_shutup_VALUE, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                jb1Var.l(wg2.g(j.b(cls2)));
                jb1Var.g(166, r01Var20);
                pc0Var2 = pc0Var;
                k(aVar, jb1Var, pc0Var2, cls2);
                jb1Var.h(58, aVar.g("list_item_desc"));
                r01 r01Var21 = new r01();
                r01 r01Var22 = new r01();
                if (aVar.d) {
                    if (aVar.g && aVar.d) {
                        r01Var3 = r01Var17;
                        str4 = "writeDirectNonContext";
                        r01Var8 = r01Var20;
                    } else {
                        r01Var3 = r01Var17;
                        r01Var8 = r01Var20;
                        str4 = "write";
                    }
                    r01Var7 = r01Var19;
                    jb1Var.h(25, aVar.g("list_item_desc"));
                    String str6 = h;
                    jb1Var.b(193, str6);
                    jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var21);
                    str3 = "write";
                    jb1Var.h(25, aVar.g("list_item_desc"));
                    jb1Var.b(JfifUtil.MARKER_SOFn, str6);
                    jb1Var.h(25, 1);
                    jb1Var.h(25, aVar.g("list_item"));
                    if (aVar.g) {
                        jb1Var.e(1);
                    } else {
                        jb1Var.h(21, aVar.g(ContextChain.TAG_INFRA));
                        jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                    }
                    jb1Var.l(wg2.g(j.b(cls2)));
                    jb1Var.l(Integer.valueOf(pc0Var2.j));
                    jb1Var.i(Messages.OpType.query_shutup_VALUE, str6, str4, "(L" + c + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    jb1Var.g(167, r01Var22);
                    jb1Var.k(r01Var21);
                } else {
                    r01Var3 = r01Var17;
                    r01Var7 = r01Var19;
                    r01Var8 = r01Var20;
                    str3 = "write";
                }
                jb1Var.h(25, aVar.g("list_item_desc"));
                jb1Var.h(25, 1);
                jb1Var.h(25, aVar.g("list_item"));
                if (aVar.g) {
                    jb1Var.e(1);
                } else {
                    jb1Var.h(21, aVar.g(ContextChain.TAG_INFRA));
                    jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                }
                jb1Var.l(wg2.g(j.b(cls2)));
                jb1Var.l(Integer.valueOf(pc0Var2.j));
                str2 = str3;
                jb1Var.i(Messages.OpType.shutup_result_VALUE, d, str2, "(L" + c + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                jb1Var.k(r01Var22);
                r01Var4 = r01Var7;
                jb1Var.g(167, r01Var4);
                r01Var6 = r01Var8;
            }
            jb1Var.k(r01Var6);
            jb1Var.h(25, 1);
            jb1Var.h(25, aVar.g("list_item"));
            if (aVar.g) {
                jb1Var.e(1);
            } else {
                jb1Var.h(21, aVar.g(ContextChain.TAG_INFRA));
                jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
            }
            if (cls2 == null || !Modifier.isPublic(cls2.getModifiers())) {
                jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
            } else {
                jb1Var.l(wg2.g(j.b((Class) typeU)));
                jb1Var.l(Integer.valueOf(pc0Var2.j));
                jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            }
            jb1Var.k(r01Var4);
            jb1Var.k(r01Var3);
            i2 = 1;
            jb1Var.a(aVar.g(ContextChain.TAG_INFRA), 1);
            jb1Var.g(167, r01Var2);
            jb1Var.k(r01Var5);
            i3 = 25;
            jb1Var.h(25, aVar.g(str));
            jb1Var.h(16, 93);
            i4 = Messages.OpType.query_shutup_VALUE;
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str5, str2, "(I)V");
        }
        jb1Var.h(i3, i2);
        jb1Var.i(i4, c, "popContext", "()V");
        jb1Var.k(r01Var);
        v(jb1Var, aVar);
        jb1Var.k(r01Var11);
        jb1Var.k(r01Var9);
    }

    public final void p(Class cls, jb1 jb1Var, pc0 pc0Var, a aVar) {
        r01 r01Var = new r01();
        q(jb1Var, pc0Var, aVar, r01Var);
        i(jb1Var, aVar, pc0Var);
        jb1Var.h(55, aVar.h("long", 2));
        g(jb1Var, pc0Var, aVar, r01Var);
        jb1Var.h(25, aVar.g("out"));
        jb1Var.h(21, aVar.g("seperator"));
        jb1Var.h(25, a.h);
        jb1Var.h(22, aVar.h("long", 2));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "writeFieldValue", "(CLjava/lang/String;J)V");
        v(jb1Var, aVar);
        jb1Var.k(r01Var);
    }

    public final void q(jb1 jb1Var, pc0 pc0Var, a aVar, r01 r01Var) {
        if (!aVar.d) {
            jb1Var.h(25, 0);
            jb1Var.h(25, 1);
            jb1Var.h(25, 2);
            jb1Var.h(25, a.h);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, h, "applyName", "(L" + c + ";Ljava/lang/Object;Ljava/lang/String;)Z");
            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
            n(jb1Var, pc0Var, aVar, r01Var);
        }
        if (pc0Var.c == null) {
            jb1Var.h(25, aVar.g("out"));
            jb1Var.l(Integer.valueOf(d22.IgnoreNonFieldGetter.a));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "isEnabled", "(I)Z");
            jb1Var.g(154, r01Var);
        }
    }

    public final void r(jb1 jb1Var, pc0 pc0Var, a aVar, r01 r01Var) {
        if (aVar.d) {
            return;
        }
        r01 r01Var2 = new r01();
        jb1Var.h(21, aVar.g("notWriteDefaultValue"));
        jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var2);
        Class cls = pc0Var.e;
        if (cls == Boolean.TYPE) {
            jb1Var.h(21, aVar.g("boolean"));
            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
        } else if (cls == Byte.TYPE) {
            jb1Var.h(21, aVar.g("byte"));
            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
        } else if (cls == Short.TYPE) {
            jb1Var.h(21, aVar.g("short"));
            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
        } else if (cls == Integer.TYPE) {
            jb1Var.h(21, aVar.g("int"));
            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
        } else if (cls == Long.TYPE) {
            jb1Var.h(22, aVar.g("long"));
            jb1Var.e(9);
            jb1Var.e(148);
            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
        } else if (cls == Float.TYPE) {
            jb1Var.h(23, aVar.g("float"));
            jb1Var.e(11);
            jb1Var.e(149);
            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
        } else if (cls == Double.TYPE) {
            jb1Var.h(24, aVar.g("double"));
            jb1Var.e(14);
            jb1Var.e(Messages.OpType.modified_VALUE);
            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
        }
        jb1Var.k(r01Var2);
    }

    public final void s(Class cls, jb1 jb1Var, pc0 pc0Var, a aVar) {
        r01 r01Var = new r01();
        q(jb1Var, pc0Var, aVar, r01Var);
        i(jb1Var, aVar, pc0Var);
        jb1Var.h(58, aVar.g("object"));
        g(jb1Var, pc0Var, aVar, r01Var);
        y(jb1Var, pc0Var, aVar, r01Var);
        jb1Var.k(r01Var);
    }

    public final void t(jb1 jb1Var, pc0 pc0Var, a aVar) {
        r01 r01Var = new r01();
        jb1Var.h(21, aVar.g("hasNameFilters"));
        jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var);
        Class cls = pc0Var.e;
        jb1Var.h(25, 0);
        jb1Var.h(25, 1);
        jb1Var.h(25, 2);
        jb1Var.h(25, a.h);
        if (cls == Byte.TYPE) {
            jb1Var.h(21, aVar.g("byte"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
        } else if (cls == Short.TYPE) {
            jb1Var.h(21, aVar.g("short"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
        } else if (cls == Integer.TYPE) {
            jb1Var.h(21, aVar.g("int"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        } else if (cls == Character.TYPE) {
            jb1Var.h(21, aVar.g("char"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
        } else if (cls == Long.TYPE) {
            jb1Var.h(22, aVar.h("long", 2));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
        } else if (cls == Float.TYPE) {
            jb1Var.h(23, aVar.g("float"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
        } else if (cls == Double.TYPE) {
            jb1Var.h(24, aVar.h("double", 2));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
        } else if (cls == Boolean.TYPE) {
            jb1Var.h(21, aVar.g("boolean"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
        } else if (cls == BigDecimal.class) {
            jb1Var.h(25, aVar.g("decimal"));
        } else if (cls == String.class) {
            jb1Var.h(25, aVar.g("string"));
        } else if (cls.isEnum()) {
            jb1Var.h(25, aVar.g("enum"));
        } else if (List.class.isAssignableFrom(cls)) {
            jb1Var.h(25, aVar.g("list"));
        } else {
            jb1Var.h(25, aVar.g("object"));
        }
        jb1Var.i(Messages.OpType.query_shutup_VALUE, h, "processKey", "(L" + c + ";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;");
        jb1Var.h(58, a.h);
        jb1Var.k(r01Var);
    }

    public final void u(jb1 jb1Var, pc0 pc0Var, a aVar, r01 r01Var) {
        r01 r01Var2 = new r01();
        Class cls = pc0Var.e;
        if (cls.isPrimitive()) {
            r01 r01Var3 = new r01();
            jb1Var.h(21, aVar.g("checkValue"));
            jb1Var.g(154, r01Var3);
            jb1Var.e(1);
            jb1Var.e(89);
            jb1Var.h(58, a.i);
            jb1Var.h(58, a.j);
            jb1Var.g(167, r01Var2);
            jb1Var.k(r01Var3);
        }
        jb1Var.h(25, 0);
        jb1Var.h(25, 1);
        jb1Var.h(25, 0);
        jb1Var.l(Integer.valueOf(aVar.f(pc0Var.a)));
        String str = h;
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "getBeanContext", "(I)" + j.b(gd.class));
        jb1Var.h(25, 2);
        jb1Var.h(25, a.h);
        if (cls == Byte.TYPE) {
            jb1Var.h(21, aVar.g("byte"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
            jb1Var.e(89);
            jb1Var.h(58, a.i);
        } else if (cls == Short.TYPE) {
            jb1Var.h(21, aVar.g("short"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
            jb1Var.e(89);
            jb1Var.h(58, a.i);
        } else if (cls == Integer.TYPE) {
            jb1Var.h(21, aVar.g("int"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
            jb1Var.e(89);
            jb1Var.h(58, a.i);
        } else if (cls == Character.TYPE) {
            jb1Var.h(21, aVar.g("char"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
            jb1Var.e(89);
            jb1Var.h(58, a.i);
        } else if (cls == Long.TYPE) {
            jb1Var.h(22, aVar.h("long", 2));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
            jb1Var.e(89);
            jb1Var.h(58, a.i);
        } else if (cls == Float.TYPE) {
            jb1Var.h(23, aVar.g("float"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
            jb1Var.e(89);
            jb1Var.h(58, a.i);
        } else if (cls == Double.TYPE) {
            jb1Var.h(24, aVar.h("double", 2));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
            jb1Var.e(89);
            jb1Var.h(58, a.i);
        } else if (cls == Boolean.TYPE) {
            jb1Var.h(21, aVar.g("boolean"));
            jb1Var.i(Messages.OpType.shutup_removed_VALUE, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
            jb1Var.e(89);
            jb1Var.h(58, a.i);
        } else if (cls == BigDecimal.class) {
            jb1Var.h(25, aVar.g("decimal"));
            jb1Var.h(58, a.i);
            jb1Var.h(25, a.i);
        } else if (cls == String.class) {
            jb1Var.h(25, aVar.g("string"));
            jb1Var.h(58, a.i);
            jb1Var.h(25, a.i);
        } else if (cls.isEnum()) {
            jb1Var.h(25, aVar.g("enum"));
            jb1Var.h(58, a.i);
            jb1Var.h(25, a.i);
        } else if (List.class.isAssignableFrom(cls)) {
            jb1Var.h(25, aVar.g("list"));
            jb1Var.h(58, a.i);
            jb1Var.h(25, a.i);
        } else {
            jb1Var.h(25, aVar.g("object"));
            jb1Var.h(58, a.i);
            jb1Var.h(25, a.i);
        }
        jb1Var.i(Messages.OpType.query_shutup_VALUE, str, "processValue", "(L" + c + ";" + j.b(gd.class) + "Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;");
        jb1Var.h(58, a.j);
        jb1Var.h(25, a.i);
        jb1Var.h(25, a.j);
        jb1Var.g(165, r01Var2);
        y(jb1Var, pc0Var, aVar, r01Var);
        jb1Var.g(167, r01Var);
        jb1Var.k(r01Var2);
    }

    public final void v(jb1 jb1Var, a aVar) {
        jb1Var.h(16, 44);
        jb1Var.h(54, aVar.g("seperator"));
    }

    public final void w(Class cls, jb1 jb1Var, pc0 pc0Var, a aVar) {
        r01 r01Var = new r01();
        if (pc0Var.a.equals(aVar.c.c)) {
            jb1Var.h(25, 1);
            jb1Var.h(25, 4);
            jb1Var.h(25, 2);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "isWriteClassName", "(Ljava/lang/reflect/Type;Ljava/lang/Object;)Z");
            jb1Var.g(154, r01Var);
        }
        q(jb1Var, pc0Var, aVar, r01Var);
        i(jb1Var, aVar, pc0Var);
        jb1Var.h(58, aVar.g("string"));
        g(jb1Var, pc0Var, aVar, r01Var);
        r01 r01Var2 = new r01();
        r01 r01Var3 = new r01();
        jb1Var.h(25, aVar.g("string"));
        jb1Var.g(199, r01Var2);
        l(jb1Var, pc0Var, aVar);
        jb1Var.g(167, r01Var3);
        jb1Var.k(r01Var2);
        if ("trim".equals(pc0Var.x)) {
            jb1Var.h(25, aVar.g("string"));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, "java/lang/String", "trim", "()Ljava/lang/String;");
            jb1Var.h(58, aVar.g("string"));
        }
        if (aVar.d) {
            jb1Var.h(25, aVar.g("out"));
            jb1Var.h(21, aVar.g("seperator"));
            jb1Var.h(25, a.h);
            jb1Var.h(25, aVar.g("string"));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "writeFieldValueStringWithDoubleQuoteCheck", "(CLjava/lang/String;Ljava/lang/String;)V");
        } else {
            jb1Var.h(25, aVar.g("out"));
            jb1Var.h(21, aVar.g("seperator"));
            jb1Var.h(25, a.h);
            jb1Var.h(25, aVar.g("string"));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "writeFieldValue", "(CLjava/lang/String;Ljava/lang/String;)V");
        }
        v(jb1Var, aVar);
        jb1Var.k(r01Var3);
        jb1Var.k(r01Var);
    }

    public final void x(jb1 jb1Var, a aVar) {
        if (aVar.d) {
            jb1Var.h(25, aVar.g("out"));
            jb1Var.h(25, a.h);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "writeFieldNameDirect", "(Ljava/lang/String;)V");
        } else {
            jb1Var.h(25, aVar.g("out"));
            jb1Var.h(25, a.h);
            jb1Var.e(3);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "writeFieldName", "(Ljava/lang/String;Z)V");
        }
    }

    public final void y(jb1 jb1Var, pc0 pc0Var, a aVar, r01 r01Var) {
        String str;
        r01 r01Var2;
        r01 r01Var3;
        String strJ = pc0Var.j();
        Class cls = pc0Var.e;
        r01 r01Var4 = new r01();
        if (aVar.d) {
            jb1Var.h(25, aVar.g("object"));
        } else {
            jb1Var.h(25, a.j);
        }
        jb1Var.e(89);
        jb1Var.h(58, aVar.g("object"));
        jb1Var.g(199, r01Var4);
        l(jb1Var, pc0Var, aVar);
        jb1Var.g(167, r01Var);
        jb1Var.k(r01Var4);
        jb1Var.h(25, aVar.g("out"));
        jb1Var.h(21, aVar.g("seperator"));
        jb1Var.i(Messages.OpType.query_shutup_VALUE, f, "write", "(I)V");
        x(jb1Var, aVar);
        r01 r01Var5 = new r01();
        r01 r01Var6 = new r01();
        if (!Modifier.isPublic(cls.getModifiers()) || wj1.v(cls)) {
            str = strJ;
            r01Var2 = r01Var5;
            r01Var3 = r01Var6;
        } else {
            jb1Var.h(25, aVar.g("object"));
            jb1Var.i(Messages.OpType.query_shutup_VALUE, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
            jb1Var.l(wg2.g(j.b(cls)));
            jb1Var.g(166, r01Var6);
            j(aVar, jb1Var, pc0Var);
            jb1Var.h(58, aVar.g("fied_ser"));
            r01 r01Var7 = new r01();
            r01 r01Var8 = new r01();
            jb1Var.h(25, aVar.g("fied_ser"));
            String str2 = h;
            jb1Var.b(193, str2);
            jb1Var.g(LCException.FILE_DELETE_ERROR, r01Var7);
            int i2 = pc0Var.j;
            str = strJ;
            boolean z = (d22.DisableCircularReferenceDetect.a & i2) != 0;
            boolean z2 = (d22.BeanToArray.a & i2) != 0;
            String str3 = (z || (aVar.g && aVar.d)) ? z2 ? "writeAsArrayNonContext" : "writeDirectNonContext" : z2 ? "writeAsArray" : "write";
            jb1Var.h(25, aVar.g("fied_ser"));
            jb1Var.b(JfifUtil.MARKER_SOFn, str2);
            jb1Var.h(25, 1);
            jb1Var.h(25, aVar.g("object"));
            jb1Var.h(25, a.h);
            jb1Var.h(25, 0);
            jb1Var.c(180, aVar.b, pc0Var.a + "_asm_fieldType", "Ljava/lang/reflect/Type;");
            jb1Var.l(Integer.valueOf(pc0Var.j));
            StringBuilder sb = new StringBuilder();
            sb.append("(L");
            String str4 = c;
            sb.append(str4);
            sb.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            jb1Var.i(Messages.OpType.query_shutup_VALUE, str2, str3, sb.toString());
            jb1Var.g(167, r01Var8);
            jb1Var.k(r01Var7);
            jb1Var.h(25, aVar.g("fied_ser"));
            jb1Var.h(25, 1);
            jb1Var.h(25, aVar.g("object"));
            jb1Var.h(25, a.h);
            jb1Var.h(25, 0);
            jb1Var.c(180, aVar.b, pc0Var.a + "_asm_fieldType", "Ljava/lang/reflect/Type;");
            jb1Var.l(Integer.valueOf(pc0Var.j));
            jb1Var.i(Messages.OpType.shutup_result_VALUE, d, "write", "(L" + str4 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            jb1Var.k(r01Var8);
            r01Var2 = r01Var5;
            jb1Var.g(167, r01Var2);
            r01Var3 = r01Var6;
        }
        jb1Var.k(r01Var3);
        jb1Var.h(25, 1);
        if (aVar.d) {
            jb1Var.h(25, aVar.g("object"));
        } else {
            jb1Var.h(25, a.j);
        }
        if (str != null) {
            jb1Var.l(str);
            jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
        } else {
            jb1Var.h(25, a.h);
            Type type = pc0Var.f;
            if ((type instanceof Class) && ((Class) type).isPrimitive()) {
                jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
            } else {
                if (pc0Var.e == String.class) {
                    jb1Var.l(wg2.g(j.b(String.class)));
                } else {
                    jb1Var.h(25, 0);
                    jb1Var.c(180, aVar.b, pc0Var.a + "_asm_fieldType", "Ljava/lang/reflect/Type;");
                }
                jb1Var.l(Integer.valueOf(pc0Var.j));
                jb1Var.i(Messages.OpType.query_shutup_VALUE, c, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            }
        }
        jb1Var.k(r01Var2);
        v(jb1Var, aVar);
    }

    public mv0 z(y12 y12Var) {
        String str;
        String str2;
        boolean z;
        Class<y12> cls;
        pc0[] pc0VarArr;
        String str3;
        String str4;
        String str5;
        boolean z2;
        boolean z3;
        String str6;
        boolean z4;
        boolean z5;
        hv0 hv0Var;
        int i2;
        boolean z6;
        int i3;
        char c2;
        Class cls2;
        int i4;
        Method method;
        Class cls3 = y12Var.a;
        if (cls3.isPrimitive()) {
            throw new ou0("unsupportd class " + cls3.getName());
        }
        hv0 hv0Var2 = (hv0) bh2.M(cls3, hv0.class);
        pc0[] pc0VarArr2 = y12Var.e;
        for (pc0 pc0Var : pc0VarArr2) {
            if (pc0Var.c == null && (method = pc0Var.b) != null && method.getDeclaringClass().isInterface()) {
                return new mv0(y12Var);
            }
        }
        pc0[] pc0VarArr3 = y12Var.f;
        boolean z7 = pc0VarArr3 == y12Var.e;
        if (pc0VarArr3.length > 256) {
            return new mv0(y12Var);
        }
        for (pc0 pc0Var2 : pc0VarArr3) {
            if (!j.a(pc0Var2.l().getName())) {
                return new mv0(y12Var);
            }
        }
        String str7 = "ASMSerializer_" + this.b.incrementAndGet() + "_" + cls3.getSimpleName();
        Package r2 = i.class.getPackage();
        if (r2 != null) {
            String name = r2.getName();
            String str8 = name.replace('.', '/') + "/" + str7;
            str = name + FileUtil.FILE_EXTENSION_SEPARATOR + str7;
            str2 = str8;
        } else {
            str = str7;
            str2 = str;
        }
        ls lsVar = new ls();
        lsVar.k(49, 33, str2, h, new String[]{d});
        int length = pc0VarArr3.length;
        int i5 = 0;
        while (i5 < length) {
            pc0 pc0Var3 = pc0VarArr3[i5];
            if (pc0Var3.e.isPrimitive() || pc0Var3.e == String.class) {
                i4 = length;
            } else {
                StringBuilder sb = new StringBuilder();
                i4 = length;
                sb.append(pc0Var3.a);
                sb.append("_asm_fieldType");
                new sc0(lsVar, 1, sb.toString(), "Ljava/lang/reflect/Type;").c();
                if (List.class.isAssignableFrom(pc0Var3.e)) {
                    new sc0(lsVar, 1, pc0Var3.a + "_asm_list_item_ser_", e).c();
                }
                new sc0(lsVar, 1, pc0Var3.a + "_asm_ser_", e).c();
            }
            i5++;
            length = i4;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        Class<y12> cls4 = y12.class;
        sb2.append(j.b(cls4));
        sb2.append(")V");
        String string = sb2.toString();
        Class cls5 = String.class;
        ls lsVar2 = lsVar;
        kb1 kb1Var = new kb1(lsVar2, 1, "<init>", string, null, null);
        kb1Var.h(25, 0);
        kb1Var.h(25, 1);
        String str9 = str;
        kb1Var.i(Messages.OpType.shutup_added_VALUE, h, "<init>", "(" + j.b(cls4) + ")V");
        int i6 = 0;
        while (i6 < pc0VarArr3.length) {
            pc0 pc0Var4 = pc0VarArr3[i6];
            if (pc0Var4.e.isPrimitive() || pc0Var4.e == cls5) {
                cls2 = cls5;
            } else {
                kb1Var.h(25, 0);
                if (pc0Var4.b != null) {
                    kb1Var.l(wg2.g(j.b(pc0Var4.g)));
                    kb1Var.l(pc0Var4.b.getName());
                    cls2 = cls5;
                    kb1Var.i(Messages.OpType.shutup_removed_VALUE, j.g(j.class), "getMethodType", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Type;");
                } else {
                    cls2 = cls5;
                    kb1Var.h(25, 0);
                    kb1Var.l(Integer.valueOf(i6));
                    kb1Var.i(Messages.OpType.shutup_added_VALUE, h, "getFieldType", "(I)Ljava/lang/reflect/Type;");
                }
                kb1Var.c(Messages.OpType.remove_shutup_VALUE, str2, pc0Var4.a + "_asm_fieldType", "Ljava/lang/reflect/Type;");
            }
            i6++;
            cls5 = cls2;
        }
        kb1Var.e(Messages.OpType.check_result_VALUE);
        kb1Var.f(4, 4);
        kb1Var.j();
        if (hv0Var2 != null) {
            for (d22 d22Var : hv0Var2.serialzeFeatures()) {
                if (d22Var == d22.DisableCircularReferenceDetect) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        int i7 = 0;
        while (true) {
            cls = cls4;
            pc0VarArr = pc0VarArr2;
            if (i7 >= 3) {
                break;
            }
            if (i7 == 0) {
                str6 = "write";
                z5 = z;
                z4 = true;
            } else if (i7 == 1) {
                str6 = "writeNormal";
                z5 = z;
                z4 = false;
            } else {
                str6 = "writeDirectNonContext";
                z4 = true;
                z5 = true;
            }
            ls lsVar3 = lsVar2;
            String str10 = str9;
            String str11 = str2;
            a aVar = new a(pc0VarArr3, y12Var, str2, z4, z5);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("(L");
            String str12 = c;
            sb3.append(str12);
            sb3.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            int i8 = i7;
            kb1 kb1Var2 = new kb1(lsVar2, 1, str6, sb3.toString(), null, new String[]{"java/io/IOException"});
            r01 r01Var = new r01();
            kb1Var2.h(25, 2);
            kb1Var2.g(199, r01Var);
            kb1Var2.h(25, 1);
            kb1Var2.i(Messages.OpType.query_shutup_VALUE, str12, "writeNull", "()V");
            kb1Var2.e(Messages.OpType.check_result_VALUE);
            kb1Var2.k(r01Var);
            kb1Var2.h(25, 1);
            kb1Var2.c(180, str12, "out", g);
            kb1Var2.h(58, aVar.g("out"));
            if (z7 || aVar.d || !(hv0Var2 == null || hv0Var2.alphabetic())) {
                hv0Var = hv0Var2;
                str2 = str11;
            } else {
                r01 r01Var2 = new r01();
                kb1Var2.h(25, aVar.g("out"));
                hv0Var = hv0Var2;
                kb1Var2.i(Messages.OpType.query_shutup_VALUE, f, "isSortField", "()Z");
                kb1Var2.g(154, r01Var2);
                kb1Var2.h(25, 0);
                kb1Var2.h(25, 1);
                kb1Var2.h(25, 2);
                kb1Var2.h(25, 3);
                kb1Var2.h(25, 4);
                kb1Var2.h(21, 5);
                str2 = str11;
                kb1Var2.i(Messages.OpType.query_shutup_VALUE, str2, "writeUnsorted", "(L" + str12 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                kb1Var2.e(Messages.OpType.check_result_VALUE);
                kb1Var2.k(r01Var2);
            }
            if (!aVar.d || z5) {
                i2 = i8;
                z6 = z7;
                i3 = Messages.OpType.check_result_VALUE;
                c2 = 4;
            } else {
                r01 r01Var3 = new r01();
                r01 r01Var4 = new r01();
                kb1Var2.h(25, 0);
                kb1Var2.h(25, 1);
                String str13 = h;
                StringBuilder sb4 = new StringBuilder();
                sb4.append("(L");
                sb4.append(str12);
                z6 = z7;
                sb4.append(";)Z");
                i2 = i8;
                kb1Var2.i(Messages.OpType.query_shutup_VALUE, str13, "writeDirect", sb4.toString());
                kb1Var2.g(154, r01Var4);
                kb1Var2.h(25, 0);
                kb1Var2.h(25, 1);
                kb1Var2.h(25, 2);
                kb1Var2.h(25, 3);
                kb1Var2.h(25, 4);
                kb1Var2.h(21, 5);
                kb1Var2.i(Messages.OpType.query_shutup_VALUE, str2, "writeNormal", "(L" + str12 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                kb1Var2.e(Messages.OpType.check_result_VALUE);
                kb1Var2.k(r01Var4);
                kb1Var2.h(25, aVar.g("out"));
                kb1Var2.l(Integer.valueOf(d22.DisableCircularReferenceDetect.a));
                kb1Var2.i(Messages.OpType.query_shutup_VALUE, f, "isEnabled", "(I)Z");
                kb1Var2.g(LCException.FILE_DELETE_ERROR, r01Var3);
                kb1Var2.h(25, 0);
                kb1Var2.h(25, 1);
                kb1Var2.h(25, 2);
                kb1Var2.h(25, 3);
                c2 = 4;
                kb1Var2.h(25, 4);
                kb1Var2.h(21, 5);
                kb1Var2.i(Messages.OpType.query_shutup_VALUE, str2, "writeDirectNonContext", "(L" + str12 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                i3 = Messages.OpType.check_result_VALUE;
                kb1Var2.e(Messages.OpType.check_result_VALUE);
                kb1Var2.k(r01Var3);
            }
            kb1Var2.h(25, 2);
            kb1Var2.b(JfifUtil.MARKER_SOFn, j.g(cls3));
            kb1Var2.h(58, aVar.g("entity"));
            B(cls3, kb1Var2, pc0VarArr3, aVar);
            kb1Var2.e(i3);
            kb1Var2.f(7, aVar.f + 2);
            kb1Var2.j();
            i7 = i2 + 1;
            hv0Var2 = hv0Var;
            z7 = z6;
            cls4 = cls;
            pc0VarArr2 = pc0VarArr;
            lsVar2 = lsVar3;
            str9 = str10;
        }
        ls lsVar4 = lsVar2;
        String str14 = str9;
        if (z7) {
            str3 = str2;
            str4 = "entity";
        } else {
            str3 = str2;
            a aVar2 = new a(pc0VarArr3, y12Var, str2, false, z);
            StringBuilder sb5 = new StringBuilder();
            sb5.append("(L");
            String str15 = c;
            sb5.append(str15);
            sb5.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            str4 = "entity";
            kb1 kb1Var3 = new kb1(lsVar4, 1, "writeUnsorted", sb5.toString(), null, new String[]{"java/io/IOException"});
            kb1Var3.h(25, 1);
            kb1Var3.c(180, str15, "out", g);
            kb1Var3.h(58, aVar2.g("out"));
            kb1Var3.h(25, 2);
            kb1Var3.b(JfifUtil.MARKER_SOFn, j.g(cls3));
            kb1Var3.h(58, aVar2.g(str4));
            B(cls3, kb1Var3, pc0VarArr, aVar2);
            kb1Var3.e(Messages.OpType.check_result_VALUE);
            kb1Var3.f(7, aVar2.f + 2);
            kb1Var3.j();
        }
        int i9 = 0;
        for (int i10 = 3; i9 < i10; i10 = i10) {
            if (i9 == 0) {
                str5 = "writeAsArray";
                z3 = z;
                z2 = true;
            } else if (i9 == 1) {
                str5 = "writeAsArrayNormal";
                z3 = z;
                z2 = false;
            } else {
                str5 = "writeAsArrayNonContext";
                z2 = true;
                z3 = true;
            }
            a aVar3 = new a(pc0VarArr3, y12Var, str3, z2, z3);
            StringBuilder sb6 = new StringBuilder();
            sb6.append("(L");
            String str16 = c;
            sb6.append(str16);
            sb6.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            kb1 kb1Var4 = new kb1(lsVar4, 1, str5, sb6.toString(), null, new String[]{"java/io/IOException"});
            kb1Var4.h(25, 1);
            kb1Var4.c(180, str16, "out", g);
            kb1Var4.h(58, aVar3.g("out"));
            kb1Var4.h(25, 2);
            kb1Var4.b(JfifUtil.MARKER_SOFn, j.g(cls3));
            str4 = str4;
            kb1Var4.h(58, aVar3.g(str4));
            A(cls3, kb1Var4, pc0VarArr3, aVar3);
            kb1Var4.e(Messages.OpType.check_result_VALUE);
            kb1Var4.f(7, aVar3.f + 2);
            kb1Var4.j();
            i9++;
        }
        byte[] bArrJ = lsVar4.j();
        return (mv0) this.a.a(str14, bArrJ, 0, bArrJ.length).getConstructor(cls).newInstance(y12Var);
    }
}
