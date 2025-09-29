package com.cofbro.qian.friend.search;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cn.leancloud.LCObject;
import cn.leancloud.im.v2.LCIMConversation;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.qian.databinding.ActivitySearchFriendBinding;
import com.cofbro.qian.friend.search.SearchFriendActivity;
import defpackage.af2;
import defpackage.b20;
import defpackage.ci0;
import defpackage.di0;
import defpackage.e60;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.gn0;
import defpackage.ik2;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.u01;
import defpackage.ut0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class SearchFriendActivity extends BaseActivity<SearchFriendViewModel, ActivitySearchFriendBinding> {
    public di0 a;
    public List b = new ArrayList();
    public ArrayList c = new ArrayList();

    public static final class a extends u01 implements Function0 {
        public final /* synthetic */ EditText b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditText editText) {
            super(0);
            this.b = editText;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m24invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m24invoke() {
            SearchFriendActivity.this.b.clear();
            SearchFriendActivity.this.a0(this.b.getText().toString());
        }
    }

    public static final class b extends u01 implements Function0 {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m25invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m25invoke() {
            di0 di0Var = SearchFriendActivity.this.a;
            if (di0Var != null) {
                di0Var.f(null);
            }
        }
    }

    public static final class c extends u01 implements Function1 {
        public c() {
            super(1);
        }

        public final void a(ci0 ci0Var) {
            String strC;
            SearchFriendActivity searchFriendActivity = SearchFriendActivity.this;
            if (ci0Var == null || (strC = ci0Var.c()) == null) {
                strC = "";
            }
            searchFriendActivity.b0(strC);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ci0) obj);
            return pi2.a;
        }
    }

    public static final class d extends u01 implements Function1 {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("H20=\n", "dhnDYmzeFEE=\n"));
            SearchFriendActivity searchFriendActivity = SearchFriendActivity.this;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                LCObject lCObject = (LCObject) it.next();
                ArrayList arrayList = searchFriendActivity.c;
                searchFriendActivity.b.add(searchFriendActivity.R(lCObject, arrayList != null ? arrayList.contains(lCObject.getObjectId()) : false));
            }
            di0 di0Var = SearchFriendActivity.this.a;
            if (di0Var != null) {
                di0Var.f(SearchFriendActivity.this.b);
            }
        }
    }

    public static final class e extends u01 implements Function1 {
        public static final e a = new e();

        public e() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("Avg=\n", "a4zh9sM6FDI=\n"));
            af2.g(n72.a("NqMAUhGb/mtg7hIAe5+IFlOHWBMv+K1a\n", "0wa9t54QGf8=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class f extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ SearchFriendActivity c;

        public static final class a extends u01 implements Function1 {
            public final /* synthetic */ SearchFriendActivity a;
            public final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SearchFriendActivity searchFriendActivity, String str) {
                super(1);
                this.a = searchFriendActivity;
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return pi2.a;
            }

            public final void invoke(List list) {
                rt0.f(list, n72.a("4oU=\n", "i/F8S/CvUEw=\n"));
                if (list.isEmpty()) {
                    this.a.c0(this.b);
                } else {
                    af2.g(n72.a("Re8hQT+fDpssiAY1Ya1oyAzabxUKyVOmTNEFTCeaDo0qiDchbYJQxjXUbDQEy22v\n", "o22JpIgt6SA=\n"));
                }
            }
        }

        public static final class b extends u01 implements Function1 {
            public static final b a = new b();

            public b() {
                super(1);
            }

            public final void a(String str) {
                rt0.f(str, n72.a("bw0=\n", "BnkNeWfShK4=\n"));
                af2.g(str);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((String) obj);
                return pi2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, SearchFriendActivity searchFriendActivity, fx fxVar) {
            super(2, fxVar);
            this.b = str;
            this.c = searchFriendActivity;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return new f(this.b, this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((f) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("Iu3bRjObOM5m/tJZZoIyyWHu0kx8nTLOZuXZXHyEMslh+95ee880gTPjwl56gTI=\n", "QYy3KhPvV+4=\n"));
            }
            oy1.b(obj);
            gn0 gn0Var = gn0.a;
            String str = this.b;
            gn0Var.r(str, new a(this.c, str), b.a);
            return pi2.a;
        }
    }

    public static final class g extends u01 implements Function1 {
        public static final g a = new g();

        public g() {
            super(1);
        }

        public final void a(LCIMConversation lCIMConversation) {
            af2.g(n72.a("hzQq4mlgjHXReTiwA2T6COIQcY92DuF+\n", "YpGXB+bra+E=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((LCIMConversation) obj);
            return pi2.a;
        }
    }

    public static final class h extends u01 implements Function1 {
        public static final h a = new h();

        public h() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("bOM=\n", "BZd3Bpnjtzw=\n"));
            af2.g(n72.a("xBxcNTQnXCWSUU5nXiMqWKE4BHQKRA8U\n", "Ibnh0Lusu7E=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    private final void S() {
        EditText editText;
        Editable text;
        ActivitySearchFriendBinding binding = getBinding();
        EditText editText2 = binding != null ? binding.searchFriends : null;
        if (editText2 != null) {
            editText2.setHint(n72.a("H8cj1KhPtrhRsTeE+X3cyVTA\n", "+Ve/MxztUSw=\n"));
        }
        ActivitySearchFriendBinding binding2 = getBinding();
        if (binding2 == null || (editText = binding2.searchFriends) == null || (text = editText.getText()) == null) {
            return;
        }
        text.clear();
    }

    private final void T() {
        this.c = getIntent().getStringArrayListExtra(n72.a("C7qkE3tdFw==\n", "bcjNdhU5ZAI=\n"));
    }

    private final void U() {
        EditText editText;
        TextView textView;
        ImageView imageView;
        ActivitySearchFriendBinding binding = getBinding();
        if (binding != null && (imageView = binding.tvBack) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: p02
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchFriendActivity.V(this.a, view);
                }
            });
        }
        ActivitySearchFriendBinding binding2 = getBinding();
        if (binding2 != null && (textView = binding2.tvDelete) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: q02
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchFriendActivity.W(this.a, view);
                }
            });
        }
        ActivitySearchFriendBinding binding3 = getBinding();
        if (binding3 == null || (editText = binding3.searchFriends) == null) {
            return;
        }
        editText.addTextChangedListener(new b20(editText, 1500L, new a(editText), new b()));
    }

    public static final void V(SearchFriendActivity searchFriendActivity, View view) {
        rt0.f(searchFriendActivity, n72.a("6dMMHIza\n", "nbtlb6jqf0w=\n"));
        searchFriendActivity.finish();
    }

    public static final void W(SearchFriendActivity searchFriendActivity, View view) {
        rt0.f(searchFriendActivity, n72.a("seOJhwj0\n", "xYvg9CzEsGk=\n"));
        searchFriendActivity.S();
    }

    private final void X() {
        RecyclerView recyclerView;
        ActivitySearchFriendBinding binding = getBinding();
        if (binding == null || (recyclerView = binding.rvFriendSearch) == null) {
            return;
        }
        di0 di0Var = new di0();
        di0Var.g(new c());
        this.a = di0Var;
        recyclerView.setAdapter(di0Var);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
    }

    private final void Z() {
        Y();
        X();
    }

    public final ci0 R(LCObject lCObject, boolean z) {
        String objectId = lCObject.getObjectId();
        if (objectId == null) {
            objectId = "";
        }
        String string = lCObject.getString(n72.a("ZlDtS9flffU=\n", "EyOIObmEEJA=\n"));
        if (string == null) {
            string = "";
        }
        String string2 = lCObject.getString(n72.a("o/C7JLK5\n", "wobaUNPLCbY=\n"));
        return new ci0(objectId, string, string2 != null ? string2 : "", z);
    }

    public final void Y() {
        ConstraintLayout constraintLayout;
        int iA = ik2.a(this) + e60.a(this, 6);
        ActivitySearchFriendBinding binding = getBinding();
        ViewGroup.LayoutParams layoutParams = (binding == null || (constraintLayout = binding.userSearchBar) == null) ? null : constraintLayout.getLayoutParams();
        rt0.d(layoutParams, n72.a("HsrD5CR2Pq8e0NuoZnB/ohHM26hwen+vH9GC5nF5M+EExt/tJHQxpQLQxuwqYzakB5H54WFiGLMf\nyt+mSXQtphnR4+l9eiq1IN7d6Wlm\n", "cL+viAQVX8E=\n"));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = iA;
        ActivitySearchFriendBinding binding2 = getBinding();
        ConstraintLayout constraintLayout2 = binding2 != null ? binding2.userSearchBar : null;
        if (constraintLayout2 == null) {
            return;
        }
        constraintLayout2.setLayoutParams(marginLayoutParams);
    }

    public final void a0(String str) {
        gn0.a.q(str, new d(), e.a);
    }

    public final void b0(String str) {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new f(str, this, null), 2, null);
    }

    public final void c0(String str) {
        gn0.a.f(str, g.a, h.a);
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        T();
        Z();
        U();
    }
}
