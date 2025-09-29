package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes.dex */
public class ev0 extends b22 {
    public final z12 j;
    public final c22 k;
    public int l;
    public String m;
    public String n;
    public DateFormat o;
    public String p;
    public IdentityHashMap q;
    public x12 r;
    public TimeZone s;
    public Locale t;

    public ev0(c22 c22Var) {
        this(c22Var, z12.g());
    }

    public void A(Object obj) {
        x12 x12Var = this.r;
        if (obj == x12Var.b) {
            this.k.write("{\"$ref\":\"@\"}");
            return;
        }
        x12 x12Var2 = x12Var.a;
        if (x12Var2 != null && obj == x12Var2.b) {
            this.k.write("{\"$ref\":\"..\"}");
            return;
        }
        while (true) {
            x12 x12Var3 = x12Var.a;
            if (x12Var3 == null) {
                break;
            } else {
                x12Var = x12Var3;
            }
        }
        if (obj == x12Var.b) {
            this.k.write("{\"$ref\":\"$\"}");
            return;
        }
        this.k.write("{\"$ref\":\"");
        this.k.write(((x12) this.q.get(obj)).toString());
        this.k.write("\"}");
    }

    public final void B(Object obj, Object obj2) {
        C(obj, obj2, null, 0);
    }

    public final void C(Object obj, Object obj2, Type type, int i) {
        try {
            if (obj == null) {
                this.k.D();
            } else {
                o(obj.getClass()).a(this, obj, obj2, type, i);
            }
        } catch (IOException e) {
            throw new ou0(e.getMessage(), e);
        }
    }

    public final void D(Object obj, String str) throws IOException {
        if (obj instanceof Date) {
            if ("unixtime".equals(str)) {
                this.k.A((int) (((Date) obj).getTime() / 1000));
                return;
            }
            if ("millis".equals(str)) {
                this.k.C(((Date) obj).getTime());
                return;
            }
            DateFormat dateFormatL = l();
            if (dateFormatL == null) {
                if (str != null) {
                    try {
                        dateFormatL = k(str);
                    } catch (IllegalArgumentException unused) {
                        dateFormatL = k(str.replaceAll("T", "'T'"));
                    }
                } else {
                    String str2 = this.p;
                    dateFormatL = str2 != null ? k(str2) : k(ju0.e);
                }
            }
            this.k.G(dateFormatL.format((Date) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            if (!(obj instanceof Collection)) {
                x(obj);
                return;
            }
            Collection collection = (Collection) obj;
            Iterator it = collection.iterator();
            this.k.write(91);
            for (int i = 0; i < collection.size(); i++) {
                Object next = it.next();
                if (i != 0) {
                    this.k.write(44);
                }
                D(next, str);
            }
            this.k.write(93);
            return;
        }
        byte[] bArr = (byte[]) obj;
        if (!"gzip".equals(str) && !"gzip,base64".equals(str)) {
            if ("hex".equals(str)) {
                this.k.z(bArr);
                return;
            } else {
                this.k.l(bArr);
                return;
            }
        }
        GZIPOutputStream gZIPOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                gZIPOutputStream = bArr.length < 512 ? new GZIPOutputStream(byteArrayOutputStream, bArr.length) : new GZIPOutputStream(byteArrayOutputStream);
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.finish();
                this.k.l(byteArrayOutputStream.toByteArray());
                pn0.a(gZIPOutputStream);
            } catch (IOException e) {
                throw new ou0("write gzipBytes error", e);
            }
        } catch (Throwable th) {
            pn0.a(gZIPOutputStream);
            throw th;
        }
    }

    public void h(d22 d22Var, boolean z) {
        this.k.f(d22Var, z);
    }

    public boolean i(Object obj) {
        x12 x12Var;
        IdentityHashMap identityHashMap = this.q;
        if (identityHashMap == null || (x12Var = (x12) identityHashMap.get(obj)) == null || obj == Collections.emptyMap()) {
            return false;
        }
        Object obj2 = x12Var.c;
        return obj2 == null || (obj2 instanceof Integer) || (obj2 instanceof String);
    }

    public void j() {
        this.l--;
    }

    public final DateFormat k(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, this.t);
        simpleDateFormat.setTimeZone(this.s);
        return simpleDateFormat;
    }

    public DateFormat l() {
        String str;
        if (this.o == null && (str = this.n) != null) {
            this.o = k(str);
        }
        return this.o;
    }

    public String m() {
        DateFormat dateFormat = this.o;
        return dateFormat instanceof SimpleDateFormat ? ((SimpleDateFormat) dateFormat).toPattern() : this.n;
    }

    public String n() {
        return this.p;
    }

    public zf1 o(Class cls) {
        return this.j.h(cls);
    }

    public c22 p() {
        return this.k;
    }

    public void q() {
        this.l++;
    }

    public boolean r(d22 d22Var) {
        return this.k.i(d22Var);
    }

    public final boolean s(Type type, Object obj) {
        x12 x12Var;
        return this.k.i(d22.WriteClassName) && !(type == null && this.k.i(d22.NotWriteRootClassName) && ((x12Var = this.r) == null || x12Var.a == null));
    }

    public void t() {
        this.k.write(10);
        for (int i = 0; i < this.l; i++) {
            this.k.write(this.m);
        }
    }

    public String toString() {
        return this.k.toString();
    }

    public void u(x12 x12Var, Object obj, Object obj2, int i) {
        v(x12Var, obj, obj2, i, 0);
    }

    public void v(x12 x12Var, Object obj, Object obj2, int i, int i2) {
        if (this.k.i) {
            return;
        }
        this.r = new x12(x12Var, obj, obj2, i, i2);
        if (this.q == null) {
            this.q = new IdentityHashMap();
        }
        this.q.put(obj, this.r);
    }

    public void w(String str) {
        this.n = str;
        if (this.o != null) {
            this.o = null;
        }
    }

    public final void x(Object obj) {
        if (obj == null) {
            this.k.D();
            return;
        }
        try {
            o(obj.getClass()).a(this, obj, null, null, 0);
        } catch (IOException e) {
            throw new ou0(e.getMessage(), e);
        }
    }

    public final void y(String str) {
        l72.a.f(this, str);
    }

    public void z() {
        this.k.D();
    }

    public ev0(c22 c22Var, z12 z12Var) {
        this.l = 0;
        this.m = "\t";
        this.q = null;
        this.s = ju0.a;
        this.t = ju0.b;
        this.k = c22Var;
        this.j = z12Var;
    }
}
