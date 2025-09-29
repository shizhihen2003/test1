package defpackage;

import android.text.TextUtils;
import com.amap.api.col.p0002sl.lf;
import com.amap.api.location.AMapLocation;

/* loaded from: classes.dex */
public final class s03 {
    public lf a = null;
    public long b = 0;
    public long c = 0;
    public boolean d = true;
    public int e = 0;
    public long f = 0;
    public AMapLocation g = null;
    public long h = 0;

    public final lf a(lf lfVar) {
        if (l23.A() - this.f > 30000) {
            this.a = lfVar;
            this.f = l23.A();
            return this.a;
        }
        this.f = l23.A();
        if (!l23.p(this.a) || !l23.p(lfVar)) {
            this.b = l23.A();
            this.a = lfVar;
            return lfVar;
        }
        if (lfVar.getTime() == this.a.getTime() && lfVar.getAccuracy() < 300.0f) {
            return lfVar;
        }
        if ("gps".equals(lfVar.getProvider())) {
            this.b = l23.A();
            this.a = lfVar;
            return lfVar;
        }
        if (lfVar.M0() != this.a.M0()) {
            this.b = l23.A();
            this.a = lfVar;
            return lfVar;
        }
        if (lfVar.x() != null && !lfVar.x().equals(this.a.x()) && !TextUtils.isEmpty(lfVar.x())) {
            this.b = l23.A();
            this.a = lfVar;
            return lfVar;
        }
        this.e = lfVar.I();
        float fC = l23.c(lfVar, this.a);
        float accuracy = this.a.getAccuracy();
        float accuracy2 = lfVar.getAccuracy();
        float f = accuracy2 - accuracy;
        long jA = l23.A();
        long j = jA - this.b;
        boolean z = false;
        boolean z2 = accuracy <= 100.0f && accuracy2 > 299.0f;
        if (accuracy > 299.0f && accuracy2 > 299.0f) {
            z = true;
        }
        if (z2 || z) {
            long j2 = this.c;
            if (j2 == 0) {
                this.c = jA;
            } else if (jA - j2 > 30000) {
                this.b = jA;
                this.a = lfVar;
                this.c = 0L;
                return lfVar;
            }
            lf lfVarE = e(this.a);
            this.a = lfVarE;
            return lfVarE;
        }
        if (accuracy2 < 100.0f && accuracy > 299.0f) {
            this.b = jA;
            this.a = lfVar;
            this.c = 0L;
            return lfVar;
        }
        if (accuracy2 <= 299.0f) {
            this.c = 0L;
        }
        if (fC >= 10.0f || fC <= 0.1d || accuracy2 <= 5.0f) {
            if (f < 300.0f) {
                this.b = l23.A();
                this.a = lfVar;
                return lfVar;
            }
            if (j >= 30000) {
                this.b = l23.A();
                this.a = lfVar;
                return lfVar;
            }
            lf lfVarE2 = e(this.a);
            this.a = lfVarE2;
            return lfVarE2;
        }
        if (f >= -300.0f) {
            lf lfVarE3 = e(this.a);
            this.a = lfVarE3;
            return lfVarE3;
        }
        if (accuracy / accuracy2 >= 2.0f) {
            this.b = jA;
            this.a = lfVar;
            return lfVar;
        }
        lf lfVarE4 = e(this.a);
        this.a = lfVarE4;
        return lfVarE4;
    }

    public final AMapLocation b(AMapLocation aMapLocation) {
        if (!l23.q(aMapLocation)) {
            return aMapLocation;
        }
        long jA = l23.A() - this.h;
        this.h = l23.A();
        if (jA > 5000) {
            return aMapLocation;
        }
        AMapLocation aMapLocation2 = this.g;
        if (aMapLocation2 == null) {
            this.g = aMapLocation;
            return aMapLocation;
        }
        if (1 != aMapLocation2.I() && !"gps".equalsIgnoreCase(this.g.getProvider())) {
            this.g = aMapLocation;
            return aMapLocation;
        }
        if (this.g.getAltitude() == aMapLocation.getAltitude() && this.g.getLongitude() == aMapLocation.getLongitude()) {
            this.g = aMapLocation;
            return aMapLocation;
        }
        long jAbs = Math.abs(aMapLocation.getTime() - this.g.getTime());
        if (30000 < jAbs) {
            this.g = aMapLocation;
            return aMapLocation;
        }
        if (l23.c(aMapLocation, this.g) > (((this.g.getSpeed() + aMapLocation.getSpeed()) * jAbs) / 2000.0f) + ((this.g.getAccuracy() + aMapLocation.getAccuracy()) * 2.0f) + 3000.0f) {
            return this.g;
        }
        this.g = aMapLocation;
        return aMapLocation;
    }

    public final void c() {
        this.a = null;
        this.b = 0L;
        this.c = 0L;
        this.g = null;
        this.h = 0L;
    }

    public final void d(boolean z) {
        this.d = z;
    }

    public final lf e(lf lfVar) {
        if (l23.p(lfVar)) {
            if (!this.d || !b23.f(lfVar.getTime())) {
                lfVar.s0(this.e);
            } else if (lfVar.I() == 5 || lfVar.I() == 6) {
                lfVar.s0(4);
            }
        }
        return lfVar;
    }
}
