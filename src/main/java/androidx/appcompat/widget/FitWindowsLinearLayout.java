package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.appcompat.widget.a;

/* loaded from: classes.dex */
public class FitWindowsLinearLayout extends LinearLayout implements a {
    public a.InterfaceC0008a a;

    public FitWindowsLinearLayout(Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        a.InterfaceC0008a interfaceC0008a = this.a;
        if (interfaceC0008a != null) {
            interfaceC0008a.a(rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.a
    public void setOnFitSystemWindowsListener(a.InterfaceC0008a interfaceC0008a) {
    }

    public FitWindowsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
