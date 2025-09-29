package com.luck.picture.lib.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$string;
import defpackage.e12;
import defpackage.h12;
import defpackage.h82;
import defpackage.i12;
import defpackage.lk2;
import defpackage.mf;
import defpackage.xl1;
import defpackage.yw;

/* loaded from: classes2.dex */
public class CompleteSelectView extends LinearLayout {
    public TextView a;
    public TextView b;
    public Animation c;
    public h12 d;

    public CompleteSelectView(Context context) {
        super(context);
        b();
    }

    public void a() {
        LayoutInflater.from(getContext()).inflate(R$layout.ps_complete_selected_layout, this);
    }

    public final void b() {
        a();
        setOrientation(0);
        this.a = (TextView) findViewById(R$id.ps_tv_select_num);
        this.b = (TextView) findViewById(R$id.ps_tv_complete);
        setGravity(16);
        this.c = AnimationUtils.loadAnimation(getContext(), R$anim.ps_anim_modal_in);
        this.d = i12.c().d();
    }

    public void c() {
        xl1 xl1Var = this.d.K0;
        e12 e12VarC = xl1Var.c();
        if (h82.c(e12VarC.K())) {
            setBackgroundResource(e12VarC.K());
        }
        String string = h82.c(e12VarC.N()) ? getContext().getString(e12VarC.N()) : e12VarC.L();
        if (h82.f(string)) {
            if (h82.e(string)) {
                this.b.setText(String.format(string, Integer.valueOf(this.d.g()), Integer.valueOf(this.d.k)));
            } else {
                this.b.setText(string);
            }
        }
        int iO = e12VarC.O();
        if (h82.b(iO)) {
            this.b.setTextSize(iO);
        }
        int iM = e12VarC.M();
        if (h82.c(iM)) {
            this.b.setTextColor(iM);
        }
        mf mfVarB = xl1Var.b();
        if (mfVarB.w()) {
            int iT = mfVarB.t();
            if (h82.c(iT)) {
                this.a.setBackgroundResource(iT);
            }
            int iV = mfVarB.v();
            if (h82.b(iV)) {
                this.a.setTextSize(iV);
            }
            int iU = mfVarB.u();
            if (h82.c(iU)) {
                this.a.setTextColor(iU);
            }
        }
    }

    public void setSelectedChange(boolean z) {
        xl1 xl1Var = this.d.K0;
        e12 e12VarC = xl1Var.c();
        if (this.d.g() > 0) {
            setEnabled(true);
            int iJ = e12VarC.J();
            if (h82.c(iJ)) {
                setBackgroundResource(iJ);
            } else {
                setBackgroundResource(R$drawable.ps_ic_trans_1px);
            }
            String string = h82.c(e12VarC.R()) ? getContext().getString(e12VarC.R()) : e12VarC.P();
            if (!h82.f(string)) {
                this.b.setText(getContext().getString(R$string.ps_completed));
            } else if (h82.e(string)) {
                this.b.setText(String.format(string, Integer.valueOf(this.d.g()), Integer.valueOf(this.d.k)));
            } else {
                this.b.setText(string);
            }
            int iS = e12VarC.S();
            if (h82.b(iS)) {
                this.b.setTextSize(iS);
            }
            int iQ = e12VarC.Q();
            if (h82.c(iQ)) {
                this.b.setTextColor(iQ);
            } else {
                this.b.setTextColor(yw.b(getContext(), R$color.ps_color_fa632d));
            }
            if (!xl1Var.b().w()) {
                this.a.setVisibility(8);
                return;
            }
            if (this.a.getVisibility() == 8 || this.a.getVisibility() == 4) {
                this.a.setVisibility(0);
            }
            if (TextUtils.equals(lk2.g(Integer.valueOf(this.d.g())), this.a.getText())) {
                return;
            }
            this.a.setText(lk2.g(Integer.valueOf(this.d.g())));
            this.d.getClass();
            this.a.startAnimation(this.c);
            return;
        }
        if (z && e12VarC.V()) {
            setEnabled(true);
            int iJ2 = e12VarC.J();
            if (h82.c(iJ2)) {
                setBackgroundResource(iJ2);
            } else {
                setBackgroundResource(R$drawable.ps_ic_trans_1px);
            }
            int iQ2 = e12VarC.Q();
            if (h82.c(iQ2)) {
                this.b.setTextColor(iQ2);
            } else {
                this.b.setTextColor(yw.b(getContext(), R$color.ps_color_9b));
            }
        } else {
            setEnabled(this.d.N);
            int iK = e12VarC.K();
            if (h82.c(iK)) {
                setBackgroundResource(iK);
            } else {
                setBackgroundResource(R$drawable.ps_ic_trans_1px);
            }
            int iM = e12VarC.M();
            if (h82.c(iM)) {
                this.b.setTextColor(iM);
            } else {
                this.b.setTextColor(yw.b(getContext(), R$color.ps_color_9b));
            }
        }
        this.a.setVisibility(8);
        String string2 = h82.c(e12VarC.N()) ? getContext().getString(e12VarC.N()) : e12VarC.L();
        if (!h82.f(string2)) {
            this.b.setText(getContext().getString(R$string.ps_please_select));
        } else if (h82.e(string2)) {
            this.b.setText(String.format(string2, Integer.valueOf(this.d.g()), Integer.valueOf(this.d.k)));
        } else {
            this.b.setText(string2);
        }
        int iO = e12VarC.O();
        if (h82.b(iO)) {
            this.b.setTextSize(iO);
        }
    }

    public CompleteSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    public CompleteSelectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b();
    }
}
