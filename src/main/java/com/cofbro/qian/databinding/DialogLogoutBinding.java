package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class DialogLogoutBinding implements ql2 {
    public final Button btnCancel;
    public final Button btnConfirm;
    public final TextView confirmText;
    private final LinearLayout rootView;

    private DialogLogoutBinding(LinearLayout linearLayout, Button button, Button button2, TextView textView) {
        this.rootView = linearLayout;
        this.btnCancel = button;
        this.btnConfirm = button2;
        this.confirmText = textView;
    }

    public static DialogLogoutBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.btn_cancel;
        Button button = (Button) rl2.a(view, i);
        if (button != null) {
            i = R.id.btn_confirm;
            Button button2 = (Button) rl2.a(view, i);
            if (button2 != null) {
                i = R.id.confirmText;
                TextView textView = (TextView) rl2.a(view, i);
                if (textView != null) {
                    return new DialogLogoutBinding((LinearLayout) view, button, button2, textView);
                }
            }
        }
        throw new NullPointerException(n72.a("7LX1CJAmihXTufcOkDqIUYGq7x6OaJpc1bSmMr1yzQ==\n", "odyGe/lI7TU=\n").concat(view.getResources().getResourceName(i)));
    }

    public static DialogLogoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogLogoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_logout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
