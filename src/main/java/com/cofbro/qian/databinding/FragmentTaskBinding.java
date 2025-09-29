package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class FragmentTaskBinding implements ql2 {
    public final SmartRefreshLayout rflSignTask;
    private final ConstraintLayout rootView;
    public final RecyclerView rvSignTask;

    private FragmentTaskBinding(ConstraintLayout constraintLayout, SmartRefreshLayout smartRefreshLayout, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.rflSignTask = smartRefreshLayout;
        this.rvSignTask = recyclerView;
    }

    public static FragmentTaskBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.rfl_sign_task;
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) rl2.a(view, i);
        if (smartRefreshLayout != null) {
            i = R.id.rv_sign_task;
            RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
            if (recyclerView != null) {
                return new FragmentTaskBinding((ConstraintLayout) view, smartRefreshLayout, recyclerView);
            }
        }
        throw new NullPointerException(n72.a("LJJy7Y9HnrsTnnDrj1uc/0GNaPuRCY7yFZMh16IT2Q==\n", "YfsBnuYp+Zs=\n").concat(view.getResources().getResourceName(i)));
    }

    public static FragmentTaskBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentTaskBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_task, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
