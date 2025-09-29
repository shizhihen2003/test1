package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.R$styleable;

/* loaded from: classes.dex */
public class m7 extends PopupWindow {
    public static final boolean b = false;
    public boolean a;

    public m7(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(context, attributeSet, i, i2);
    }

    public final void a(Context context, AttributeSet attributeSet, int i, int i2) {
        me2 me2VarV = me2.v(context, attributeSet, R$styleable.PopupWindow, i, i2);
        if (me2VarV.s(R$styleable.PopupWindow_overlapAnchor)) {
            b(me2VarV.a(R$styleable.PopupWindow_overlapAnchor, false));
        }
        setBackgroundDrawable(me2VarV.g(R$styleable.PopupWindow_android_popupBackground));
        me2VarV.w();
    }

    public final void b(boolean z) {
        if (b) {
            this.a = z;
        } else {
            dn1.a(this, z);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        if (b && this.a) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i, int i2, int i3, int i4) {
        if (b && this.a) {
            i2 -= view.getHeight();
        }
        super.update(view, i, i2, i3, i4);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
        if (b && this.a) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }
}
