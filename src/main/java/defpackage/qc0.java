package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
public class qc0 implements Comparable {
    public final pc0 a;
    public final boolean b;
    public int c;
    public final String d;
    public String e;
    public String f;
    public gd g;
    public String i;
    public boolean j;
    public boolean m;
    public boolean n;
    public boolean p = false;
    public boolean q;
    public boolean r;
    public a s;

    public static class a {
        public final zf1 a;
        public final Class b;

        public a(zf1 zf1Var, Class cls) {
            this.a = zf1Var;
            this.b = cls;
        }
    }

    public qc0(Class cls, pc0 pc0Var) throws SecurityException {
        boolean z;
        hv0 hv0Var;
        this.j = false;
        this.m = false;
        this.n = false;
        this.q = false;
        this.a = pc0Var;
        this.g = new gd(cls, pc0Var);
        if (cls != null && (hv0Var = (hv0) bh2.M(cls, hv0.class)) != null) {
            for (d22 d22Var : hv0Var.serialzeFeatures()) {
                if (d22Var == d22.WriteEnumUsingToString) {
                    this.j = true;
                } else if (d22Var == d22.WriteEnumUsingName) {
                    this.m = true;
                } else if (d22Var == d22.DisableCircularReferenceDetect) {
                    this.n = true;
                } else {
                    d22 d22Var2 = d22.BrowserCompatible;
                    if (d22Var == d22Var2) {
                        this.c |= d22Var2.a;
                        this.r = true;
                    } else {
                        d22 d22Var3 = d22.WriteMapNullValue;
                        if (d22Var == d22Var3) {
                            this.c |= d22Var3.a;
                        }
                    }
                }
            }
        }
        pc0Var.o();
        this.d = '\"' + pc0Var.a + "\":";
        pu0 pu0VarD = pc0Var.d();
        if (pu0VarD != null) {
            d22[] d22VarArrSerialzeFeatures = pu0VarD.serialzeFeatures();
            int length = d22VarArrSerialzeFeatures.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                } else {
                    if ((d22VarArrSerialzeFeatures[i].a() & d22.K) != 0) {
                        z = true;
                        break;
                    }
                    i++;
                }
            }
            String str = pu0VarD.format();
            this.i = str;
            if (str.trim().length() == 0) {
                this.i = null;
            }
            for (d22 d22Var4 : pu0VarD.serialzeFeatures()) {
                if (d22Var4 == d22.WriteEnumUsingToString) {
                    this.j = true;
                } else if (d22Var4 == d22.WriteEnumUsingName) {
                    this.m = true;
                } else if (d22Var4 == d22.DisableCircularReferenceDetect) {
                    this.n = true;
                } else if (d22Var4 == d22.BrowserCompatible) {
                    this.r = true;
                }
            }
            this.c = d22.d(pu0VarD.serialzeFeatures()) | this.c;
        } else {
            z = false;
        }
        this.b = z;
        this.q = bh2.m0(pc0Var.b) || bh2.l0(pc0Var.b);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(qc0 qc0Var) {
        return this.a.compareTo(qc0Var.a);
    }

    public Object b(Object obj) {
        Object objC = this.a.c(obj);
        if (this.i == null || objC == null) {
            return objC;
        }
        Class cls = this.a.e;
        if (cls != Date.class && cls != java.sql.Date.class) {
            return objC;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.i, ju0.b);
        simpleDateFormat.setTimeZone(ju0.a);
        return simpleDateFormat.format(objC);
    }

    public Object c(Object obj) {
        Object objC = this.a.c(obj);
        if (!this.q || bh2.p0(objC)) {
            return objC;
        }
        return null;
    }

    public void d(ev0 ev0Var) {
        c22 c22Var = ev0Var.k;
        if (!c22Var.f) {
            if (this.f == null) {
                this.f = this.a.a + ":";
            }
            c22Var.write(this.f);
            return;
        }
        if (!d22.b(c22Var.c, this.a.j, d22.UseSingleQuotes)) {
            c22Var.write(this.d);
            return;
        }
        if (this.e == null) {
            this.e = '\'' + this.a.a + "':";
        }
        c22Var.write(this.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(defpackage.ev0 r13, java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc0.e(ev0, java.lang.Object):void");
    }
}
