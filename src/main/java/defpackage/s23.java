package defpackage;

import android.text.TextUtils;
import com.amap.api.col.p0002sl.mt;

/* loaded from: classes.dex */
public final class s23 {
    public static s23 e;
    public mt a = null;
    public long b = 0;
    public long c = 0;
    public long d = 0;

    public static synchronized s23 b() {
        try {
            if (e == null) {
                e = new s23();
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }

    public final mt a(mt mtVar) {
        if (o33.o() - this.d > 30000) {
            this.a = mtVar;
            this.d = o33.o();
            return this.a;
        }
        this.d = o33.o();
        if (!z23.b(this.a) || !z23.b(mtVar)) {
            this.b = o33.o();
            this.a = mtVar;
            return mtVar;
        }
        if (mtVar.getTime() == this.a.getTime() && mtVar.getAccuracy() < 300.0f) {
            return mtVar;
        }
        if (mtVar.getProvider().equalsIgnoreCase("gps")) {
            this.b = o33.o();
            this.a = mtVar;
            return mtVar;
        }
        if (mtVar.S() != this.a.S()) {
            this.b = o33.o();
            this.a = mtVar;
            return mtVar;
        }
        if (!mtVar.f().equals(this.a.f()) && !TextUtils.isEmpty(mtVar.f())) {
            this.b = o33.o();
            this.a = mtVar;
            return mtVar;
        }
        float fC = o33.c(new double[]{mtVar.getLatitude(), mtVar.getLongitude(), this.a.getLatitude(), this.a.getLongitude()});
        float accuracy = this.a.getAccuracy();
        float accuracy2 = mtVar.getAccuracy();
        float f = accuracy2 - accuracy;
        long jO = o33.o();
        long j = jO - this.b;
        if ((accuracy < 101.0f && accuracy2 > 299.0f) || (accuracy > 299.0f && accuracy2 > 299.0f)) {
            long j2 = this.c;
            if (j2 == 0) {
                this.c = jO;
            } else if (jO - j2 > 30000) {
                this.b = jO;
                this.a = mtVar;
                this.c = 0L;
                return mtVar;
            }
            return this.a;
        }
        if (accuracy2 < 101.0f && accuracy > 299.0f) {
            this.b = jO;
            this.a = mtVar;
            this.c = 0L;
            return mtVar;
        }
        if (accuracy2 <= 299.0f) {
            this.c = 0L;
        }
        if (fC < 10.0f && fC > 0.1d && accuracy2 > 5.0f) {
            if (f < -300.0f && accuracy / accuracy2 >= 2.0f) {
                this.b = jO;
                this.a = mtVar;
                return mtVar;
            }
            return this.a;
        }
        if (f < 300.0f) {
            this.b = o33.o();
            this.a = mtVar;
            return mtVar;
        }
        if (j < 30000) {
            return this.a;
        }
        this.b = o33.o();
        this.a = mtVar;
        return mtVar;
    }
}
