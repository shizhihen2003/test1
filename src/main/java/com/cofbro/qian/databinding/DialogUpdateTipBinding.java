package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class DialogUpdateTipBinding implements ql2 {
    public final CheckBox checkBox;
    private final ConstraintLayout rootView;
    public final TextView textView24;
    public final TextView tvUpdateDialogTip;
    public final TextView tvUpdateLater;
    public final TextView tvUpdateRightNow;

    private DialogUpdateTipBinding(ConstraintLayout constraintLayout, CheckBox checkBox, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.checkBox = checkBox;
        this.textView24 = textView;
        this.tvUpdateDialogTip = textView2;
        this.tvUpdateLater = textView3;
        this.tvUpdateRightNow = textView4;
    }

    public static DialogUpdateTipBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.check_box;
        CheckBox checkBox = (CheckBox) rl2.a(view, i);
        if (checkBox != null) {
            i = R.id.textView24;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.tv_update_dialog_tip;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    i = R.id.tv_update_later;
                    TextView textView3 = (TextView) rl2.a(view, i);
                    if (textView3 != null) {
                        i = R.id.tv_update_right_now;
                        TextView textView4 = (TextView) rl2.a(view, i);
                        if (textView4 != null) {
                            return new DialogUpdateTipBinding((ConstraintLayout) view, checkBox, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("DH5wSLt4IIAzcnJOu2QixGFhal6lNjDJNX8jcpYsZw==\n", "QRcDO9IWR6A=\n").concat(view.getResources().getResourceName(i)));
    }

    public static DialogUpdateTipBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogUpdateTipBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_update_tip, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
