package defpackage;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.entity.LocalMedia;

/* loaded from: classes2.dex */
public class ea extends wc {
    public final TextView p;

    public ea(View view, h12 h12Var) {
        super(view, h12Var);
        TextView textView = (TextView) view.findViewById(R$id.tv_duration);
        this.p = textView;
        e12 e12VarC = this.e.K0.c();
        int iH = e12VarC.h();
        if (h82.c(iH)) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(iH, 0, 0, 0);
        }
        int iK = e12VarC.k();
        if (h82.b(iK)) {
            textView.setTextSize(iK);
        }
        int iJ = e12VarC.j();
        if (h82.c(iJ)) {
            textView.setTextColor(iJ);
        }
        int iG = e12VarC.g();
        if (h82.c(iG)) {
            textView.setBackgroundResource(iG);
        }
        int[] iArrI = e12VarC.i();
        if (h82.a(iArrI) && (textView.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            ((RelativeLayout.LayoutParams) textView.getLayoutParams()).removeRule(12);
            for (int i : iArrI) {
                ((RelativeLayout.LayoutParams) this.p.getLayoutParams()).addRule(i);
            }
        }
    }

    @Override // defpackage.wc
    public void e(LocalMedia localMedia, int i) {
        super.e(localMedia, i);
        this.p.setText(qz.b(localMedia.n()));
    }

    @Override // defpackage.wc
    public void i(String str) {
        this.a.setImageResource(R$drawable.ps_audio_placeholder);
    }
}
