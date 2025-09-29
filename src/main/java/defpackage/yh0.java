package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cn.leancloud.LCObject;
import cn.leancloud.LCUser;
import cn.leancloud.im.v2.LCIMClient;
import cn.leancloud.im.v2.LCIMConversation;
import cn.leancloud.im.v2.LCIMMessage;
import cn.leancloud.json.JSONObject;
import com.cofbro.hymvvmutils.base.BaseFragment;
import com.cofbro.hymvvmutils.base.UtilsKt;
import com.cofbro.qian.databinding.FragmentFriendBinding;
import com.cofbro.qian.friend.FriendViewModel;
import com.cofbro.qian.friend.login.IMLoginActivity;
import com.cofbro.qian.friend.search.SearchFriendActivity;
import com.cofbro.qian.view.HandledScrollView;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class yh0 extends BaseFragment<FriendViewModel, FragmentFriendBinding> implements ym0 {
    public boolean b;
    public vj2 e;
    public ra1 f;
    public float i;
    public int j;
    public final int a = 1001;
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public ArrayList g = new ArrayList();
    public final String m = n72.a("26c0UUQtFqr8sjBRRD0=\n", "ndVdNCpJUNg=\n");

    public static final class a extends u01 implements Function1 {
        public a() {
            super(1);
        }

        public final void a(boolean z) {
            ConstraintLayout constraintLayout;
            ConstraintLayout constraintLayout2;
            if (z) {
                FragmentFriendBinding fragmentFriendBindingQ = yh0.q(yh0.this);
                constraintLayout = fragmentFriendBindingQ != null ? fragmentFriendBindingQ.topAppBar : null;
                if (constraintLayout == null) {
                    return;
                }
                constraintLayout.setVisibility(8);
                return;
            }
            FragmentFriendBinding fragmentFriendBindingQ2 = yh0.q(yh0.this);
            constraintLayout = fragmentFriendBindingQ2 != null ? fragmentFriendBindingQ2.topAppBar : null;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            FragmentFriendBinding fragmentFriendBindingQ3 = yh0.q(yh0.this);
            if (fragmentFriendBindingQ3 == null || (constraintLayout2 = fragmentFriendBindingQ3.topAppBar) == null) {
                return;
            }
            constraintLayout2.setBackgroundColor(Color.parseColor(n72.a("8EJ2r/h5HA==\n", "03JF7sE/KHg=\n")));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) obj).booleanValue());
            return pi2.a;
        }
    }

    public static final class b extends RecyclerView.o {
        public final /* synthetic */ RecyclerView b;

        public b(RecyclerView recyclerView) {
            this.b = recyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            rt0.f(rect, n72.a("yqeBNrnPTg==\n", "pdL1ZNysOhY=\n"));
            rt0.f(view, n72.a("85PE2g==\n", "hfqhrUseuYw=\n"));
            rt0.f(recyclerView, n72.a("9Zp8rkcQ\n", "hfsOyylksPk=\n"));
            rt0.f(a0Var, n72.a("C2y+V0s=\n", "eBjfIy5AqpE=\n"));
            Context contextRequireContext = yh0.this.requireContext();
            rt0.e(contextRequireContext, n72.a("BHPHDVTO6G4ZeMIdRcilA1g4nw==\n", "dha2eD28jS0=\n"));
            int iA = e60.a(contextRequireContext, 16);
            RecyclerView.p layoutManager = recyclerView.getLayoutManager();
            if (rt0.a(layoutManager != null ? Integer.valueOf(layoutManager.getPosition(view)) : null, this.b.getAdapter() != null ? Integer.valueOf(r5.getItemCount() - 1) : null)) {
                Context contextRequireContext2 = yh0.this.requireContext();
                rt0.e(contextRequireContext2, n72.a("r3iNlVQNhtyyc4iFRQvLsfMz1Q==\n", "3R384D1/458=\n"));
                rect.set(iA, 0, iA, e60.a(contextRequireContext2, 80));
            } else {
                Context contextRequireContext3 = yh0.this.requireContext();
                rt0.e(contextRequireContext3, n72.a("RV+/rzoJjE9YVLq/Kw/BIhkU5w==\n", "NzrO2lN76Qw=\n"));
                rect.set(iA, 0, iA, e60.a(contextRequireContext3, 13));
            }
        }
    }

    public static final class c extends u01 implements Function1 {

        public static final class a extends u01 implements Function1 {
            public final /* synthetic */ yh0 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(yh0 yh0Var) {
                super(1);
                this.a = yh0Var;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return pi2.a;
            }

            public final void invoke(List list) {
                this.a.m0(list);
            }
        }

        public static final class b extends u01 implements Function1 {
            public static final b a = new b();

            public b() {
                super(1);
            }

            public final void a(String str) {
                rt0.f(str, n72.a("yaA=\n", "oNRQbbWFT1Q=\n"));
                af2.g(str);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((String) obj);
                return pi2.a;
            }
        }

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LCUser) obj);
            return pi2.a;
        }

        public final void invoke(LCUser lCUser) {
            yh0 yh0Var = yh0.this;
            LCUser lCUserH = gn0.a.h();
            yh0Var.p0(String.valueOf(lCUserH != null ? lCUserH.getUsername() : null));
            yh0.this.e0();
            yh0 yh0Var2 = yh0.this;
            yh0Var2.i0(new a(yh0Var2), b.a);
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
            ra1 ra1Var = yh0.this.f;
            if (ra1Var != null) {
                rt0.c(list);
                ra1Var.f(list);
            }
            vj2 vj2Var = yh0.this.e;
            if (vj2Var != null) {
                rt0.c(list);
                vj2Var.h(list);
            }
        }
    }

    public static final class e extends u01 implements Function1 {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }

        public final void invoke(List list) {
            ImageView imageView;
            rt0.c(list);
            if (!list.isEmpty()) {
                FragmentFriendBinding fragmentFriendBindingQ = yh0.q(yh0.this);
                imageView = fragmentFriendBindingQ != null ? fragmentFriendBindingQ.tvMock : null;
                if (imageView == null) {
                    return;
                }
                imageView.setVisibility(0);
                return;
            }
            FragmentFriendBinding fragmentFriendBindingQ2 = yh0.q(yh0.this);
            imageView = fragmentFriendBindingQ2 != null ? fragmentFriendBindingQ2.tvMock : null;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
        }
    }

    public static final class f extends RecyclerView.o {
        public f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            rt0.f(rect, n72.a("ZDYWoDLJow==\n", "C0Ni8leq12g=\n"));
            rt0.f(view, n72.a("Ak3rcw==\n", "dCSOBC3F8as=\n"));
            rt0.f(recyclerView, n72.a("xkgCcPv1\n", "tilwFZWBPaE=\n"));
            rt0.f(a0Var, n72.a("VoyI7kI=\n", "JfjpmidqUu4=\n"));
            RecyclerView.p layoutManager = recyclerView.getLayoutManager();
            if (layoutManager == null || layoutManager.getPosition(view) != 0) {
                Context contextRequireContext = yh0.this.requireContext();
                rt0.e(contextRequireContext, n72.a("g9aCT9kSzzqe3YdfyBSCV9+d2g==\n", "8bPzOrBgqnk=\n"));
                rect.set(0, 0, e60.a(contextRequireContext, 14), 0);
            } else {
                Context contextRequireContext2 = yh0.this.requireContext();
                rt0.e(contextRequireContext2, n72.a("Y+u+ZBnPGcF+4Lt0CMlUrD+g5g==\n", "EY7PEXC9fII=\n"));
                int iA = e60.a(contextRequireContext2, 16);
                Context contextRequireContext3 = yh0.this.requireContext();
                rt0.e(contextRequireContext3, n72.a("3hGylRu3gnvDGreFCrHPFoJa6g==\n", "rHTD4HLF5zg=\n"));
                rect.set(iA, 0, e60.a(contextRequireContext3, 14), 0);
            }
        }
    }

    public static final class g extends u01 implements Function1 {
        public final /* synthetic */ LCIMConversation a;
        public final /* synthetic */ yh0 b;
        public final /* synthetic */ Function1 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(LCIMConversation lCIMConversation, yh0 yh0Var, Function1 function1) {
            super(1);
            this.a = lCIMConversation;
            this.b = yh0Var;
            this.c = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("dw8=\n", "HnvwWffbtFs=\n"));
            LCUser lCUser = (LCUser) vt.D(list, 0);
            if (lCUser == null) {
                lCUser = new LCUser();
            }
            String username = lCUser.getUsername();
            String string = lCUser.get(n72.a("ts/JSmX2\n", "17moPgSEjL0=\n")).toString();
            ec1 ec1Var = ec1.a;
            LCIMConversation lCIMConversation = this.a;
            rt0.c(username);
            this.b.c0(ec1.b(ec1Var, lCIMConversation, string, username, null, 8, null));
            this.c.invoke(lCUser);
        }
    }

    public static final class h extends u01 implements Function1 {
        public h() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("Pzg=\n", "VkzQfAwh2ok=\n"));
            String unused = yh0.this.m;
            n72.a("HK+08/Na2LEbt/22Z7E+NtpjIhsUyiN0klVvcAmZfnrEKXMz\n", "dcHHloEum94=\n");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class i extends u01 implements Function1 {
        public final /* synthetic */ Function2 a;
        public final /* synthetic */ yh0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Function2 function2, yh0 yh0Var) {
            super(1);
            this.a = function2;
            this.b = yh0Var;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("JLw=\n", "TciS98QKrvw=\n"));
            LCUser lCUser = (LCUser) vt.D(list, 0);
            if (lCUser != null) {
                Function2 function2 = this.a;
                yh0 yh0Var = this.b;
                String string = lCUser.getString(n72.a("pFz+G0CR\n", "xSqfbyHjCm0=\n"));
                String string2 = lCUser.getString(n72.a("6odbrC52pI8=\n", "n/Q+3kAXyeo=\n"));
                lCUser.put(n72.a("pS78\n", "0FyQoSsB6Fw=\n"), string);
                lCUser.put(n72.a("XohEWg==\n", "MOkpP67Z7bs=\n"), string2);
                lCUser.put(n72.a("1bHv\n", "oNiLzpU0T/A=\n"), lCUser.getObjectId());
                function2.invoke(string2, string);
                yh0Var.I().add(0, lCUser);
                vj2 vj2Var = yh0Var.e;
                if (vj2Var != null) {
                    vj2Var.c(lCUser);
                }
            }
        }
    }

    public static final class j extends u01 implements Function1 {
        public static final j a = new j();

        public j() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("FJM=\n", "fednQGjMBMc=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class k extends u01 implements Function1 {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("qcc=\n", "wLPqA79U1rM=\n"));
            yh0.this.H(list);
            yh0.this.I().addAll(list);
            vj2 vj2Var = yh0.this.e;
            if (vj2Var != null) {
                vj2Var.g(list);
            }
        }
    }

    public static final class l extends u01 implements Function1 {
        public static final l a = new l();

        public l() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("s1A=\n", "2iQ3RYZCh1Q=\n"));
            af2.g(n72.a("Fo+rWvM9PHZO4IQ5qyRoO0eg\n", "8wULsk6A2dM=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class m extends u01 implements Function1 {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LCUser) obj);
            return pi2.a;
        }

        public final void invoke(LCUser lCUser) {
            rt0.f(lCUser, n72.a("5x8=\n", "jms2hzAvPdg=\n"));
            yh0.this.b = true;
            yh0.v(yh0.this).getLoginIMLiveData().postValue(lCUser);
        }
    }

    public static final class n extends u01 implements Function1 {
        public static final n a = new n();

        public n() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("c0U=\n", "GjFnvn6OajQ=\n"));
            af2.g(str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class o extends u01 implements Function2 {
        public final /* synthetic */ LCIMConversation b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(LCIMConversation lCIMConversation) {
            super(2);
            this.b = lCIMConversation;
        }

        public final void a(String str, String str2) {
            yh0.this.b0(this.b, str, str2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String) obj, (String) obj2);
            return pi2.a;
        }
    }

    public static final class p extends u01 implements Function0 {
        public static final p a = new p();

        public p() {
            super(0);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m242invoke() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m242invoke();
            return pi2.a;
        }
    }

    public static final class q extends u01 implements Function1 {
        public static final q a = new q();

        public q() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("q3U=\n", "wgEBV5wplao=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class r extends u01 implements Function0 {
        public final /* synthetic */ LCIMConversation b;

        public static final class a extends u01 implements Function1 {
            public final /* synthetic */ yh0 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(yh0 yh0Var) {
                super(1);
                this.a = yh0Var;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((LCObject) obj);
                return pi2.a;
            }

            public final void invoke(LCObject lCObject) {
                rt0.f(lCObject, n72.a("3yQ=\n", "tlCccZGqjyg=\n"));
                this.a.k0(lCObject);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(LCIMConversation lCIMConversation) {
            super(0);
            this.b = lCIMConversation;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m243invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m243invoke() {
            String unused = yh0.this.m;
            n72.a("ElEMbpOm1UMmRhZ7kqz0QxFBGm2I8obP95qanmUgCYuFu+73fElArvDR9YE=\n", "YDR/HvzIpiY=\n");
            yh0.this.g.remove(this.b);
            yh0 yh0Var = yh0.this;
            yh0Var.Z(this.b, new a(yh0Var));
        }
    }

    public static final class s extends u01 implements Function1 {
        public s() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("O2U=\n", "UhG/SiInhRM=\n"));
            String unused = yh0.this.m;
            n72.a("5am4xAEaMonRvqLRABATiea5rscaTmEFAGIuNPec7kFyQ1pd7vWkSCYkfxE=\n", "l8zLtG50Qew=\n");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class t implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public t(Function1 function1) {
            rt0.f(function1, n72.a("yFg/1xN7xQk=\n", "ri1RtGcSqmc=\n"));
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

    public static final class u extends u01 implements Function1 {
        public u() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LCObject) obj);
            return pi2.a;
        }

        public final void invoke(LCObject lCObject) {
            rt0.f(lCObject, n72.a("3+o=\n", "tp48l2cGPyo=\n"));
            String unused = yh0.this.m;
            n72.a("h9CxszDkFjSa1ZWzGvcLOJvf/fYk8xMwgNiouJANy7diASFe5nP1zhsNRg==\n", "9LHH1naWf1E=\n");
        }
    }

    public static final class v extends u01 implements Function1 {
        public final /* synthetic */ ArrayList b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(ArrayList arrayList) {
            super(1);
            this.b = arrayList;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }

        public final void invoke(List list) {
            String string;
            String string2;
            rt0.f(list, n72.a("1Dg=\n", "vUwnsfYXPQE=\n"));
            ArrayList arrayList = this.b;
            yh0 yh0Var = yh0.this;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    nt.o();
                }
                LCObject lCObject = (LCObject) obj;
                Object obj2 = lCObject.get(n72.a("mVePDw4FIPg=\n", "7CTqfWBkTZ0=\n"));
                String str = "";
                if (obj2 == null || (string = obj2.toString()) == null) {
                    string = "";
                }
                Object obj3 = lCObject.get(n72.a("8gCCBJGi\n", "k3bjcPDQQTo=\n"));
                if (obj3 != null && (string2 = obj3.toString()) != null) {
                    str = string2;
                }
                ec1 ec1Var = ec1.a;
                LCIMConversation lCIMConversation = (LCIMConversation) vt.D(arrayList, i);
                String objectId = lCObject.getObjectId();
                rt0.e(objectId, n72.a("NU7CRdsNNiQmYtIil0l9bg==\n", "Uiu2CrlnU0c=\n"));
                yh0Var.J().add(ec1Var.a(lCIMConversation, str, string, objectId));
                i = i2;
            }
            yh0.v(yh0.this).getRealConversationLiveData().postValue(yh0.this.J());
        }
    }

    public static final class w extends u01 implements Function1 {
        public static final w a = new w();

        public w() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("HNc=\n", "daNZWgJf08k=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    private final String K(LCIMConversation lCIMConversation) {
        List<String> members = lCIMConversation.getMembers();
        rt0.e(members, n72.a("ImkeVBCzXPE3f0I3W/AX\n", "RQxqGXXePpQ=\n"));
        String str = "";
        for (String str2 : members) {
            LCUser lCUserH = gn0.a.h();
            if (!rt0.a(str2, lCUserH != null ? lCUserH.getObjectId() : null)) {
                rt0.c(str2);
                str = str2;
            }
        }
        return str;
    }

    public static /* synthetic */ void M(yh0 yh0Var, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        yh0Var.L(z);
    }

    private final void N() {
        TextView textView;
        TextView textView2;
        ImageView imageView;
        FragmentFriendBinding binding = getBinding();
        if (binding != null && (imageView = binding.ivMore) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: vh0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    yh0.O(this.a, view);
                }
            });
        }
        FragmentFriendBinding binding2 = getBinding();
        if (binding2 != null && (textView2 = binding2.tvTitle) != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: wh0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    yh0.P(view);
                }
            });
        }
        FragmentFriendBinding binding3 = getBinding();
        if (binding3 == null || (textView = binding3.editText) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: xh0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yh0.Q(this.a, view);
            }
        });
    }

    public static final void O(yh0 yh0Var, View view) {
        rt0.f(yh0Var, n72.a("HTdxdddF\n", "aV8YBvN1o0Y=\n"));
        yh0Var.l0(yh0Var.g);
    }

    public static final void P(View view) {
    }

    public static final void Q(yh0 yh0Var, View view) {
        rt0.f(yh0Var, n72.a("vsjIjJ4W\n", "yqCh/7om3GU=\n"));
        yh0Var.o0();
    }

    private final void U() {
        getViewModel().getLoginIMLiveData().observe(this, new t(new c()));
        getViewModel().getRealConversationLiveData().observe(this, new t(new d()));
        getViewModel().getFriendRequestLiveData().observe(this, new t(new e()));
    }

    private final void V() {
        ConstraintLayout constraintLayout;
        FragmentFriendBinding binding = getBinding();
        if (binding == null || (constraintLayout = binding.toolBar) == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("69UE7Mrgdlf23gH82+Y7OreeXA==\n", "mbB1maOSExQ=\n"));
        int iA = ik2.a(contextRequireContext);
        Context contextRequireContext2 = requireContext();
        rt0.e(contextRequireContext2, n72.a("ZGH/zIKnGrt5avrck6FX1jgqpw==\n", "FgSOuevVf/g=\n"));
        this.j = iA + e60.a(contextRequireContext2, 66);
        constraintLayout.getLayoutParams().height = this.j;
    }

    private final void Y() {
        V();
        W();
        S();
        T();
        X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(List list) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LCIMConversation lCIMConversation = (LCIMConversation) it.next();
            Object obj = lCIMConversation.get(n72.a("REAeH6U=\n", "JSdsesASss8=\n"));
            if (obj == null) {
                obj = "";
            } else {
                rt0.c(obj);
            }
            if (rt0.a(obj, n72.a("07lVQ7PJrw3TpUQ=\n", "vdYhEda632I=\n"))) {
                arrayList.remove(lCIMConversation);
                this.g.add(lCIMConversation);
            } else {
                arrayList2.add(K(lCIMConversation));
            }
        }
        ((FriendViewModel) getViewModel()).getFriendRequestLiveData().postValue(this.g);
        h0(arrayList2, new v(arrayList), w.a);
    }

    public static final /* synthetic */ FragmentFriendBinding q(yh0 yh0Var) {
        return yh0Var.getBinding();
    }

    public static final /* synthetic */ FriendViewModel v(yh0 yh0Var) {
        return yh0Var.getViewModel();
    }

    public final void F() {
        if (this.b) {
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        rt0.e(fragmentActivityRequireActivity, n72.a("x0emOifCq6TWVr45J8S3zZsM+WY=\n", "tSLXT06wzuU=\n"));
        String bySp = UtilsKt.getBySp(fragmentActivityRequireActivity, n72.a("Zaof3krcRg==\n", "BMl8sT+yMjM=\n"));
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        rt0.e(fragmentActivityRequireActivity2, n72.a("oj6Kv7mGGmuzL5K8uYAGAv511eM=\n", "0Fv7ytD0fyo=\n"));
        String bySp2 = UtilsKt.getBySp(fragmentActivityRequireActivity2, n72.a("ijr7QpInPeWbOOtekCY73g==\n", "61mYLedJSbo=\n"));
        if (bySp == null || bySp.length() == 0 || bySp2 == null || bySp2.length() == 0) {
            n0();
        } else {
            M(this, false, 1, null);
        }
    }

    public final void G(boolean z) {
        f0(z);
    }

    public final void H(List list) {
        String string;
        String string2;
        String string3;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LCObject lCObject = (LCObject) it.next();
            String string4 = lCObject.getString(n72.a("+DN73kbt0Q==\n", "l0QVuzSktdA=\n"));
            LCUser lCUserH = gn0.a.h();
            boolean zA = rt0.a(string4, String.valueOf(lCUserH != null ? lCUserH.getObjectId() : null));
            String str = "";
            if (zA) {
                string = lCObject.getString(n72.a("4e/o7k8Oii70+vv7\n", "lY6aiSp6y1g=\n"));
                if (string == null) {
                    string = "";
                } else {
                    rt0.c(string);
                }
                string2 = lCObject.getString(n72.a("lvydrHpHQUiP+A==\n", "4p3vyx8zDyk=\n"));
                if (string2 == null) {
                    string2 = "";
                } else {
                    rt0.c(string2);
                }
                string3 = lCObject.getString(n72.a("GrQB+EqpE+E=\n", "btVzny/dWoU=\n"));
                if (string3 != null) {
                    rt0.c(string3);
                    str = string3;
                }
            } else {
                string = lCObject.getString(n72.a("mJe9gmEV37uDgaE=\n", "9+DT5xNUqdo=\n"));
                if (string == null) {
                    string = "";
                } else {
                    rt0.c(string);
                }
                string2 = lCObject.getString(n72.a("FcEt2MI=\n", "erZDvbAwi2g=\n"));
                if (string2 == null) {
                    string2 = "";
                } else {
                    rt0.c(string2);
                }
                string3 = lCObject.getString(n72.a("kDbZLTBICw==\n", "/0G3SEIBb3k=\n"));
                if (string3 != null) {
                    rt0.c(string3);
                    str = string3;
                }
            }
            lCObject.put(n72.a("ZDTr\n", "EUaHuxP2xmw=\n"), string);
            lCObject.put(n72.a("eBrd/g==\n", "Fnuwm9RTBG4=\n"), string2);
            lCObject.put(n72.a("IRPy\n", "VHqW9uZxjA4=\n"), str);
        }
    }

    public final ArrayList I() {
        return this.c;
    }

    public final ArrayList J() {
        return this.d;
    }

    public final void L(boolean z) {
        R();
        Y();
        U();
        G(z);
        N();
    }

    public final void R() {
        gn0.a.j();
        hn0.a.a(this);
    }

    public final void S() {
        HandledScrollView handledScrollView;
        FragmentFriendBinding binding = getBinding();
        if (binding == null || (handledScrollView = binding.handledScrollView) == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("CI22JxYutnsVhrM3Byj7FlTG7g==\n", "eujHUn9c0zg=\n"));
        float fA = e60.a(contextRequireContext, 132) + this.j;
        this.i = fA;
        handledScrollView.setHandleScrollDy(fA);
        handledScrollView.setScrollTopListener(new a());
    }

    public final void T() {
        RecyclerView recyclerView;
        this.f = new ra1();
        FragmentFriendBinding binding = getBinding();
        if (binding == null || (recyclerView = binding.rvMessageList) == null) {
            return;
        }
        recyclerView.setAdapter(this.f);
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(getMContext(), 1, false));
        recyclerView.addItemDecoration(new b(recyclerView));
    }

    public final void W() {
        ConstraintLayout constraintLayout;
        FragmentFriendBinding binding = getBinding();
        if (binding != null && (constraintLayout = binding.topAppBar) != null) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.j - 25;
            }
            constraintLayout.setLayoutParams(layoutParams);
        }
        LCUser lCUserH = gn0.a.h();
        p0(String.valueOf(lCUserH != null ? lCUserH.getUsername() : null));
        String str = (String) hh.a.d().get(n72.a("+pRz\n", "j/0XqldaHi4=\n"));
        if (str == null) {
            str = "";
        }
        gx1 gx1Var = new gx1();
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("YdJbyLN0o+t82V7YonLuhj2ZAw==\n", "E7cqvdoGxqg=\n"));
        xc xcVarD0 = gx1Var.d0(new oq(), new yy1(e60.a(contextRequireContext, 25)));
        rt0.e(xcVarD0, n72.a("uyHuWDQI8muie6EYaUc=\n", "z1OPNkdunRk=\n"));
        ww1 ww1VarA = com.bumptech.glide.a.v(this).t(di2.a.i(str)).a((gx1) xcVarD0);
        FragmentFriendBinding binding2 = getBinding();
        rt0.c(binding2);
        ww1VarA.q0(binding2.ivSelfAvatar);
    }

    public final void X() {
        RecyclerView recyclerView;
        this.e = new vj2();
        FragmentFriendBinding binding = getBinding();
        if (binding == null || (recyclerView = binding.rvUserList) == null) {
            return;
        }
        recyclerView.setAdapter(this.e);
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(getMContext(), 0, false));
        recyclerView.addItemDecoration(new f());
    }

    public final void Z(LCIMConversation lCIMConversation, Function1 function1) {
        gn0.a.l(K(lCIMConversation), new g(lCIMConversation, this, function1), new h());
    }

    @Override // defpackage.ym0
    public void a(LCIMClient lCIMClient, LCIMConversation lCIMConversation, String str) {
        if (rt0.a(lCIMConversation != null ? lCIMConversation.get(n72.a("smAptzU=\n", "0wdb0lAwpy8=\n")) : null, n72.a("ql7RtKKV4caqQsA=\n", "xDGl5sfmkak=\n"))) {
            this.g.add(lCIMConversation);
            getViewModel().getFriendRequestLiveData().postValue(this.g);
        }
    }

    public final void a0(List list) {
        rt0.f(list, n72.a("f9Nayg==\n", "G7IuqwQvibA=\n"));
        this.c.addAll(0, list);
        vj2 vj2Var = this.e;
        if (vj2Var != null) {
            vj2Var.d(list);
        }
        vj2 vj2Var2 = this.e;
        if (vj2Var2 != null) {
            vj2Var2.h(this.d);
        }
    }

    @Override // defpackage.ym0
    public void b(LCIMClient lCIMClient, LCIMConversation lCIMConversation, JSONObject jSONObject, String str) {
        af2.g(n72.a("V1O3OTCuj2wLB6ZH\n", "suIp37AJafg=\n"));
    }

    public final void b0(LCIMConversation lCIMConversation, String str, String str2) {
        if (g0(lCIMConversation)) {
            return;
        }
        c0(ec1.b(ec1.a, lCIMConversation, str2 == null ? "" : str2, str == null ? "" : str, null, 8, null));
    }

    @Override // defpackage.ym0
    public void c(LCIMMessage lCIMMessage, LCIMConversation lCIMConversation, LCIMClient lCIMClient) {
        n72.a("3LQmRbvYM0jW4EvGXB23pwM83aguKv0=\n", "s9prIMirUi8=\n");
        d0(lCIMMessage, new o(lCIMConversation));
        wa1.a.a(lCIMConversation, lCIMMessage);
    }

    public final void c0(su0 su0Var) {
        this.d.add(0, su0Var);
        vj2 vj2Var = this.e;
        if (vj2Var != null) {
            vj2Var.h(this.d);
        }
        ra1 ra1Var = this.f;
        if (ra1Var != null) {
            ra1Var.b(su0Var);
        }
    }

    public final void d0(LCIMMessage lCIMMessage, Function2 function2) {
        String str;
        String from;
        LCObject lCObject;
        String string;
        Iterator it = this.c.iterator();
        do {
            str = "";
            if (!it.hasNext()) {
                gn0 gn0Var = gn0.a;
                from = lCIMMessage != null ? lCIMMessage.getFrom() : null;
                gn0Var.l(from != null ? from : "", new i(function2, this), j.a);
                return;
            } else {
                lCObject = (LCObject) it.next();
                from = lCIMMessage != null ? lCIMMessage.getFrom() : null;
                string = lCObject.getString(n72.a("tKYB\n", "wc9l0JOaL1g=\n"));
                if (string == null) {
                    string = "";
                } else {
                    rt0.c(string);
                }
            }
        } while (!rt0.a(from, string));
        String string2 = lCObject.getString(n72.a("TWbv1A==\n", "IweCsaWqRhc=\n"));
        if (string2 == null) {
            string2 = "";
        } else {
            rt0.c(string2);
        }
        String string3 = lCObject.getString(n72.a("Wgqm\n", "L3jKuWBbq04=\n"));
        if (string3 != null) {
            rt0.c(string3);
            str = string3;
        }
        function2.invoke(string2, str);
    }

    public final void e0() {
        gn0.a.s(new k(), l.a);
    }

    public final void f0(boolean z) {
        String bySp;
        String bySp2;
        if (z) {
            getViewModel().getLoginIMLiveData().postValue(new LCUser());
            return;
        }
        Context mContext = getMContext();
        String str = "";
        if (mContext == null || (bySp = UtilsKt.getBySp(mContext, n72.a("ml8s7gco9Q==\n", "+zxPgXJGgac=\n"))) == null) {
            bySp = "";
        }
        Context mContext2 = getMContext();
        if (mContext2 != null && (bySp2 = UtilsKt.getBySp(mContext2, n72.a("btlhxgX7zOB/23HaB/rK2w==\n", "D7oCqXCVuL8=\n"))) != null) {
            str = bySp2;
        }
        if (bySp.length() <= 0 || str.length() <= 0) {
            return;
        }
        gn0.a.k(bySp, str, new m(), n.a);
    }

    public final boolean g0(LCIMConversation lCIMConversation) {
        Date lastMessageAt;
        LCIMMessage lastMessage;
        int i2 = 0;
        for (Object obj : this.d) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                nt.o();
            }
            su0 su0Var = (su0) obj;
            if (rt0.a(lCIMConversation != null ? lCIMConversation.getConversationId() : null, ((LCIMConversation) su0Var.C(n72.a("iTZR7Q==\n", "6lk/m0PFGL0=\n"), LCIMConversation.class)).getConversationId())) {
                su0Var.put(n72.a("RTzuDA==\n", "JlOAen0IBEc=\n"), lCIMConversation);
                su0Var.put(n72.a("V3qg2UjT4Q==\n", "NBXOrS29lcs=\n"), String.valueOf((lCIMConversation == null || (lastMessage = lCIMConversation.getLastMessage()) == null) ? null : lastMessage.getContent()));
                su0Var.put(n72.a("V0g1Hw==\n", "IyFYelsS0wM=\n"), String.valueOf((lCIMConversation == null || (lastMessageAt = lCIMConversation.getLastMessageAt()) == null) ? null : Long.valueOf(lastMessageAt.getTime())));
                su0Var.put(n72.a("kgZM+zVazC2SBmo=\n", "52genlQ+j0I=\n"), String.valueOf(lCIMConversation != null ? Integer.valueOf(lCIMConversation.getUnreadMessagesCount()) : null));
                ra1 ra1Var = this.f;
                if (ra1Var == null) {
                    return true;
                }
                ra1Var.notifyItemChanged(i2);
                return true;
            }
            i2 = i3;
        }
        return false;
    }

    public final void h0(List list, Function1 function1, Function1 function12) {
        gn0.a.m(list, function1, function12);
    }

    public final void i0(Function1 function1, Function1 function12) {
        gn0.a.n(function1, function12);
    }

    public final void j0(LCIMConversation lCIMConversation, boolean z) {
        rt0.f(lCIMConversation, n72.a("Qf5PXWNZY9JW+E5F\n", "IpEhKwYrELM=\n"));
        gn0 gn0Var = gn0.a;
        gn0Var.w(lCIMConversation, z, p.a, q.a);
        if (z) {
            gn0Var.u(lCIMConversation, n72.a("34AKmCuNr4mL7yDzdqna2oGyftktxMW13J09Ag==\n", "OQibfJAhSj4=\n"), new r(lCIMConversation), new s());
        }
    }

    public final void k0(LCObject lCObject) {
        String string;
        String string2;
        String string3;
        String str = (String) hh.a.d().get(n72.a("OHfW\n", "TR6yeNtPIIk=\n"));
        if (str == null) {
            str = "";
        }
        HashMap<String, String> map = new HashMap<>();
        String strA = n72.a("gxujvJ8KLqiWDrCp\n", "93rR2/p+b94=\n");
        Object obj = lCObject.get(n72.a("Y+qjfzcz\n", "ApzCC1ZBHUs=\n"));
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        map.put(strA, string);
        String strA2 = n72.a("sL4Y52jE/8o=\n", "xN9qgA2wtq4=\n");
        Object obj2 = lCObject.get(n72.a("rLJHvvsgksw=\n", "w9At25hU26g=\n"));
        if (obj2 == null || (string2 = obj2.toString()) == null) {
            string2 = "";
        }
        map.put(strA2, string2);
        String strA3 = n72.a("qlEhiYHS9oGzVQ==\n", "3jBT7uSmuOA=\n");
        Object obj3 = lCObject.get(n72.a("kEEEl6FcCLM=\n", "5TJh5c89ZdY=\n"));
        if (obj3 == null || (string3 = obj3.toString()) == null) {
            string3 = "";
        }
        map.put(strA3, string3);
        String strA4 = n72.a("nNhKp7w=\n", "868kws76pV0=\n");
        gn0 gn0Var = gn0.a;
        LCUser lCUserH = gn0Var.h();
        String username = lCUserH != null ? lCUserH.getUsername() : null;
        if (username == null) {
            username = "";
        }
        map.put(strA4, username);
        String strA5 = n72.a("wyaec/9hXA==\n", "rFHwFo0oOKU=\n");
        LCUser lCUserH2 = gn0Var.h();
        String objectId = lCUserH2 != null ? lCUserH2.getObjectId() : null;
        map.put(strA5, objectId != null ? objectId : "");
        map.put(n72.a("o1sKWZEhOVi4TRY=\n", "zCxkPONgTzk=\n"), di2.a.i(str));
        getViewModel().saveFriendRelation(map, new u());
    }

    public final void l0(List list) {
        new bi0(list).show(requireActivity().getSupportFragmentManager(), n72.a("sV95rcslWT2RXGKhxjQ=\n", "8DsPxKhAH08=\n"));
    }

    public final void n0() {
        startActivityForResult(new Intent(requireActivity(), (Class<?>) IMLoginActivity.class), this.a);
    }

    public final void o0() {
        Intent intent = new Intent(requireActivity(), (Class<?>) SearchFriendActivity.class);
        ArrayList arrayList = new ArrayList();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            arrayList.add(((LCObject) it.next()).getString(n72.a("hkMl\n", "8ypBsFbdeMg=\n")));
        }
        intent.putExtra(n72.a("ZUWTBAD4Jg==\n", "Azf6YW6cVfE=\n"), arrayList);
        startActivity(intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == this.a && intent != null && intent.getBooleanExtra(n72.a("hzJEYJ8=\n", "610jCfGClrU=\n"), false)) {
            L(true);
            this.b = true;
        }
    }

    @Override // com.cofbro.hymvvmutils.base.BaseFragment
    public void onAllViewCreated(Bundle bundle) {
        F();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            return;
        }
        F();
    }

    public final void p0(String str) {
        FragmentFriendBinding binding = getBinding();
        TextView textView = binding != null ? binding.tvSelfUsername : null;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    @Override // com.cofbro.hymvvmutils.base.BaseFragment
    public void showLoading(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        af2.g(str);
    }
}
