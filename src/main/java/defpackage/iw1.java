package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$style;

/* loaded from: classes2.dex */
public class iw1 extends Dialog implements View.OnClickListener {
    public final TextView a;
    public final TextView b;

    public interface a {
    }

    public iw1(Context context, String str) {
        super(context, R$style.Picture_Theme_Dialog);
        setContentView(R$layout.ps_remind_dialog);
        TextView textView = (TextView) findViewById(R$id.btnOk);
        this.a = textView;
        TextView textView2 = (TextView) findViewById(R$id.tv_content);
        this.b = textView2;
        textView2.setText(str);
        textView.setOnClickListener(this);
        b();
    }

    public static iw1 a(Context context, String str) {
        return new iw1(context, str);
    }

    public final void b() {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        attributes.gravity = 17;
        getWindow().setWindowAnimations(R$style.PictureThemeDialogWindowStyle);
        getWindow().setAttributes(attributes);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.btnOk) {
            dismiss();
        }
    }

    public void setOnDialogClickListener(a aVar) {
    }
}
