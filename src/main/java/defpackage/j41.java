package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.DialogLogoutBinding;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class j41 extends AlertDialog {
    public DialogLogoutBinding a;
    public Function0 b;
    public Function0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j41(Context context) {
        super(context, R.style.Dialog_Fullscreen);
        rt0.f(context, n72.a("n14tjK4MDA==\n", "/DFD+Mt0eE8=\n"));
    }

    public static final void d(j41 j41Var, View view) {
        rt0.f(j41Var, n72.a("WwMvNww1\n", "L2tGRCgFtp8=\n"));
        Function0 function0 = j41Var.b;
        if (function0 != null) {
        }
    }

    public static final void e(j41 j41Var, View view) {
        rt0.f(j41Var, n72.a("VnSeBjkb\n", "Ihz3dR0rzcE=\n"));
        Function0 function0 = j41Var.c;
        if (function0 != null) {
        }
    }

    public final DialogLogoutBinding c() {
        DialogLogoutBinding dialogLogoutBinding = this.a;
        if (dialogLogoutBinding != null) {
            return dialogLogoutBinding;
        }
        rt0.v(n72.a("fsP1b5XWfw==\n", "HKqbC/y4GMQ=\n"));
        return null;
    }

    public final void f(DialogLogoutBinding dialogLogoutBinding) {
        rt0.f(dialogLogoutBinding, n72.a("5Kdbhvr39Q==\n", "2NQ+8tfIy98=\n"));
        this.a = dialogLogoutBinding;
    }

    public final void g(Function0 function0) {
        rt0.f(function0, n72.a("9cXyRN8IgtP/x/dr0xe12vjB7g==\n", "lqScJ7pkwb8=\n"));
        this.b = function0;
    }

    public final void h(Function0 function0) {
        rt0.f(function0, n72.a("QLHJWrbSA+5Pt8RXk8kd2Uawwk4=\n", "I96nPN+gbq0=\n"));
        this.c = function0;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        DialogLogoutBinding dialogLogoutBindingInflate = DialogLogoutBinding.inflate(getLayoutInflater());
        rt0.e(dialogLogoutBindingInflate, n72.a("0eAGolWOGduWoE7n\n", "uI5gzjT6fPM=\n"));
        f(dialogLogoutBindingInflate);
        setContentView(c().getRoot());
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        c().btnCancel.setOnClickListener(new View.OnClickListener() { // from class: h41
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j41.d(this.a, view);
            }
        });
        c().btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: i41
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j41.e(this.a, view);
            }
        });
    }
}
