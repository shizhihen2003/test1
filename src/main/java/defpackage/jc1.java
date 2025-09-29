package defpackage;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public class jc1 implements ag2 {
    public final Collection b;

    public jc1(ag2... ag2VarArr) {
        if (ag2VarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.b = Arrays.asList(ag2VarArr);
    }

    @Override // defpackage.ag2
    public px1 a(Context context, px1 px1Var, int i, int i2) {
        Iterator it = this.b.iterator();
        px1 px1Var2 = px1Var;
        while (it.hasNext()) {
            px1 px1VarA = ((ag2) it.next()).a(context, px1Var2, i, i2);
            if (px1Var2 != null && !px1Var2.equals(px1Var) && !px1Var2.equals(px1VarA)) {
                px1Var2.recycle();
            }
            px1Var2 = px1VarA;
        }
        return px1Var2;
    }

    @Override // defpackage.oz0
    public void b(MessageDigest messageDigest) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((ag2) it.next()).b(messageDigest);
        }
    }

    @Override // defpackage.oz0
    public boolean equals(Object obj) {
        if (obj instanceof jc1) {
            return this.b.equals(((jc1) obj).b);
        }
        return false;
    }

    @Override // defpackage.oz0
    public int hashCode() {
        return this.b.hashCode();
    }
}
