package com.cofbro.qian.mapsetting;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.amap.api.services.help.Tip;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ActivityInputTipsBinding;
import com.cofbro.qian.mapsetting.viewmodel.InputTipViewModel;
import defpackage.ct0;
import defpackage.dt0;
import defpackage.n72;
import defpackage.pi2;
import defpackage.re2;
import defpackage.rt0;
import defpackage.u01;
import defpackage.wv;
import defpackage.ye2;
import defpackage.ys0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class InputTipsActivity extends BaseActivity<InputTipViewModel, ActivityInputTipsBinding> implements SearchView.m, ct0.a, View.OnClickListener {
    public static final a b = new a(null);
    public String a;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(String str) {
            if (str == null) {
                return true;
            }
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = rt0.h(str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            return str.subSequence(i, length + 1).toString().length() == 0;
        }
    }

    public static final class b extends u01 implements Function1 {
        public b() {
            super(1);
        }

        public final void a(Tip tip) {
            rt0.f(tip, n72.a("fZM=\n", "FOdKfE6XPNA=\n"));
            if (InputTipsActivity.I(InputTipsActivity.this).getMCurrentTipList() != null) {
                Intent intent = new Intent(InputTipsActivity.this, (Class<?>) MapActivity.class);
                if (tip.f() != null) {
                    intent.putExtra(n72.a("+SNAbDmnMS8=\n", "vFs0HljzWF8=\n"), re2.a.a(tip));
                    intent.putExtra(n72.a("xDep\n", "pV7NoegD+/4=\n"), InputTipsActivity.this.J());
                    InputTipsActivity.this.setResult(100, intent);
                    InputTipsActivity.this.finish();
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Tip) obj);
            return pi2.a;
        }
    }

    public static final /* synthetic */ InputTipViewModel I(InputTipsActivity inputTipsActivity) {
        return inputTipsActivity.getViewModel();
    }

    private final void K() {
        this.a = getIntent().getStringExtra(n72.a("Cdr1\n", "aLORKjJZR9M=\n"));
    }

    public final String J() {
        return this.a;
    }

    public final void L() {
        SearchView searchView;
        SearchView searchView2;
        SearchView searchView3;
        ActivityInputTipsBinding binding = getBinding();
        if (binding != null && (searchView3 = binding.keyWord) != null) {
            searchView3.setOnQueryTextListener(this);
        }
        ActivityInputTipsBinding binding2 = getBinding();
        SearchView searchView4 = binding2 != null ? binding2.keyWord : null;
        if (searchView4 != null) {
            searchView4.setIconified(false);
        }
        ActivityInputTipsBinding binding3 = getBinding();
        if (binding3 != null && (searchView2 = binding3.keyWord) != null) {
            searchView2.b();
        }
        ActivityInputTipsBinding binding4 = getBinding();
        if (binding4 != null && (searchView = binding4.keyWord) != null) {
            searchView.setIconifiedByDefault(true);
        }
        ActivityInputTipsBinding binding5 = getBinding();
        SearchView searchView5 = binding5 != null ? binding5.keyWord : null;
        if (searchView5 == null) {
            return;
        }
        searchView5.setSubmitButtonEnabled(false);
    }

    public final void M() {
        ImageButton imageButton;
        ActivityInputTipsBinding binding = getBinding();
        if (binding == null || (imageButton = binding.back) == null) {
            return;
        }
        imageButton.setOnClickListener(this);
    }

    @Override // ct0.a
    public void a(List list, int i) throws defpackage.b {
        RecyclerView recyclerView;
        rt0.f(list, n72.a("PgjOXlIKZQ==\n", "SmG+Ejt5EeU=\n"));
        if (i != 1000) {
            ye2.a.b(this, i);
            return;
        }
        getViewModel().setMCurrentTipList(list);
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strD = ((Tip) list.get(i2)).d();
            rt0.e(strD, n72.a("UoPYL32jLjQbyIJI\n", "NeasYRzOSxw=\n"));
            arrayList.add(strD);
        }
        InputTipViewModel viewModel = getViewModel();
        List<Tip> mCurrentTipList = getViewModel().getMCurrentTipList();
        rt0.c(mCurrentTipList);
        viewModel.setMIntipAdapter(new ys0(this, mCurrentTipList));
        ActivityInputTipsBinding binding = getBinding();
        if (binding != null && (recyclerView = binding.inputtipList) != null) {
            recyclerView.setAdapter(getViewModel().getMIntipAdapter());
            recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        }
        ys0 mIntipAdapter = getViewModel().getMIntipAdapter();
        if (mIntipAdapter != null) {
            mIntipAdapter.d(new b());
        }
    }

    @Override // androidx.appcompat.widget.SearchView.m
    public boolean d(String str) {
        if (!b.a(str)) {
            ct0 ct0Var = new ct0(getApplicationContext(), new dt0(str, wv.a.a()));
            ct0Var.b(this);
            ct0Var.a();
            return false;
        }
        if (getViewModel().getMIntipAdapter() == null || getViewModel().getMCurrentTipList() == null) {
            return false;
        }
        List<Tip> mCurrentTipList = getViewModel().getMCurrentTipList();
        rt0.c(mCurrentTipList);
        mCurrentTipList.clear();
        ys0 mIntipAdapter = getViewModel().getMIntipAdapter();
        rt0.c(mIntipAdapter);
        mIntipAdapter.notifyDataSetChanged();
        return false;
    }

    @Override // androidx.appcompat.widget.SearchView.m
    public boolean e(String str) {
        Intent intent = new Intent();
        intent.putExtra(n72.a("ZCfUfqP9bg==\n", "L0KtKcyPCl8=\n"), str);
        setResult(102, intent);
        finish();
        return false;
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        K();
        L();
        M();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        rt0.f(view, n72.a("F28WGQ==\n", "YQZzbhjkPP4=\n"));
        if (view.getId() == R.id.back) {
            finish();
        }
    }
}
