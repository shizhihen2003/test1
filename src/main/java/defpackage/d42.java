package defpackage;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.c;
import com.cofbro.qian.R;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class d42 extends c {
    public TextView a;
    public TextView b;
    public Function1 c;
    public Function1 d;

    public static final void o(d42 d42Var, View view) {
        rt0.f(d42Var, n72.a("Q2KWz55S\n", "Nwr/vLpi9z0=\n"));
        Function1 function1 = d42Var.c;
        if (function1 != null) {
            rt0.c(view);
            function1.invoke(view);
        }
    }

    public static final void p(d42 d42Var, View view) {
        rt0.f(d42Var, n72.a("gh2FRYJv\n", "9nXsNqZfb68=\n"));
        Function1 function1 = d42Var.d;
        if (function1 != null) {
            rt0.c(view);
            function1.invoke(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View decorView;
        rt0.f(layoutInflater, n72.a("BBvOAgU1SeI=\n", "bXWobmRBLJA=\n"));
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.setPadding(0, 0, 0, 0);
        }
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.width = -1;
        }
        if (attributes != null) {
            attributes.height = -2;
        }
        if (attributes != null) {
            attributes.gravity = 80;
        }
        if (attributes != null) {
            attributes.windowAnimations = R.style.BottomDialogAnimation;
        }
        if (window != null) {
            window.setAttributes(attributes);
        }
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable());
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.fragment_choose_sign_type, viewGroup, false);
        this.a = (TextView) viewInflate.findViewById(R.id.tv_sign_directly);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_sign_with_code);
        TextView textView = this.a;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: b42
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d42.o(this.a, view);
                }
            });
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: c42
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d42.p(this.a, view);
                }
            });
        }
        return viewInflate;
    }

    public final void q(Function1 function1) {
        rt0.f(function1, n72.a("BcqAjVhS0jA=\n", "aaPz+T08t0I=\n"));
        this.c = function1;
    }

    public final void r(Function1 function1) {
        rt0.f(function1, n72.a("78fcAbnAjnk=\n", "g66vddyu6ws=\n"));
        this.d = function1;
    }
}
