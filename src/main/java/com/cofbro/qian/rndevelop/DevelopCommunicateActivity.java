package com.cofbro.qian.rndevelop;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.qian.databinding.ActivityDevelopCommunicateBinding;
import com.cofbro.qian.rndevelop.DevelopCommunicateActivity;
import com.cofbro.qian.rndevelop.broadcast.BundleBroadcast;
import com.cofbro.qian.rndevelop.model.DevelopCommunicateViewModel;
import com.cofbro.qian.rndevelop.searchbundle.SearchBundleActivity;
import defpackage.e60;
import defpackage.hg;
import defpackage.ik2;
import defpackage.n72;
import defpackage.rt0;

/* loaded from: classes.dex */
public final class DevelopCommunicateActivity extends BaseActivity<DevelopCommunicateViewModel, ActivityDevelopCommunicateBinding> {
    public hg a;

    private final void K() {
        hg hgVar = new hg();
        hgVar.b();
        this.a = hgVar;
    }

    private final void L() {
        ImageView imageView;
        TextView textView;
        RecyclerView recyclerView;
        ConstraintLayout constraintLayout;
        ActivityDevelopCommunicateBinding binding = getBinding();
        if (binding != null && (constraintLayout = binding.topBar) != null) {
            int iA = ik2.a(this) + e60.a(this, 50);
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.height = iA;
            constraintLayout.setLayoutParams(layoutParams);
        }
        ActivityDevelopCommunicateBinding binding2 = getBinding();
        if (binding2 != null && (recyclerView = binding2.bundleListView) != null) {
            recyclerView.setAdapter(this.a);
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        }
        ActivityDevelopCommunicateBinding binding3 = getBinding();
        if (binding3 != null && (textView = binding3.searchSubscrip) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: l30
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DevelopCommunicateActivity.M(this.a, view);
                }
            });
        }
        ActivityDevelopCommunicateBinding binding4 = getBinding();
        if (binding4 == null || (imageView = binding4.backFinish) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: m30
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevelopCommunicateActivity.N(this.a, view);
            }
        });
    }

    public static final void M(DevelopCommunicateActivity developCommunicateActivity, View view) {
        rt0.f(developCommunicateActivity, n72.a("slBVoAs3\n", "xjg80y8H6iU=\n"));
        developCommunicateActivity.startActivityForResult(new Intent(developCommunicateActivity, (Class<?>) SearchBundleActivity.class), 101);
    }

    public static final void N(DevelopCommunicateActivity developCommunicateActivity, View view) {
        rt0.f(developCommunicateActivity, n72.a("nvyoGSCo\n", "6pTBagSYQO8=\n"));
        developCommunicateActivity.finish();
    }

    public final void O() {
        BundleBroadcast bundleBroadcast = new BundleBroadcast();
        IntentFilter intentFilter = new IntentFilter(n72.a("3WUacnrlcFbVZQple/g6Gd9/F297okQ5/0A/R1DTRj3sRz9DUMg=\n", "vAt+ABWMFHg=\n"));
        intentFilter.addDataScheme(n72.a("pQ5dO1rEIg==\n", "1W8+UDujRy8=\n"));
        registerReceiver(bundleBroadcast, intentFilter);
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        O();
        K();
        L();
    }
}
