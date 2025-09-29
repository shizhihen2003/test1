package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* loaded from: classes.dex */
public class lm2 implements mm2 {
    public final ViewOverlay a;

    public lm2(View view) {
        this.a = view.getOverlay();
    }

    @Override // defpackage.mm2
    public void add(Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // defpackage.mm2
    public void remove(Drawable drawable) {
        this.a.remove(drawable);
    }
}
