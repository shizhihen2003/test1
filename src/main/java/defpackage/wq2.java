package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class wq2 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public int e;
    public final yq2 f;
    public final ArrayList g;
    public final Object h;

    public wq2(int i, String str, String str2, String str3, int i2, yq2 yq2Var, ArrayList arrayList, Object obj) {
        rt0.f(str, n72.a("FwDh4IsYqA==\n", "bWmRrup1zfQ=\n"));
        rt0.f(str2, n72.a("6Qhs5MiFGbTnEGA=\n", "hmQIoqHpfMQ=\n"));
        rt0.f(str3, n72.a("VjRTJm4V2xNZJUw=\n", "OFEkYAd5vmM=\n"));
        rt0.f(yq2Var, n72.a("WphbNMgidw==\n", "IPErYLFSEog=\n"));
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = i2;
        this.f = yq2Var;
        this.g = arrayList;
        this.h = obj;
    }

    public final String a() {
        return this.d;
    }

    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.e;
    }

    public final Object d() {
        return this.h;
    }

    public final int e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wq2)) {
            return false;
        }
        wq2 wq2Var = (wq2) obj;
        return this.a == wq2Var.a && rt0.a(this.b, wq2Var.b) && rt0.a(this.c, wq2Var.c) && rt0.a(this.d, wq2Var.d) && this.e == wq2Var.e && this.f == wq2Var.f && rt0.a(this.g, wq2Var.g) && rt0.a(this.h, wq2Var.h);
    }

    public final ArrayList f() {
        return this.g;
    }

    public final String g() {
        return this.b;
    }

    public final yq2 h() {
        return this.f;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + Integer.hashCode(this.e)) * 31) + this.f.hashCode()) * 31;
        ArrayList arrayList = this.g;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Object obj = this.h;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final void i(int i) {
        this.e = i;
    }

    public String toString() {
        return n72.a("1SJkv17jBQrqOGe1X+gaUPsqZ5dl7xJF\n", "j0sU/DGOdXg=\n") + this.a + n72.a("pq1lSMyF7sDvsA==\n", "io0fIbzLj60=\n") + this.b + n72.a("FHaZEKymzBFdJpcIoN0=\n", "OFb2fMjgpX0=\n") + this.c + n72.a("ovAVtNvBVhbroBqlxLo=\n", "jtB70ayHP3o=\n") + this.d + n72.a("i8cH8EmaLm7U2g==\n", "p+d3gib5Sx0=\n") + this.e + n72.a("nvyU8U27pGnX4Q==\n", "stzumD3v3Rk=\n") + this.f + n72.a("qk1OP2HahPTnFAk=\n", "hm00VhGb9oY=\n") + this.g + n72.a("+NOtkOqvCeHp\n", "1PPe/5/daoQ=\n") + this.h + ')';
    }

    public /* synthetic */ wq2(int i, String str, String str2, String str3, int i2, yq2 yq2Var, ArrayList arrayList, Object obj, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i3 & 4) != 0 ? "" : str2, str3, (i3 & 16) != 0 ? 0 : i2, yq2Var, (i3 & 64) != 0 ? new ArrayList() : arrayList, (i3 & 128) != 0 ? null : obj);
    }
}
