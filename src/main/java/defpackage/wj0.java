package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* loaded from: classes.dex */
public class wj0 implements oz0 {
    public final jl0 b;
    public final URL c;
    public final String d;
    public String e;
    public URL f;
    public volatile byte[] g;
    public int h;

    public wj0(URL url) {
        this(url, jl0.b);
    }

    @Override // defpackage.oz0
    public void b(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.d;
        return str != null ? str : ((URL) qn1.d(this.c)).toString();
    }

    public final byte[] d() {
        if (this.g == null) {
            this.g = c().getBytes(oz0.a);
        }
        return this.g;
    }

    public Map e() {
        return this.b.a();
    }

    @Override // defpackage.oz0
    public boolean equals(Object obj) {
        if (!(obj instanceof wj0)) {
            return false;
        }
        wj0 wj0Var = (wj0) obj;
        return c().equals(wj0Var.c()) && this.b.equals(wj0Var.b);
    }

    public final String f() {
        if (TextUtils.isEmpty(this.e)) {
            String string = this.d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) qn1.d(this.c)).toString();
            }
            this.e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.e;
    }

    public final URL g() {
        if (this.f == null) {
            this.f = new URL(f());
        }
        return this.f;
    }

    public URL h() {
        return g();
    }

    @Override // defpackage.oz0
    public int hashCode() {
        if (this.h == 0) {
            int iHashCode = c().hashCode();
            this.h = iHashCode;
            this.h = (iHashCode * 31) + this.b.hashCode();
        }
        return this.h;
    }

    public String toString() {
        return c();
    }

    public wj0(String str) {
        this(str, jl0.b);
    }

    public wj0(URL url, jl0 jl0Var) {
        this.c = (URL) qn1.d(url);
        this.d = null;
        this.b = (jl0) qn1.d(jl0Var);
    }

    public wj0(String str, jl0 jl0Var) {
        this.c = null;
        this.d = qn1.b(str);
        this.b = (jl0) qn1.d(jl0Var);
    }
}
