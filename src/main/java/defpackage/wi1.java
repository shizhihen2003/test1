package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* loaded from: classes.dex */
public final class wi1 {
    public final a a;

    public interface a {
        Surface a();

        void b(long j);

        void c(Surface surface);

        String d();

        void e();

        void f(String str);

        Object g();
    }

    public wi1(int i, Surface surface) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            this.a = new aj1(i, surface);
            return;
        }
        if (i2 >= 28) {
            this.a = new zi1(i, surface);
        } else if (i2 >= 26) {
            this.a = new yi1(i, surface);
        } else {
            this.a = new xi1(i, surface);
        }
    }

    public static wi1 h(Object obj) {
        if (obj == null) {
            return null;
        }
        int i = Build.VERSION.SDK_INT;
        a aVarL = i >= 33 ? aj1.l((OutputConfiguration) obj) : i >= 28 ? zi1.k((OutputConfiguration) obj) : i >= 26 ? yi1.j((OutputConfiguration) obj) : xi1.i((OutputConfiguration) obj);
        if (aVarL == null) {
            return null;
        }
        return new wi1(aVarL);
    }

    public void a(Surface surface) {
        this.a.c(surface);
    }

    public void b() {
        this.a.e();
    }

    public String c() {
        return this.a.d();
    }

    public Surface d() {
        return this.a.a();
    }

    public void e(String str) {
        this.a.f(str);
    }

    public boolean equals(Object obj) {
        if (obj instanceof wi1) {
            return this.a.equals(((wi1) obj).a);
        }
        return false;
    }

    public void f(long j) {
        this.a.b(j);
    }

    public Object g() {
        return this.a.g();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public wi1(a aVar) {
        this.a = aVar;
    }
}
