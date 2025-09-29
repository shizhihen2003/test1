package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class h60 implements dy1 {
    public final ee a;
    public final dy1 b;
    public final dy1 c;

    public h60(ee eeVar, dy1 dy1Var, dy1 dy1Var2) {
        this.a = eeVar;
        this.b = dy1Var;
        this.c = dy1Var2;
    }

    public static px1 b(px1 px1Var) {
        return px1Var;
    }

    @Override // defpackage.dy1
    public px1 a(px1 px1Var, ji1 ji1Var) {
        Drawable drawable = (Drawable) px1Var.get();
        if (drawable instanceof BitmapDrawable) {
            return this.b.a(ge.c(((BitmapDrawable) drawable).getBitmap(), this.a), ji1Var);
        }
        if (drawable instanceof fj0) {
            return this.c.a(b(px1Var), ji1Var);
        }
        return null;
    }
}
