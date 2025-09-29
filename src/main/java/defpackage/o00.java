package defpackage;

import defpackage.dd0;

/* loaded from: classes2.dex */
public class o00 implements dd0.c {
    @Override // dd0.c
    public int a(String str, String str2, boolean z) {
        return z ? td0.K(td0.n("%sp%s@dir", str, str2)).hashCode() : td0.K(td0.n("%sp%s", str, str2)).hashCode();
    }

    @Override // dd0.c
    public int b(int i, String str, String str2, boolean z) {
        return a(str, str2, z);
    }
}
