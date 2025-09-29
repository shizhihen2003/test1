package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class ao2 extends AlertDialog {
    public ConstraintLayout a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public Function1 g;
    public Function1 i;
    public Function1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao2(Context context) {
        super(context);
        rt0.f(context, n72.a("xMDgLoCa7g==\n", "p6+OWuXimuY=\n"));
    }

    public static final void e(ao2 ao2Var, View view) {
        rt0.f(ao2Var, n72.a("RHP2qSz6\n", "MBuf2gjKsgc=\n"));
        Function1 function1 = ao2Var.g;
        if (function1 != null) {
            rt0.c(view);
            function1.invoke(view);
        }
    }

    public static final void f(ao2 ao2Var, View view) {
        rt0.f(ao2Var, n72.a("DTPr0i4K\n", "eVuCoQo6zX4=\n"));
        Function1 function1 = ao2Var.i;
        if (function1 != null) {
            rt0.c(view);
            function1.invoke(view);
        }
    }

    public static final void g(ao2 ao2Var, View view) {
        rt0.f(ao2Var, n72.a("s9Nb9gFX\n", "x7syhSVnh9o=\n"));
        Function1 function1 = ao2Var.j;
        if (function1 != null) {
            rt0.c(view);
            function1.invoke(view);
        }
    }

    public final void d() {
        TextView textView = this.c;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: xn2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ao2.e(this.a, view);
                }
            });
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: yn2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ao2.f(this.a, view);
                }
            });
        }
        TextView textView3 = this.b;
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: zn2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ao2.g(this.a, view);
                }
            });
        }
    }

    public final ConstraintLayout h() {
        return this.a;
    }

    public final TextView i() {
        return this.b;
    }

    public final void j() {
        this.c = (TextView) findViewById(R.id.tv_cookie_sign_positive);
        this.d = (TextView) findViewById(R.id.tv_cookie_sign_negative);
        this.b = (TextView) findViewById(R.id.tv_tip_sure);
        this.a = (ConstraintLayout) findViewById(R.id.cs_bottom);
        this.e = (TextView) findViewById(R.id.tv_cookie_sign_dialog_title);
        this.f = (TextView) findViewById(R.id.tv_cookie_sign_dialog_content);
    }

    public final void k(String str) {
        rt0.f(str, n72.a("9XoGYMTwoiniZwF6xg==\n", "lhVoFKGe1no=\n"));
        TextView textView = this.f;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    public final void l(Function1 function1) {
        rt0.f(function1, n72.a("csI0fOz/siY=\n", "HqtHCImR11Q=\n"));
        this.i = function1;
    }

    public final void m(Function1 function1) {
        rt0.f(function1, n72.a("WswC0LMkP4Y=\n", "NqVxpNZKWvQ=\n"));
        this.g = function1;
    }

    public final void n(Function1 function1) {
        rt0.f(function1, n72.a("ZM68yiuxl7g=\n", "CKfPvk7f8so=\n"));
        this.j = function1;
    }

    public final void o(String str) {
        rt0.f(str, n72.a("P9Vfll7dtB0i0kw=\n", "S7wr+juOwG8=\n"));
        TextView textView = this.e;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_wait);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (attributes != null) {
            attributes.width = getContext().getResources().getDisplayMetrics().widthPixels - 300;
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        j();
        d();
    }
}
