package com.luck.picture.lib.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$string;
import defpackage.f12;
import defpackage.g20;
import defpackage.h12;
import defpackage.h82;
import defpackage.i12;
import defpackage.se2;
import defpackage.yw;

/* loaded from: classes2.dex */
public class TitleBar extends RelativeLayout implements View.OnClickListener {
    public RelativeLayout a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public MarqueeTextView e;
    public TextView f;
    public View g;
    public View i;
    public h12 j;
    public View m;
    public RelativeLayout n;
    public a p;

    public static class a {
        public abstract void a();

        public void b(View view) {
        }

        public void c() {
        }
    }

    public TitleBar(Context context) {
        super(context);
        c();
    }

    public void a() {
    }

    public void b() {
        LayoutInflater.from(getContext()).inflate(R$layout.ps_title_bar, this);
    }

    public void c() {
        Context context;
        int i;
        b();
        setClickable(true);
        setFocusable(true);
        this.j = i12.c().d();
        this.m = findViewById(R$id.top_status_bar);
        this.n = (RelativeLayout) findViewById(R$id.rl_title_bar);
        this.b = (ImageView) findViewById(R$id.ps_iv_left_back);
        this.a = (RelativeLayout) findViewById(R$id.ps_rl_album_bg);
        this.d = (ImageView) findViewById(R$id.ps_iv_delete);
        this.i = findViewById(R$id.ps_rl_album_click);
        this.e = (MarqueeTextView) findViewById(R$id.ps_tv_title);
        this.c = (ImageView) findViewById(R$id.ps_iv_arrow);
        this.f = (TextView) findViewById(R$id.ps_tv_cancel);
        this.g = findViewById(R$id.title_bar_line);
        this.b.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.a.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.i.setOnClickListener(this);
        setBackgroundColor(yw.b(getContext(), R$color.ps_color_grey));
        a();
        if (!TextUtils.isEmpty(this.j.c0)) {
            setTitle(this.j.c0);
            return;
        }
        if (this.j.a == f12.b()) {
            context = getContext();
            i = R$string.ps_all_audio;
        } else {
            context = getContext();
            i = R$string.ps_camera_roll;
        }
        setTitle(context.getString(i));
    }

    public void d() {
        if (this.j.K) {
            this.m.getLayoutParams().height = g20.i(getContext());
        }
        se2 se2VarD = this.j.K0.d();
        int iF = se2VarD.f();
        if (h82.b(iF)) {
            this.n.getLayoutParams().height = iF;
        } else {
            this.n.getLayoutParams().height = g20.a(getContext(), 48.0f);
        }
        if (this.g != null) {
            if (se2VarD.s()) {
                this.g.setVisibility(0);
                if (h82.c(se2VarD.g())) {
                    this.g.setBackgroundColor(se2VarD.g());
                }
            } else {
                this.g.setVisibility(8);
            }
        }
        int iE = se2VarD.e();
        if (h82.c(iE)) {
            setBackgroundColor(iE);
        }
        int iP = se2VarD.p();
        if (h82.c(iP)) {
            this.b.setImageResource(iP);
        }
        String string = h82.c(se2VarD.n()) ? getContext().getString(se2VarD.n()) : se2VarD.m();
        if (h82.f(string)) {
            this.e.setText(string);
        }
        int iR = se2VarD.r();
        if (h82.b(iR)) {
            this.e.setTextSize(iR);
        }
        int iQ = se2VarD.q();
        if (h82.c(iQ)) {
            this.e.setTextColor(iQ);
        }
        if (this.j.o0) {
            this.c.setImageResource(R$drawable.ps_ic_trans_1px);
        } else {
            int iO = se2VarD.o();
            if (h82.c(iO)) {
                this.c.setImageResource(iO);
            }
        }
        int iD = se2VarD.d();
        if (h82.c(iD)) {
            this.a.setBackgroundResource(iD);
        }
        if (se2VarD.t()) {
            this.f.setVisibility(8);
        } else {
            this.f.setVisibility(0);
            int iH = se2VarD.h();
            if (h82.c(iH)) {
                this.f.setBackgroundResource(iH);
            }
            String string2 = h82.c(se2VarD.k()) ? getContext().getString(se2VarD.k()) : se2VarD.i();
            if (h82.f(string2)) {
                this.f.setText(string2);
            }
            int iJ = se2VarD.j();
            if (h82.c(iJ)) {
                this.f.setTextColor(iJ);
            }
            int iL = se2VarD.l();
            if (h82.b(iL)) {
                this.f.setTextSize(iL);
            }
        }
        int iA = se2VarD.a();
        if (h82.c(iA)) {
            this.d.setBackgroundResource(iA);
        } else {
            this.d.setBackgroundResource(R$drawable.ps_ic_delete);
        }
    }

    public ImageView getImageArrow() {
        return this.c;
    }

    public ImageView getImageDelete() {
        return this.d;
    }

    public View getTitleBarLine() {
        return this.g;
    }

    public TextView getTitleCancelView() {
        return this.f;
    }

    public String getTitleText() {
        return this.e.getText().toString();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        int id = view.getId();
        if (id == R$id.ps_iv_left_back || id == R$id.ps_tv_cancel) {
            a aVar2 = this.p;
            if (aVar2 != null) {
                aVar2.a();
                return;
            }
            return;
        }
        if (id == R$id.ps_rl_album_bg || id == R$id.ps_rl_album_click) {
            a aVar3 = this.p;
            if (aVar3 != null) {
                aVar3.b(this);
                return;
            }
            return;
        }
        if (id != R$id.rl_title_bar || (aVar = this.p) == null) {
            return;
        }
        aVar.c();
    }

    public void setOnTitleBarListener(a aVar) {
        this.p = aVar;
    }

    public void setTitle(String str) {
        this.e.setText(str);
    }

    public TitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    public TitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c();
    }
}
