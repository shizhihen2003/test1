package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import defpackage.eg2;

/* loaded from: classes.dex */
public abstract class er0 extends zm2 implements eg2.a {
    public Animatable i;

    public er0(ImageView imageView) {
        super(imageView);
    }

    @Override // defpackage.rb2
    public void d(Object obj, eg2 eg2Var) {
        if (eg2Var == null || !eg2Var.a(obj, this)) {
            r(obj);
        } else {
            o(obj);
        }
    }

    @Override // defpackage.zc, defpackage.rb2
    public void h(Drawable drawable) {
        super.h(drawable);
        r(null);
        p(drawable);
    }

    @Override // defpackage.p11
    public void i() {
        Animatable animatable = this.i;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // defpackage.zm2, defpackage.zc, defpackage.rb2
    public void j(Drawable drawable) {
        super.j(drawable);
        r(null);
        p(drawable);
    }

    @Override // defpackage.zm2, defpackage.zc, defpackage.rb2
    public void l(Drawable drawable) {
        super.l(drawable);
        Animatable animatable = this.i;
        if (animatable != null) {
            animatable.stop();
        }
        r(null);
        p(drawable);
    }

    public final void o(Object obj) {
        if (!(obj instanceof Animatable)) {
            this.i = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.i = animatable;
        animatable.start();
    }

    @Override // defpackage.p11
    public void onStart() {
        Animatable animatable = this.i;
        if (animatable != null) {
            animatable.start();
        }
    }

    public void p(Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }

    public abstract void q(Object obj);

    public final void r(Object obj) {
        q(obj);
        o(obj);
    }
}
