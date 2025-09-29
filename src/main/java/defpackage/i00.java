package defpackage;

import android.content.Context;
import defpackage.uv;

/* loaded from: classes.dex */
public final class i00 implements uv {
    public final Context a;
    public final uv.a b;

    public i00(Context context, uv.a aVar) {
        this.a = context.getApplicationContext();
        this.b = aVar;
    }

    @Override // defpackage.p11
    public void a() {
    }

    public final void c() {
        t42.a(this.a).d(this.b);
    }

    public final void g() {
        t42.a(this.a).e(this.b);
    }

    @Override // defpackage.p11
    public void i() {
        g();
    }

    @Override // defpackage.p11
    public void onStart() {
        c();
    }
}
