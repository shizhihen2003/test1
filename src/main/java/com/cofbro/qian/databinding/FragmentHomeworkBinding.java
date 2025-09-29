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
public final class FragmentHomeworkBinding implements ql2 {
    public final SmartRefreshLayout rflHomework;
    private final ConstraintLayout rootView;
    public final RecyclerView rvHomework;

    private FragmentHomeworkBinding(ConstraintLayout constraintLayout, SmartRefreshLayout smartRefreshLayout, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.rflHomework = smartRefreshLayout;
        this.rvHomework = recyclerView;
    }

    public static FragmentHomeworkBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.rfl_homework;
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) rl2.a(view, i);
        if (smartRefreshLayout != null) {
            i = R.id.rv_homework;
            RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
            if (recyclerView != null) {
                return new FragmentHomeworkBinding((ConstraintLayout) view, smartRefreshLayout, recyclerView);
            }
        }
        throw new NullPointerException(n72.a("7A2YVqldjKLTAZpQqUGO5oESgkC3E5zr1QzLbIQJyw==\n", "oWTrJcAz64I=\n").concat(view.getResources().getResourceName(i)));
    }

    public static FragmentHomeworkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentHomeworkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_homework, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
