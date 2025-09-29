package com.cofbro.qian.friend.chat;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import cn.leancloud.LCUser;
import cn.leancloud.im.v2.LCIMConversation;
import cn.leancloud.im.v2.LCIMMessage;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.hymvvmutils.base.BaseResponse;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ActivityChatBinding;
import com.cofbro.qian.friend.chat.ChatActivity;
import com.cofbro.qian.main.MainActivity;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.af2;
import defpackage.cn1;
import defpackage.dw1;
import defpackage.ec1;
import defpackage.eg;
import defpackage.et0;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.g01;
import defpackage.gn0;
import defpackage.gx1;
import defpackage.hh;
import defpackage.ji0;
import defpackage.ki0;
import defpackage.n72;
import defpackage.nn0;
import defpackage.oh1;
import defpackage.oq;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.qe2;
import defpackage.rt0;
import defpackage.sk1;
import defpackage.tl2;
import defpackage.u01;
import defpackage.ur;
import defpackage.ut0;
import defpackage.vo2;
import defpackage.vt;
import defpackage.w50;
import defpackage.wa1;
import defpackage.ww1;
import defpackage.xc;
import defpackage.yh0;
import defpackage.yy1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class ChatActivity extends BaseActivity<ChatViewModel, ActivityChatBinding> implements nn0 {
    public boolean b;
    public int e;
    public LCIMConversation f;
    public ur i;
    public String a = "";
    public String c = "";
    public String d = "";
    public ArrayList g = new ArrayList();

    public static final class a extends u01 implements Function1 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final void a(boolean z) {
            if (z) {
                af2.g(n72.a("G62gUOk8H75v8KEnuz1403C6ziT8qR+gePGQDrMvWNFvk84h/K4cpXnwvh59ZmKYGqi+XOwKH6la\n8rczKg==\n", "/xUruFSB+TY=\n"));
            } else {
                af2.g(n72.a("6HoJysHcJ7W9KjaHk91O+aN1ZL3Zhl6a6lotx+zHJJ+EJjiqmvxB+JVSow==\n", "DMKCInxhwhE=\n"));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) obj).booleanValue());
            return pi2.a;
        }
    }

    public static final class b extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ ChatActivity c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, ChatActivity chatActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = chatActivity;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new a(this.b, this.c, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ResponseBody responseBodyBody;
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("6FOfolZoMKKsQJa9A3E6patQlqgZbjqirFuduBl3OqWrRZq6Hjw87fldhrofcjo=\n", "izLzznYcX4I=\n"));
                }
                oy1.b(obj);
                Response response = (Response) this.b.getData();
                this.c.d0((response == null || (responseBodyBody = response.body()) == null) ? null : responseBodyBody.bytes());
                return pi2.a;
            }
        }

        public b() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(ChatActivity.this), q40.b(), null, new a(baseResponse, ChatActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class c extends u01 implements Function2 {
        public c() {
            super(2);
        }

        public final void a(String str, String str2) {
            rt0.f(str, n72.a("7yXm\n", "mleK6gf+Kuc=\n"));
            ChatActivity chatActivity = ChatActivity.this;
            if (str2 == null) {
                str2 = n72.a("Ncg4E4pZ7sM1wj0K\n", "Ua1ecv81mu0=\n");
            }
            chatActivity.a = str2;
            ChatActivity.S(ChatActivity.this).download(str);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String) obj, (String) obj2);
            return pi2.a;
        }
    }

    public static final class d extends RecyclerView.u {
        public d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            rt0.f(recyclerView, n72.a("X6adgWCBHvp7qpuP\n", "LcP++APte4g=\n"));
            if (i2 < 0) {
                g01 g01Var = g01.a;
                ChatActivity chatActivity = ChatActivity.this;
                ActivityChatBinding activityChatBindingR = ChatActivity.R(chatActivity);
                rt0.c(activityChatBindingR);
                ConstraintLayout root = activityChatBindingR.getRoot();
                rt0.e(root, n72.a("95JcjHoEigu+2Qb3\n", "kPco3hVr/iM=\n"));
                g01Var.j(chatActivity, root);
            }
        }
    }

    public static final class e implements g01.a {
        public final /* synthetic */ ViewGroup.MarginLayoutParams a;
        public final /* synthetic */ ChatActivity b;

        public e(ViewGroup.MarginLayoutParams marginLayoutParams, ChatActivity chatActivity) {
            this.a = marginLayoutParams;
            this.b = chatActivity;
        }

        @Override // g01.a
        public void a(int i) {
            ViewGroup.MarginLayoutParams marginLayoutParams = this.a;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i + g01.a.g();
            }
            ActivityChatBinding activityChatBindingR = ChatActivity.R(this.b);
            ConstraintLayout root = activityChatBindingR != null ? activityChatBindingR.getRoot() : null;
            if (root != null) {
                root.setLayoutParams(this.a);
            }
            this.b.A0();
        }
    }

    public static final class f extends u01 implements Function1 {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }

        public final void invoke(List list) {
            if (list != null) {
                ChatActivity.this.t0(list);
            }
        }
    }

    public static final class g extends u01 implements Function1 {
        public g() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("Ulc=\n", "OyPsRO3Sf6M=\n"));
            af2.g(n72.a("XnWqrpxkAZ0LHaHl9V1u7TRtye+iPlOtVEet\n", "u/ssSxPW5wg=\n"));
            ChatActivity.this.f0();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class h extends u01 implements Function1 {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }

        public final void invoke(List list) {
            if (list != null) {
                ChatActivity.this.t0(list);
            }
        }
    }

    public static final class i extends u01 implements Function1 {
        public i() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("vvk=\n", "143cUhdAWJA=\n"));
            af2.g(n72.a("pNexj00pN9Txv7rEJBBYpM7P0s5zc2XkruW2\n", "QVk3asKb0UE=\n"));
            ChatActivity.this.f0();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class j implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public j(Function1 function1) {
            rt0.f(function1, n72.a("4DvK58QHnbE=\n", "hk6khLBu8t8=\n"));
            this.a = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof ki0)) {
                return rt0.a(getFunctionDelegate(), ((ki0) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // defpackage.ki0
        public final ji0 getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public static final class k extends u01 implements Function0 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ ChatActivity c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, String str2, ChatActivity chatActivity) {
            super(0);
            this.a = str;
            this.b = str2;
            this.c = chatActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m19invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m19invoke() {
            this.c.s0(ec1.a.c(this.a, this.b));
            this.c.b0();
            this.c.z0(this.b);
        }
    }

    public static final class l extends u01 implements Function1 {
        public static final l a = new l();

        public l() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("nr8=\n", "98uprCQdBxo=\n"));
            af2.g(n72.a("LEzCka4ZMUtbE8r2yhJlLH5f\n", "yvpKdy+21MQ=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class m extends u01 implements Function0 {
        public final /* synthetic */ String a;
        public final /* synthetic */ ChatActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, ChatActivity chatActivity) {
            super(0);
            this.a = str;
            this.b = chatActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m20invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m20invoke() {
            this.b.s0(ec1.a.e(this.a));
            this.b.b0();
        }
    }

    public static final class n extends u01 implements Function1 {
        public final /* synthetic */ qe2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(qe2 qe2Var) {
            super(1);
            this.b = qe2Var;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("s2E=\n", "2hWmlIRpXWg=\n"));
            ChatActivity.this.B0();
            this.b.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class o extends u01 implements Function1 {
        public final /* synthetic */ qe2 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(qe2 qe2Var) {
            super(1);
            this.a = qe2Var;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("HXE=\n", "dAVzRFzVTVk=\n"));
            this.a.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A0() {
        ActivityChatBinding binding;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ur urVar = this.i;
        List listB = urVar != null ? urVar.b() : null;
        if (listB == null || listB.isEmpty()) {
            return;
        }
        ActivityChatBinding binding2 = getBinding();
        Object layoutManager = (binding2 == null || (recyclerView2 = binding2.rvChat) == null) ? null : recyclerView2.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if ((linearLayoutManager != null && linearLayoutManager.findLastCompletelyVisibleItemPosition() == listB.size() - 1) || (binding = getBinding()) == null || (recyclerView = binding.rvChat) == null) {
            return;
        }
        recyclerView.scrollToPosition(listB.size() - 1);
    }

    public static final boolean F0(cn1 cn1Var, ChatActivity chatActivity, MenuItem menuItem) throws Resources.NotFoundException {
        rt0.f(cn1Var, n72.a("Y3nJoX8=\n", "RxSszwqILbo=\n"));
        rt0.f(chatActivity, n72.a("NC0naah7\n", "QEVOGoxLeNg=\n"));
        if (menuItem.getItemId() == R.id.pop_request_sign) {
            cn1Var.a();
            chatActivity.G0();
            return true;
        }
        if (menuItem.getItemId() != R.id.pop_request_homework) {
            return false;
        }
        cn1Var.a();
        return true;
    }

    private final void H0() {
        g01.a.q(this);
    }

    private final void I0(int i2) {
        ConstraintLayout root;
        if (i2 > 80) {
            ActivityChatBinding binding = getBinding();
            ViewGroup.LayoutParams layoutParams = (binding == null || (root = binding.getRoot()) == null) ? null : root.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i2;
            }
            ActivityChatBinding binding2 = getBinding();
            ConstraintLayout root2 = binding2 != null ? binding2.getRoot() : null;
            if (root2 == null) {
                return;
            }
            root2.setLayoutParams(marginLayoutParams);
        }
    }

    public static final /* synthetic */ ActivityChatBinding R(ChatActivity chatActivity) {
        return chatActivity.getBinding();
    }

    public static final /* synthetic */ ChatViewModel S(ChatActivity chatActivity) {
        return chatActivity.getViewModel();
    }

    private final void Z() {
        ConstraintLayout root;
        ActivityChatBinding binding = getBinding();
        if (binding == null || (root = binding.getRoot()) == null) {
            return;
        }
        root.post(new Runnable() { // from class: rr
            @Override // java.lang.Runnable
            public final void run() {
                ChatActivity.a0(this.a);
            }
        });
    }

    public static final void a0(ChatActivity chatActivity) {
        et0 et0VarG;
        rt0.f(chatActivity, n72.a("VkUzbRvl\n", "Ii1aHj/V/tc=\n"));
        vo2 vo2VarI = tl2.I(chatActivity.getWindow().getDecorView());
        chatActivity.I0((vo2VarI == null || (et0VarG = vo2VarI.g(vo2.m.d())) == null) ? 0 : et0VarG.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0() {
        EditText editText;
        Editable text;
        ActivityChatBinding binding = getBinding();
        if (binding != null && (editText = binding.etSendMsg) != null && (text = editText.getText()) != null) {
            text.clear();
        }
        ActivityChatBinding binding2 = getBinding();
        EditText editText2 = binding2 != null ? binding2.etSendMsg : null;
        if (editText2 == null) {
            return;
        }
        editText2.setHint(n72.a("yWGszINDjJaJOKWt4FDi8qBw\n", "Id8/KQbmahQ=\n"));
    }

    private final void g0() {
        String stringExtra = getIntent().getStringExtra(n72.a("NBTgcpLB\n", "VWKBBvOzutQ=\n"));
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.c = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(n72.a("UHUiOdEIiXw=\n", "JQZHS79p5Bk=\n"));
        this.d = stringExtra2 != null ? stringExtra2 : "";
        this.e = getIntent().getIntExtra(n72.a("e2ux\n", "CwTCM3v1fzM=\n"), 0);
        this.f = (LCIMConversation) hh.a.e().get(n72.a("a0/Kzg==\n", "CCCkuJBi23M=\n"));
    }

    private final void h0() {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ActivityChatBinding binding = getBinding();
        if (binding != null && (imageView3 = binding.topBack) != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: or
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatActivity.i0(this.a, view);
                }
            });
        }
        ActivityChatBinding binding2 = getBinding();
        if (binding2 != null && (imageView2 = binding2.ivSend) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: pr
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatActivity.j0(this.a, view);
                }
            });
        }
        ActivityChatBinding binding3 = getBinding();
        if (binding3 == null || (imageView = binding3.ivMoreOption) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: qr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatActivity.k0(this.a, view);
            }
        });
    }

    public static final void i0(ChatActivity chatActivity, View view) {
        rt0.f(chatActivity, n72.a("OxQS4Wet\n", "T3x7kkOdzTw=\n"));
        chatActivity.finish();
    }

    public static final void j0(ChatActivity chatActivity, View view) {
        rt0.f(chatActivity, n72.a("93P1wHJa\n", "gxucs1Zq3po=\n"));
        chatActivity.C0();
    }

    public static final void k0(ChatActivity chatActivity, View view) {
        rt0.f(chatActivity, n72.a("FDapvkBQ\n", "YF7AzWRgZZs=\n"));
        rt0.c(view);
        chatActivity.E0(view);
    }

    private final void l0() {
        getViewModel().getDownload().observe(this, new j(new b()));
    }

    private final void m0() {
        RecyclerView recyclerView;
        ur urVar = new ur(this.f, this.c);
        urVar.k(new c());
        this.i = urVar;
        ActivityChatBinding binding = getBinding();
        if (binding == null || (recyclerView = binding.rvChat) == null) {
            return;
        }
        recyclerView.setAdapter(this.i);
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(1, 1));
        recyclerView.addOnScrollListener(new d());
    }

    public static final void o0(SmartRefreshLayout smartRefreshLayout, ChatActivity chatActivity, dw1 dw1Var) {
        rt0.f(smartRefreshLayout, n72.a("KKtZhZYfh6F8s0g=\n", "DN8x7OVA5tE=\n"));
        rt0.f(chatActivity, n72.a("0/B+XPmZ\n", "p5gXL92poQU=\n"));
        rt0.f(dw1Var, n72.a("g6Q=\n", "6tBmfU1oBHc=\n"));
        smartRefreshLayout.j();
        chatActivity.b = true;
        w0(chatActivity, 0, 1, null);
    }

    private final void q0() {
        p0();
        m0();
        n0();
    }

    private final void u0() {
        ConstraintLayout root;
        ActivityChatBinding binding = getBinding();
        ViewGroup.LayoutParams layoutParams = (binding == null || (root = binding.getRoot()) == null) ? null : root.getLayoutParams();
        g01.a.n(this, new e(layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null, this));
    }

    public static /* synthetic */ void w0(ChatActivity chatActivity, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 15;
        }
        chatActivity.v0(i2);
    }

    public static /* synthetic */ void y0(ChatActivity chatActivity, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        chatActivity.x0(i2);
    }

    public final void B0() {
        String strA = n72.a("3Zsj9bX6bzyUW+z/mtNuP5bYFoHC5ChglYB6qKa5Jybdrwlu\n", "OD6eECZfi4c=\n");
        HashMap map = new HashMap();
        gn0 gn0Var = gn0.a;
        LCUser lCUserH = gn0Var.h();
        String objectId = lCUserH != null ? lCUserH.getObjectId() : null;
        if (objectId == null) {
            objectId = "";
        }
        String str = (String) hh.a.d().get(n72.a("Kvha3/2S/g==\n", "SZc1tJT3jYg=\n"));
        if (str == null) {
            str = "";
        }
        map.put(n72.a("xBc5\n", "s39W8VwOUBQ=\n"), objectId);
        map.put(n72.a("WNM6ug==\n", "LKpK30dRFKw=\n"), 1);
        map.put(n72.a("sIyXf/QF\n", "0+P4FJ1gAiw=\n"), str);
        map.put(n72.a("w5N3SLA=\n", "ovQFLdXTsrw=\n"), "");
        LCIMConversation lCIMConversation = this.f;
        if (lCIMConversation != null) {
            gn0Var.t(lCIMConversation, strA, map, new k(strA, str, this), l.a);
        }
    }

    public final void C0() {
        EditText editText;
        ActivityChatBinding binding = getBinding();
        String strValueOf = String.valueOf((binding == null || (editText = binding.etSendMsg) == null) ? null : editText.getText());
        if (strValueOf.length() > 0) {
            D0(strValueOf);
        }
    }

    public final void D0(String str) {
        LCIMConversation lCIMConversation = this.f;
        if (lCIMConversation != null) {
            gn0.v(gn0.a, lCIMConversation, str, new m(str, this), null, 8, null);
        }
    }

    public final void E0(View view) {
        final cn1 cn1Var = new cn1(this, view);
        cn1Var.d(8388613);
        cn1Var.c().inflate(R.menu.pop_request_option, cn1Var.b());
        cn1Var.setOnMenuItemClickListener(new cn1.d() { // from class: tr
            @Override // cn1.d
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return ChatActivity.F0(cn1Var, this, menuItem);
            }
        });
        cn1Var.e();
    }

    public final void G0() throws Resources.NotFoundException {
        qe2 qe2Var = new qe2(this);
        qe2Var.show();
        qe2Var.setCancelable(false);
        String string = qe2Var.getContext().getResources().getString(R.string.chat_request_cookie_sign_title);
        rt0.e(string, n72.a("SMK1RoAKpHhIj+872lE=\n", "L6fBFfR4zRY=\n"));
        qe2Var.i(string);
        String string2 = qe2Var.getContext().getResources().getString(R.string.chat_request_cookie_sign_content);
        rt0.e(string2, n72.a("OLFS33iYmuo4/AiiIsM=\n", "X9QmjAzq84Q=\n"));
        qe2Var.f(string2);
        qe2Var.h(new n(qe2Var));
        qe2Var.g(new o(qe2Var));
    }

    @Override // defpackage.nn0
    public void b(LCIMConversation lCIMConversation, LCIMMessage lCIMMessage) {
        rt0.f(lCIMConversation, n72.a("8f3Xwg==\n", "kpK5tK4T/QY=\n"));
        s0(lCIMMessage);
    }

    public final void c0() {
        y0(this, 0, 1, null);
    }

    public final void d0(byte[] bArr) throws IOException {
        String str = this.a;
        if (bArr != null) {
            w50.a.g(this, bArr, str, a.a);
        }
    }

    public final yh0 e0() {
        FragmentManager supportFragmentManager;
        Object obj = hh.a.a().get(n72.a("zIR6s8ZP/jT3jGek\n", "geUT3Ycsil0=\n"));
        MainActivity mainActivity = obj instanceof MainActivity ? (MainActivity) obj : null;
        Fragment fragmentI0 = (mainActivity == null || (supportFragmentManager = mainActivity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.i0(n72.a("Y5B38gVHcPpEhXPyBVc=\n", "JeIel2sjNog=\n"));
        if (fragmentI0 instanceof yh0) {
            return (yh0) fragmentI0;
        }
        return null;
    }

    public final void f0() {
        SmartRefreshLayout smartRefreshLayout;
        ActivityChatBinding binding = getBinding();
        if (binding == null || (smartRefreshLayout = binding.refreshLayout) == null) {
            return;
        }
        smartRefreshLayout.o();
    }

    @Override // defpackage.nn0
    public String n() {
        LCIMConversation lCIMConversation = this.f;
        String conversationId = lCIMConversation != null ? lCIMConversation.getConversationId() : null;
        return conversationId == null ? "" : conversationId;
    }

    public final void n0() {
        final SmartRefreshLayout smartRefreshLayout;
        ActivityChatBinding binding = getBinding();
        if (binding == null || (smartRefreshLayout = binding.refreshLayout) == null) {
            return;
        }
        smartRefreshLayout.A(new oh1() { // from class: sr
            @Override // defpackage.oh1
            public final void a(dw1 dw1Var) {
                ChatActivity.o0(smartRefreshLayout, this, dw1Var);
            }
        });
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        Z();
        r0();
        g0();
        l0();
        c0();
        q0();
        h0();
        sk1.a.d(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        wa1.a.c(this);
        H0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        LCIMConversation lCIMConversation = this.f;
        if (lCIMConversation != null) {
            lCIMConversation.read();
        }
        yh0 yh0VarE0 = e0();
        if (yh0VarE0 != null) {
            yh0VarE0.g0(this.f);
        }
        super.onStop();
    }

    public final void p0() {
        ActivityChatBinding binding = getBinding();
        TextView textView = binding != null ? binding.topName : null;
        if (textView != null) {
            textView.setText(this.d);
        }
        xc xcVarD0 = new gx1().d0(new oq(), new yy1(25));
        rt0.e(xcVarD0, n72.a("h7Y3pivk+WOe7Hjmdqs=\n", "88RWyFiClhE=\n"));
        ww1 ww1VarA = com.bumptech.glide.a.w(this).t(this.c).a((gx1) xcVarD0);
        ActivityChatBinding binding2 = getBinding();
        rt0.c(binding2);
        ww1VarA.q0(binding2.topAvatar);
    }

    public final void r0() {
        wa1.a.b(this);
        u0();
    }

    public final void s0(LCIMMessage lCIMMessage) {
        if (lCIMMessage != null) {
            ur urVar = this.i;
            if (urVar != null) {
                urVar.g(lCIMMessage);
            }
            A0();
        }
    }

    public final void t0(List list) {
        if (!list.isEmpty()) {
            if (this.b) {
                this.b = false;
                this.g.addAll(0, list);
                ur urVar = this.i;
                if (urVar != null) {
                    urVar.f(list);
                }
            } else {
                this.g.addAll(list);
                ur urVar2 = this.i;
                if (urVar2 != null) {
                    urVar2.j(list);
                }
                A0();
            }
        }
        f0();
    }

    public final void v0(int i2) {
        LCIMMessage lCIMMessage;
        LCIMConversation lCIMConversation = this.f;
        if (lCIMConversation == null || (lCIMMessage = (LCIMMessage) vt.D(this.g, 0)) == null) {
            return;
        }
        gn0.a.o(lCIMConversation, i2, lCIMMessage, new f(), new g());
    }

    public final void x0(int i2) {
        LCIMConversation lCIMConversation = this.f;
        if (lCIMConversation != null) {
            Integer numValueOf = Integer.valueOf(lCIMConversation.getUnreadMessagesCount());
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 20;
            if (i2 == 0) {
                i2 = iIntValue;
            }
            gn0.a.p(lCIMConversation, i2, new h(), new i());
        }
    }

    public final void z0(String str) {
        gn0 gn0Var = gn0.a;
        StringBuilder sb = new StringBuilder();
        LCUser lCUserH = gn0Var.h();
        sb.append(lCUserH != null ? lCUserH.getObjectId() : null);
        sb.append(str);
        gn0.e(gn0Var, sb.toString(), str, null, null, 12, null);
    }
}
