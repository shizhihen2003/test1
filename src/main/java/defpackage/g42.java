package defpackage;

import android.graphics.PointF;
import android.view.View;

/* loaded from: classes2.dex */
public class g42 implements i02 {
    public PointF a;
    public i02 b;
    public boolean c = true;

    @Override // defpackage.i02
    public boolean a(View view) {
        i02 i02Var = this.b;
        return i02Var != null ? i02Var.a(view) : h52.b(view, this.a);
    }

    @Override // defpackage.i02
    public boolean b(View view) {
        i02 i02Var = this.b;
        return i02Var != null ? i02Var.b(view) : h52.a(view, this.a, this.c);
    }
}
