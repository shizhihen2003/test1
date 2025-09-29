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
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cn.leancloud.LCObject;
import cn.leancloud.LCUser;
import cn.leancloud.im.v2.LCIMConversation;
import com.cofbro.qian.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class bi0 extends androidx.fragment.app.c {
    public final List a;
    public final String b;
    public ai0 c;
    public View d;
    public ArrayList e;
    public final ArrayList f;

    public static final class a extends u01 implements Function1 {
        public a() {
            super(1);
        }

        public final void a(int i) {
            yh0 yh0VarU = bi0.this.u();
            if (yh0VarU != null) {
                bi0 bi0Var = bi0.this;
                LCIMConversation lCIMConversation = (LCIMConversation) vt.D(bi0Var.a, i);
                if (lCIMConversation != null) {
                    ai0 ai0Var = bi0Var.c;
                    if (ai0Var != null) {
                        ai0Var.e(i);
                    }
                    yh0VarU.j0(lCIMConversation, true);
                    yh0VarU.a0(bi0Var.e);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).intValue());
            return pi2.a;
        }
    }

    public static final class b extends u01 implements Function1 {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("7dQ=\n", "hKB92H3gi9k=\n"));
            bi0.this.y(list);
            ai0 ai0Var = bi0.this.c;
            if (ai0Var != null) {
                ai0Var.f(bi0.this.f);
            }
        }
    }

    public static final class c extends u01 implements Function1 {
        public c() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("iys=\n", "4l/JhGrlBn8=\n"));
            String unused = bi0.this.b;
            n72.a("JlZdpn6lGOIlalayaMpLYciG0HulF/8vsauPMLhRjQb4xpxl70TO\n", "VyM41Afwa4c=\n");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public bi0(List list) {
        rt0.f(list, n72.a("7FJw7Q==\n", "jz0em7bopy8=\n"));
        this.a = list;
        this.b = n72.a("axr0QEDFaSNcHfhWWudJJ0oF+Eta\n", "LWidJS6hO0Y=\n");
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    private final void t() {
        x(this.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final yh0 u() {
        Fragment fragmentI0 = requireActivity().getSupportFragmentManager().i0(n72.a("boIYk2G1yddJlxyTYaU=\n", "KPBx9g/Rj6U=\n"));
        if (fragmentI0 instanceof yh0) {
            return (yh0) fragmentI0;
        }
        return null;
    }

    private final void w() {
        View view = this.d;
        RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(R.id.rv_content) : null;
        ai0 ai0Var = new ai0();
        ai0Var.g(new a());
        this.c = ai0Var;
        if (recyclerView != null) {
            recyclerView.setAdapter(ai0Var);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View decorView;
        Resources resources;
        DisplayMetrics displayMetrics;
        rt0.f(layoutInflater, n72.a("fwCViNsBC/U=\n", "Fm7z5Lp1boc=\n"));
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
        View viewInflate = getLayoutInflater().inflate(R.layout.fragment_friend_request, viewGroup, false);
        this.d = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        rt0.f(view, n72.a("cvlkFg==\n", "BJABYd2K3EE=\n"));
        t();
        w();
    }

    public final String v(LCIMConversation lCIMConversation) {
        List<String> members = lCIMConversation.getMembers();
        rt0.e(members, n72.a("XohRDK2CesJLng1v5sEx\n", "Oe0lQcjvGKc=\n"));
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

    public final void x(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(v((LCIMConversation) it.next()));
        }
        gn0.a.m(arrayList, new b(), new c());
    }

    public final void y(List list) {
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                nt.o();
            }
            LCObject lCObject = (LCObject) obj;
            ec1 ec1Var = ec1.a;
            this.f.add(ec1Var.d((LCIMConversation) vt.D(this.a, i), lCObject));
            this.e.add(ec1Var.f(lCObject));
            i = i2;
        }
    }
}
