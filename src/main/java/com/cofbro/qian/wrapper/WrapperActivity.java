package com.cofbro.qian.wrapper;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import cn.leancloud.utils.NotificationCompat;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ActivityWrapperBinding;
import com.cofbro.qian.wrapper.WrapperActivity;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import defpackage.em0;
import defpackage.fc2;
import defpackage.n72;
import defpackage.nt;
import defpackage.oq2;
import defpackage.rt0;

/* loaded from: classes.dex */
public final class WrapperActivity extends AppCompatActivity {
    public ActivityWrapperBinding a;
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";

    private final void L() {
        String stringExtra = getIntent().getStringExtra(n72.a("ye0jAe4tGRs=\n", "qoJWc51IUH8=\n"));
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.b = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(n72.a("qEIq8w+FLw==\n", "yy5LgHzMS10=\n"));
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.c = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra(n72.a("8z5A\n", "kE4pIO4LR6w=\n"));
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.d = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra(n72.a("GdF4U7qmIW4X2w==\n", "er4NIcnDbw8=\n"));
        this.e = stringExtra4 != null ? stringExtra4 : "";
    }

    private final void N() throws Resources.NotFoundException {
        M();
        O();
    }

    public static final void P(WrapperActivity wrapperActivity, TabLayout.Tab tab, int i) throws Resources.NotFoundException {
        rt0.f(wrapperActivity, n72.a("IWdL94hP\n", "VQ8ihKx/Ivo=\n"));
        rt0.f(tab, n72.a("FcA6\n", "YaFYzwT631M=\n"));
        if (i == 0) {
            tab.setText(wrapperActivity.getResources().getString(R.string.sign_active_task));
        } else {
            if (i != 1) {
                return;
            }
            tab.setText(wrapperActivity.getResources().getString(R.string.all_homework));
        }
    }

    private final void y() throws Resources.NotFoundException {
        L();
        N();
    }

    public final String H() {
        return this.c;
    }

    public final String I() {
        return this.b;
    }

    public final String J() {
        return this.e;
    }

    public final String K() {
        return this.d;
    }

    public final void M() {
        getWindow().setFlags(NotificationCompat.FLAG_GROUP_SUMMARY, NotificationCompat.FLAG_GROUP_SUMMARY);
    }

    public final void O() throws Resources.NotFoundException {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        rt0.e(supportFragmentManager, n72.a("FXiEVnMIydUAabZ3Zx/U3xxpvWRoGd7fADXeKyhR\n", "ch3wBQZ4ubo=\n"));
        Lifecycle lifecycle = getLifecycle();
        rt0.e(lifecycle, n72.a("WC2uclCOM+0BKbJlEYdko0pk5S8=\n", "ZErLBn3iWos=\n"));
        oq2 oq2Var = new oq2(supportFragmentManager, lifecycle);
        oq2Var.v(nt.i(new fc2(), new em0()));
        ActivityWrapperBinding activityWrapperBinding = this.a;
        if (activityWrapperBinding != null) {
            activityWrapperBinding.viewPager.setAdapter(oq2Var);
            new TabLayoutMediator(activityWrapperBinding.tabLayout, activityWrapperBinding.viewPager, new TabLayoutMediator.TabConfigurationStrategy() { // from class: nq2
                @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
                public final void onConfigureTab(TabLayout.Tab tab, int i) throws Resources.NotFoundException {
                    WrapperActivity.P(this.a, tab, i);
                }
            }).attach();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        ActivityWrapperBinding activityWrapperBindingInflate = ActivityWrapperBinding.inflate(getLayoutInflater(), null, false);
        this.a = activityWrapperBindingInflate;
        setContentView(activityWrapperBindingInflate != null ? activityWrapperBindingInflate.getRoot() : null);
        y();
    }
}
