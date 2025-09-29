package defpackage;

import android.os.Handler;
import android.text.Spanned;
import android.view.View;
import android.widget.TextView;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ItemAiChatBinding;

/* loaded from: classes.dex */
public final class k3 extends o10 implements Runnable {
    public final ItemAiChatBinding b;
    public Handler c;
    public l3 d;
    public String e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(ItemAiChatBinding itemAiChatBinding) {
        super(itemAiChatBinding);
        rt0.f(itemAiChatBinding, n72.a("3hzHgL1kYA==\n", "vHWp5NQKB0k=\n"));
        this.b = itemAiChatBinding;
        this.e = "";
    }

    public static final void o(k3 k3Var, String str, View view) {
        rt0.f(k3Var, n72.a("ZGrbT5AH\n", "EAKyPLQ3aqI=\n"));
        k3Var.l();
        k3Var.m(str);
    }

    public final void i(String str) {
        if (str == null || this.c != null) {
            return;
        }
        this.c = new Handler(e().getMainLooper());
        this.e = str;
        l3 l3Var = this.d;
        int iB = l3Var != null ? l3Var.b() : 0;
        this.f = iB;
        TextView textView = this.b.message;
        String strSubstring = this.e.substring(0, iB);
        rt0.e(strSubstring, n72.a("P3NTCESbWVMrLh9VHsA=\n", "TAYxezDpMD0=\n"));
        textView.setText(strSubstring);
        Handler handler = this.c;
        if (handler != null) {
            handler.postDelayed(this, 100L);
        }
    }

    @Override // defpackage.o10
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public void c(int i, l3 l3Var) {
        super.c(i, l3Var);
        this.d = l3Var;
        f(this.b.icon, R.mipmap.logo_2);
        l3 l3Var2 = this.d;
        if (l3Var2 != null && !l3Var2.e()) {
            l3 l3Var3 = this.d;
            i(l3Var3 != null ? l3Var3.d() : null);
            l3 l3Var4 = this.d;
            n(l3Var4 != null ? l3Var4.d() : null);
            return;
        }
        l3 l3Var5 = this.d;
        if (l3Var5 == null || !l3Var5.e()) {
            return;
        }
        l3 l3Var6 = this.d;
        m(l3Var6 != null ? l3Var6.d() : null);
        this.b.tvAiLoadingMsg.setVisibility(8);
    }

    public final void k() {
        Handler handler = this.c;
        if (handler != null) {
            handler.removeCallbacks(this);
        }
        this.c = null;
        this.f = 0;
    }

    public final void l() {
        k();
        this.b.tvAiLoadingMsg.setVisibility(8);
        l3 l3Var = this.d;
        if (l3Var != null) {
            l3Var.h(true);
        }
        l3 l3Var2 = this.d;
        if (l3Var2 == null) {
            return;
        }
        l3Var2.f(this.e.length() - 1);
    }

    public final void m(String str) {
        if (str != null) {
            u81 u81VarB = u81.b(e());
            rt0.e(u81VarB, n72.a("9LBez70pwoy57BI=\n", "l8I7rslM6qI=\n"));
            oe1 oe1VarC = u81VarB.c(str);
            rt0.e(oe1VarC, n72.a("BIz5PF98w49axA==\n", "dO2LTzpU7aE=\n"));
            Spanned spannedD = u81VarB.d(oe1VarC);
            rt0.e(spannedD, n72.a("zpIXY7XDLsiS2VA=\n", "vPd5B9CxBuY=\n"));
            u81VarB.e(this.b.message, spannedD);
        }
    }

    public final void n(final String str) {
        if (str != null) {
            this.b.tvAiLoadingMsg.setVisibility(0);
            this.b.tvAiLoadingMsg.setOnClickListener(new View.OnClickListener() { // from class: j3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    k3.o(this.a, str, view);
                }
            });
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f >= this.e.length()) {
            l();
            return;
        }
        TextView textView = this.b.message;
        String str = this.e;
        int i = this.f;
        this.f = i + 1;
        textView.append(String.valueOf(c82.H0(str, i)));
        l3 l3Var = this.d;
        if (l3Var != null) {
            l3Var.f(this.f);
        }
        Handler handler = this.c;
        if (handler != null) {
            handler.postDelayed(this, 100L);
        }
    }
}
