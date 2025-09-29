package defpackage;

import android.text.TextUtils;
import com.facebook.hermes.intl.Constants;

/* loaded from: classes.dex */
public final class lv2 {
    public String a;
    public String b;
    public int c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String[] l;

    public static class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public boolean e = true;
        public String f = Constants.COLLATION_STANDARD;
        public String[] g = null;

        public a(String str, String str2, String str3) {
            this.a = str2;
            this.b = str2;
            this.d = str3;
            this.c = str;
        }

        public final a a(String str) {
            this.b = str;
            return this;
        }

        public final a b(boolean z) {
            this.e = z;
            return this;
        }

        public final a c(String[] strArr) {
            if (strArr != null) {
                this.g = (String[]) strArr.clone();
            }
            return this;
        }

        public final lv2 d() throws xu2 {
            if (this.g != null) {
                return new lv2(this, (byte) 0);
            }
            throw new xu2("sdk packages is null");
        }
    }

    public /* synthetic */ lv2(a aVar, byte b) {
        this(aVar);
    }

    public static String b(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                sb.append(str);
                sb.append(";");
            }
            return sb.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static String[] d(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public final String a() {
        if (TextUtils.isEmpty(this.j) && !TextUtils.isEmpty(this.a)) {
            this.j = mv2.u(this.a);
        }
        return this.j;
    }

    public final void c(boolean z) {
        this.c = z ? 1 : 0;
    }

    public final String e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (lv2.class != obj.getClass()) {
            return false;
        }
        try {
            if (this.j.equals(((lv2) obj).j) && this.g.equals(((lv2) obj).g)) {
                if (this.h.equals(((lv2) obj).h)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final String f() {
        if (TextUtils.isEmpty(this.h) && !TextUtils.isEmpty(this.b)) {
            this.h = mv2.u(this.b);
        }
        return this.h;
    }

    public final String g() {
        if (TextUtils.isEmpty(this.k) && !TextUtils.isEmpty(this.f)) {
            this.k = mv2.u(this.f);
        }
        if (TextUtils.isEmpty(this.k)) {
            this.k = Constants.COLLATION_STANDARD;
        }
        return this.k;
    }

    public final boolean h() {
        return this.c == 1;
    }

    public final String[] i() {
        String[] strArr = this.l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.e)) {
            this.l = d(mv2.u(this.e));
        }
        return (String[]) this.l.clone();
    }

    public lv2(a aVar) {
        this.c = 1;
        this.l = null;
        this.g = aVar.a;
        this.h = aVar.b;
        this.j = aVar.c;
        this.i = aVar.d;
        this.c = aVar.e ? 1 : 0;
        this.k = aVar.f;
        this.l = aVar.g;
        this.b = mv2.q(this.h);
        this.a = mv2.q(this.j);
        this.d = mv2.q(this.i);
        this.e = mv2.q(b(this.l));
        this.f = mv2.q(this.k);
    }
}
