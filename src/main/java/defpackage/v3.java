package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public class v3 extends yb {
    public final float f;

    public v3(RecyclerView.h hVar) {
        this(hVar, 0.0f);
    }

    @Override // defpackage.yb
    public Animator[] b(View view) {
        return new Animator[]{ObjectAnimator.ofFloat(view, "alpha", this.f, 1.0f)};
    }

    public v3(RecyclerView.h hVar, float f) {
        super(hVar);
        this.f = f;
    }
}
