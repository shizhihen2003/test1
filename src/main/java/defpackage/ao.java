package defpackage;

import android.view.View;
import android.widget.TextView;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$string;

/* loaded from: classes2.dex */
public class ao extends wc {
    public ao(View view) {
        super(view);
        TextView textView = (TextView) view.findViewById(R$id.tvCamera);
        h12 h12VarD = i12.c().d();
        this.e = h12VarD;
        e12 e12VarC = h12VarD.K0.c();
        int iA = e12VarC.a();
        if (h82.c(iA)) {
            textView.setBackgroundColor(iA);
        }
        int iB = e12VarC.b();
        if (h82.c(iB)) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, iB, 0, 0);
        }
        String string = h82.c(e12VarC.e()) ? view.getContext().getString(e12VarC.e()) : e12VarC.c();
        if (h82.f(string)) {
            textView.setText(string);
        } else if (this.e.a == f12.b()) {
            textView.setText(view.getContext().getString(R$string.ps_tape));
        }
        int iF = e12VarC.f();
        if (h82.b(iF)) {
            textView.setTextSize(iF);
        }
        int iD = e12VarC.d();
        if (h82.c(iD)) {
            textView.setTextColor(iD);
        }
    }
}
