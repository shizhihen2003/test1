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
public final class pr1 extends AlertDialog {
    public TextView a;
    public Function1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr1(Context context) {
        super(context);
        rt0.f(context, n72.a("kOr1NDo9BQ==\n", "84WbQF9FcZM=\n"));
    }

    public static final void b(pr1 pr1Var, View view) {
        rt0.f(pr1Var, n72.a("8u6ZyxUM\n", "hobwuDE8wN8=\n"));
        Function1 function1 = pr1Var.b;
        if (function1 != null) {
            rt0.c(view);
            function1.invoke(view);
        }
    }

    public final void c(Function1 function1) {
        rt0.f(function1, n72.a("j6w14gvRVbM=\n", "48VGlm6/MME=\n"));
        this.b = function1;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_quick_answer_waiting);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (attributes != null) {
            attributes.width = getContext().getResources().getDisplayMetrics().widthPixels - 100;
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        TextView textView = (TextView) findViewById(R.id.tv_quick_answer_cancel);
        this.a = textView;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: or1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    pr1.b(this.a, view);
                }
            });
        }
    }
}
