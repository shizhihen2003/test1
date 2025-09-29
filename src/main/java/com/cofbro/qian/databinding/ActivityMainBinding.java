package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityMainBinding implements ql2 {
    public final FrameLayout content;
    public final BottomNavigationView navigationBar;
    private final ConstraintLayout rootView;

    private ActivityMainBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, BottomNavigationView bottomNavigationView) {
        this.rootView = constraintLayout;
        this.content = frameLayout;
        this.navigationBar = bottomNavigationView;
    }

    public static ActivityMainBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.content;
        FrameLayout frameLayout = (FrameLayout) rl2.a(view, i);
        if (frameLayout != null) {
            i = R.id.navigation_bar;
            BottomNavigationView bottomNavigationView = (BottomNavigationView) rl2.a(view, i);
            if (bottomNavigationView != null) {
                return new ActivityMainBinding((ConstraintLayout) view, frameLayout, bottomNavigationView);
            }
        }
        throw new NullPointerException(n72.a("qCJ+UKuMdr2XLnxWq5B0+cU9ZEa1wmb0kSMtaobYMQ==\n", "5UsNI8LiEZ0=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityMainBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityMainBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_main, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
