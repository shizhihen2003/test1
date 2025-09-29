package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.cofbro.qian.R;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class qe2 extends AlertDialog {
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public Function1 e;
    public Function1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe2(Context context) {
        super(context);
        rt0.f(context, n72.a("3/yvLVNSSQ==\n", "vJPBWTYqPVk=\n"));
    }

    public static final void d(qe2 qe2Var, View view) {
        rt0.f(qe2Var, n72.a("VgNe2IRB\n", "Ims3q6BxBFE=\n"));
        Function1 function1 = qe2Var.e;
        if (function1 != null) {
            rt0.c(view);
            function1.invoke(view);
        }
    }

    public static final void e(qe2 qe2Var, View view) {
        rt0.f(qe2Var, n72.a("+NPHeeJ7\n", "jLuuCsZLtpw=\n"));
        Function1 function1 = qe2Var.f;
        if (function1 != null) {
            rt0.c(view);
            function1.invoke(view);
        }
    }

    public final void c() {
        this.a = (TextView) findViewById(R.id.tv_positive);
        this.b = (TextView) findViewById(R.id.tv_negative);
        this.c = (TextView) findViewById(R.id.tv_tip_dialog_title);
        this.d = (TextView) findViewById(R.id.tv_tip_dialog_content);
    }

    public final void f(String str) {
        rt0.f(str, n72.a("+yJIpg==\n", "j0cw0oYCFmQ=\n"));
        TextView textView = this.d;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    public final void g(Function1 function1) {
        rt0.f(function1, n72.a("wITAQSBDPiY=\n", "rO2zNUUtW1Q=\n"));
        this.f = function1;
    }

    public final void h(Function1 function1) {
        rt0.f(function1, n72.a("5plSrul6AOI=\n", "ivAh2owUZZA=\n"));
        this.e = function1;
    }

    public final void i(String str) {
        rt0.f(str, n72.a("KOKRZbKSQvwo\n", "XIvlCdfGJ4Q=\n"));
        TextView textView = this.c;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_tip);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (attributes != null) {
            attributes.width = getContext().getResources().getDisplayMetrics().widthPixels - 200;
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        c();
        TextView textView = this.a;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: oe2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qe2.d(this.a, view);
                }
            });
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: pe2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qe2.e(this.a, view);
                }
            });
        }
    }
}
