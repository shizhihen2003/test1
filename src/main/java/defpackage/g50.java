package defpackage;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes.dex */
public abstract class g50 {
    public final g50 a;

    public g50(g50 g50Var) {
        this.a = g50Var;
    }

    public static g50 b(Context context, Uri uri) {
        return new q42(null, context, uri);
    }

    public abstract boolean a();

    public abstract String c();

    public abstract String d();

    public abstract long e();
}
