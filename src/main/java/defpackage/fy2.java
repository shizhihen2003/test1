package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class fy2 extends gy2 {
    public int b;
    public long c;
    public String d;
    public Context e;

    public fy2(Context context, int i, String str, gy2 gy2Var) {
        super(gy2Var);
        this.b = i;
        this.d = str;
        this.e = context;
    }

    @Override // defpackage.gy2
    public final void b(boolean z) {
        super.b(z);
        if (z) {
            String str = this.d;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.c = jCurrentTimeMillis;
            kw2.d(this.e, str, String.valueOf(jCurrentTimeMillis));
        }
    }

    @Override // defpackage.gy2
    public final boolean c() {
        if (this.c == 0) {
            String strA = kw2.a(this.e, this.d);
            this.c = TextUtils.isEmpty(strA) ? 0L : Long.parseLong(strA);
        }
        return System.currentTimeMillis() - this.c >= ((long) this.b);
    }
}
