package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.cofbro.qian.R;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class o50 extends AlertDialog {
    public ProgressBar a;
    public TextView b;
    public TextView c;
    public Function1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o50(Context context) {
        super(context);
        rt0.f(context, n72.a("aeL9knudzA==\n", "Co2T5h7luDU=\n"));
    }

    public static final void e(o50 o50Var, View view) {
        rt0.f(o50Var, n72.a("GTmiPZLF\n", "bVHLTrb1Zu0=\n"));
        Function1 function1 = o50Var.d;
        if (function1 != null) {
            rt0.c(view);
            function1.invoke(view);
        }
    }

    public final ProgressBar b() {
        return this.a;
    }

    public final TextView c() {
        return this.b;
    }

    public final void d() {
        this.a = (ProgressBar) findViewById(R.id.progressBar);
        this.c = (TextView) findViewById(R.id.tv_download_cancel);
        this.b = (TextView) findViewById(R.id.txtStatus);
    }

    public final void f(Function1 function1) {
        rt0.f(function1, n72.a("Gc+qNFGbIto=\n", "dabZQDT1R6g=\n"));
        this.d = function1;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_download);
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
        d();
        TextView textView = this.c;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: n50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    o50.e(this.a, view);
                }
            });
        }
    }
}
