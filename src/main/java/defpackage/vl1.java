package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.widget.BottomNavBar;
import com.luck.picture.lib.widget.CompleteSelectView;
import com.luck.picture.lib.widget.RecyclerPreloadView;
import com.luck.picture.lib.widget.TitleBar;
import defpackage.b52;
import defpackage.jl1;
import defpackage.s3;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class vl1 extends fl1 implements lh1 {
    public static final String D = "vl1";
    public static final Object E = new Object();
    public static int F = 135;
    public jl1 A;
    public s3 B;
    public a52 C;
    public RecyclerPreloadView n;
    public TextView p;
    public TitleBar q;
    public BottomNavBar r;
    public CompleteSelectView s;
    public TextView t;
    public int v;
    public boolean x;
    public boolean y;
    public boolean z;
    public long u = 0;
    public int w = -1;

    public class a implements gh1 {
        public final /* synthetic */ boolean a;

        public a(boolean z) {
            this.a = z;
        }

        @Override // defpackage.gh1
        public void a(List list) {
            vl1.this.a2(this.a, list);
        }
    }

    public class b extends hh1 {
        public b() {
        }

        @Override // defpackage.hh1
        public void a(ArrayList arrayList, boolean z) {
            vl1.this.b2(arrayList, z);
        }
    }

    public class c implements fh1 {
        public c() {
        }

        @Override // defpackage.fh1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(LocalMediaFolder localMediaFolder) {
            vl1.this.c2(localMediaFolder);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            vl1.this.n.scrollToPosition(vl1.this.w);
            vl1.this.n.setLastVisiblePosition(vl1.this.w);
        }
    }

    public class e implements jl1.b {
        public e() {
        }

        @Override // jl1.b
        public int a(View view, int i, LocalMedia localMedia) throws Resources.NotFoundException {
            int iC = vl1.this.C(localMedia, view.isSelected());
            if (iC == 0) {
                vl1.this.d.getClass();
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(vl1.this.getContext(), R$anim.ps_anim_modal_in);
                int unused = vl1.F = (int) animationLoadAnimation.getDuration();
                view.startAnimation(animationLoadAnimation);
            }
            return iC;
        }

        @Override // jl1.b
        public void b() {
            if (l50.a()) {
                return;
            }
            vl1.this.z0();
        }

        @Override // jl1.b
        public void c(View view, int i, LocalMedia localMedia) {
            if (vl1.this.d.j != 1 || !vl1.this.d.c) {
                if (l50.a()) {
                    return;
                }
                vl1.this.v2(i, false);
            } else {
                vl1.this.d.S0.clear();
                if (vl1.this.C(localMedia, false) == 0) {
                    vl1.this.P();
                }
            }
        }

        @Override // jl1.b
        public void d(View view, int i) {
            if (vl1.this.C == null || !vl1.this.d.z0) {
                return;
            }
            ((Vibrator) vl1.this.getActivity().getSystemService("vibrator")).vibrate(50L);
            vl1.this.C.s(i);
        }
    }

    public class f implements nh1 {
        public f() {
        }

        @Override // defpackage.nh1
        public void a() {
            if (vl1.this.d.L0 != null) {
                vl1.this.d.L0.c(vl1.this.getContext());
            }
        }

        @Override // defpackage.nh1
        public void b() {
            if (vl1.this.d.L0 != null) {
                vl1.this.d.L0.a(vl1.this.getContext());
            }
        }
    }

    public class g implements mh1 {
        public g() {
        }

        @Override // defpackage.mh1
        public void a(int i, int i2) {
            vl1.this.E2();
        }

        @Override // defpackage.mh1
        public void b(int i) {
            if (i == 1) {
                vl1.this.F2();
            } else if (i == 0) {
                vl1.this.g2();
            }
        }
    }

    public class h implements b52.a {
        public final /* synthetic */ HashSet a;

        public h(HashSet hashSet) {
            this.a = hashSet;
        }

        @Override // b52.a
        public void a(int i, int i2, boolean z, boolean z2) {
            ArrayList arrayListC = vl1.this.A.c();
            if (arrayListC.size() == 0 || i > arrayListC.size()) {
                return;
            }
            LocalMedia localMedia = (LocalMedia) arrayListC.get(i);
            vl1 vl1Var = vl1.this;
            vl1.this.C.p(vl1Var.C(localMedia, vl1Var.d.h().contains(localMedia)) != -1);
        }

        @Override // b52.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HashSet getSelection() {
            for (int i = 0; i < vl1.this.d.g(); i++) {
                this.a.add(Integer.valueOf(((LocalMedia) vl1.this.d.h().get(i)).q));
            }
            return this.a;
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            vl1.this.A.notifyDataSetChanged();
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ ArrayList a;

        public j(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            vl1.this.D2(this.a);
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            vl1.this.q2();
        }
    }

    public class l extends hh1 {
        public l() {
        }

        @Override // defpackage.hh1
        public void a(ArrayList arrayList, boolean z) {
            vl1.this.d2(arrayList, z);
        }
    }

    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (vl1.this.d.N && vl1.this.d.g() == 0) {
                vl1.this.l0();
            } else {
                vl1.this.P();
            }
        }
    }

    public class n extends TitleBar.a {
        public n() {
        }

        @Override // com.luck.picture.lib.widget.TitleBar.a
        public void a() {
            if (vl1.this.B.isShowing()) {
                vl1.this.B.dismiss();
            } else {
                vl1.this.o0();
            }
        }

        @Override // com.luck.picture.lib.widget.TitleBar.a
        public void b(View view) {
            vl1.this.B.showAsDropDown(view);
        }

        @Override // com.luck.picture.lib.widget.TitleBar.a
        public void c() {
            if (vl1.this.d.i0) {
                if (SystemClock.uptimeMillis() - vl1.this.u < 500 && vl1.this.A.getItemCount() > 0) {
                    vl1.this.n.scrollToPosition(0);
                } else {
                    vl1.this.u = SystemClock.uptimeMillis();
                }
            }
        }
    }

    public class o implements s3.d {
        public o() {
        }

        @Override // s3.d
        public void a() {
            if (vl1.this.d.o0) {
                return;
            }
            q4.a(vl1.this.q.getImageArrow(), true);
        }

        @Override // s3.d
        public void b() {
            if (vl1.this.d.o0) {
                return;
            }
            q4.a(vl1.this.q.getImageArrow(), false);
        }
    }

    public class p implements pk1 {
        public final /* synthetic */ String[] a;

        public p(String[] strArr) {
            this.a = strArr;
        }

        @Override // defpackage.pk1
        public void a() {
            vl1.this.Y1();
        }

        @Override // defpackage.pk1
        public void b() {
            vl1.this.X(this.a);
        }
    }

    public class q implements ig1 {

        public class a extends hh1 {
            public a() {
            }

            @Override // defpackage.hh1
            public void a(ArrayList arrayList, boolean z) {
                vl1.this.f2(arrayList, z);
            }
        }

        public q() {
        }

        @Override // defpackage.ig1
        public void a(int i, LocalMediaFolder localMediaFolder) {
            vl1 vl1Var = vl1.this;
            vl1Var.z = vl1Var.d.D && localMediaFolder.b() == -1;
            vl1.this.A.k(vl1.this.z);
            vl1.this.q.setTitle(localMediaFolder.g());
            LocalMediaFolder localMediaFolder2 = vl1.this.d.R0;
            long jB = localMediaFolder2.b();
            if (vl1.this.d.e0) {
                if (localMediaFolder.b() != jB) {
                    localMediaFolder2.m(vl1.this.A.c());
                    localMediaFolder2.l(vl1.this.b);
                    localMediaFolder2.r(vl1.this.n.H());
                    if (localMediaFolder.d().size() <= 0 || localMediaFolder.i()) {
                        vl1.this.b = 1;
                        vl1.this.d.getClass();
                        vl1.this.c.f(localMediaFolder.b(), vl1.this.b, vl1.this.d.d0, new a());
                    } else {
                        vl1.this.C2(localMediaFolder.d());
                        vl1.this.b = localMediaFolder.c();
                        vl1.this.n.setEnabledLoadMore(localMediaFolder.i());
                        vl1.this.n.smoothScrollToPosition(0);
                    }
                }
            } else if (localMediaFolder.b() != jB) {
                vl1.this.C2(localMediaFolder.d());
                vl1.this.n.smoothScrollToPosition(0);
            }
            vl1.this.d.R0 = localMediaFolder;
            vl1.this.B.dismiss();
            if (vl1.this.C == null || !vl1.this.d.z0) {
                return;
            }
            vl1.this.C.q(vl1.this.A.f() ? 1 : 0);
        }
    }

    public class r extends BottomNavBar.b {
        public r() {
        }

        @Override // com.luck.picture.lib.widget.BottomNavBar.b
        public void a() {
            vl1.this.H0();
        }

        @Override // com.luck.picture.lib.widget.BottomNavBar.b
        public void d() {
            vl1.this.v2(0, true);
        }
    }

    public static vl1 t2() {
        vl1 vl1Var = new vl1();
        vl1Var.setArguments(new Bundle());
        return vl1Var;
    }

    public final void A2(List list) {
        try {
            try {
                if (this.d.e0 && this.x) {
                    synchronized (E) {
                        try {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (this.A.c().contains(it.next())) {
                                    it.remove();
                                }
                            }
                        } finally {
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } finally {
            this.x = false;
        }
    }

    public final void B2() {
        this.A.k(this.z);
        if (mk1.g(this.d.a, getContext())) {
            Y1();
            return;
        }
        String[] strArrA = ok1.a(S(), this.d.a);
        r0(true, strArrA);
        this.d.getClass();
        mk1.b().m(this, strArrA, new p(strArrA));
    }

    public final void C2(ArrayList arrayList) {
        long jT = T();
        if (jT > 0) {
            requireView().postDelayed(new j(arrayList), jT);
        } else {
            D2(arrayList);
        }
    }

    public final void D2(ArrayList arrayList) {
        I0(0L);
        E0(false);
        this.A.j(arrayList);
        this.d.V0.clear();
        this.d.U0.clear();
        z2();
        if (this.A.e()) {
            G2();
        } else {
            h2();
        }
    }

    @Override // defpackage.fl1
    public void E0(boolean z) {
        if (this.d.K0.c().a0()) {
            int i2 = 0;
            while (i2 < this.d.g()) {
                LocalMedia localMedia = (LocalMedia) this.d.h().get(i2);
                i2++;
                localMedia.k0(i2);
                if (z) {
                    this.A.g(localMedia.q);
                }
            }
        }
    }

    public final void E2() {
        int firstVisiblePosition;
        if (!this.d.y0 || (firstVisiblePosition = this.n.getFirstVisiblePosition()) == -1) {
            return;
        }
        ArrayList arrayListC = this.A.c();
        if (arrayListC.size() <= firstVisiblePosition || ((LocalMedia) arrayListC.get(firstVisiblePosition)).m() <= 0) {
            return;
        }
        this.t.setText(qz.e(getContext(), ((LocalMedia) arrayListC.get(firstVisiblePosition)).m()));
    }

    public final void F2() {
        if (this.d.y0 && this.A.c().size() > 0 && this.t.getAlpha() == 0.0f) {
            this.t.animate().setDuration(150L).alphaBy(1.0f).start();
        }
    }

    public final void G2() {
        LocalMediaFolder localMediaFolder = this.d.R0;
        if (localMediaFolder == null || localMediaFolder.b() == -1) {
            if (this.p.getVisibility() == 8) {
                this.p.setVisibility(0);
            }
            this.p.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R$drawable.ps_ic_no_data, 0, 0);
            this.p.setText(getString(this.d.a == f12.b() ? R$string.ps_audio_empty : R$string.ps_empty));
        }
    }

    @Override // defpackage.fl1
    public void N(LocalMedia localMedia) {
        if (!n2(this.B.g())) {
            this.A.c().add(0, localMedia);
            this.x = true;
        }
        h12 h12Var = this.d;
        if (h12Var.j == 1 && h12Var.c) {
            h12Var.S0.clear();
            if (C(localMedia, false) == 0) {
                P();
            }
        } else {
            C(localMedia, false);
        }
        this.A.notifyItemInserted(this.d.D ? 1 : 0);
        jl1 jl1Var = this.A;
        boolean z = this.d.D;
        jl1Var.notifyItemRangeChanged(z ? 1 : 0, jl1Var.c().size());
        h12 h12Var2 = this.d;
        if (h12Var2.o0) {
            LocalMediaFolder localMediaFolder = h12Var2.R0;
            if (localMediaFolder == null) {
                localMediaFolder = new LocalMediaFolder();
            }
            localMediaFolder.k(lk2.e(Integer.valueOf(localMedia.u().hashCode())));
            localMediaFolder.p(localMedia.u());
            localMediaFolder.o(localMedia.r());
            localMediaFolder.n(localMedia.v());
            localMediaFolder.q(this.A.c().size());
            localMediaFolder.l(this.b);
            localMediaFolder.r(false);
            localMediaFolder.m(this.A.c());
            this.n.setEnabledLoadMore(false);
            this.d.R0 = localMediaFolder;
        } else {
            s2(localMedia);
        }
        this.v = 0;
        if (this.A.c().size() > 0 || this.d.c) {
            h2();
        } else {
            G2();
        }
    }

    @Override // defpackage.fl1
    public int V() {
        int iA = es0.a(getContext(), 1, this.d);
        return iA != 0 ? iA : R$layout.ps_fragment_selector;
    }

    public final void W1() {
        this.B.setOnIBridgeAlbumWidget(new q());
    }

    public final void X1() {
        this.A.setOnItemClickListener(new e());
        this.n.setOnRecyclerViewScrollStateListener(new f());
        this.n.setOnRecyclerViewScrollListener(new g());
        if (this.d.z0) {
            a52 a52VarU = new a52().q(this.A.f() ? 1 : 0).u(new b52(new h(new HashSet())));
            this.C = a52VarU;
            this.n.addOnItemTouchListener(a52VarU);
        }
    }

    @Override // defpackage.fl1
    public void Y(String[] strArr) {
        if (strArr == null) {
            return;
        }
        r0(false, null);
        boolean z = strArr.length > 0 && TextUtils.equals(strArr[0], ok1.b[0]);
        this.d.getClass();
        if (mk1.i(getContext(), strArr)) {
            if (z) {
                z0();
            } else {
                Y1();
            }
        } else if (z) {
            ze2.c(getContext(), getString(R$string.ps_camera));
        } else {
            ze2.c(getContext(), getString(R$string.ps_jurisdiction));
            o0();
        }
        ok1.a = new String[0];
    }

    public final void Y1() {
        r0(false, null);
        if (this.d.o0) {
            r2();
        } else {
            o2();
        }
    }

    public final boolean Z1(boolean z) {
        h12 h12Var = this.d;
        if (!h12Var.g0) {
            return false;
        }
        if (h12Var.P) {
            if (h12Var.j == 1) {
                return false;
            }
            int iG = h12Var.g();
            h12 h12Var2 = this.d;
            if (iG != h12Var2.k && (z || h12Var2.g() != this.d.k - 1)) {
                return false;
            }
        } else if (h12Var.g() != 0 && (!z || this.d.g() != 1)) {
            if (ol1.j(this.d.f())) {
                h12 h12Var3 = this.d;
                int i2 = h12Var3.m;
                if (i2 <= 0) {
                    i2 = h12Var3.k;
                }
                if (h12Var3.g() != i2 && (z || this.d.g() != i2 - 1)) {
                    return false;
                }
            } else {
                int iG2 = this.d.g();
                h12 h12Var4 = this.d;
                if (iG2 != h12Var4.k && (z || h12Var4.g() != this.d.k - 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void a2(boolean z, List list) {
        LocalMediaFolder localMediaFolder;
        if (m2.c(getActivity())) {
            return;
        }
        if (list.size() <= 0) {
            G2();
            return;
        }
        if (z) {
            localMediaFolder = (LocalMediaFolder) list.get(0);
            this.d.R0 = localMediaFolder;
        } else {
            localMediaFolder = this.d.R0;
            if (localMediaFolder == null) {
                localMediaFolder = (LocalMediaFolder) list.get(0);
                this.d.R0 = localMediaFolder;
            }
        }
        this.q.setTitle(localMediaFolder.g());
        this.B.c(list);
        h12 h12Var = this.d;
        if (!h12Var.e0) {
            C2(localMediaFolder.d());
        } else if (h12Var.I0) {
            this.n.setEnabledLoadMore(true);
        } else {
            p2(localMediaFolder.b());
        }
    }

    public final void b2(ArrayList arrayList, boolean z) {
        if (m2.c(getActivity())) {
            return;
        }
        this.n.setEnabledLoadMore(z);
        if (this.n.H() && arrayList.size() == 0) {
            d();
        } else {
            C2(arrayList);
        }
    }

    public final void c2(LocalMediaFolder localMediaFolder) {
        if (m2.c(getActivity())) {
            return;
        }
        String str = this.d.Y;
        boolean z = localMediaFolder != null;
        this.q.setTitle(z ? localMediaFolder.g() : new File(str).getName());
        if (!z) {
            G2();
        } else {
            this.d.R0 = localMediaFolder;
            C2(localMediaFolder.d());
        }
    }

    @Override // defpackage.lh1
    public void d() {
        if (this.y) {
            requireView().postDelayed(new k(), 350L);
        } else {
            q2();
        }
    }

    public final void d2(List list, boolean z) {
        if (m2.c(getActivity())) {
            return;
        }
        this.n.setEnabledLoadMore(z);
        if (this.n.H()) {
            A2(list);
            if (list.size() > 0) {
                int size = this.A.c().size();
                this.A.c().addAll(list);
                jl1 jl1Var = this.A;
                jl1Var.notifyItemRangeChanged(size, jl1Var.getItemCount());
                h2();
            } else {
                d();
            }
            if (list.size() < 10) {
                RecyclerPreloadView recyclerPreloadView = this.n;
                recyclerPreloadView.onScrolled(recyclerPreloadView.getScrollX(), this.n.getScrollY());
            }
        }
    }

    public final void e2(List list) {
        if (m2.c(getActivity())) {
            return;
        }
        if (list.size() <= 0) {
            G2();
            return;
        }
        LocalMediaFolder localMediaFolder = this.d.R0;
        if (localMediaFolder == null) {
            localMediaFolder = (LocalMediaFolder) list.get(0);
            this.d.R0 = localMediaFolder;
        }
        this.q.setTitle(localMediaFolder.g());
        this.B.c(list);
        if (this.d.e0) {
            b2(new ArrayList(this.d.V0), true);
        } else {
            C2(localMediaFolder.d());
        }
    }

    @Override // defpackage.fl1
    public void f0() {
        this.r.g();
    }

    public final void f2(ArrayList arrayList, boolean z) {
        if (m2.c(getActivity())) {
            return;
        }
        this.n.setEnabledLoadMore(z);
        if (arrayList.size() == 0) {
            this.A.c().clear();
        }
        C2(arrayList);
        this.n.onScrolled(0, 0);
        this.n.smoothScrollToPosition(0);
    }

    public final void g2() {
        if (!this.d.y0 || this.A.c().size() <= 0) {
            return;
        }
        this.t.animate().setDuration(250L).alpha(0.0f).start();
    }

    public final void h2() {
        if (this.p.getVisibility() == 0) {
            this.p.setVisibility(8);
        }
    }

    public final void i2() {
        s3 s3VarD = s3.d(getContext(), this.d);
        this.B = s3VarD;
        s3VarD.setOnPopupWindowStatusListener(new o());
        W1();
    }

    public final void j2() {
        this.r.f();
        this.r.setOnBottomNavBarListener(new r());
        this.r.h();
    }

    public final void k2() {
        h12 h12Var = this.d;
        if (h12Var.j == 1 && h12Var.c) {
            h12Var.K0.d().v(false);
            this.q.getTitleCancelView().setVisibility(0);
            this.s.setVisibility(8);
            return;
        }
        this.s.c();
        this.s.setSelectedChange(false);
        if (this.d.K0.c().V()) {
            if (this.s.getLayoutParams() instanceof ConstraintLayout.b) {
                ((ConstraintLayout.b) this.s.getLayoutParams()).i = R$id.title_bar;
                ((ConstraintLayout.b) this.s.getLayoutParams()).l = R$id.title_bar;
                if (this.d.K) {
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.b) this.s.getLayoutParams())).topMargin = g20.i(getContext());
                }
            } else if ((this.s.getLayoutParams() instanceof RelativeLayout.LayoutParams) && this.d.K) {
                ((RelativeLayout.LayoutParams) this.s.getLayoutParams()).topMargin = g20.i(getContext());
            }
        }
        this.s.setOnClickListener(new m());
    }

    public final void l2(View view) {
        this.n = (RecyclerPreloadView) view.findViewById(R$id.recycler);
        e12 e12VarC = this.d.K0.c();
        int iZ = e12VarC.z();
        if (h82.c(iZ)) {
            this.n.setBackgroundColor(iZ);
        } else {
            this.n.setBackgroundColor(yw.b(S(), R$color.ps_color_black));
        }
        int i2 = this.d.w;
        if (i2 <= 0) {
            i2 = 4;
        }
        if (this.n.getItemDecorationCount() == 0) {
            if (h82.b(e12VarC.n())) {
                this.n.addItemDecoration(new nk0(i2, e12VarC.n(), e12VarC.U()));
            } else {
                this.n.addItemDecoration(new nk0(i2, g20.a(view.getContext(), 1.0f), e12VarC.U()));
            }
        }
        this.n.setLayoutManager(new GridLayoutManager(getContext(), i2));
        RecyclerView.m itemAnimator = this.n.getItemAnimator();
        if (itemAnimator != null) {
            ((androidx.recyclerview.widget.n) itemAnimator).R(false);
            this.n.setItemAnimator(null);
        }
        if (this.d.e0) {
            this.n.setReachBottomRow(2);
            this.n.setOnRecyclerViewPreloadListener(this);
        } else {
            this.n.setHasFixedSize(true);
        }
        jl1 jl1Var = new jl1(getContext(), this.d);
        this.A = jl1Var;
        jl1Var.k(this.z);
        int i3 = this.d.h0;
        if (i3 == 1) {
            this.n.setAdapter(new v3(this.A));
        } else if (i3 != 2) {
            this.n.setAdapter(this.A);
        } else {
            this.n.setAdapter(new z42(this.A));
        }
        X1();
    }

    @Override // defpackage.fl1
    public void m0(LocalMedia localMedia) {
        this.A.g(localMedia.q);
    }

    public final void m2() {
        if (this.d.K0.d().u()) {
            this.q.setVisibility(8);
        }
        this.q.d();
        this.q.setOnTitleBarListener(new n());
    }

    @Override // defpackage.fl1
    public void n0() {
        L0(requireView());
    }

    public final boolean n2(int i2) {
        int i3;
        return i2 != 0 && (i3 = this.v) > 0 && i3 < i2;
    }

    public void o2() {
        this.d.getClass();
        this.c.loadAllAlbum(new a(w2()));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        a52 a52Var = this.C;
        if (a52Var != null) {
            a52Var.t();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("com.luck.picture.lib.all_folder_size", this.v);
        bundle.putInt("com.luck.picture.lib.current_page", this.b);
        bundle.putInt("com.luck.picture.lib.current_preview_position", this.n.getLastVisiblePosition());
        bundle.putBoolean("com.luck.picture.lib.display_camera", this.A.f());
        this.d.a(this.B.f());
        this.d.b(this.A.c());
    }

    @Override // defpackage.fl1, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        x2(bundle);
        this.y = bundle != null;
        this.p = (TextView) view.findViewById(R$id.tv_data_empty);
        this.s = (CompleteSelectView) view.findViewById(R$id.ps_complete_select);
        this.q = (TitleBar) view.findViewById(R$id.title_bar);
        this.r = (BottomNavBar) view.findViewById(R$id.bottom_nar_bar);
        this.t = (TextView) view.findViewById(R$id.tv_current_data_time);
        u2();
        i2();
        m2();
        k2();
        l2(view);
        j2();
        if (this.y) {
            y2();
        } else {
            B2();
        }
    }

    public void p2(long j2) {
        this.b = 1;
        this.n.setEnabledLoadMore(true);
        this.d.getClass();
        sm0 sm0Var = this.c;
        int i2 = this.b;
        sm0Var.f(j2, i2, i2 * this.d.d0, new b());
    }

    public void q2() {
        if (this.n.H()) {
            this.b++;
            LocalMediaFolder localMediaFolder = this.d.R0;
            long jB = localMediaFolder != null ? localMediaFolder.b() : 0L;
            this.d.getClass();
            this.c.f(jB, this.b, this.d.d0, new l());
        }
    }

    public void r2() {
        this.d.getClass();
        this.c.loadOnlyInAppDirAllMedia(new c());
    }

    public final void s2(LocalMedia localMedia) {
        LocalMediaFolder localMediaFolderH;
        LocalMediaFolder localMediaFolder;
        String string;
        List listF = this.B.f();
        if (this.B.i() == 0) {
            localMediaFolderH = new LocalMediaFolder();
            if (TextUtils.isEmpty(this.d.c0)) {
                string = getString(this.d.a == f12.b() ? R$string.ps_all_audio : R$string.ps_camera_roll);
            } else {
                string = this.d.c0;
            }
            localMediaFolderH.p(string);
            localMediaFolderH.n("");
            localMediaFolderH.k(-1L);
            listF.add(0, localMediaFolderH);
        } else {
            localMediaFolderH = this.B.h(0);
        }
        localMediaFolderH.n(localMedia.v());
        localMediaFolderH.o(localMedia.r());
        localMediaFolderH.m(this.A.c());
        localMediaFolderH.k(-1L);
        localMediaFolderH.q(n2(localMediaFolderH.h()) ? localMediaFolderH.h() : localMediaFolderH.h() + 1);
        LocalMediaFolder localMediaFolder2 = this.d.R0;
        if (localMediaFolder2 == null || localMediaFolder2.h() == 0) {
            this.d.R0 = localMediaFolderH;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= listF.size()) {
                localMediaFolder = null;
                break;
            }
            localMediaFolder = (LocalMediaFolder) listF.get(i2);
            if (TextUtils.equals(localMediaFolder.g(), localMedia.u())) {
                break;
            } else {
                i2++;
            }
        }
        if (localMediaFolder == null) {
            localMediaFolder = new LocalMediaFolder();
            listF.add(localMediaFolder);
        }
        localMediaFolder.p(localMedia.u());
        if (localMediaFolder.b() == -1 || localMediaFolder.b() == 0) {
            localMediaFolder.k(localMedia.f());
        }
        if (this.d.e0) {
            localMediaFolder.r(true);
        } else if (!n2(localMediaFolderH.h()) || !TextUtils.isEmpty(this.d.W) || !TextUtils.isEmpty(this.d.X)) {
            localMediaFolder.d().add(0, localMedia);
        }
        localMediaFolder.q(n2(localMediaFolderH.h()) ? localMediaFolder.h() : localMediaFolder.h() + 1);
        localMediaFolder.n(this.d.a0);
        localMediaFolder.o(localMedia.r());
        this.B.c(listF);
    }

    public void u2() {
        this.d.getClass();
        this.c = this.d.e0 ? new f31(S(), this.d) : new d31(S(), this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v2(int r13, boolean r14) {
        /*
            r12 = this;
            androidx.fragment.app.FragmentActivity r0 = r12.getActivity()
            java.lang.String r10 = defpackage.wl1.S
            boolean r0 = defpackage.m2.b(r0, r10)
            if (r0 == 0) goto La1
            r0 = 0
            if (r14 == 0) goto L24
            java.util.ArrayList r1 = new java.util.ArrayList
            h12 r2 = r12.d
            java.util.ArrayList r2 = r2.h()
            r1.<init>(r2)
            int r2 = r1.size()
            r3 = 0
        L20:
            r9 = r1
            r5 = r2
            r7 = r3
            goto L59
        L24:
            java.util.ArrayList r1 = new java.util.ArrayList
            jl1 r2 = r12.A
            java.util.ArrayList r2 = r2.c()
            r1.<init>(r2)
            h12 r2 = r12.d
            com.luck.picture.lib.entity.LocalMediaFolder r2 = r2.R0
            if (r2 == 0) goto L41
            int r3 = r2.h()
            long r4 = r2.b()
            r9 = r1
            r7 = r4
            r5 = r3
            goto L59
        L41:
            int r2 = r1.size()
            int r3 = r1.size()
            if (r3 <= 0) goto L56
            java.lang.Object r3 = r1.get(r0)
            com.luck.picture.lib.entity.LocalMedia r3 = (com.luck.picture.lib.entity.LocalMedia) r3
            long r3 = r3.f()
            goto L20
        L56:
            r3 = -1
            goto L20
        L59:
            if (r14 != 0) goto L73
            h12 r1 = r12.d
            boolean r2 = r1.L
            if (r2 == 0) goto L73
            com.luck.picture.lib.widget.RecyclerPreloadView r2 = r12.n
            boolean r1 = r1.K
            if (r1 == 0) goto L68
            goto L70
        L68:
            android.content.Context r0 = r12.getContext()
            int r0 = defpackage.g20.i(r0)
        L70:
            defpackage.bg.c(r2, r0)
        L73:
            h12 r0 = r12.d
            r0.getClass()
            androidx.fragment.app.FragmentActivity r0 = r12.getActivity()
            boolean r0 = defpackage.m2.b(r0, r10)
            if (r0 == 0) goto La1
            wl1 r11 = defpackage.wl1.c2()
            com.luck.picture.lib.widget.TitleBar r0 = r12.q
            java.lang.String r2 = r0.getTitleText()
            jl1 r0 = r12.A
            boolean r3 = r0.f()
            int r6 = r12.b
            r0 = r11
            r1 = r14
            r4 = r13
            r0.s2(r1, r2, r3, r4, r5, r6, r7, r9)
            androidx.fragment.app.FragmentActivity r0 = r12.getActivity()
            defpackage.ah0.a(r0, r10, r11)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl1.v2(int, boolean):void");
    }

    @Override // defpackage.fl1
    public void w0(boolean z, LocalMedia localMedia) {
        this.r.h();
        this.s.setSelectedChange(false);
        if (Z1(z)) {
            this.A.g(localMedia.q);
            this.n.postDelayed(new i(), F);
        } else {
            this.A.g(localMedia.q);
        }
        if (z) {
            return;
        }
        E0(true);
    }

    public final boolean w2() {
        Context contextRequireContext;
        int i2;
        h12 h12Var = this.d;
        if (!h12Var.e0 || !h12Var.I0) {
            return false;
        }
        LocalMediaFolder localMediaFolder = new LocalMediaFolder();
        localMediaFolder.k(-1L);
        if (TextUtils.isEmpty(this.d.c0)) {
            TitleBar titleBar = this.q;
            if (this.d.a == f12.b()) {
                contextRequireContext = requireContext();
                i2 = R$string.ps_all_audio;
            } else {
                contextRequireContext = requireContext();
                i2 = R$string.ps_camera_roll;
            }
            titleBar.setTitle(contextRequireContext.getString(i2));
        } else {
            this.q.setTitle(this.d.c0);
        }
        localMediaFolder.p(this.q.getTitleText());
        this.d.R0 = localMediaFolder;
        p2(localMediaFolder.b());
        return true;
    }

    public void x2(Bundle bundle) {
        if (bundle == null) {
            this.z = this.d.D;
            return;
        }
        this.v = bundle.getInt("com.luck.picture.lib.all_folder_size");
        this.b = bundle.getInt("com.luck.picture.lib.current_page", this.b);
        this.w = bundle.getInt("com.luck.picture.lib.current_preview_position", this.w);
        this.z = bundle.getBoolean("com.luck.picture.lib.display_camera", this.d.D);
    }

    public final void y2() {
        this.A.k(this.z);
        I0(0L);
        h12 h12Var = this.d;
        if (h12Var.o0) {
            c2(h12Var.R0);
        } else {
            e2(new ArrayList(this.d.U0));
        }
    }

    public final void z2() {
        if (this.w > 0) {
            this.n.post(new d());
        }
    }
}
