package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class DialogDownloadBinding implements ql2 {
    public final ProgressBar progressBar;
    private final ConstraintLayout rootView;
    public final TextView textView20;
    public final TextView textView25;
    public final TextView tvDownloadCancel;
    public final TextView txtStatus;

    private DialogDownloadBinding(ConstraintLayout constraintLayout, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.progressBar = progressBar;
        this.textView20 = textView;
        this.textView25 = textView2;
        this.tvDownloadCancel = textView3;
        this.txtStatus = textView4;
    }

    public static DialogDownloadBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.progressBar;
        ProgressBar progressBar = (ProgressBar) rl2.a(view, i);
        if (progressBar != null) {
            i = R.id.textView20;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.textView25;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    i = R.id.tv_download_cancel;
                    TextView textView3 = (TextView) rl2.a(view, i);
                    if (textView3 != null) {
                        i = R.id.txtStatus;
                        TextView textView4 = (TextView) rl2.a(view, i);
                        if (textView4 != null) {
                            return new DialogDownloadBinding((ConstraintLayout) view, progressBar, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("dUSL4g6ethxKSInkDoK0WBhbkfQQ0KZVTEXY2CPK8Q==\n", "OC34kWfw0Tw=\n").concat(view.getResources().getResourceName(i)));
    }

    public static DialogDownloadBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogDownloadBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_download, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
