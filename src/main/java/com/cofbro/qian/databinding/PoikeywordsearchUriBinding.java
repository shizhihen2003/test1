package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class PoikeywordsearchUriBinding implements ql2 {
    private final RelativeLayout rootView;
    public final TextView snippet;
    public final TextView title;

    private PoikeywordsearchUriBinding(RelativeLayout relativeLayout, TextView textView, TextView textView2) {
        this.rootView = relativeLayout;
        this.snippet = textView;
        this.title = textView2;
    }

    public static PoikeywordsearchUriBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.snippet;
        TextView textView = (TextView) rl2.a(view, i);
        if (textView != null) {
            i = R.id.title;
            TextView textView2 = (TextView) rl2.a(view, i);
            if (textView2 != null) {
                return new PoikeywordsearchUriBinding((RelativeLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException(n72.a("KCPFQ7yeeugXL8dFvIJ4rEU831Wi0GqhESKWeZHKPQ==\n", "ZUq2MNXwHcg=\n").concat(view.getResources().getResourceName(i)));
    }

    public static PoikeywordsearchUriBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static PoikeywordsearchUriBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.poikeywordsearch_uri, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
