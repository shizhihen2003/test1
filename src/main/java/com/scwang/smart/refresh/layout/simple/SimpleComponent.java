package com.scwang.smart.refresh.layout.simple;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.aw1;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.dw1;
import defpackage.ew1;
import defpackage.xv1;
import defpackage.z52;

/* loaded from: classes2.dex */
public abstract class SimpleComponent extends RelativeLayout implements xv1 {
    public View a;
    public z52 b;
    public xv1 c;

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleComponent(View view) {
        this(view, view instanceof xv1 ? (xv1) view : null);
    }

    public boolean a(boolean z) {
        xv1 xv1Var = this.c;
        return (xv1Var instanceof aw1) && ((aw1) xv1Var).a(z);
    }

    public void b(float f, int i, int i2) {
        xv1 xv1Var = this.c;
        if (xv1Var == null || xv1Var == this) {
            return;
        }
        xv1Var.b(f, i, i2);
    }

    public void c(cw1 cw1Var, int i, int i2) {
        xv1 xv1Var = this.c;
        if (xv1Var != null && xv1Var != this) {
            xv1Var.c(cw1Var, i, i2);
            return;
        }
        View view = this.a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.l) {
                cw1Var.e(this, ((SmartRefreshLayout.l) layoutParams).a);
            }
        }
    }

    public boolean d() {
        xv1 xv1Var = this.c;
        return (xv1Var == null || xv1Var == this || !xv1Var.d()) ? false : true;
    }

    public int e(dw1 dw1Var, boolean z) {
        xv1 xv1Var = this.c;
        if (xv1Var == null || xv1Var == this) {
            return 0;
        }
        return xv1Var.e(dw1Var, z);
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        return (obj instanceof xv1) && getView() == ((xv1) obj).getView();
    }

    public void f(dw1 dw1Var, int i, int i2) {
        xv1 xv1Var = this.c;
        if (xv1Var == null || xv1Var == this) {
            return;
        }
        xv1Var.f(dw1Var, i, i2);
    }

    public void g(boolean z, float f, int i, int i2, int i3) {
        xv1 xv1Var = this.c;
        if (xv1Var == null || xv1Var == this) {
            return;
        }
        xv1Var.g(z, f, i, i2, i3);
    }

    @Override // defpackage.xv1
    public z52 getSpinnerStyle() {
        int i;
        z52 z52Var = this.b;
        if (z52Var != null) {
            return z52Var;
        }
        xv1 xv1Var = this.c;
        if (xv1Var != null && xv1Var != this) {
            return xv1Var.getSpinnerStyle();
        }
        View view = this.a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.l) {
                z52 z52Var2 = ((SmartRefreshLayout.l) layoutParams).b;
                this.b = z52Var2;
                if (z52Var2 != null) {
                    return z52Var2;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                for (z52 z52Var3 : z52.i) {
                    if (z52Var3.c) {
                        this.b = z52Var3;
                        return z52Var3;
                    }
                }
            }
        }
        z52 z52Var4 = z52.d;
        this.b = z52Var4;
        return z52Var4;
    }

    @Override // defpackage.xv1
    public View getView() {
        View view = this.a;
        return view == null ? this : view;
    }

    public void h(dw1 dw1Var, int i, int i2) {
        xv1 xv1Var = this.c;
        if (xv1Var == null || xv1Var == this) {
            return;
        }
        xv1Var.h(dw1Var, i, i2);
    }

    public void i(dw1 dw1Var, ew1 ew1Var, ew1 ew1Var2) {
        xv1 xv1Var = this.c;
        if (xv1Var == null || xv1Var == this) {
            return;
        }
        if ((this instanceof aw1) && (xv1Var instanceof bw1)) {
            if (ew1Var.b) {
                ew1Var = ew1Var.b();
            }
            if (ew1Var2.b) {
                ew1Var2 = ew1Var2.b();
            }
        } else if ((this instanceof bw1) && (xv1Var instanceof aw1)) {
            if (ew1Var.a) {
                ew1Var = ew1Var.a();
            }
            if (ew1Var2.a) {
                ew1Var2 = ew1Var2.a();
            }
        }
        xv1 xv1Var2 = this.c;
        if (xv1Var2 != null) {
            xv1Var2.i(dw1Var, ew1Var, ew1Var2);
        }
    }

    public void setPrimaryColors(int... iArr) {
        xv1 xv1Var = this.c;
        if (xv1Var == null || xv1Var == this) {
            return;
        }
        xv1Var.setPrimaryColors(iArr);
    }

    public SimpleComponent(View view, xv1 xv1Var) {
        super(view.getContext(), null, 0);
        this.a = view;
        this.c = xv1Var;
        if ((this instanceof aw1) && (xv1Var instanceof bw1) && xv1Var.getSpinnerStyle() == z52.h) {
            xv1Var.getView().setScaleY(-1.0f);
            return;
        }
        if (this instanceof bw1) {
            xv1 xv1Var2 = this.c;
            if ((xv1Var2 instanceof aw1) && xv1Var2.getSpinnerStyle() == z52.h) {
                xv1Var.getView().setScaleY(-1.0f);
            }
        }
    }

    public SimpleComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
