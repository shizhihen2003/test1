package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.TextView;
import com.cofbro.hymvvmutils.base.UtilsKt;
import com.cofbro.qian.R;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class la extends AlertDialog {
    public CheckBox a;
    public TextView b;
    public TextView c;
    public Function0 d;
    public Function0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(Context context) {
        super(context);
        rt0.f(context, n72.a("n+lTeVBpKA==\n", "/IY9DTURXBc=\n"));
    }

    public static final void d(la laVar, View view) {
        rt0.f(laVar, n72.a("+To7A2il\n", "jVJScEyVm/s=\n"));
        Function0 function0 = laVar.d;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void e(la laVar, View view) {
        rt0.f(laVar, n72.a("rAfVCIpJ\n", "2G+8e655p3U=\n"));
        Function0 function0 = laVar.e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void c() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: ja
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    la.d(this.a, view);
                }
            });
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: ka
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    la.e(this.a, view);
                }
            });
        }
    }

    public final void f() {
        CheckBox checkBox;
        Context context = getContext();
        rt0.e(context, n72.a("O46twMQ+7xMkn/GthX6y\n", "XOvZg6tQm3Y=\n"));
        String bySp = UtilsKt.getBySp(context, n72.a("P9TB6aCoXe06\n", "SqSliNTNCYQ=\n"));
        if (rt0.a(bySp, n72.a("Sw==\n", "eh8yLJGc10A=\n"))) {
            CheckBox checkBox2 = this.a;
            if (checkBox2 == null) {
                return;
            }
            checkBox2.setChecked(true);
            return;
        }
        if (!rt0.a(bySp, n72.a("zg==\n", "/rpwaR0+IAM=\n")) || (checkBox = this.a) == null) {
            return;
        }
        checkBox.setChecked(false);
    }

    public final void g() {
        this.a = (CheckBox) findViewById(R.id.check_box);
        this.b = (TextView) findViewById(R.id.tv_update_right_now);
        this.c = (TextView) findViewById(R.id.tv_update_later);
        f();
    }

    public final void h(Function0 function0) {
        rt0.f(function0, n72.a("7/cvb13X5kE=\n", "g55cGzi5gzM=\n"));
        this.e = function0;
    }

    public final void i(Function0 function0) {
        rt0.f(function0, n72.a("jGE4d2e7w0Y=\n", "4AhLAwLVpjQ=\n"));
        this.d = function0;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_update_tip);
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
        g();
        c();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CheckBox checkBox = this.a;
        if (checkBox != null && checkBox.isChecked()) {
            Context context = getContext();
            rt0.e(context, n72.a("5vwcM/U1R6X57UBetHUa\n", "gZlocJpbM8A=\n"));
            UtilsKt.saveUsedSp(context, n72.a("Y08ZR1iJhAlm\n", "Fj99Jizs0GA=\n"), n72.a("vA==\n", "jbN4Ca+h52Q=\n"));
            return;
        }
        CheckBox checkBox2 = this.a;
        if (checkBox2 == null || checkBox2.isChecked()) {
            return;
        }
        Context context2 = getContext();
        rt0.e(context2, n72.a("ZWUuEOStN9V6dHJ9pe1q\n", "AgBaU4vDQ7A=\n"));
        UtilsKt.saveUsedSp(context2, n72.a("UIgbdJngu0ZV\n", "Jfh/Fe2F7y8=\n"), n72.a("NA==\n", "BHxAlRi4OnE=\n"));
    }
}
