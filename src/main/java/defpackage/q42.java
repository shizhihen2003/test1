package defpackage;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes.dex */
public class q42 extends g50 {
    public Context b;
    public Uri c;

    public q42(g50 g50Var, Context context, Uri uri) {
        super(g50Var);
        this.b = context;
        this.c = uri;
    }

    @Override // defpackage.g50
    public boolean a() {
        return i50.b(this.b, this.c);
    }

    @Override // defpackage.g50
    public String c() {
        return i50.c(this.b, this.c);
    }

    @Override // defpackage.g50
    public String d() {
        return i50.e(this.b, this.c);
    }

    @Override // defpackage.g50
    public long e() {
        return i50.f(this.b, this.c);
    }
}
