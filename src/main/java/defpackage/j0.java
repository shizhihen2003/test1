package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes.dex */
public final class j0 extends ClickableSpan {
    public final int a;
    public final p1 b;
    public final int c;

    public j0(int i, p1 p1Var, int i2) {
        this.a = i;
        this.b = p1Var;
        this.c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.a);
        this.b.W(this.c, bundle);
    }
}
