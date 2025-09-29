package defpackage;

import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* loaded from: classes.dex */
public class ud implements yx1 {
    public final ee a;
    public final yx1 b;

    public ud(ee eeVar, yx1 yx1Var) {
        this.a = eeVar;
        this.b = yx1Var;
    }

    @Override // defpackage.yx1
    public x80 b(ji1 ji1Var) {
        return this.b.b(ji1Var);
    }

    @Override // defpackage.y80
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(px1 px1Var, File file, ji1 ji1Var) {
        return this.b.a(new ge(((BitmapDrawable) px1Var.get()).getBitmap(), this.a), file, ji1Var);
    }
}
