package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cn.leancloud.LCUser;
import cn.leancloud.im.v2.LCIMConversation;
import com.cofbro.qian.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class rg2 extends androidx.fragment.app.c {
    public ArrayList a = new ArrayList();
    public ArrayList b = new ArrayList();
    public qg2 c;
    public RecyclerView d;

    public static final class a extends u01 implements Function1 {
        public a() {
            super(1);
        }

        public final void a(LCIMConversation lCIMConversation) {
            rt0.f(lCIMConversation, n72.a("XX0=\n", "NAnXvJrNtyY=\n"));
            String strR = rg2.this.r();
            if (strR != null) {
                rg2.this.s(lCIMConversation, strR);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((LCIMConversation) obj);
            return pi2.a;
        }
    }

    public static final class b extends u01 implements Function0 {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m237invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m237invoke() {
            af2.g(n72.a("KhgsmarPW61fcjfvxfI8\n", "z5e9cCpOvSU=\n"));
            rg2.this.dismiss();
        }
    }

    public static final class c extends u01 implements Function1 {
        public static final c a = new c();

        public c() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("wZ0=\n", "qOkdeJ2TACE=\n"));
            af2.g(n72.a("c60539cppFUnyhyTuBTA\n", "liKoNleoQfE=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    private final void o() {
        Object obj = hh.a.f().get(n72.a("ZzKRLGdwmPFgJ5UsZ2A=\n", "AUD4SQkU3oM=\n"));
        yh0 yh0Var = obj instanceof yh0 ? (yh0) obj : null;
        if (yh0Var != null) {
            this.a.addAll(yh0Var.I());
            this.b.addAll(yh0Var.J());
        }
    }

    private final void p() {
        qg2 qg2Var = new qg2();
        qg2Var.g(this.a, this.b);
        qg2Var.h(new a());
        this.c = qg2Var;
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
            recyclerView.setAdapter(this.c);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View decorView;
        Resources resources;
        DisplayMetrics displayMetrics;
        rt0.f(layoutInflater, n72.a("yDAd3PJbXhE=\n", "oV57sJMvO2M=\n"));
        Context context = getContext();
        Integer numValueOf = (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? null : Integer.valueOf(displayMetrics.heightPixels - 100);
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.setPadding(0, 0, 0, 0);
        }
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.width = -1;
        }
        if (attributes != null) {
            attributes.height = numValueOf != null ? numValueOf.intValue() : -1;
        }
        if (attributes != null) {
            attributes.gravity = 80;
        }
        if (attributes != null) {
            attributes.windowAnimations = R.style.BottomDialogAnimation;
        }
        if (window != null) {
            window.setAttributes(attributes);
        }
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable());
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.fragment_transmit, viewGroup, false);
        o();
        rt0.c(viewInflate);
        q(viewInflate);
        p();
        return viewInflate;
    }

    public final void q(View view) {
        this.d = (RecyclerView) view.findViewById(R.id.rv_transmit);
    }

    public final String r() {
        return (String) hh.a.d().get(n72.a("yexHPhdQU0v48Vw=\n", "rYMwUHs/Mi8=\n"));
    }

    public final void s(LCIMConversation lCIMConversation, String str) {
        HashMap map = new HashMap();
        gn0 gn0Var = gn0.a;
        LCUser lCUserH = gn0Var.h();
        String objectId = lCUserH != null ? lCUserH.getObjectId() : null;
        if (objectId == null) {
            objectId = "";
        }
        map.put(n72.a("JjATuw==\n", "Uklj3oVWf6M=\n"), 2);
        map.put(n72.a("++ux\n", "jIPeNF4togA=\n"), objectId);
        String strA = n72.a("YKP+UXm8XAY=\n", "BsqSNBfdMWM=\n");
        String strA2 = (String) hh.a.d().get(n72.a("VQf4fWNEVJM=\n", "M26UGA0lOfY=\n"));
        if (strA2 == null) {
            strA2 = n72.a("cmnnMCVXD1ByY+Ip\n", "FgyBUVA7e34=\n");
        }
        map.put(strA, strA2);
        gn0Var.t(lCIMConversation, str, map, new b(), c.a);
    }
}
