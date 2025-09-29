package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class dy2 extends gy2 {
    public Context c;
    public boolean d;
    public int e;
    public int f;
    public String b = "iKey";
    public int g = 0;

    public dy2(Context context, boolean z, int i, int i2, String str) {
        f(context, z, i, i2, str, 0);
    }

    @Override // defpackage.gy2
    public final void a(int i) {
        if (bv2.L(this.c) == 1) {
            return;
        }
        String strC = mv2.c(System.currentTimeMillis(), "yyyyMMdd");
        String strA = kw2.a(this.c, this.b);
        if (!TextUtils.isEmpty(strA)) {
            String[] strArrSplit = strA.split("\\|");
            if (strArrSplit == null || strArrSplit.length < 2) {
                kw2.g(this.c, this.b);
            } else if (strC.equals(strArrSplit[0])) {
                i += Integer.parseInt(strArrSplit[1]);
            }
        }
        kw2.d(this.c, this.b, strC + "|" + i);
    }

    @Override // defpackage.gy2
    public final boolean c() {
        if (bv2.L(this.c) == 1) {
            return true;
        }
        if (!this.d) {
            return false;
        }
        String strA = kw2.a(this.c, this.b);
        if (TextUtils.isEmpty(strA)) {
            return true;
        }
        String[] strArrSplit = strA.split("\\|");
        if (strArrSplit != null && strArrSplit.length >= 2) {
            return !mv2.c(System.currentTimeMillis(), "yyyyMMdd").equals(strArrSplit[0]) || Integer.parseInt(strArrSplit[1]) < this.f;
        }
        kw2.g(this.c, this.b);
        return true;
    }

    @Override // defpackage.gy2
    public final int d() {
        int i;
        if ((bv2.L(this.c) == 1 || (i = this.e) <= 0) && ((i = this.g) <= 0 || i >= Integer.MAX_VALUE)) {
            i = Integer.MAX_VALUE;
        }
        gy2 gy2Var = this.a;
        return gy2Var != null ? Math.max(i, gy2Var.d()) : i;
    }

    public final void f(Context context, boolean z, int i, int i2, String str, int i3) {
        this.c = context;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.b = str;
        this.g = i3;
    }

    public dy2(Context context, boolean z, int i, int i2, String str, int i3) {
        f(context, z, i, i2, str, i3);
    }
}
