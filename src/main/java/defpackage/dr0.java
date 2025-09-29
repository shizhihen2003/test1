package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.entity.LocalMedia;

/* loaded from: classes2.dex */
public class dr0 extends wc {
    public final ImageView p;
    public final TextView q;

    public dr0(View view, h12 h12Var) {
        super(view, h12Var);
        this.q = (TextView) view.findViewById(R$id.tv_media_tag);
        ImageView imageView = (ImageView) view.findViewById(R$id.ivEditor);
        this.p = imageView;
        e12 e12VarC = this.e.K0.c();
        int iM = e12VarC.m();
        if (h82.c(iM)) {
            imageView.setImageResource(iM);
        }
        int[] iArrL = e12VarC.l();
        if (h82.a(iArrL) && (imageView.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            ((RelativeLayout.LayoutParams) imageView.getLayoutParams()).removeRule(12);
            for (int i : iArrL) {
                ((RelativeLayout.LayoutParams) this.p.getLayoutParams()).addRule(i);
            }
        }
        int[] iArrW = e12VarC.w();
        if (h82.a(iArrW) && (this.q.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            ((RelativeLayout.LayoutParams) this.q.getLayoutParams()).removeRule(21);
            ((RelativeLayout.LayoutParams) this.q.getLayoutParams()).removeRule(12);
            for (int i2 : iArrW) {
                ((RelativeLayout.LayoutParams) this.q.getLayoutParams()).addRule(i2);
            }
        }
        int iV = e12VarC.v();
        if (h82.c(iV)) {
            this.q.setBackgroundResource(iV);
        }
        int iY = e12VarC.y();
        if (h82.b(iY)) {
            this.q.setTextSize(iY);
        }
        int iX = e12VarC.x();
        if (h82.c(iX)) {
            this.q.setTextColor(iX);
        }
    }

    @Override // defpackage.wc
    public void e(LocalMedia localMedia, int i) {
        super.e(localMedia, i);
        if (localMedia.F() && localMedia.E()) {
            this.p.setVisibility(0);
        } else {
            this.p.setVisibility(8);
        }
        this.q.setVisibility(0);
        if (ol1.g(localMedia.r())) {
            this.q.setText(this.d.getString(R$string.ps_gif_tag));
            return;
        }
        if (ol1.k(localMedia.r())) {
            this.q.setText(this.d.getString(R$string.ps_webp_tag));
        } else if (aa1.n(localMedia.B(), localMedia.p())) {
            this.q.setText(this.d.getString(R$string.ps_long_chart));
        } else {
            this.q.setVisibility(8);
        }
    }
}
