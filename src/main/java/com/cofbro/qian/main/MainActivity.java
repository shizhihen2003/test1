package com.cofbro.qian.main;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.k;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ActivityMainBinding;
import com.cofbro.qian.main.MainActivity;
import com.cofbro.qian.profile.ProfileFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import defpackage.af2;
import defpackage.et0;
import defpackage.hh;
import defpackage.n72;
import defpackage.qa;
import defpackage.rt0;
import defpackage.sk1;
import defpackage.tl2;
import defpackage.vo2;
import defpackage.wl0;
import defpackage.yh0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class MainActivity extends BaseActivity<MainViewModel, ActivityMainBinding> {
    public long a;
    public wl0 b;
    public yh0 c;
    public ProfileFragment d;
    public Fragment e;
    public int f = -1;

    private final void K() {
        ConstraintLayout root;
        ActivityMainBinding binding = getBinding();
        if (binding == null || (root = binding.getRoot()) == null) {
            return;
        }
        root.post(new Runnable() { // from class: z61
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.L(this.a);
            }
        });
    }

    public static final void L(MainActivity mainActivity) {
        et0 et0VarG;
        rt0.f(mainActivity, n72.a("9ILAs69q\n", "gOqpwItaaQ4=\n"));
        vo2 vo2VarI = tl2.I(mainActivity.getWindow().getDecorView());
        int i = (vo2VarI == null || (et0VarG = vo2VarI.g(vo2.m.d())) == null) ? 0 : et0VarG.d;
        mainActivity.R(i);
        mainActivity.P(i);
    }

    private final void N() {
        BottomNavigationView bottomNavigationView;
        FrameLayout frameLayout;
        ActivityMainBinding binding = getBinding();
        this.f = (binding == null || (frameLayout = binding.content) == null) ? -1 : frameLayout.getId();
        M();
        ActivityMainBinding binding2 = getBinding();
        if (binding2 == null || (bottomNavigationView = binding2.navigationBar) == null) {
            return;
        }
        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: y61
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return MainActivity.O(this.a, menuItem);
            }
        });
    }

    public static final boolean O(MainActivity mainActivity, MenuItem menuItem) {
        BottomNavigationView bottomNavigationView;
        rt0.f(mainActivity, n72.a("NT4rhd+y\n", "QVZC9vuCG+A=\n"));
        rt0.f(menuItem, n72.a("zZuRfQ==\n", "pO/0EF/Kdww=\n"));
        ActivityMainBinding binding = mainActivity.getBinding();
        if (binding != null && (bottomNavigationView = binding.navigationBar) != null && menuItem.getItemId() == bottomNavigationView.getSelectedItemId()) {
            return false;
        }
        int itemId = menuItem.getItemId();
        if (itemId == R.id.tab_home) {
            wl0 wl0Var = mainActivity.b;
            rt0.c(wl0Var);
            mainActivity.Q(wl0Var);
            return true;
        }
        if (itemId != R.id.tab_friend) {
            if (itemId != R.id.tab_profile) {
                return true;
            }
            if (mainActivity.d == null) {
                mainActivity.d = new ProfileFragment();
                k kVarO = mainActivity.getSupportFragmentManager().o();
                int i = mainActivity.f;
                ProfileFragment profileFragment = mainActivity.d;
                rt0.c(profileFragment);
                kVarO.b(i, profileFragment, n72.a("GPTaQwmf8rY659JIBZ3j\n", "SIa1JWDzl/A=\n")).g();
            }
            ProfileFragment profileFragment2 = mainActivity.d;
            rt0.c(profileFragment2);
            mainActivity.Q(profileFragment2);
            return true;
        }
        if (mainActivity.c == null) {
            mainActivity.c = new yh0();
            k kVarO2 = mainActivity.getSupportFragmentManager().o();
            int i2 = mainActivity.f;
            yh0 yh0Var = mainActivity.c;
            rt0.c(yh0Var);
            kVarO2.b(i2, yh0Var, n72.a("e36yNLFZ6b1ca7Y0sUk=\n", "PQzbUd89r88=\n")).g();
        }
        HashMap mapF = hh.a.f();
        String strA = n72.a("GCp1K9BWP7AfP3Er0EY=\n", "flgcTr4yecI=\n");
        yh0 yh0Var2 = mainActivity.c;
        rt0.c(yh0Var2);
        mapF.put(strA, yh0Var2);
        yh0 yh0Var3 = mainActivity.c;
        rt0.c(yh0Var3);
        mainActivity.Q(yh0Var3);
        return true;
    }

    private final void R(int i) {
        ConstraintLayout root;
        if (i > 80) {
            ActivityMainBinding binding = getBinding();
            ViewGroup.LayoutParams layoutParams = (binding == null || (root = binding.getRoot()) == null) ? null : root.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i;
            }
            ActivityMainBinding binding2 = getBinding();
            ConstraintLayout root2 = binding2 != null ? binding2.getRoot() : null;
            if (root2 == null) {
                return;
            }
            root2.setLayoutParams(marginLayoutParams);
        }
    }

    public final void M() {
        this.b = new wl0();
        k kVarO = getSupportFragmentManager().o();
        wl0 wl0Var = this.b;
        rt0.c(wl0Var);
        k kVarT = kVarO.t(wl0Var);
        int i = this.f;
        wl0 wl0Var2 = this.b;
        rt0.c(wl0Var2);
        kVarT.b(i, wl0Var2, n72.a("nrFbwl9MQri7u1jT\n", "1t42pxk+I98=\n")).g();
        this.e = this.b;
    }

    public final void P(int i) {
        BottomNavigationView bottomNavigationView;
        HashMap mapD = hh.a.d();
        String strA = n72.a("CZLMT7bjvm4Ztd1SvuaI\n", "a/24O9mO/A8=\n");
        ActivityMainBinding binding = getBinding();
        mapD.put(strA, String.valueOf((binding == null || (bottomNavigationView = binding.navigationBar) == null) ? null : Integer.valueOf(bottomNavigationView.getHeight() + i)));
    }

    public final void Q(Fragment fragment) {
        k kVarO = getSupportFragmentManager().o();
        rt0.e(kVarO, n72.a("LabGeJdxGkAhsMByjUwHT2ftjz/Q\n", "T8OhEfklaCE=\n"));
        kVarO.t(fragment);
        Fragment fragment2 = this.e;
        if (fragment2 != null) {
            kVarO.m(fragment2);
        }
        this.e = fragment;
        kVarO.g();
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        sk1 sk1Var = sk1.a;
        sk1Var.c(this);
        sk1Var.e(this);
        hh.a.a().put(n72.a("P54tyX2v/34EljDe\n", "cv9EpzzMixc=\n"), this);
        N();
        K();
        qa.j(new qa(this), false, null, null, 7, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (System.currentTimeMillis() - this.a <= 2000) {
            super.onBackPressed();
        } else {
            this.a = System.currentTimeMillis();
            af2.g(n72.a("GndUup2xIUl/F3X9+LhFFHhL\n", "//HZXBE4xfE=\n"));
        }
    }
}
