package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.luck.picture.lib.R$drawable;
import defpackage.h82;
import defpackage.se2;

/* loaded from: classes2.dex */
public class PreviewTitleBar extends TitleBar {
    public PreviewTitleBar(Context context) {
        super(context);
    }

    @Override // com.luck.picture.lib.widget.TitleBar
    public void d() {
        super.d();
        se2 se2VarD = this.j.K0.d();
        if (h82.c(se2VarD.b())) {
            setBackgroundColor(se2VarD.b());
        } else if (h82.b(se2VarD.e())) {
            setBackgroundColor(se2VarD.e());
        }
        if (h82.c(se2VarD.c())) {
            this.b.setImageResource(se2VarD.c());
        }
        this.a.setOnClickListener(null);
        this.i.setOnClickListener(null);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.a.getLayoutParams();
        layoutParams.removeRule(17);
        layoutParams.addRule(14);
        this.a.setBackgroundResource(R$drawable.ps_ic_trans_1px);
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        this.i.setVisibility(8);
    }

    public PreviewTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PreviewTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
