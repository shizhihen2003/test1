package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class b20 implements TextWatcher {
    public final EditText a;
    public final long b;
    public final Function0 c;
    public final Function0 d;
    public final Handler e;
    public long f;
    public boolean g;

    public b20(EditText editText, long j, Function0 function0, Function0 function02) {
        rt0.f(editText, n72.a("DtRlKKm5sPA=\n", "a7AMXP3cyIQ=\n"));
        rt0.f(function0, n72.a("wZN6CxIh\n", "oPAOYn1Pyfc=\n"));
        rt0.f(function02, n72.a("dsW+HNXsWfV8ypgcyQ==\n", "Gavqea2YGpk=\n"));
        this.a = editText;
        this.b = j;
        this.c = function0;
        this.d = function02;
        this.e = new Handler(Looper.getMainLooper());
    }

    public static final void b(b20 b20Var) {
        rt0.f(b20Var, n72.a("J7+/oXmA\n", "U9fW0l2wWGo=\n"));
        b20Var.c.invoke();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        Editable text = this.a.getText();
        rt0.e(text, n72.a("O0ow+ZRc5mtyAWqE\n", "XC9ErfEkkkM=\n"));
        if (text.length() == 0) {
            this.d.invoke();
        }
        String string2 = null;
        this.e.removeCallbacksAndMessages(null);
        if (editable != null && (string = editable.toString()) != null) {
            string2 = a82.G0(string).toString();
        }
        if (string2 == null || string2.length() == 0 || this.f == 0) {
            this.f = System.currentTimeMillis();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.f;
        long j2 = this.b;
        if (j >= j2) {
            this.g = true;
            this.c.invoke();
        } else {
            this.g = false;
            this.e.postDelayed(new a20(this), j2 - j);
        }
        this.f = jCurrentTimeMillis;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.f == 0) {
            this.f = System.currentTimeMillis();
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
