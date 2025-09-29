package defpackage;

import android.content.Context;
import com.amap.api.services.core.LatLonPoint;

/* loaded from: classes.dex */
public class om1 {
    public sn0 a;

    public interface a {
        void i(nm1 nm1Var, int i);
    }

    public enum b {
        DEFAULT(""),
        ENTIRETY("entirety_poi");

        public final String a;

        b(String str) {
            this.a = str;
        }

        public static b a(String str) {
            b bVar = DEFAULT;
            if (str.equals(bVar.b())) {
                return bVar;
            }
            b bVar2 = ENTIRETY;
            return str.equals(bVar2.b()) ? bVar2 : bVar;
        }

        public final String b() {
            return this.a;
        }
    }

    public static class c implements Cloneable {
        public String a;
        public String b;
        public String c;
        public String i;
        public LatLonPoint m;
        public String p;
        public int d = 1;
        public int e = 20;
        public String f = "zh-CN";
        public boolean g = false;
        public boolean j = true;
        public boolean n = true;
        public String q = b.DEFAULT.b();
        public e r = new e();

        public c(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        public static String a() {
            return "";
        }

        public void A(boolean z) {
            this.n = z;
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c clone() throws CloneNotSupportedException {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                au2.d(e, "PoiSearch", "queryclone");
            }
            c cVar = new c(this.a, this.b, this.c);
            cVar.v(this.d);
            cVar.w(this.e);
            cVar.y(this.f);
            cVar.s(this.g);
            cVar.q(this.i);
            cVar.u(this.m);
            cVar.t(this.j);
            cVar.A(this.n);
            cVar.r(this.p);
            cVar.x(b.a(this.q));
            cVar.z(new e(this.r.a));
            return cVar;
        }

        public String c() {
            return this.i;
        }

        public String d() {
            String str = this.b;
            return (str == null || str.equals("00") || this.b.equals("00|")) ? a() : this.b;
        }

        public String e() {
            return this.p;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            String str = this.b;
            if (str == null) {
                if (cVar.b != null) {
                    return false;
                }
            } else if (!str.equals(cVar.b)) {
                return false;
            }
            String str2 = this.c;
            if (str2 == null) {
                if (cVar.c != null) {
                    return false;
                }
            } else if (!str2.equals(cVar.c)) {
                return false;
            }
            String str3 = this.f;
            if (str3 == null) {
                if (cVar.f != null) {
                    return false;
                }
            } else if (!str3.equals(cVar.f)) {
                return false;
            }
            if (this.d != cVar.d || this.e != cVar.e) {
                return false;
            }
            String str4 = this.a;
            if (str4 == null) {
                if (cVar.a != null) {
                    return false;
                }
            } else if (!str4.equals(cVar.a)) {
                return false;
            }
            String str5 = this.p;
            if (str5 == null) {
                if (cVar.p != null) {
                    return false;
                }
            } else if (!str5.equals(cVar.p)) {
                return false;
            }
            String str6 = this.q;
            if (str6 == null) {
                if (cVar.q != null) {
                    return false;
                }
            } else if (!str6.equals(cVar.q)) {
                return false;
            }
            String str7 = this.i;
            if (str7 == null) {
                if (cVar.i != null) {
                    return false;
                }
            } else if (!str7.equals(cVar.i)) {
                return false;
            }
            if (this.g != cVar.g || this.n != cVar.n) {
                return false;
            }
            int i = this.r.a;
            return true;
        }

        public String f() {
            return this.c;
        }

        public boolean g() {
            return this.g;
        }

        public LatLonPoint h() {
            return this.m;
        }

        public int hashCode() {
            String str = this.b;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.p;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.q;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.c;
            int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.g ? 1231 : 1237)) * 31;
            String str5 = this.f;
            int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.d) * 31) + this.e) * 31;
            String str6 = this.a;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.i;
            return ((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + (this.r.a % 1024);
        }

        public int i() {
            return this.d;
        }

        public int j() {
            return this.e;
        }

        public String k() {
            return this.q;
        }

        public String l() {
            return this.a;
        }

        public e m() {
            return this.r;
        }

        public boolean n() {
            return this.j;
        }

        public boolean o() {
            return this.n;
        }

        public boolean p(c cVar) {
            if (cVar == null) {
                return false;
            }
            if (cVar == this) {
                return true;
            }
            return om1.b(cVar.a, this.a) && om1.b(cVar.b, this.b) && om1.b(cVar.f, this.f) && om1.b(cVar.c, this.c) && om1.b(cVar.i, this.i) && om1.b(cVar.p, this.p) && om1.b(cVar.q, this.q) && cVar.g == this.g && cVar.e == this.e && cVar.j == this.j && cVar.n == this.n && cVar.r.a == this.r.a;
        }

        public void q(String str) {
            this.i = str;
        }

        public void r(String str) {
            this.p = str;
        }

        public void s(boolean z) {
            this.g = z;
        }

        public void t(boolean z) {
            this.j = z;
        }

        public void u(LatLonPoint latLonPoint) {
            this.m = latLonPoint;
        }

        public void v(int i) {
            if (i <= 0) {
                i = 1;
            }
            this.d = i;
        }

        public void w(int i) {
            if (i <= 0) {
                this.e = 20;
            } else if (i > 30) {
                this.e = 30;
            } else {
                this.e = i;
            }
        }

        public void x(b bVar) {
            if (bVar == null) {
                return;
            }
            this.q = bVar.b();
        }

        public void y(String str) {
            if ("en".equals(str)) {
                this.f = "en";
            } else {
                this.f = "zh-CN";
            }
        }

        public void z(e eVar) {
            if (eVar == null) {
                this.r = new e();
            } else {
                this.r = eVar;
            }
        }
    }

    public static class d implements Cloneable {
    }

    public static class e {
        public int a;

        public e() {
            this.a = 0;
        }

        public int a() {
            return this.a;
        }

        public e(int i) {
            this.a = i;
        }
    }

    public om1(Context context, c cVar) throws defpackage.b {
        this.a = null;
        try {
            this.a = new wu2(context, cVar);
        } catch (Exception e2) {
            e2.printStackTrace();
            if (e2 instanceof defpackage.b) {
                throw ((defpackage.b) e2);
            }
        }
    }

    public static boolean b(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public void c() {
        sn0 sn0Var = this.a;
        if (sn0Var != null) {
            sn0Var.a();
        }
    }

    public void setOnPoiSearchListener(a aVar) {
        sn0 sn0Var = this.a;
        if (sn0Var != null) {
            sn0Var.setOnPoiSearchListener(aVar);
        }
    }
}
