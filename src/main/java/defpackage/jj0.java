package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class jj0 implements ag2 {
    public final ag2 b;

    public jj0(ag2 ag2Var) {
        this.b = (ag2) qn1.d(ag2Var);
    }

    @Override // defpackage.ag2
    public px1 a(Context context, px1 px1Var, int i, int i2) {
        fj0 fj0Var = (fj0) px1Var.get();
        px1 geVar = new ge(fj0Var.e(), a.c(context).f());
        px1 px1VarA = this.b.a(context, geVar, i, i2);
        if (!geVar.equals(px1VarA)) {
            geVar.recycle();
        }
        fj0Var.m(this.b, (Bitmap) px1VarA.get());
        return px1Var;
    }

    @Override // defpackage.oz0
    public void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // defpackage.oz0
    public boolean equals(Object obj) {
        if (obj instanceof jj0) {
            return this.b.equals(((jj0) obj).b);
        }
        return false;
    }

    @Override // defpackage.oz0
    public int hashCode() {
        return this.b.hashCode();
    }
}
