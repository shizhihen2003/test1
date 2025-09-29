package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class n60 implements ag2 {
    public final ag2 b;
    public final boolean c;

    public n60(ag2 ag2Var, boolean z) {
        this.b = ag2Var;
        this.c = z;
    }

    @Override // defpackage.ag2
    public px1 a(Context context, px1 px1Var, int i, int i2) {
        ee eeVarF = a.c(context).f();
        Drawable drawable = (Drawable) px1Var.get();
        px1 px1VarA = m60.a(eeVarF, drawable, i, i2);
        if (px1VarA != null) {
            px1 px1VarA2 = this.b.a(context, px1VarA, i, i2);
            if (!px1VarA2.equals(px1VarA)) {
                return d(context, px1VarA2);
            }
            px1VarA2.recycle();
            return px1Var;
        }
        if (!this.c) {
            return px1Var;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // defpackage.oz0
    public void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    public ag2 c() {
        return this;
    }

    public final px1 d(Context context, px1 px1Var) {
        return b11.c(context.getResources(), px1Var);
    }

    @Override // defpackage.oz0
    public boolean equals(Object obj) {
        if (obj instanceof n60) {
            return this.b.equals(((n60) obj).b);
        }
        return false;
    }

    @Override // defpackage.oz0
    public int hashCode() {
        return this.b.hashCode();
    }
}
