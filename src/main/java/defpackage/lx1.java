package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Size;
import androidx.camera.core.f;
import androidx.camera.core.m;
import defpackage.ln;
import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class lx1 extends ul {
    public Size a;

    public lx1(Context context, int i) {
        d(context, i);
    }

    @Override // defpackage.ul
    public ln a(ln.a aVar) {
        return super.a(aVar);
    }

    @Override // defpackage.ul
    public f b(f.c cVar) {
        cVar.a(this.a);
        return super.b(cVar);
    }

    @Override // defpackage.ul
    public m c(m.a aVar) {
        return super.c(aVar);
    }

    public final void d(Context context, int i) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        w31.a(String.format(Locale.getDefault(), "displayMetrics: %dx%d", Integer.valueOf(i2), Integer.valueOf(i3)));
        if (i2 < i3) {
            float f = i3 / i2;
            int iMin = Math.min(i2, i);
            if (Math.abs(f - 1.3333334f) < Math.abs(f - 1.7777778f)) {
                this.a = new Size(iMin, Math.round(iMin * 1.3333334f));
            } else {
                this.a = new Size(iMin, Math.round(iMin * 1.7777778f));
            }
        } else {
            int iMin2 = Math.min(i3, i);
            float f2 = i2 / i3;
            if (Math.abs(f2 - 1.3333334f) < Math.abs(f2 - 1.7777778f)) {
                this.a = new Size(Math.round(iMin2 * 1.3333334f), iMin2);
            } else {
                this.a = new Size(Math.round(iMin2 * 1.7777778f), iMin2);
            }
        }
        w31.a("targetSize: " + this.a);
    }
}
