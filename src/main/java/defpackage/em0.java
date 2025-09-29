package defpackage;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.hymvvmutils.base.BaseFragment;
import com.cofbro.hymvvmutils.base.BaseResponse;
import com.cofbro.qian.databinding.FragmentHomeworkBinding;
import com.cofbro.qian.wrapper.WrapperActivity;
import com.cofbro.qian.wrapper.did.DoHomeworkActivity;
import com.cofbro.qian.wrapper.homework.HomeworkViewModel;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class em0 extends BaseFragment<HomeworkViewModel, FragmentHomeworkBinding> {
    public String a = "";
    public yl0 b;
    public WrapperActivity c;
    public boolean d;

    public static final class a extends fa2 implements Function2 {
        public int a;

        public a(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return em0.this.new a(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                em0 em0Var = em0.this;
                this.a = 1;
                if (em0Var.B(this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("6VgotCKSxDWtSyGrd4vOMqpbIb5tlM41rVAqrm2NzjKqTi2sasbIevhWMaxriM4=\n", "ijlE2ALmqxU=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class b extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ em0 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, em0 em0Var, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = em0Var;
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
                String strString;
                ResponseBody responseBodyBody;
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    mm0 mm0Var = mm0.a;
                    Response response = (Response) this.b.getData();
                    if (response == null || (responseBodyBody = response.body()) == null || (strString = responseBodyBody.string()) == null) {
                        strString = "";
                    }
                    String strA = mm0Var.a(strString);
                    em0 em0Var = this.c;
                    this.a = 1;
                    if (em0Var.C(strA, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("UrHKEit2NjYWosMNfm88MRGywxhkcDw2FrnICGRpPDERp88KYyI6eUO/0wpibDw=\n", "MdCmfgsCWRY=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        public b() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(em0.this), q40.b(), null, new a(baseResponse, em0.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class c extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ em0 c;

            /* renamed from: em0$c$a$a, reason: collision with other inner class name */
            public static final class C0092a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ em0 b;
                public final /* synthetic */ List c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0092a(em0 em0Var, List list, fx fxVar) {
                    super(2, fxVar);
                    this.b = em0Var;
                    this.c = list;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0092a(this.b, this.c, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0092a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    SmartRefreshLayout smartRefreshLayout;
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("MeGL2HDAEjF18oLHJdkYNnLigtI/xhgxdemJwj/fGDZy947AOJQefiDvksA52hg=\n", "UoDntFC0fRE=\n"));
                    }
                    oy1.b(obj);
                    if (this.b.d) {
                        this.b.d = false;
                        FragmentHomeworkBinding fragmentHomeworkBindingN = em0.n(this.b);
                        if (fragmentHomeworkBindingN != null && (smartRefreshLayout = fragmentHomeworkBindingN.rflHomework) != null) {
                            smartRefreshLayout.o();
                        }
                    }
                    yl0 yl0Var = this.b.b;
                    if (yl0Var != null) {
                        yl0Var.f(this.c);
                    }
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, em0 em0Var, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = em0Var;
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
                String strString;
                ResponseBody responseBodyBody;
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    mm0 mm0Var = mm0.a;
                    Response response = (Response) this.b.getData();
                    if (response == null || (responseBodyBody = response.body()) == null || (strString = responseBodyBody.string()) == null) {
                        strString = "";
                    }
                    List listC = mm0Var.c(strString);
                    a71 a71VarC = q40.c();
                    C0092a c0092a = new C0092a(this.c, listC, null);
                    this.a = 1;
                    if (cg.e(a71VarC, c0092a, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("s5YgKVsuSBz3hSk2DjdCG/CVKSMUKEIc954iMxQxQhvwgCUxE3pEU6KYOTESNEI=\n", "0PdMRXtaJzw=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        public c() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(em0.this), q40.b(), null, new a(baseResponse, em0.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class d extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ em0 c;

            /* renamed from: em0$d$a$a, reason: collision with other inner class name */
            public static final class C0093a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ em0 b;
                public final /* synthetic */ su0 c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0093a(em0 em0Var, su0 su0Var, fx fxVar) {
                    super(2, fxVar);
                    this.b = em0Var;
                    this.c = su0Var;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0093a(this.b, this.c, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0093a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("mw9puJg5d0/fHGCnzSB9SNgMYLLXP31P3wdrotcmfUjYGWyg0G17AIoBcKDRI30=\n", "+G4F1LhNGG8=\n"));
                    }
                    oy1.b(obj);
                    this.b.E(this.c);
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, em0 em0Var, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = em0Var;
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
                String strString;
                ResponseBody responseBodyBody;
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    Response response = (Response) this.b.getData();
                    if (response == null || (responseBodyBody = response.body()) == null || (strString = responseBodyBody.string()) == null) {
                        strString = "";
                    }
                    su0 su0VarE = mm0.a.e(strString);
                    a71 a71VarC = q40.c();
                    C0093a c0093a = new C0093a(this.c, su0VarE, null);
                    this.a = 1;
                    if (cg.e(a71VarC, c0093a, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("1Vmutcxb3HqRSqeqmULWfZZap7+DXdZ6kVGsr4NE1n2WT6uthA/QNcRXt62FQdY=\n", "tjjC2ewvs1o=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        public d() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(em0.this), q40.b(), null, new a(baseResponse, em0.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class e extends u01 implements Function1 {
        public e() {
            super(1);
        }

        public final void a(su0 su0Var) {
            rt0.f(su0Var, n72.a("jIY=\n", "5fKYNp1QLS8=\n"));
            String strValueOf = String.valueOf(su0Var.get(n72.a("Qne4\n", "NwXUSHwlQ+8=\n")));
            em0.this.a = String.valueOf(su0Var.get(n72.a("upn63uM=\n", "zvCOsoYh0tQ=\n")));
            if (strValueOf.length() > 0) {
                em0.this.D(strValueOf);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((su0) obj);
            return pi2.a;
        }
    }

    public static final class f implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public f(Function1 function1) {
            rt0.f(function1, n72.a("IHknxcaXkPc=\n", "RgxJprL+/5k=\n"));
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

    public static final void A(SmartRefreshLayout smartRefreshLayout, em0 em0Var, dw1 dw1Var) {
        rt0.f(smartRefreshLayout, n72.a("5ZcTqmblXLaxjwI=\n", "weN7wxW6PcY=\n"));
        rt0.f(em0Var, n72.a("ugN6XsSG\n", "zmsTLeC21/I=\n"));
        rt0.f(dw1Var, n72.a("ULQ=\n", "OcBDBuiWXSE=\n"));
        smartRefreshLayout.k(0, 5000, 1.0f, false);
        em0Var.d = true;
        em0Var.w();
    }

    public static final /* synthetic */ FragmentHomeworkBinding n(em0 em0Var) {
        return em0Var.getBinding();
    }

    private final void w() {
        if (this.c != null) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new a(null), 2, null);
        }
    }

    private final void x() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        rt0.d(fragmentActivityRequireActivity, n72.a("Q8UwhT7nqaND3yjJfOHorkzDKMlq6+ijQt5xh2vopO1ZySyMPuenoAPTM4989qfjXNk9hzDzuqxd\nwDmbMNO6rF3AOZtf57ykW9kokA==\n", "LbBc6R6EyM0=\n"));
        this.c = (WrapperActivity) fragmentActivityRequireActivity;
    }

    private final void y() {
        getViewModel().getEncLiveData().observe(this, new f(new b()));
        getViewModel().getHomeworkListHTML().observe(this, new f(new c()));
        getViewModel().getTodoWorkLiveData().observe(this, new f(new d()));
    }

    private final void z() {
        final SmartRefreshLayout smartRefreshLayout;
        RecyclerView recyclerView;
        yl0 yl0Var = new yl0();
        yl0Var.g(new e());
        this.b = yl0Var;
        FragmentHomeworkBinding binding = getBinding();
        if (binding != null && (recyclerView = binding.rvHomework) != null) {
            recyclerView.setAdapter(this.b);
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        }
        FragmentHomeworkBinding binding2 = getBinding();
        if (binding2 == null || (smartRefreshLayout = binding2.rflHomework) == null) {
            return;
        }
        smartRefreshLayout.A(new oh1() { // from class: dm0
            @Override // defpackage.oh1
            public final void a(dw1 dw1Var) {
                em0.A(smartRefreshLayout, this, dw1Var);
            }
        });
    }

    public final Object B(fx fxVar) {
        String strI;
        String strH;
        String strK;
        WrapperActivity wrapperActivity = this.c;
        String str = "";
        if (wrapperActivity == null || (strI = wrapperActivity.I()) == null) {
            strI = "";
        }
        WrapperActivity wrapperActivity2 = this.c;
        if (wrapperActivity2 == null || (strH = wrapperActivity2.H()) == null) {
            strH = "";
        }
        WrapperActivity wrapperActivity3 = this.c;
        if (wrapperActivity3 != null && (strK = wrapperActivity3.K()) != null) {
            str = strK;
        }
        Object objRequestForEnc = getViewModel().requestForEnc(di2.a.B(strI, strH, str), fxVar);
        return objRequestForEnc == ut0.c() ? objRequestForEnc : pi2.a;
    }

    public final Object C(String str, fx fxVar) {
        String strI;
        String strH;
        String strK;
        WrapperActivity wrapperActivity = this.c;
        String str2 = "";
        if (wrapperActivity == null || (strI = wrapperActivity.I()) == null) {
            strI = "";
        }
        WrapperActivity wrapperActivity2 = this.c;
        if (wrapperActivity2 == null || (strH = wrapperActivity2.H()) == null) {
            strH = "";
        }
        WrapperActivity wrapperActivity3 = this.c;
        if (wrapperActivity3 != null && (strK = wrapperActivity3.K()) != null) {
            str2 = strK;
        }
        Object objRequestForHomeworkHTML = getViewModel().requestForHomeworkHTML(di2.a.m(strI, strH, str2, str), fxVar);
        return objRequestForHomeworkHTML == ut0.c() ? objRequestForHomeworkHTML : pi2.a;
    }

    public final void D(String str) {
        getViewModel().toDoHomework(str);
    }

    public final void E(su0 su0Var) {
        Intent intent = new Intent(requireActivity(), (Class<?>) DoHomeworkActivity.class);
        intent.putExtra(n72.a("H6CK\n", "atLmr84ByB8=\n"), String.valueOf(su0Var.get(n72.a("vjyn\n", "y07L26cOOVc=\n"))));
        intent.putExtra(n72.a("H+Z/y4RenWQc4E/fgQ==\n", "b5Qare0mzQs=\n"), String.valueOf(su0Var.get(n72.a("3X+GSyIrOgHeebZfJw==\n", "rQ3jLUtTam4=\n"))));
        intent.putExtra(n72.a("PPwNxUGV/tQ=\n", "S5N/rhXsjrE=\n"), String.valueOf(su0Var.get(n72.a("qTAsWwybxc0=\n", "3l9eMFjitag=\n"))));
        intent.putExtra(n72.a("31z1BRLjtMLSVug=\n", "uzmGZmCKxLY=\n"), String.valueOf(su0Var.get(n72.a("qEr6G3+gyG2lQOc=\n", "zC+JeA3JuBk=\n"))));
        intent.putExtra(n72.a("2hIED+c=\n", "rntwY4K9EFQ=\n"), this.a);
        intent.putExtra(n72.a("7bP9PAXB\n", "nsabWmy5GFA=\n"), String.valueOf(su0Var.get(n72.a("OY9HBXnE\n", "SvohYxC8DAM=\n"))));
        intent.putExtra(n72.a("UT2ezfasFh5WL4PU\n", "MEnqrJXERWs=\n"), String.valueOf(su0Var.get(n72.a("60b+RTmU3JXsVONc\n", "ijKKJFr8j+A=\n"))));
        intent.putExtra(n72.a("+NaoRdCNVKE=\n", "l7TCILP5PcU=\n"), String.valueOf(su0Var.get(n72.a("OIXSpLGitjU=\n", "V+e4wdLW31E=\n"))));
        intent.putExtra(n72.a("wrK8O4Pfa2w=\n", "pNvQXs2+Bgk=\n"), String.valueOf(su0Var.get(n72.a("6hac4LqjLZw=\n", "jH/whfTCQPk=\n"))));
        startActivity(intent);
    }

    @Override // com.cofbro.hymvvmutils.base.BaseFragment
    public void onAllViewCreated(Bundle bundle) {
        x();
        z();
        y();
        w();
    }
}
