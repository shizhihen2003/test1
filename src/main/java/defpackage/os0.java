package defpackage;

/* loaded from: classes.dex */
public class os0 implements Cloneable {
    public static b t = b.HTTP;
    public static String u = "";
    public long a = 2000;
    public long b = k33.f;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public boolean f = true;
    public boolean g = true;
    public a i = a.Hight_Accuracy;
    public boolean j = false;
    public boolean m = false;
    public boolean n = true;
    public boolean p = true;
    public boolean q = false;
    public boolean r = false;
    public boolean s = true;

    public enum a {
        Battery_Saving,
        Device_Sensors,
        Hight_Accuracy
    }

    public enum b {
        HTTP(0),
        HTTPS(1);

        public int a;

        b(int i) {
            this.a = i;
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public os0 clone() {
        try {
            super.clone();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return new os0().b(this);
    }

    public final os0 b(os0 os0Var) {
        this.a = os0Var.a;
        this.c = os0Var.c;
        this.i = os0Var.i;
        this.d = os0Var.d;
        this.j = os0Var.j;
        this.m = os0Var.m;
        this.e = os0Var.e;
        this.f = os0Var.f;
        this.b = os0Var.b;
        this.n = os0Var.n;
        this.p = os0Var.p;
        this.q = os0Var.q;
        this.r = os0Var.j();
        this.s = os0Var.l();
        return this;
    }

    public long c() {
        return this.b;
    }

    public long d() {
        return this.a;
    }

    public a e() {
        return this.i;
    }

    public b f() {
        return t;
    }

    public boolean g() {
        return this.e;
    }

    public boolean h() {
        return this.n;
    }

    public boolean i() {
        if (this.q) {
            return true;
        }
        return this.c;
    }

    public boolean j() {
        return this.r;
    }

    public boolean k() {
        return this.f;
    }

    public boolean l() {
        return this.s;
    }

    public os0 m(long j) {
        if (j <= 800) {
            j = 800;
        }
        this.a = j;
        return this;
    }

    public os0 n(a aVar) {
        this.i = aVar;
        return this;
    }

    public os0 o(boolean z) {
        this.c = z;
        return this;
    }

    public String toString() {
        return "interval:" + String.valueOf(this.a) + "#isOnceLocation:" + String.valueOf(this.c) + "#locationMode:" + String.valueOf(this.i) + "#isMockEnable:" + String.valueOf(this.d) + "#isKillProcess:" + String.valueOf(this.j) + "#isGpsFirst:" + String.valueOf(this.m) + "#isNeedAddress:" + String.valueOf(this.e) + "#isWifiActiveScan:" + String.valueOf(this.f) + "#httpTimeOut:" + String.valueOf(this.b) + "#isOffset:" + String.valueOf(this.n) + "#isLocationCacheEnable:" + String.valueOf(this.p) + "#isLocationCacheEnable:" + String.valueOf(this.p) + "#isOnceLocationLatest:" + String.valueOf(this.q) + "#sensorEnable:" + String.valueOf(this.r) + "#";
    }
}
