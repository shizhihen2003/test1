package defpackage;

import android.os.Build;

/* loaded from: classes.dex */
public enum fw2 {
    MIUI(mv2.u("IeGlhb21p")),
    Flyme(mv2.u("IbWVpenU")),
    RH(mv2.u("IaHVhd2Vp")),
    ColorOS(mv2.u("Ib3Bwbw")),
    FuntouchOS(mv2.u("Idml2bw")),
    SmartisanOS(mv2.u("Mc21hcnRpc2Fu")),
    AmigoOS(mv2.u("IYW1pZ28")),
    EUI(mv2.u("IbGV0dg")),
    Sense(mv2.u("EaHRj")),
    LG(mv2.u("EbGdl")),
    Google(mv2.u("IZ29vZ2xl")),
    NubiaUI(mv2.u("IbnViaWE")),
    Other("");

    public String a;
    public int b;
    public String c;
    public String d;
    public String e = Build.MANUFACTURER;

    fw2(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final void b(int i) {
        this.b = i;
    }

    public final void c(String str) {
        this.c = str;
    }

    public final String d() {
        return this.c;
    }

    public final void e(String str) {
        this.d = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "ROM{name='" + name() + "',versionCode=" + this.b + ", versionName='" + this.d + "',ma=" + this.a + "',manufacturer=" + this.e + "'}";
    }
}
