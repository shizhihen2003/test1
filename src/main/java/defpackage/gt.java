package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import com.cofbro.qian.R;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class gt extends AlertDialog {
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public EditText e;
    public Function1 f;
    public Function1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt(Context context) {
        super(context);
        rt0.f(context, n72.a("o+3iVen5uA==\n", "wIKMIYyBzAY=\n"));
    }

    public static final void e(gt gtVar, View view, boolean z) {
        Window window;
        rt0.f(gtVar, n72.a("mZQwsr70\n", "7fxZwZrEO3s=\n"));
        if (!z || (window = gtVar.getWindow()) == null) {
            return;
        }
        window.clearFlags(131072);
    }

    public static final void f(gt gtVar, View view) {
        rt0.f(gtVar, n72.a("H4lcV/TF\n", "a+E1JND1THQ=\n"));
        EditText editText = gtVar.e;
        String strValueOf = String.valueOf(editText != null ? editText.getText() : null);
        if (strValueOf.length() <= 0) {
            af2.g(n72.a("4WNGFqikWkGwOW5zybg1Jpl6qw==\n", "Cd3V8y0BvcM=\n"));
            return;
        }
        Function1 function1 = gtVar.f;
        if (function1 != null) {
            function1.invoke(strValueOf);
        }
    }

    public static final void g(gt gtVar, View view) {
        rt0.f(gtVar, n72.a("UpvopMjx\n", "JvOB1+zBhOg=\n"));
        Function1 function1 = gtVar.g;
        if (function1 != null) {
            rt0.c(view);
            function1.invoke(view);
        }
    }

    public final void d() {
        this.c = (TextView) findViewById(R.id.tv_positive);
        this.d = (TextView) findViewById(R.id.tv_negative);
        this.e = (EditText) findViewById(R.id.tv_code_input);
        this.a = (TextView) findViewById(R.id.tv_dialog_title);
        this.b = (TextView) findViewById(R.id.tv_dialog_content);
    }

    public final void h(String str) {
        rt0.f(str, n72.a("7kWRIA==\n", "miDpVBBeAX4=\n"));
        TextView textView = this.b;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    public final void i(String str) {
        rt0.f(str, n72.a("P4dIRA==\n", "S+IwMFpq0B4=\n"));
        EditText editText = this.e;
        if (editText == null) {
            return;
        }
        editText.setHint(str);
    }

    public final void j(Function1 function1) {
        rt0.f(function1, n72.a("7zsjdpam92g=\n", "g1JQAvPIkho=\n"));
        this.g = function1;
    }

    public final void k(Function1 function1) {
        rt0.f(function1, n72.a("mDw53qhh3xU=\n", "9FVKqs0Pumc=\n"));
        this.f = function1;
    }

    public final void l(String str) {
        rt0.f(str, n72.a("rdIkKdBW79Gt\n", "2btQRbUCiqk=\n"));
        TextView textView = this.a;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_code_input);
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
        EditText editText = this.e;
        if (editText != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: dt
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    gt.e(this.a, view, z);
                }
            });
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: et
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    gt.f(this.a, view);
                }
            });
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: ft
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    gt.g(this.a, view);
                }
            });
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(131072);
        }
    }
}
