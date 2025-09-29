package defpackage;

import java.io.File;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Currency;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import okio.Segment;

/* loaded from: classes.dex */
public class z12 {
    public static final z12 j = new z12();
    public static boolean k = false;
    public static boolean l = false;
    public static boolean m = false;
    public static boolean n = false;
    public static boolean o = false;
    public static boolean p = false;
    public boolean a;
    public i b;
    public String c;
    public rq1 d;
    public final eo0 e;
    public final eo0 f;
    public final boolean g;
    public long[] h;
    public List i;

    public z12() {
        this(Segment.SIZE);
    }

    public static Member f(Class cls) throws SecurityException {
        Method method = null;
        for (Method method2 : cls.getMethods()) {
            if (method2.getReturnType() != Void.class && ((pu0) method2.getAnnotation(pu0.class)) != null) {
                if (method != null) {
                    return null;
                }
                method = method2;
            }
        }
        for (Field field : cls.getFields()) {
            if (((pu0) field.getAnnotation(pu0.class)) != null) {
                if (method != null) {
                    return null;
                }
                method = field;
            }
        }
        return method;
    }

    public static z12 g() {
        return j;
    }

    public final mv0 a(y12 y12Var) {
        mv0 mv0VarZ = this.b.z(y12Var);
        int i = 0;
        while (true) {
            qc0[] qc0VarArr = mv0VarZ.k;
            if (i >= qc0VarArr.length) {
                return mv0VarZ;
            }
            Class cls = qc0VarArr[i].a.e;
            if (cls.isEnum() && !(h(cls) instanceof o90)) {
                mv0VarZ.i = false;
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.zf1 b(defpackage.y12 r15) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z12.b(y12):zf1");
    }

    public final zf1 c(Class cls) {
        String name = cls.getName();
        if (Arrays.binarySearch(this.h, bh2.I(name)) < 0) {
            y12 y12VarD = bh2.d(cls, null, this.d, this.g);
            return (y12VarD.e.length == 0 && Iterable.class.isAssignableFrom(cls)) ? mb1.b : b(y12VarD);
        }
        throw new ou0("not support class : " + name);
    }

    public final zf1 d(Type type) {
        Type typeH = ju0.h(type);
        if (typeH == null) {
            return (zf1) this.e.b(type);
        }
        eo0 eo0Var = (eo0) this.f.b(type);
        if (eo0Var == null) {
            return null;
        }
        return (zf1) eo0Var.b(typeH);
    }

    public zf1 e() {
        return o90.b;
    }

    public zf1 h(Class cls) {
        return i(cls, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:299:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.zf1 i(java.lang.Class r21, boolean r22) throws java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 1224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z12.i(java.lang.Class, boolean):zf1");
    }

    public final void j() {
        k(Boolean.class, Cif.a);
        k(Character.class, ir.a);
        k(Byte.class, mt0.a);
        k(Short.class, mt0.a);
        k(Integer.class, mt0.a);
        k(Long.class, k41.a);
        k(Float.class, te0.b);
        k(Double.class, k50.b);
        k(BigDecimal.class, ld.c);
        k(BigInteger.class, md.c);
        k(String.class, l72.a);
        k(byte[].class, oo1.a);
        k(short[].class, oo1.a);
        k(int[].class, oo1.a);
        k(long[].class, oo1.a);
        k(float[].class, oo1.a);
        k(double[].class, oo1.a);
        k(boolean[].class, oo1.a);
        k(char[].class, oo1.a);
        k(Object[].class, uf1.a);
        mb1 mb1Var = mb1.b;
        k(Class.class, mb1Var);
        k(SimpleDateFormat.class, mb1Var);
        k(Currency.class, new mb1());
        k(TimeZone.class, mb1Var);
        k(InetAddress.class, mb1Var);
        k(Inet4Address.class, mb1Var);
        k(Inet6Address.class, mb1Var);
        k(InetSocketAddress.class, mb1Var);
        k(File.class, mb1Var);
        b8 b8Var = b8.a;
        k(Appendable.class, b8Var);
        k(StringBuffer.class, b8Var);
        k(StringBuilder.class, b8Var);
        te2 te2Var = te2.a;
        k(Charset.class, te2Var);
        k(Pattern.class, te2Var);
        k(Locale.class, te2Var);
        k(URI.class, te2Var);
        k(URL.class, te2Var);
        k(UUID.class, te2Var);
        x9 x9Var = x9.a;
        k(AtomicBoolean.class, x9Var);
        k(AtomicInteger.class, x9Var);
        k(AtomicLong.class, x9Var);
        uv1 uv1Var = uv1.a;
        k(AtomicReference.class, uv1Var);
        k(AtomicIntegerArray.class, x9Var);
        k(AtomicLongArray.class, x9Var);
        k(WeakReference.class, uv1Var);
        k(SoftReference.class, uv1Var);
        k(LinkedList.class, jt.a);
    }

    public boolean k(Type type, zf1 zf1Var) {
        Type typeH = ju0.h(type);
        if (typeH == null) {
            return this.e.c(type, zf1Var);
        }
        eo0 eo0Var = (eo0) this.f.b(type);
        if (eo0Var == null) {
            eo0Var = new eo0(4);
            this.f.c(type, eo0Var);
        }
        return eo0Var.c(typeH, zf1Var);
    }

    public void l(boolean z) {
        if (j.b) {
            return;
        }
        this.a = z;
    }

    public z12(int i) {
        this(i, false);
    }

    public z12(int i, boolean z) {
        this.a = !j.b;
        this.c = ju0.c;
        this.h = new long[]{4165360493669296979L, 4446674157046724083L};
        this.i = new ArrayList();
        this.g = z;
        this.e = new eo0(i);
        this.f = new eo0(16);
        try {
            if (this.a) {
                this.b = new i();
            }
        } catch (Throwable unused) {
            this.a = false;
        }
        j();
    }
}
