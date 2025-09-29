package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import com.cofbro.qian.R;
import com.cofbro.qian.view.GestureInputView;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class xi0 extends AlertDialog {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi0(Context context) {
        super(context);
        rt0.f(context, n72.a("UGPQb5xu4Q==\n", "Mwy+G/kWlSo=\n"));
    }

    public final void a() {
        ((GestureInputView) findViewById(R.id.gestureInputView)).g();
    }

    public final void b(Function1 function1) {
        rt0.f(function1, n72.a("YRgw8rv1BaZEHzPzqt4OsA==\n", "CHZAh8+wa8I=\n"));
        ((GestureInputView) findViewById(R.id.gestureInputView)).setInputEndListener(function1);
    }

    public final void c(boolean z) {
        ((GestureInputView) findViewById(R.id.gestureInputView)).setTouchAble(z);
    }

    public final void d(boolean z) {
        ((GestureInputView) findViewById(R.id.gestureInputView)).setState(z ? GestureInputView.b.c : GestureInputView.b.d);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_gesture_input);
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
        if (window3 == null) {
            return;
        }
        window3.setAttributes(attributes);
    }
}
