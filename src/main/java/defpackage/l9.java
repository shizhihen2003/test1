package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.camera.core.f;
import androidx.camera.core.m;
import defpackage.ln;
import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class l9 extends ul {
    public int a;

    public l9(Context context) {
        d(context);
    }

    @Override // defpackage.ul
    public ln a(ln.a aVar) {
        return super.a(aVar);
    }

    @Override // defpackage.ul
    public f b(f.c cVar) {
        cVar.l(this.a);
        return super.b(cVar);
    }

    @Override // defpackage.ul
    public m c(m.a aVar) {
        return super.c(aVar);
    }

    public final void d(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        w31.a(String.format(Locale.getDefault(), "displayMetrics: %dx%d", Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
        float fMax = Math.max(r0, r5) / Math.min(r0, r5);
        if (Math.abs(fMax - 1.3333334f) < Math.abs(fMax - 1.7777778f)) {
            this.a = 0;
        } else {
            this.a = 1;
        }
        w31.a("aspectRatio: " + this.a);
    }
}
