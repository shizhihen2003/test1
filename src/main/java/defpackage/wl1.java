package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f;
import androidx.viewpager2.widget.ViewPager2;
import cn.leancloud.utils.NotificationCompat;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.decoration.WrapContentLinearLayoutManager;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.magical.MagicalView;
import com.luck.picture.lib.magical.ViewParams;
import com.luck.picture.lib.widget.BottomNavBar;
import com.luck.picture.lib.widget.CompleteSelectView;
import com.luck.picture.lib.widget.PreviewBottomNavBar;
import com.luck.picture.lib.widget.PreviewTitleBar;
import com.luck.picture.lib.widget.TitleBar;
import defpackage.el1;
import defpackage.uc;
import defpackage.zn1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public class wl1 extends fl1 {
    public static final String S = "wl1";
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public TextView H;
    public TextView I;
    public View J;
    public CompleteSelectView K;
    public RecyclerView N;
    public zn1 O;
    public MagicalView p;
    public ViewPager2 q;
    public ql1 r;
    public PreviewBottomNavBar s;
    public PreviewTitleBar t;
    public int v;
    public boolean w;
    public boolean x;
    public String y;
    public boolean z;
    public ArrayList n = new ArrayList();
    public boolean u = true;
    public long G = -1;
    public boolean L = true;
    public boolean M = false;
    public List P = new ArrayList();
    public boolean Q = false;
    public final ViewPager2.i R = new n();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            wl1.this.J.performClick();
        }
    }

    public class a0 implements uc.a {
        public a0() {
        }

        @Override // uc.a
        public void a(LocalMedia localMedia) {
            if (wl1.this.d.O) {
                return;
            }
            wl1 wl1Var = wl1.this;
            if (wl1Var.A) {
                wl1Var.h2(localMedia);
            }
        }

        @Override // uc.a
        public void b(String str) {
            if (!TextUtils.isEmpty(str)) {
                wl1.this.t.setTitle(str);
                return;
            }
            wl1.this.t.setTitle((wl1.this.v + 1) + "/" + wl1.this.D);
        }

        @Override // uc.a
        public void onBackPressed() {
            if (wl1.this.d.K) {
                wl1.this.o2();
                return;
            }
            wl1 wl1Var = wl1.this;
            if (wl1Var.A) {
                if (wl1Var.d.L) {
                    wl1.this.p.t();
                    return;
                } else {
                    wl1.this.P1();
                    return;
                }
            }
            if (wl1Var.w || !wl1Var.d.L) {
                wl1.this.d0();
            } else {
                wl1.this.p.t();
            }
        }

        public /* synthetic */ a0(wl1 wl1Var, k kVar) {
            this();
        }
    }

    public class b extends WrapContentLinearLayoutManager {

        public class a extends androidx.recyclerview.widget.h {
            public a(Context context) {
                super(context);
            }

            @Override // androidx.recyclerview.widget.h
            public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return 300.0f / displayMetrics.densityDpi;
            }
        }

        public b(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
        public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i) {
            super.smoothScrollToPosition(recyclerView, a0Var, i);
            a aVar = new a(recyclerView.getContext());
            aVar.setTargetPosition(i);
            startSmoothScroll(aVar);
        }
    }

    public class c implements zn1.c {

        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (wl1.this.d.L) {
                    wl1.this.r.l(this.a);
                }
            }
        }

        public c() {
        }

        @Override // zn1.c
        public void a(int i, LocalMedia localMedia, View view) {
            if (i == -1) {
                return;
            }
            String string = TextUtils.isEmpty(wl1.this.d.c0) ? wl1.this.getString(R$string.ps_camera_roll) : wl1.this.d.c0;
            wl1 wl1Var = wl1.this;
            if (wl1Var.w || TextUtils.equals(wl1Var.y, string) || TextUtils.equals(localMedia.u(), wl1.this.y)) {
                wl1 wl1Var2 = wl1.this;
                if (!wl1Var2.w) {
                    i = wl1Var2.z ? localMedia.q - 1 : localMedia.q;
                }
                if (i == wl1Var2.q.getCurrentItem() && localMedia.C()) {
                    return;
                }
                LocalMedia localMediaD = wl1.this.r.d(i);
                if (localMediaD == null || (TextUtils.equals(localMedia.v(), localMediaD.v()) && localMedia.q() == localMediaD.q())) {
                    if (wl1.this.q.getAdapter() != null) {
                        wl1.this.q.setAdapter(null);
                        wl1 wl1Var3 = wl1.this;
                        wl1Var3.q.setAdapter(wl1Var3.r);
                    }
                    wl1.this.q.j(i, false);
                    wl1.this.d2(localMedia);
                    wl1.this.q.post(new a(i));
                }
            }
        }
    }

    public class d extends f.e {

        public class a extends AnimatorListenerAdapter {
            public a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                wl1.this.M = true;
            }
        }

        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                wl1.this.L = true;
            }
        }

        public d() {
        }

        @Override // androidx.recyclerview.widget.f.e
        public void A(RecyclerView.d0 d0Var, int i) {
            super.A(d0Var, i);
        }

        @Override // androidx.recyclerview.widget.f.e
        public void B(RecyclerView.d0 d0Var, int i) {
        }

        @Override // androidx.recyclerview.widget.f.e
        public void c(RecyclerView recyclerView, RecyclerView.d0 d0Var) {
            int i;
            d0Var.itemView.setAlpha(1.0f);
            wl1 wl1Var = wl1.this;
            if (wl1Var.M) {
                wl1Var.M = false;
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(d0Var.itemView, ViewProps.SCALE_X, 1.1f, 1.0f), ObjectAnimator.ofFloat(d0Var.itemView, ViewProps.SCALE_Y, 1.1f, 1.0f));
                animatorSet.setInterpolator(new LinearInterpolator());
                animatorSet.setDuration(50L);
                animatorSet.start();
                animatorSet.addListener(new b());
            }
            super.c(recyclerView, d0Var);
            wl1.this.O.notifyItemChanged(d0Var.getAbsoluteAdapterPosition());
            wl1 wl1Var2 = wl1.this;
            if (wl1Var2.w && wl1.this.q.getCurrentItem() != (i = wl1Var2.O.i()) && i != -1) {
                if (wl1.this.q.getAdapter() != null) {
                    wl1.this.q.setAdapter(null);
                    wl1 wl1Var3 = wl1.this;
                    wl1Var3.q.setAdapter(wl1Var3.r);
                }
                wl1.this.q.j(i, false);
            }
            if (!wl1.this.d.K0.c().a0() || m2.c(wl1.this.getActivity())) {
                return;
            }
            List listU0 = wl1.this.getActivity().getSupportFragmentManager().u0();
            for (int i2 = 0; i2 < listU0.size(); i2++) {
                Fragment fragment = (Fragment) listU0.get(i2);
                if (fragment instanceof fl1) {
                    ((fl1) fragment).E0(true);
                }
            }
        }

        @Override // androidx.recyclerview.widget.f.e
        public long g(RecyclerView recyclerView, int i, float f, float f2) {
            return super.g(recyclerView, i, f, f2);
        }

        @Override // androidx.recyclerview.widget.f.e
        public int k(RecyclerView recyclerView, RecyclerView.d0 d0Var) {
            d0Var.itemView.setAlpha(0.7f);
            return f.e.t(12, 0);
        }

        @Override // androidx.recyclerview.widget.f.e
        public boolean r() {
            return true;
        }

        @Override // androidx.recyclerview.widget.f.e
        public void u(Canvas canvas, RecyclerView recyclerView, RecyclerView.d0 d0Var, float f, float f2, int i, boolean z) {
            wl1 wl1Var = wl1.this;
            if (wl1Var.L) {
                wl1Var.L = false;
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(d0Var.itemView, ViewProps.SCALE_X, 1.0f, 1.1f), ObjectAnimator.ofFloat(d0Var.itemView, ViewProps.SCALE_Y, 1.0f, 1.1f));
                animatorSet.setDuration(50L);
                animatorSet.setInterpolator(new LinearInterpolator());
                animatorSet.start();
                animatorSet.addListener(new a());
            }
            super.u(canvas, recyclerView, d0Var, f, f2, i, z);
        }

        @Override // androidx.recyclerview.widget.f.e
        public boolean y(RecyclerView recyclerView, RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2) {
            try {
                int absoluteAdapterPosition = d0Var.getAbsoluteAdapterPosition();
                int absoluteAdapterPosition2 = d0Var2.getAbsoluteAdapterPosition();
                if (absoluteAdapterPosition < absoluteAdapterPosition2) {
                    int i = absoluteAdapterPosition;
                    while (i < absoluteAdapterPosition2) {
                        int i2 = i + 1;
                        Collections.swap(wl1.this.O.h(), i, i2);
                        Collections.swap(wl1.this.d.h(), i, i2);
                        wl1 wl1Var = wl1.this;
                        if (wl1Var.w) {
                            Collections.swap(wl1Var.n, i, i2);
                        }
                        i = i2;
                    }
                } else {
                    for (int i3 = absoluteAdapterPosition; i3 > absoluteAdapterPosition2; i3--) {
                        int i4 = i3 - 1;
                        Collections.swap(wl1.this.O.h(), i3, i4);
                        Collections.swap(wl1.this.d.h(), i3, i4);
                        wl1 wl1Var2 = wl1.this;
                        if (wl1Var2.w) {
                            Collections.swap(wl1Var2.n, i3, i4);
                        }
                    }
                }
                wl1.this.O.notifyItemMoved(absoluteAdapterPosition, absoluteAdapterPosition2);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return true;
            }
        }
    }

    public class e implements zn1.d {
        public final /* synthetic */ androidx.recyclerview.widget.f a;

        public e(androidx.recyclerview.widget.f fVar) {
            this.a = fVar;
        }

        @Override // zn1.d
        public void a(RecyclerView.d0 d0Var, int i, View view) {
            ((Vibrator) wl1.this.getActivity().getSystemService("vibrator")).vibrate(50L);
            if (wl1.this.O.getItemCount() != wl1.this.d.k) {
                this.a.B(d0Var);
            } else if (d0Var.getLayoutPosition() != wl1.this.O.getItemCount() - 1) {
                this.a.B(d0Var);
            }
        }
    }

    public class f extends BottomNavBar.b {
        public f() {
        }

        @Override // com.luck.picture.lib.widget.BottomNavBar.b
        public void a() {
            wl1.this.H0();
        }

        @Override // com.luck.picture.lib.widget.BottomNavBar.b
        public void b() {
            wl1.this.d.getClass();
        }

        @Override // com.luck.picture.lib.widget.BottomNavBar.b
        public void c() {
            int currentItem = wl1.this.q.getCurrentItem();
            if (wl1.this.n.size() > currentItem) {
                wl1.this.C((LocalMedia) wl1.this.n.get(currentItem), false);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            wl1 wl1Var = wl1.this;
            wl1Var.r.j(wl1Var.v);
        }
    }

    public class h implements pg1 {
        public h() {
        }

        @Override // defpackage.pg1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(int[] iArr) {
            wl1.this.x2(iArr);
        }
    }

    public class i implements pg1 {
        public i() {
        }

        @Override // defpackage.pg1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(int[] iArr) {
            wl1.this.x2(iArr);
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ int[] a;

        public j(int[] iArr) {
            this.a = iArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            MagicalView magicalView = wl1.this.p;
            int[] iArr = this.a;
            magicalView.K(iArr[0], iArr[1], false);
        }
    }

    public class k implements xg1 {
        public k() {
        }

        @Override // defpackage.xg1
        public void a(boolean z) {
            wl1.this.m2(z);
        }

        @Override // defpackage.xg1
        public void b(float f) {
            wl1.this.j2(f);
        }

        @Override // defpackage.xg1
        public void c() {
            wl1.this.l2();
        }

        @Override // defpackage.xg1
        public void d(MagicalView magicalView, boolean z) {
            wl1.this.k2(magicalView, z);
        }

        @Override // defpackage.xg1
        public void e() {
            wl1.this.n2();
        }
    }

    public class l extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public l(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            wl1.this.C = false;
            if (k02.e() && wl1.this.isAdded()) {
                Window window = wl1.this.requireActivity().getWindow();
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (!this.a) {
                    attributes.flags &= -1025;
                    window.setAttributes(attributes);
                    window.clearFlags(NotificationCompat.FLAG_GROUP_SUMMARY);
                } else {
                    attributes.flags |= 1024;
                    attributes.layoutInDisplayCutoutMode = 1;
                    window.setAttributes(attributes);
                    window.addFlags(NotificationCompat.FLAG_GROUP_SUMMARY);
                }
            }
        }
    }

    public class m implements el1.a {
        public final /* synthetic */ LocalMedia a;

        public class a implements pg1 {
            public a() {
            }

            @Override // defpackage.pg1
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(String str) {
                wl1.this.M();
                if (TextUtils.isEmpty(str)) {
                    ze2.c(wl1.this.getContext(), ol1.e(m.this.a.r()) ? wl1.this.getString(R$string.ps_save_audio_error) : ol1.j(m.this.a.r()) ? wl1.this.getString(R$string.ps_save_video_error) : wl1.this.getString(R$string.ps_save_image_error));
                    return;
                }
                new nl1(wl1.this.getActivity(), str);
                ze2.c(wl1.this.getContext(), wl1.this.getString(R$string.ps_save_success) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + str);
            }
        }

        public m(LocalMedia localMedia) {
            this.a = localMedia;
        }

        @Override // el1.a
        public void a() {
            String strE = this.a.e();
            if (ol1.h(strE)) {
                wl1.this.N0();
            }
            q50.a(wl1.this.getContext(), strE, this.a.r(), new a());
        }
    }

    public class n extends ViewPager2.i {
        public n() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageScrolled(int i, float f, int i2) {
            if (wl1.this.n.size() > i) {
                wl1 wl1Var = wl1.this;
                int i3 = wl1Var.E / 2;
                ArrayList arrayList = wl1Var.n;
                if (i2 >= i3) {
                    i++;
                }
                LocalMedia localMedia = (LocalMedia) arrayList.get(i);
                wl1 wl1Var2 = wl1.this;
                wl1Var2.H.setSelected(wl1Var2.a2(localMedia));
                wl1.this.d2(localMedia);
                wl1.this.f2(localMedia);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i) {
            wl1 wl1Var = wl1.this;
            wl1Var.v = i;
            wl1Var.t.setTitle((wl1.this.v + 1) + "/" + wl1.this.D);
            if (wl1.this.n.size() > i) {
                LocalMedia localMedia = (LocalMedia) wl1.this.n.get(i);
                wl1.this.f2(localMedia);
                if (wl1.this.Y1()) {
                    wl1.this.I1(i);
                }
                if (wl1.this.d.L) {
                    wl1 wl1Var2 = wl1.this;
                    if (wl1Var2.w && wl1Var2.d.B0) {
                        wl1.this.y2(i);
                    } else {
                        wl1.this.r.l(i);
                    }
                } else if (wl1.this.d.B0) {
                    wl1.this.y2(i);
                }
                wl1.this.d2(localMedia);
                wl1.this.s.i(ol1.j(localMedia.r()) || ol1.e(localMedia.r()));
                wl1 wl1Var3 = wl1.this;
                if (wl1Var3.A || wl1Var3.w || wl1Var3.d.o0 || !wl1.this.d.e0) {
                    return;
                }
                if (wl1.this.u) {
                    if (i == r0.r.getItemCount() - 11 || i == wl1.this.r.getItemCount() - 1) {
                        wl1.this.b2();
                    }
                }
            }
        }
    }

    public class o implements Runnable {
        public final /* synthetic */ int a;

        public o(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            wl1.this.r.m(this.a);
        }
    }

    public class p implements pg1 {
        public final /* synthetic */ int a;

        public p(int i) {
            this.a = i;
        }

        @Override // defpackage.pg1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(int[] iArr) {
            wl1.this.v2(iArr[0], iArr[1], this.a);
        }
    }

    public class q implements pg1 {
        public final /* synthetic */ int a;

        public q(int i) {
            this.a = i;
        }

        @Override // defpackage.pg1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(int[] iArr) {
            wl1.this.v2(iArr[0], iArr[1], this.a);
        }
    }

    public class r implements pg1 {
        public final /* synthetic */ LocalMedia a;
        public final /* synthetic */ pg1 b;

        public r(LocalMedia localMedia, pg1 pg1Var) {
            this.a = localMedia;
            this.b = pg1Var;
        }

        @Override // defpackage.pg1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(t91 t91Var) {
            if (t91Var.c() > 0) {
                this.a.v0(t91Var.c());
            }
            if (t91Var.b() > 0) {
                this.a.g0(t91Var.b());
            }
            pg1 pg1Var = this.b;
            if (pg1Var != null) {
                pg1Var.a(new int[]{this.a.B(), this.a.p()});
            }
        }
    }

    public class s implements pg1 {
        public final /* synthetic */ LocalMedia a;
        public final /* synthetic */ pg1 b;

        public s(LocalMedia localMedia, pg1 pg1Var) {
            this.a = localMedia;
            this.b = pg1Var;
        }

        @Override // defpackage.pg1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(t91 t91Var) {
            if (t91Var.c() > 0) {
                this.a.v0(t91Var.c());
            }
            if (t91Var.b() > 0) {
                this.a.g0(t91Var.b());
            }
            pg1 pg1Var = this.b;
            if (pg1Var != null) {
                pg1Var.a(new int[]{this.a.B(), this.a.p()});
            }
        }
    }

    public class t implements pg1 {
        public t() {
        }

        @Override // defpackage.pg1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(int[] iArr) {
            wl1.this.J1(iArr);
        }
    }

    public class u implements pg1 {
        public u() {
        }

        @Override // defpackage.pg1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(int[] iArr) {
            wl1.this.J1(iArr);
        }
    }

    public class v extends hh1 {
        public v() {
        }

        @Override // defpackage.hh1
        public void a(ArrayList arrayList, boolean z) {
            wl1.this.Q1(arrayList, z);
        }
    }

    public class w implements View.OnClickListener {
        public final /* synthetic */ e12 a;

        public w(e12 e12Var) {
            this.a = e12Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onClick(android.view.View r5) {
            /*
                r4 = this;
                e12 r5 = r4.a
                boolean r5 = r5.V()
                r0 = 1
                r1 = 0
                if (r5 == 0) goto L2f
                wl1 r5 = defpackage.wl1.this
                h12 r5 = defpackage.wl1.e1(r5)
                int r5 = r5.g()
                if (r5 != 0) goto L2f
                wl1 r5 = defpackage.wl1.this
                java.util.ArrayList r2 = r5.n
                androidx.viewpager2.widget.ViewPager2 r3 = r5.q
                int r3 = r3.getCurrentItem()
                java.lang.Object r2 = r2.get(r3)
                com.luck.picture.lib.entity.LocalMedia r2 = (com.luck.picture.lib.entity.LocalMedia) r2
                int r5 = r5.C(r2, r1)
                if (r5 != 0) goto L2d
                goto L3b
            L2d:
                r0 = r1
                goto L3b
            L2f:
                wl1 r5 = defpackage.wl1.this
                h12 r5 = defpackage.wl1.n1(r5)
                int r5 = r5.g()
                if (r5 <= 0) goto L2d
            L3b:
                wl1 r5 = defpackage.wl1.this
                h12 r5 = defpackage.wl1.y1(r5)
                boolean r5 = r5.N
                if (r5 == 0) goto L57
                wl1 r5 = defpackage.wl1.this
                h12 r5 = defpackage.wl1.C1(r5)
                int r5 = r5.g()
                if (r5 != 0) goto L57
                wl1 r5 = defpackage.wl1.this
                r5.l0()
                goto L5e
            L57:
                if (r0 == 0) goto L5e
                wl1 r5 = defpackage.wl1.this
                defpackage.wl1.D1(r5)
            L5e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: wl1.w.onClick(android.view.View):void");
        }
    }

    public class x extends TitleBar.a {
        public x() {
        }

        @Override // com.luck.picture.lib.widget.TitleBar.a
        public void a() {
            wl1 wl1Var = wl1.this;
            if (wl1Var.A) {
                if (wl1Var.d.L) {
                    wl1.this.p.t();
                    return;
                } else {
                    wl1.this.P1();
                    return;
                }
            }
            if (wl1Var.w || !wl1Var.d.L) {
                wl1.this.d0();
            } else {
                wl1.this.p.t();
            }
        }
    }

    public class y implements View.OnClickListener {
        public y() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            wl1.this.L1();
        }
    }

    public class z implements View.OnClickListener {
        public z() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            wl1 wl1Var = wl1.this;
            if (wl1Var.A) {
                wl1Var.L1();
                return;
            }
            LocalMedia localMedia = (LocalMedia) wl1Var.n.get(wl1Var.q.getCurrentItem());
            wl1 wl1Var2 = wl1.this;
            if (wl1Var2.C(localMedia, wl1Var2.H.isSelected()) == 0) {
                wl1.this.d.getClass();
                wl1 wl1Var3 = wl1.this;
                wl1Var3.H.startAnimation(AnimationUtils.loadAnimation(wl1Var3.getContext(), R$anim.ps_anim_modal_in));
            }
        }
    }

    private void T1() {
        this.s.f();
        this.s.h();
        this.s.setOnBottomNavBarListener(new f());
    }

    private void U1() {
        e12 e12VarC = this.d.K0.c();
        if (h82.c(e12VarC.C())) {
            this.H.setBackgroundResource(e12VarC.C());
        } else if (h82.c(e12VarC.I())) {
            this.H.setBackgroundResource(e12VarC.I());
        }
        if (h82.c(e12VarC.G())) {
            this.I.setText(getString(e12VarC.G()));
        } else if (h82.f(e12VarC.E())) {
            this.I.setText(e12VarC.E());
        } else {
            this.I.setText("");
        }
        if (h82.b(e12VarC.H())) {
            this.I.setTextSize(e12VarC.H());
        }
        if (h82.c(e12VarC.F())) {
            this.I.setTextColor(e12VarC.F());
        }
        if (h82.b(e12VarC.D())) {
            if (this.H.getLayoutParams() instanceof ConstraintLayout.b) {
                if (this.H.getLayoutParams() instanceof ConstraintLayout.b) {
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.b) this.H.getLayoutParams())).rightMargin = e12VarC.D();
                }
            } else if (this.H.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) this.H.getLayoutParams()).rightMargin = e12VarC.D();
            }
        }
        this.K.c();
        this.K.setSelectedChange(true);
        if (e12VarC.V()) {
            if (this.K.getLayoutParams() instanceof ConstraintLayout.b) {
                ((ConstraintLayout.b) this.K.getLayoutParams()).i = R$id.title_bar;
                ((ConstraintLayout.b) this.K.getLayoutParams()).l = R$id.title_bar;
                if (this.d.K) {
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.b) this.K.getLayoutParams())).topMargin = g20.i(getContext());
                }
            } else if ((this.K.getLayoutParams() instanceof RelativeLayout.LayoutParams) && this.d.K) {
                ((RelativeLayout.LayoutParams) this.K.getLayoutParams()).topMargin = g20.i(getContext());
            }
        }
        if (e12VarC.Z()) {
            if (this.H.getLayoutParams() instanceof ConstraintLayout.b) {
                ((ConstraintLayout.b) this.H.getLayoutParams()).i = R$id.bottom_nar_bar;
                ((ConstraintLayout.b) this.H.getLayoutParams()).l = R$id.bottom_nar_bar;
                ((ConstraintLayout.b) this.I.getLayoutParams()).i = R$id.bottom_nar_bar;
                ((ConstraintLayout.b) this.I.getLayoutParams()).l = R$id.bottom_nar_bar;
                ((ConstraintLayout.b) this.J.getLayoutParams()).i = R$id.bottom_nar_bar;
                ((ConstraintLayout.b) this.J.getLayoutParams()).l = R$id.bottom_nar_bar;
            }
        } else if (this.d.K) {
            if (this.I.getLayoutParams() instanceof ConstraintLayout.b) {
                ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.b) this.I.getLayoutParams())).topMargin = g20.i(getContext());
            } else if (this.I.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) this.I.getLayoutParams()).topMargin = g20.i(getContext());
            }
        }
        this.K.setOnClickListener(new w(e12VarC));
    }

    private void W1() {
        if (this.d.K0.d().u()) {
            this.t.setVisibility(8);
        }
        this.t.d();
        this.t.setOnTitleBarListener(new x());
        this.t.setTitle((this.v + 1) + "/" + this.D);
        this.t.getImageDelete().setOnClickListener(new y());
        this.J.setOnClickListener(new z());
        this.H.setOnClickListener(new a());
    }

    public static wl1 c2() {
        wl1 wl1Var = new wl1();
        wl1Var.setArguments(new Bundle());
        return wl1Var;
    }

    @Override // defpackage.fl1
    public void E0(boolean z2) {
        if (this.d.K0.c().Y() && this.d.K0.c().a0()) {
            int i2 = 0;
            while (i2 < this.d.g()) {
                LocalMedia localMedia = (LocalMedia) this.d.h().get(i2);
                i2++;
                localMedia.k0(i2);
            }
        }
    }

    public void H1(View... viewArr) {
        Collections.addAll(this.P, viewArr);
    }

    public final void I1(int i2) {
        LocalMedia localMedia = (LocalMedia) this.n.get(i2);
        if (ol1.j(localMedia.r())) {
            O1(localMedia, false, new p(i2));
        } else {
            N1(localMedia, false, new q(i2));
        }
    }

    public final void J1(int[] iArr) {
        int i2;
        int i3;
        ViewParams viewParamsD = bg.d(this.z ? this.v + 1 : this.v);
        if (viewParamsD == null || (i2 = iArr[0]) == 0 || (i3 = iArr[1]) == 0) {
            this.p.F(0, 0, 0, 0, iArr[0], iArr[1]);
            this.p.C(iArr[0], iArr[1], false);
        } else {
            this.p.F(viewParamsD.a, viewParamsD.b, viewParamsD.c, viewParamsD.d, i2, i3);
            this.p.B();
        }
    }

    public ql1 K1() {
        return new ql1(this.d);
    }

    public final void L1() {
        tg1 tg1Var;
        if (!this.B || (tg1Var = this.d.Q0) == null) {
            return;
        }
        tg1Var.b(this.q.getCurrentItem());
        int currentItem = this.q.getCurrentItem();
        this.n.remove(currentItem);
        if (this.n.size() == 0) {
            P1();
            return;
        }
        this.t.setTitle(getString(R$string.ps_preview_image_num, Integer.valueOf(this.v + 1), Integer.valueOf(this.n.size())));
        this.D = this.n.size();
        this.v = currentItem;
        if (this.q.getAdapter() != null) {
            this.q.setAdapter(null);
            this.q.setAdapter(this.r);
        }
        this.q.j(this.v, false);
    }

    public final void M1() {
        this.t.getImageDelete().setVisibility(this.B ? 0 : 8);
        this.H.setVisibility(8);
        this.s.setVisibility(8);
        this.K.setVisibility(8);
    }

    public final void N1(LocalMedia localMedia, boolean z2, pg1 pg1Var) {
        int iJ;
        int i2;
        boolean z3 = true;
        if (aa1.n(localMedia.B(), localMedia.p())) {
            iJ = this.E;
            i2 = this.F;
        } else {
            int iB = localMedia.B();
            int iP = localMedia.p();
            if (z2 && ((iB <= 0 || iP <= 0 || iB > iP) && this.d.G0)) {
                this.q.setAlpha(0.0f);
                aa1.g(getContext(), localMedia.e(), new r(localMedia, pg1Var));
                z3 = false;
            }
            iJ = iB;
            i2 = iP;
        }
        if (localMedia.E() && localMedia.j() > 0 && localMedia.i() > 0) {
            iJ = localMedia.j();
            i2 = localMedia.i();
        }
        if (z3) {
            pg1Var.a(new int[]{iJ, i2});
        }
    }

    public final void O1(LocalMedia localMedia, boolean z2, pg1 pg1Var) {
        if (!z2 || ((localMedia.B() > 0 && localMedia.p() > 0 && localMedia.B() <= localMedia.p()) || !this.d.G0)) {
            pg1Var.a(new int[]{localMedia.B(), localMedia.p()});
        } else {
            this.q.setAlpha(0.0f);
            aa1.m(getContext(), localMedia.e(), new s(localMedia, pg1Var));
        }
    }

    public final void P1() {
        if (m2.c(getActivity())) {
            return;
        }
        if (this.d.K) {
            R1();
        }
        l0();
    }

    public final void Q1(List list, boolean z2) {
        if (m2.c(getActivity())) {
            return;
        }
        this.u = z2;
        if (z2) {
            if (list.size() <= 0) {
                b2();
                return;
            }
            int size = this.n.size();
            this.n.addAll(list);
            this.r.notifyItemRangeChanged(size, this.n.size());
        }
    }

    public final void R1() {
        for (int i2 = 0; i2 < this.P.size(); i2++) {
            ((View) this.P.get(i2)).setEnabled(true);
        }
        this.s.getEditor().setEnabled(true);
    }

    public final void S1() {
        if (!Y1()) {
            this.p.setBackgroundAlpha(1.0f);
            return;
        }
        float f2 = this.x ? 1.0f : 0.0f;
        this.p.setBackgroundAlpha(f2);
        for (int i2 = 0; i2 < this.P.size(); i2++) {
            if (!(this.P.get(i2) instanceof TitleBar)) {
                ((View) this.P.get(i2)).setAlpha(f2);
            }
        }
    }

    @Override // defpackage.fl1
    public int V() {
        int iA = es0.a(getContext(), 2, this.d);
        return iA != 0 ? iA : R$layout.ps_fragment_preview;
    }

    public void V1(ViewGroup viewGroup) {
        e12 e12VarC = this.d.K0.c();
        if (e12VarC.X()) {
            this.N = new RecyclerView(getContext());
            if (h82.c(e12VarC.o())) {
                this.N.setBackgroundResource(e12VarC.o());
            } else {
                this.N.setBackgroundResource(R$drawable.ps_preview_gallery_bg);
            }
            viewGroup.addView(this.N);
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                ((ViewGroup.MarginLayoutParams) bVar).width = -1;
                ((ViewGroup.MarginLayoutParams) bVar).height = -2;
                bVar.k = R$id.bottom_nar_bar;
                bVar.t = 0;
                bVar.v = 0;
            }
            b bVar2 = new b(getContext());
            RecyclerView.m itemAnimator = this.N.getItemAnimator();
            if (itemAnimator != null) {
                ((androidx.recyclerview.widget.n) itemAnimator).R(false);
            }
            if (this.N.getItemDecorationCount() == 0) {
                this.N.addItemDecoration(new fm0(Integer.MAX_VALUE, g20.a(getContext(), 6.0f)));
            }
            bVar2.setOrientation(0);
            this.N.setLayoutManager(bVar2);
            if (this.d.g() > 0) {
                this.N.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(getContext(), R$anim.ps_anim_layout_fall_enter));
            }
            this.O = new zn1(this.d, this.w);
            d2((LocalMedia) this.n.get(this.v));
            this.N.setAdapter(this.O);
            this.O.setItemClickListener(new c());
            if (this.d.g() > 0) {
                this.N.setVisibility(0);
            } else {
                this.N.setVisibility(4);
            }
            H1(this.N);
            androidx.recyclerview.widget.f fVar = new androidx.recyclerview.widget.f(new d());
            fVar.g(this.N);
            this.O.setItemLongClickListener(new e(fVar));
        }
    }

    public final void X1(ArrayList arrayList) {
        int i2;
        ql1 ql1VarK1 = K1();
        this.r = ql1VarK1;
        ql1VarK1.k(arrayList);
        this.r.setOnPreviewEventListener(new a0(this, null));
        this.q.setOrientation(0);
        this.q.setAdapter(this.r);
        this.d.T0.clear();
        if (arrayList.size() == 0 || this.v >= arrayList.size() || (i2 = this.v) < 0) {
            o0();
            return;
        }
        LocalMedia localMedia = (LocalMedia) arrayList.get(i2);
        this.s.i(ol1.j(localMedia.r()) || ol1.e(localMedia.r()));
        this.H.setSelected(this.d.h().contains(arrayList.get(this.q.getCurrentItem())));
        this.q.g(this.R);
        this.q.setPageTransformer(new androidx.viewpager2.widget.b(g20.a(S(), 3.0f)));
        this.q.j(this.v, false);
        E0(false);
        f2((LocalMedia) arrayList.get(this.v));
        z2(localMedia);
    }

    public final boolean Y1() {
        return !this.w && this.d.L;
    }

    public final boolean Z1() {
        ql1 ql1Var = this.r;
        return ql1Var != null && ql1Var.e(this.q.getCurrentItem());
    }

    public boolean a2(LocalMedia localMedia) {
        return this.d.h().contains(localMedia);
    }

    public final void b2() {
        this.b++;
        this.d.getClass();
        this.c.f(this.G, this.b, this.d.d0, new v());
    }

    public final void d2(LocalMedia localMedia) {
        if (this.O == null || !this.d.K0.c().X()) {
            return;
        }
        this.O.j(localMedia);
    }

    public final void e2(boolean z2, LocalMedia localMedia) {
        if (this.O == null || !this.d.K0.c().X()) {
            return;
        }
        if (this.N.getVisibility() == 4) {
            this.N.setVisibility(0);
        }
        if (z2) {
            if (this.d.j == 1) {
                this.O.f();
            }
            this.O.e(localMedia);
            this.N.smoothScrollToPosition(this.O.getItemCount() - 1);
            return;
        }
        this.O.m(localMedia);
        if (this.d.g() == 0) {
            this.N.setVisibility(4);
        }
    }

    @Override // defpackage.fl1
    public void f0() {
        this.s.g();
    }

    public void f2(LocalMedia localMedia) {
        if (this.d.K0.c().Y() && this.d.K0.c().a0()) {
            this.H.setText("");
            for (int i2 = 0; i2 < this.d.g(); i2++) {
                LocalMedia localMedia2 = (LocalMedia) this.d.h().get(i2);
                if (TextUtils.equals(localMedia2.v(), localMedia.v()) || localMedia2.q() == localMedia.q()) {
                    localMedia.k0(localMedia2.s());
                    localMedia2.p0(localMedia.w());
                    this.H.setText(lk2.g(Integer.valueOf(localMedia.s())));
                }
            }
        }
    }

    public void g2() {
        if (this.A) {
            return;
        }
        this.d.getClass();
        this.c = this.d.e0 ? new f31(S(), this.d) : new d31(S(), this.d);
    }

    public final void h2(LocalMedia localMedia) {
        tg1 tg1Var = this.d.Q0;
        if (tg1Var == null || tg1Var.a(getContext(), localMedia)) {
            return;
        }
        el1.b(getContext(), getString(R$string.ps_prompt), (ol1.e(localMedia.r()) || ol1.m(localMedia.e())) ? getString(R$string.ps_prompt_audio_content) : (ol1.j(localMedia.r()) || ol1.o(localMedia.e())) ? getString(R$string.ps_prompt_video_content) : getString(R$string.ps_prompt_image_content)).setOnDialogEventListener(new m(localMedia));
    }

    @Override // defpackage.fl1
    public void i0(Intent intent) {
        if (this.n.size() > this.q.getCurrentItem()) {
            LocalMedia localMedia = (LocalMedia) this.n.get(this.q.getCurrentItem());
            Uri uriB = ny.b(intent);
            localMedia.a0(uriB != null ? uriB.getPath() : "");
            localMedia.U(ny.h(intent));
            localMedia.T(ny.e(intent));
            localMedia.V(ny.f(intent));
            localMedia.W(ny.g(intent));
            localMedia.X(ny.c(intent));
            localMedia.Z(!TextUtils.isEmpty(localMedia.l()));
            localMedia.Y(ny.d(intent));
            localMedia.d0(localMedia.E());
            localMedia.r0(localMedia.l());
            if (this.d.h().contains(localMedia)) {
                LocalMedia localMediaG = localMedia.g();
                if (localMediaG != null) {
                    localMediaG.a0(localMedia.l());
                    localMediaG.Z(localMedia.E());
                    localMediaG.d0(localMedia.F());
                    localMediaG.Y(localMedia.k());
                    localMediaG.r0(localMedia.l());
                    localMediaG.U(ny.h(intent));
                    localMediaG.T(ny.e(intent));
                    localMediaG.V(ny.f(intent));
                    localMediaG.W(ny.g(intent));
                    localMediaG.X(ny.c(intent));
                }
                F0(localMedia);
            } else {
                C(localMedia, false);
            }
            this.r.notifyItemChanged(this.q.getCurrentItem());
            d2(localMedia);
        }
    }

    public final void i2() {
        if (m2.c(getActivity())) {
            return;
        }
        if (this.A) {
            if (this.d.L) {
                this.p.t();
                return;
            } else {
                l0();
                return;
            }
        }
        if (this.w) {
            d0();
        } else if (this.d.L) {
            this.p.t();
        } else {
            d0();
        }
    }

    public void j2(float f2) {
        for (int i2 = 0; i2 < this.P.size(); i2++) {
            if (!(this.P.get(i2) instanceof TitleBar)) {
                ((View) this.P.get(i2)).setAlpha(f2);
            }
        }
    }

    @Override // defpackage.fl1
    public void k0() {
        if (this.d.K) {
            R1();
        }
    }

    public void k2(MagicalView magicalView, boolean z2) {
        int iB;
        int iP;
        uc ucVarC = this.r.c(this.q.getCurrentItem());
        if (ucVarC == null) {
            return;
        }
        LocalMedia localMedia = (LocalMedia) this.n.get(this.q.getCurrentItem());
        if (!localMedia.E() || localMedia.j() <= 0 || localMedia.i() <= 0) {
            iB = localMedia.B();
            iP = localMedia.p();
        } else {
            iB = localMedia.j();
            iP = localMedia.i();
        }
        if (aa1.n(iB, iP)) {
            ucVarC.f.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            ucVarC.f.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        if (ucVarC instanceof ho1) {
            ho1 ho1Var = (ho1) ucVarC;
            if (this.d.B0) {
                y2(this.q.getCurrentItem());
            } else {
                if (ho1Var.i.getVisibility() != 8 || Z1()) {
                    return;
                }
                ho1Var.i.setVisibility(0);
            }
        }
    }

    @Override // defpackage.fl1
    public void l0() {
        ql1 ql1Var = this.r;
        if (ql1Var != null) {
            ql1Var.b();
        }
        super.l0();
    }

    public void l2() {
        uc ucVarC = this.r.c(this.q.getCurrentItem());
        if (ucVarC == null) {
            return;
        }
        if (ucVarC.f.getVisibility() == 8) {
            ucVarC.f.setVisibility(0);
        }
        if (ucVarC instanceof ho1) {
            ho1 ho1Var = (ho1) ucVarC;
            if (ho1Var.i.getVisibility() == 0) {
                ho1Var.i.setVisibility(8);
            }
        }
    }

    public void m2(boolean z2) {
        uc ucVarC;
        ViewParams viewParamsD = bg.d(this.z ? this.v + 1 : this.v);
        if (viewParamsD == null || (ucVarC = this.r.c(this.q.getCurrentItem())) == null) {
            return;
        }
        ucVarC.f.getLayoutParams().width = viewParamsD.c;
        ucVarC.f.getLayoutParams().height = viewParamsD.d;
        ucVarC.f.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    public void n2() {
        if (this.A && b0() && Y1()) {
            l0();
        } else {
            d0();
        }
    }

    @Override // defpackage.fl1
    public void o0() {
        i2();
    }

    public final void o2() {
        if (this.C) {
            return;
        }
        boolean z2 = this.t.getTranslationY() == 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        float f2 = z2 ? 0.0f : -this.t.getHeight();
        float f3 = z2 ? -this.t.getHeight() : 0.0f;
        float f4 = z2 ? 1.0f : 0.0f;
        float f5 = z2 ? 0.0f : 1.0f;
        for (int i2 = 0; i2 < this.P.size(); i2++) {
            View view = (View) this.P.get(i2);
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", f4, f5));
            if (view instanceof TitleBar) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(view, "translationY", f2, f3));
            }
        }
        animatorSet.setDuration(350L);
        animatorSet.start();
        this.C = true;
        animatorSet.addListener(new l(z2));
        if (z2) {
            w2();
        } else {
            R1();
        }
    }

    @Override // defpackage.fl1, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (Y1()) {
            int size = this.n.size();
            int i2 = this.v;
            if (size > i2) {
                LocalMedia localMedia = (LocalMedia) this.n.get(i2);
                if (ol1.j(localMedia.r())) {
                    O1(localMedia, false, new t());
                } else {
                    N1(localMedia, false, new u());
                }
            }
        }
    }

    @Override // defpackage.fl1, androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i2, boolean z2, int i3) throws Resources.NotFoundException {
        if (Y1()) {
            return null;
        }
        am1 am1VarE = this.d.K0.e();
        if (am1VarE.c == 0 || am1VarE.d == 0) {
            return super.onCreateAnimation(i2, z2, i3);
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getActivity(), z2 ? am1VarE.c : am1VarE.d);
        if (z2) {
            j0();
        } else {
            k0();
        }
        return animationLoadAnimation;
    }

    @Override // defpackage.fl1, androidx.fragment.app.Fragment
    public void onDestroy() {
        ql1 ql1Var = this.r;
        if (ql1Var != null) {
            ql1Var.b();
        }
        ViewPager2 viewPager2 = this.q;
        if (viewPager2 != null) {
            viewPager2.n(this.R);
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (Z1()) {
            q2();
            this.Q = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.Q) {
            q2();
            this.Q = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("com.luck.picture.lib.current_page", this.b);
        bundle.putLong("com.luck.picture.lib.current_bucketId", this.G);
        bundle.putInt("com.luck.picture.lib.current_preview_position", this.v);
        bundle.putInt("com.luck.picture.lib.current_album_total", this.D);
        bundle.putBoolean("com.luck.picture.lib.external_preview", this.A);
        bundle.putBoolean("com.luck.picture.lib.external_preview_display_delete", this.B);
        bundle.putBoolean("com.luck.picture.lib.display_camera", this.z);
        bundle.putBoolean("com.luck.picture.lib.bottom_preview", this.w);
        bundle.putString("com.luck.picture.lib.current_album_name", this.y);
        this.d.d(this.n);
    }

    @Override // defpackage.fl1, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        p2(bundle);
        this.x = bundle != null;
        this.E = g20.e(getContext());
        this.F = g20.g(getContext());
        this.t = (PreviewTitleBar) view.findViewById(R$id.title_bar);
        this.H = (TextView) view.findViewById(R$id.ps_tv_selected);
        this.I = (TextView) view.findViewById(R$id.ps_tv_selected_word);
        this.J = view.findViewById(R$id.select_click_area);
        this.K = (CompleteSelectView) view.findViewById(R$id.ps_complete_select);
        this.p = (MagicalView) view.findViewById(R$id.magical);
        this.q = new ViewPager2(getContext());
        this.s = (PreviewBottomNavBar) view.findViewById(R$id.bottom_nar_bar);
        this.p.setMagicalContent(this.q);
        u2();
        t2();
        H1(this.t, this.H, this.I, this.J, this.K, this.s);
        g2();
        W1();
        X1(this.n);
        if (this.A) {
            M1();
        } else {
            T1();
            V1((ViewGroup) view);
            U1();
        }
        S1();
    }

    public void p2(Bundle bundle) {
        if (bundle != null) {
            this.b = bundle.getInt("com.luck.picture.lib.current_page", 1);
            this.G = bundle.getLong("com.luck.picture.lib.current_bucketId", -1L);
            this.v = bundle.getInt("com.luck.picture.lib.current_preview_position", this.v);
            this.z = bundle.getBoolean("com.luck.picture.lib.display_camera", this.z);
            this.D = bundle.getInt("com.luck.picture.lib.current_album_total", this.D);
            this.A = bundle.getBoolean("com.luck.picture.lib.external_preview", this.A);
            this.B = bundle.getBoolean("com.luck.picture.lib.external_preview_display_delete", this.B);
            this.w = bundle.getBoolean("com.luck.picture.lib.bottom_preview", this.w);
            this.y = bundle.getString("com.luck.picture.lib.current_album_name", "");
            if (this.n.size() == 0) {
                this.n.addAll(new ArrayList(this.d.T0));
            }
        }
    }

    public final void q2() {
        uc ucVarC;
        ql1 ql1Var = this.r;
        if (ql1Var == null || (ucVarC = ql1Var.c(this.q.getCurrentItem())) == null) {
            return;
        }
        ucVarC.m();
    }

    public void r2(int i2, int i3, ArrayList arrayList, boolean z2) {
        this.n = arrayList;
        this.D = i3;
        this.v = i2;
        this.B = z2;
        this.A = true;
    }

    public void s2(boolean z2, String str, boolean z3, int i2, int i3, int i4, long j2, ArrayList arrayList) {
        this.b = i4;
        this.G = j2;
        this.n = arrayList;
        this.D = i3;
        this.v = i2;
        this.y = str;
        this.z = z3;
        this.w = z2;
    }

    public void t2() {
        if (Y1()) {
            this.p.setOnMojitoViewCallback(new k());
        }
    }

    public final void u2() {
        ArrayList arrayList;
        e12 e12VarC = this.d.K0.c();
        if (h82.c(e12VarC.B())) {
            this.p.setBackgroundColor(e12VarC.B());
            return;
        }
        if (this.d.a == f12.b() || ((arrayList = this.n) != null && arrayList.size() > 0 && ol1.e(((LocalMedia) this.n.get(0)).r()))) {
            this.p.setBackgroundColor(yw.b(getContext(), R$color.ps_color_white));
        } else {
            this.p.setBackgroundColor(yw.b(getContext(), R$color.ps_color_black));
        }
    }

    public final void v2(int i2, int i3, int i4) {
        this.p.A(i2, i3, true);
        if (this.z) {
            i4++;
        }
        ViewParams viewParamsD = bg.d(i4);
        if (viewParamsD == null || i2 == 0 || i3 == 0) {
            this.p.F(0, 0, 0, 0, i2, i3);
        } else {
            this.p.F(viewParamsD.a, viewParamsD.b, viewParamsD.c, viewParamsD.d, i2, i3);
        }
    }

    @Override // defpackage.fl1
    public void w0(boolean z2, LocalMedia localMedia) {
        this.H.setSelected(this.d.h().contains(localMedia));
        this.s.h();
        this.K.setSelectedChange(true);
        f2(localMedia);
        e2(z2, localMedia);
    }

    public final void w2() {
        for (int i2 = 0; i2 < this.P.size(); i2++) {
            ((View) this.P.get(i2)).setEnabled(false);
        }
        this.s.getEditor().setEnabled(false);
    }

    public final void x2(int[] iArr) {
        int i2;
        this.p.A(iArr[0], iArr[1], false);
        ViewParams viewParamsD = bg.d(this.z ? this.v + 1 : this.v);
        if (viewParamsD == null || ((i2 = iArr[0]) == 0 && iArr[1] == 0)) {
            this.q.post(new j(iArr));
            this.p.setBackgroundAlpha(1.0f);
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                ((View) this.P.get(i3)).setAlpha(1.0f);
            }
        } else {
            this.p.F(viewParamsD.a, viewParamsD.b, viewParamsD.c, viewParamsD.d, i2, iArr[1]);
            this.p.J(false);
        }
        ObjectAnimator.ofFloat(this.q, "alpha", 0.0f, 1.0f).setDuration(50L).start();
    }

    public final void y2(int i2) {
        this.q.post(new o(i2));
    }

    public void z2(LocalMedia localMedia) {
        if (this.x || this.w || !this.d.L) {
            return;
        }
        this.q.post(new g());
        if (ol1.j(localMedia.r())) {
            O1(localMedia, !ol1.h(localMedia.e()), new h());
        } else {
            N1(localMedia, !ol1.h(localMedia.e()), new i());
        }
    }
}
