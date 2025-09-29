package defpackage;

import android.os.Handler;
import android.widget.TextView;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ItemAiChatBinding;

/* loaded from: classes.dex */
public final class a31 extends o10 implements Runnable {
    public final ItemAiChatBinding b;
    public final i3 c;
    public long d;
    public l3 e;
    public Handler f;
    public long g;
    public final StringBuilder i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a31(ItemAiChatBinding itemAiChatBinding, i3 i3Var) {
        super(itemAiChatBinding);
        rt0.f(itemAiChatBinding, n72.a("Y/SDokNAUQ==\n", "AZ3txiouNkc=\n"));
        rt0.f(i3Var, n72.a("I3hc1E2E5A==\n", "Qhw9pDnhlms=\n"));
        this.b = itemAiChatBinding;
        this.c = i3Var;
        this.d = 500L;
        this.i = new StringBuilder();
    }

    @Override // defpackage.o10
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void c(int i, l3 l3Var) {
        f(this.b.icon, R.mipmap.logo_2);
        this.e = l3Var;
        String strD = l3Var != null ? l3Var.d() : null;
        if (strD == null || strD.length() == 0) {
            this.b.message.setText("");
            j();
        } else {
            TextView textView = this.b.message;
            l3 l3Var2 = this.e;
            textView.setText(String.valueOf(l3Var2 != null ? l3Var2.d() : null));
        }
    }

    public final void i() {
        Handler handler = this.f;
        if (handler != null) {
            handler.removeCallbacks(this);
        }
        this.g = 0L;
        this.f = null;
    }

    public final void j() {
        if (this.f == null) {
            Handler handler = new Handler(e().getMainLooper());
            this.f = handler;
            handler.postDelayed(this, this.d);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.g >= 15000) {
            l3 l3Var = this.e;
            if (l3Var != null) {
                l3Var.g(n72.a("ZuOZBvpguUwPkL1shlHQFRbT6V/fJu9+avSKButyv2ctnK97h3jQ3q1b\n", "g3UN42PCVvA=\n"));
            }
            TextView textView = this.b.message;
            l3 l3Var2 = this.e;
            textView.setText(l3Var2 != null ? l3Var2.d() : null);
            i();
            return;
        }
        if (this.i.toString().length() < 6) {
            this.i.append(n72.a("eAo=\n", "WCRlj4KOhfA=\n"));
        } else {
            v72.f(this.i);
            this.i.append(n72.a("h8Y=\n", "p+hTQqjnFGA=\n"));
        }
        this.b.message.setText(this.i.toString());
        long j = this.g;
        long j2 = this.d;
        this.g = j + j2;
        Handler handler = this.f;
        if (handler != null) {
            handler.postDelayed(this, j2);
        }
    }
}
