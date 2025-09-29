package com.cofbro.qian.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import defpackage.n72;
import defpackage.pi2;
import defpackage.rt0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class HandledScrollView extends NestedScrollView {
    public Function1 I;
    public float J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandledScrollView(Context context) {
        super(context);
        rt0.f(context, n72.a("DhJF2f/nSw==\n", "bX0rrZqfPys=\n"));
    }

    public final float getHandleScrollDy() {
        return this.J;
    }

    @Override // androidx.core.widget.NestedScrollView, defpackage.jd1
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        rt0.f(view, n72.a("BSbXlIcf\n", "cUel8+JrauA=\n"));
        rt0.f(iArr, n72.a("kc9xCjfWmMY=\n", "8qAfeUK7/aI=\n"));
        if (getScrollY() > this.J) {
            Function1 function1 = this.I;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        } else {
            Function1 function12 = this.I;
            if (function12 != null) {
                function12.invoke(Boolean.TRUE);
            }
        }
        if (i2 <= 0 || getScrollY() >= this.J) {
            return;
        }
        scrollBy(0, i2);
        iArr[1] = i2;
    }

    public final void setHandleScrollDy(float f) {
        this.J = f;
    }

    public final void setScrollTopListener(Function1<? super Boolean, pi2> function1) {
        rt0.f(function1, n72.a("ltuWzsLOfM2V9I3S2sdGx5c=\n", "5bjkoa6iKKI=\n"));
        this.I = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandledScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        rt0.f(context, n72.a("LAHoqnmDqA==\n", "T26G3hz73AE=\n"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandledScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        rt0.f(context, n72.a("8KEkmxoRaA==\n", "k85K739pHMs=\n"));
    }
}
