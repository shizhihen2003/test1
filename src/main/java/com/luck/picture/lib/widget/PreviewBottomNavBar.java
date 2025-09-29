package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.widget.BottomNavBar;
import defpackage.h82;
import defpackage.mf;

/* loaded from: classes2.dex */
public class PreviewBottomNavBar extends BottomNavBar {
    public PreviewBottomNavBar(Context context) {
        super(context);
    }

    @Override // com.luck.picture.lib.widget.BottomNavBar
    public void c() {
        this.a.setVisibility(8);
        this.b.setOnClickListener(this);
        TextView textView = this.b;
        this.d.getClass();
        textView.setVisibility(8);
    }

    @Override // com.luck.picture.lib.widget.BottomNavBar
    public void f() {
        super.f();
        mf mfVarB = this.d.K0.b();
        if (h82.c(mfVarB.l())) {
            setBackgroundColor(mfVarB.l());
        } else if (h82.b(mfVarB.e())) {
            setBackgroundColor(mfVarB.e());
        }
    }

    public TextView getEditor() {
        return this.b;
    }

    public void i(boolean z) {
        TextView textView = this.b;
        this.d.getClass();
        textView.setVisibility(8);
    }

    @Override // com.luck.picture.lib.widget.BottomNavBar, android.view.View.OnClickListener
    public void onClick(View view) {
        BottomNavBar.b bVar;
        super.onClick(view);
        if (view.getId() != R$id.ps_tv_editor || (bVar = this.e) == null) {
            return;
        }
        bVar.b();
    }

    public PreviewBottomNavBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PreviewBottomNavBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
