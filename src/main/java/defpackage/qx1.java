package defpackage;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.util.UriUtil;

/* loaded from: classes.dex */
public class qx1 implements vx1 {
    public final xx1 a;
    public final ee b;

    public qx1(xx1 xx1Var, ee eeVar) {
        this.a = xx1Var;
        this.b = eeVar;
    }

    @Override // defpackage.vx1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public px1 b(Uri uri, int i, int i2, ji1 ji1Var) {
        px1 px1VarB = this.a.b(uri, i, i2, ji1Var);
        if (px1VarB == null) {
            return null;
        }
        return m60.a(this.b, (Drawable) px1VarB.get(), i, i2);
    }

    @Override // defpackage.vx1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri, ji1 ji1Var) {
        return UriUtil.QUALIFIED_RESOURCE_SCHEME.equals(uri.getScheme());
    }
}
