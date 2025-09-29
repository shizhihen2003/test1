package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityDevelopCommunicateBinding implements ql2 {
    public final ImageView backFinish;
    public final RecyclerView bundleListView;
    public final ConstraintLayout main;
    public final ImageView mysubscripe;
    private final ConstraintLayout rootView;
    public final TextView searchSubscrip;
    public final ConstraintLayout topBar;

    private ActivityDevelopCommunicateBinding(ConstraintLayout constraintLayout, ImageView imageView, RecyclerView recyclerView, ConstraintLayout constraintLayout2, ImageView imageView2, TextView textView, ConstraintLayout constraintLayout3) {
        this.rootView = constraintLayout;
        this.backFinish = imageView;
        this.bundleListView = recyclerView;
        this.main = constraintLayout2;
        this.mysubscripe = imageView2;
        this.searchSubscrip = textView;
        this.topBar = constraintLayout3;
    }

    public static ActivityDevelopCommunicateBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.back_finish;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.bundle_list_view;
            RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
            if (recyclerView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.mysubscripe;
                ImageView imageView2 = (ImageView) rl2.a(view, i);
                if (imageView2 != null) {
                    i = R.id.searchSubscrip;
                    TextView textView = (TextView) rl2.a(view, i);
                    if (textView != null) {
                        i = R.id.topBar;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) rl2.a(view, i);
                        if (constraintLayout2 != null) {
                            return new ActivityDevelopCommunicateBinding(constraintLayout, imageView, recyclerView, constraintLayout, imageView2, textView, constraintLayout2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("K/egUYJvEPAU+6JXgnMStEboukecIQC5Evbza687Vw==\n", "Zp7TIusBd9A=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityDevelopCommunicateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityDevelopCommunicateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_develop_communicate, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
