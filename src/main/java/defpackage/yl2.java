package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* loaded from: classes.dex */
public class yl2 implements zl2 {
    public final ViewGroupOverlay a;

    public yl2(ViewGroup viewGroup) {
        this.a = viewGroup.getOverlay();
    }

    @Override // defpackage.mm2
    public void add(Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // defpackage.mm2
    public void remove(Drawable drawable) {
        this.a.remove(drawable);
    }

    @Override // defpackage.zl2
    public void add(View view) {
        this.a.add(view);
    }

    @Override // defpackage.zl2
    public void remove(View view) {
        this.a.remove(view);
    }
}
