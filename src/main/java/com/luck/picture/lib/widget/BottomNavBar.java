package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.entity.LocalMedia;
import defpackage.g20;
import defpackage.h12;
import defpackage.h82;
import defpackage.i12;
import defpackage.il1;
import defpackage.mf;
import defpackage.yw;

/* loaded from: classes2.dex */
public class BottomNavBar extends RelativeLayout implements View.OnClickListener {
    public TextView a;
    public TextView b;
    public CheckBox c;
    public h12 d;
    public b e;

    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            BottomNavBar bottomNavBar = BottomNavBar.this;
            bottomNavBar.d.S = z;
            bottomNavBar.c.setChecked(BottomNavBar.this.d.S);
            b bVar = BottomNavBar.this.e;
            if (bVar != null) {
                bVar.a();
                if (z && BottomNavBar.this.d.g() == 0) {
                    BottomNavBar.this.e.c();
                }
            }
        }
    }

    public static class b {
        public abstract void a();

        public void b() {
        }

        public void c() {
        }

        public void d() {
        }
    }

    public BottomNavBar(Context context) {
        super(context);
        e();
    }

    public final void b() {
        if (!this.d.x0) {
            this.c.setText(getContext().getString(R$string.ps_default_original_image));
            return;
        }
        long jZ = 0;
        for (int i = 0; i < this.d.g(); i++) {
            jZ += ((LocalMedia) this.d.h().get(i)).z();
        }
        if (jZ <= 0) {
            this.c.setText(getContext().getString(R$string.ps_default_original_image));
        } else {
            this.c.setText(getContext().getString(R$string.ps_original_image, il1.f(jZ)));
        }
    }

    public void c() {
    }

    public void d() {
        View.inflate(getContext(), R$layout.ps_bottom_nav_bar, this);
    }

    public void e() {
        d();
        setClickable(true);
        setFocusable(true);
        this.d = i12.c().d();
        this.a = (TextView) findViewById(R$id.ps_tv_preview);
        this.b = (TextView) findViewById(R$id.ps_tv_editor);
        this.c = (CheckBox) findViewById(R$id.cb_original);
        this.a.setOnClickListener(this);
        this.b.setVisibility(8);
        setBackgroundColor(yw.b(getContext(), R$color.ps_color_grey));
        this.c.setChecked(this.d.S);
        this.c.setOnCheckedChangeListener(new a());
        c();
    }

    public void f() {
        h12 h12Var = this.d;
        if (h12Var.c) {
            setVisibility(8);
            return;
        }
        mf mfVarB = h12Var.K0.b();
        if (this.d.x0) {
            this.c.setVisibility(0);
            int iG = mfVarB.g();
            if (h82.c(iG)) {
                this.c.setButtonDrawable(iG);
            }
            String string = h82.c(mfVarB.j()) ? getContext().getString(mfVarB.j()) : mfVarB.h();
            if (h82.f(string)) {
                this.c.setText(string);
            }
            int iK = mfVarB.k();
            if (h82.b(iK)) {
                this.c.setTextSize(iK);
            }
            int i = mfVarB.i();
            if (h82.c(i)) {
                this.c.setTextColor(i);
            }
        }
        int iF = mfVarB.f();
        if (h82.b(iF)) {
            getLayoutParams().height = iF;
        } else {
            getLayoutParams().height = g20.a(getContext(), 46.0f);
        }
        int iE = mfVarB.e();
        if (h82.c(iE)) {
            setBackgroundColor(iE);
        }
        int iN = mfVarB.n();
        if (h82.c(iN)) {
            this.a.setTextColor(iN);
        }
        int iP = mfVarB.p();
        if (h82.b(iP)) {
            this.a.setTextSize(iP);
        }
        String string2 = h82.c(mfVarB.o()) ? getContext().getString(mfVarB.o()) : mfVarB.m();
        if (h82.f(string2)) {
            this.a.setText(string2);
        }
        String string3 = h82.c(mfVarB.c()) ? getContext().getString(mfVarB.c()) : mfVarB.a();
        if (h82.f(string3)) {
            this.b.setText(string3);
        }
        int iD = mfVarB.d();
        if (h82.b(iD)) {
            this.b.setTextSize(iD);
        }
        int iB = mfVarB.b();
        if (h82.c(iB)) {
            this.b.setTextColor(iB);
        }
        int iG2 = mfVarB.g();
        if (h82.c(iG2)) {
            this.c.setButtonDrawable(iG2);
        }
        String string4 = h82.c(mfVarB.j()) ? getContext().getString(mfVarB.j()) : mfVarB.h();
        if (h82.f(string4)) {
            this.c.setText(string4);
        }
        int iK2 = mfVarB.k();
        if (h82.b(iK2)) {
            this.c.setTextSize(iK2);
        }
        int i2 = mfVarB.i();
        if (h82.c(i2)) {
            this.c.setTextColor(i2);
        }
    }

    public void g() {
        this.c.setChecked(this.d.S);
    }

    public void h() {
        b();
        mf mfVarB = this.d.K0.b();
        if (this.d.g() <= 0) {
            this.a.setEnabled(false);
            int iN = mfVarB.n();
            if (h82.c(iN)) {
                this.a.setTextColor(iN);
            } else {
                this.a.setTextColor(yw.b(getContext(), R$color.ps_color_9b));
            }
            String string = h82.c(mfVarB.o()) ? getContext().getString(mfVarB.o()) : mfVarB.m();
            if (h82.f(string)) {
                this.a.setText(string);
                return;
            } else {
                this.a.setText(getContext().getString(R$string.ps_preview));
                return;
            }
        }
        this.a.setEnabled(true);
        int iR = mfVarB.r();
        if (h82.c(iR)) {
            this.a.setTextColor(iR);
        } else {
            this.a.setTextColor(yw.b(getContext(), R$color.ps_color_fa632d));
        }
        String string2 = h82.c(mfVarB.s()) ? getContext().getString(mfVarB.s()) : mfVarB.q();
        if (!h82.f(string2)) {
            this.a.setText(getContext().getString(R$string.ps_preview_num, Integer.valueOf(this.d.g())));
        } else if (h82.d(string2)) {
            this.a.setText(String.format(string2, Integer.valueOf(this.d.g())));
        } else {
            this.a.setText(string2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.e != null && view.getId() == R$id.ps_tv_preview) {
            this.e.d();
        }
    }

    public void setOnBottomNavBarListener(b bVar) {
        this.e = bVar;
    }

    public BottomNavBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e();
    }

    public BottomNavBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        e();
    }
}
