package com.cofbro.qian.mapsetting;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.amap.api.maps2d.MapView;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.MarkerOptions;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.hymvvmutils.base.BaseResponse;
import com.cofbro.hymvvmutils.base.UtilsKt;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ActivityMapBinding;
import com.cofbro.qian.mapsetting.MapActivity;
import com.cofbro.qian.mapsetting.viewmodel.MapViewModel;
import com.hyphenate.util.HanziToPinyin;
import defpackage.a;
import defpackage.a42;
import defpackage.a71;
import defpackage.a82;
import defpackage.af2;
import defpackage.bb0;
import defpackage.cg;
import defpackage.di2;
import defpackage.e60;
import defpackage.eg;
import defpackage.en1;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fw1;
import defpackage.fx;
import defpackage.g01;
import defpackage.gi2;
import defpackage.gx1;
import defpackage.hh;
import defpackage.hx;
import defpackage.ii0;
import defpackage.ji0;
import defpackage.k90;
import defpackage.ki0;
import defpackage.ku0;
import defpackage.l90;
import defpackage.mm1;
import defpackage.n72;
import defpackage.nm1;
import defpackage.of;
import defpackage.om1;
import defpackage.oq;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.q81;
import defpackage.rt0;
import defpackage.sd;
import defpackage.sk1;
import defpackage.su0;
import defpackage.t1;
import defpackage.u01;
import defpackage.un;
import defpackage.ut0;
import defpackage.vt;
import defpackage.wv;
import defpackage.ww1;
import defpackage.x3;
import defpackage.xc;
import defpackage.ye2;
import defpackage.yy1;
import defpackage.z72;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jsoup.nodes.Element;

/* loaded from: classes.dex */
public final class MapActivity extends BaseActivity<MapViewModel, ActivityMapBinding> implements a.k, a.b, om1.a {
    public static final a j = new a(null);
    public boolean a;
    public String b = "";
    public String c = "";
    public boolean d = true;
    public ku0 e;
    public int f;
    public Dialog g;
    public boolean i;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {
        public static final b a = new b(n72.a("b3M/ZdDDhIxufyVp38iejm59LnzYwJU=\n", "ITxtKJGP28I=\n"), 0);
        public static final b b = new b(n72.a("1d6zabTIMCra37lttNgwI8/YsWY=\n", "m5H+KPiXc2I=\n"), 1);
        public static final b c = new b(n72.a("S8Xj1kANnjpc0ODUXACG\n", "GJWmlQlM0mU=\n"), 2);
        public static final b d = new b(n72.a("WetkOB+zbVNV7Xw8Er1pU0XtdSkVtWI=\n", "Cq40fVz6LB8=\n"), 3);
        public static final b e = new b(n72.a("jFIT5w5VAWyeVwbs\n", "zR5Bok8RWDM=\n"), 4);
        public static final /* synthetic */ b[] f;
        public static final /* synthetic */ k90 g;

        static {
            b[] bVarArrA = a();
            f = bVarArrA;
            g = l90.a(bVarArrA);
        }

        public b(String str, int i) {
        }

        public static final /* synthetic */ b[] a() {
            return new b[]{a, b, c, d, e};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f.clone();
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    public static final class d extends fa2 implements Function2 {
        public int a;

        public d(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return MapActivity.this.new d(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((d) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                MapActivity mapActivity = MapActivity.this;
                String aid = MapActivity.U(mapActivity).getAid();
                this.a = 1;
                if (mapActivity.m0(aid, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException(n72.a("fz6NrElckug7LYSzHEWY7zw9hKYGWpjoOzaPtgZDmO88KIi0AQiep24wlLQARpg=\n", "HF/hwGko/cg=\n"));
                    }
                    oy1.b(obj);
                    return pi2.a;
                }
                oy1.b(obj);
            }
            MapViewModel mapViewModelU = MapActivity.U(MapActivity.this);
            String preUrl = MapActivity.U(MapActivity.this).getPreUrl();
            this.a = 2;
            if (MapViewModel.preSign$default(mapViewModelU, preUrl, null, this, 2, null) == objC) {
                return objC;
            }
            return pi2.a;
        }
    }

    public static final class e extends u01 implements Function3 {
        public e() {
            super(3);
        }

        public final void a(double d, double d2, String str) {
            rt0.f(str, n72.a("/mFgRUhvdA==\n", "nwUENy0cB/4=\n"));
            MapActivity.U(MapActivity.this).setDefault_My_Lating(new x3.a(d, d2));
            x3.a.e(d, d2);
            MapActivity mapActivity = MapActivity.this;
            mapActivity.k0(MapActivity.U(mapActivity).getDefault_My_Lating());
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a(((Number) obj).doubleValue(), ((Number) obj2).doubleValue(), (String) obj3);
            return pi2.a;
        }
    }

    public static final class f extends u01 implements Function1 {
        public static final f a = new f();

        public f() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("Bi5BkY0=\n", "Y1wz/v/+3VI=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class g extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ MapActivity c;

            /* renamed from: com.cofbro.qian.mapsetting.MapActivity$g$a$a, reason: collision with other inner class name */
            public static final class C0063a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ String b;
                public final /* synthetic */ MapActivity c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0063a(String str, MapActivity mapActivity, fx fxVar) {
                    super(2, fxVar);
                    this.b = str;
                    this.c = mapActivity;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0063a(this.b, this.c, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0063a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x00b2  */
                @Override // defpackage.fc
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
                    /*
                        r7 = this;
                        java.lang.Object r0 = defpackage.st0.c()
                        int r1 = r7.a
                        r2 = 0
                        r3 = 1
                        r4 = 2
                        r5 = 0
                        if (r1 == 0) goto L27
                        if (r1 == r3) goto L23
                        if (r1 != r4) goto L15
                        defpackage.oy1.b(r8)
                        goto Lbe
                    L15:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r0 = "7GgCaA2q2Laoewt3WLPSsa9rC2JCrNK2qGAAckK10rGvfgdwRf7U+f1mG3BEsNI=\n"
                        java.lang.String r1 = "jwluBC3et5Y=\n"
                        java.lang.String r0 = defpackage.n72.a(r0, r1)
                        r8.<init>(r0)
                        throw r8
                    L23:
                        defpackage.oy1.b(r8)
                        goto L76
                    L27:
                        defpackage.oy1.b(r8)
                        java.lang.String r8 = r7.b
                        java.lang.String r1 = "TMVKObsdC74Hmmpiwj1e2ST+IkeTUGi0\n"
                        java.lang.String r6 = "qH3H3Ce17jE=\n"
                        java.lang.String r1 = defpackage.n72.a(r1, r6)
                        boolean r8 = defpackage.rt0.a(r8, r1)
                        if (r8 == 0) goto L52
                        java.lang.String r8 = "0Jm1tCnmlwWG3L/0\n"
                        java.lang.String r0 = "NzQLUaFWcqE=\n"
                        java.lang.String r8 = defpackage.n72.a(r8, r0)
                        defpackage.af2.g(r8)
                        com.cofbro.qian.mapsetting.MapActivity r8 = r7.c
                        java.lang.String r0 = r7.b
                        com.cofbro.qian.mapsetting.MapActivity.I0(r8, r0, r5, r4, r5)
                        com.cofbro.qian.mapsetting.MapActivity r8 = r7.c
                        r8.finish()
                        goto Lbe
                    L52:
                        java.lang.String r8 = r7.b
                        if (r8 == 0) goto L76
                        java.lang.String r1 = "YraYnOjbUBUC/5z/\n"
                        java.lang.String r6 = "hRsmeWBruKo=\n"
                        java.lang.String r1 = defpackage.n72.a(r1, r6)
                        boolean r8 = defpackage.q72.G(r8, r1, r2, r4, r5)
                        if (r8 != r3) goto L76
                        com.cofbro.qian.mapsetting.MapActivity r8 = r7.c
                        com.cofbro.qian.mapsetting.MapActivity.d0(r8)
                        com.cofbro.qian.mapsetting.MapActivity r8 = r7.c
                        java.lang.String r1 = r7.b
                        r7.a = r3
                        java.lang.Object r8 = com.cofbro.qian.mapsetting.MapActivity.h0(r8, r1, r7)
                        if (r8 != r0) goto L76
                        return r0
                    L76:
                        java.lang.String r8 = r7.b
                        defpackage.rt0.c(r8)
                        java.lang.String r1 = "lPDyQdzV2w==\n"
                        java.lang.String r6 = "54WRIrmmqHE=\n"
                        java.lang.String r1 = defpackage.n72.a(r1, r6)
                        boolean r8 = defpackage.q72.G(r8, r1, r2, r4, r5)
                        if (r8 == 0) goto Lb2
                        com.cofbro.qian.mapsetting.MapActivity r8 = r7.c
                        com.cofbro.qian.mapsetting.MapActivity.Z(r8, r3)
                        java.lang.String r8 = "yHipLtT9kb+dM59bucfr\n"
                        java.lang.String r1 = "L9UXy1xNdAg=\n"
                        java.lang.String r8 = defpackage.n72.a(r8, r1)
                        defpackage.af2.g(r8)
                        com.cofbro.qian.mapsetting.MapActivity r8 = r7.c
                        java.lang.String r1 = r7.b
                        com.cofbro.qian.mapsetting.MapActivity.I0(r8, r1, r5, r4, r5)
                        com.cofbro.qian.mapsetting.MapActivity r8 = r7.c
                        com.cofbro.qian.mapsetting.MapActivity.d0(r8)
                        com.cofbro.qian.mapsetting.MapActivity r8 = r7.c
                        java.lang.String r1 = r7.b
                        r7.a = r4
                        java.lang.Object r8 = com.cofbro.qian.mapsetting.MapActivity.h0(r8, r1, r7)
                        if (r8 != r0) goto Lbe
                        return r0
                    Lb2:
                        com.cofbro.qian.mapsetting.MapActivity r8 = r7.c
                        com.cofbro.qian.mapsetting.MapActivity.Z(r8, r2)
                        com.cofbro.qian.mapsetting.MapActivity r8 = r7.c
                        java.lang.String r0 = r7.b
                        com.cofbro.qian.mapsetting.MapActivity.I0(r8, r0, r5, r4, r5)
                    Lbe:
                        pi2 r8 = defpackage.pi2.a
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.cofbro.qian.mapsetting.MapActivity.g.a.C0063a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, MapActivity mapActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = mapActivity;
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
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    Response response = (Response) this.b.getData();
                    String strString = (response == null || (responseBodyBody = response.body()) == null) ? null : responseBodyBody.string();
                    a71 a71VarC = q40.c();
                    C0063a c0063a = new C0063a(strString, this.c, null);
                    this.a = 1;
                    if (cg.e(a71VarC, c0063a, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("pDenHRBAmXbgJK4CRVmTcec0rhdfRpN24D+lB19fk3HnIaIFWBSVObU5vgVZWpM=\n", "x1bLcTA09lY=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        public g() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(MapActivity.this), q40.b(), null, new a(baseResponse, MapActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class h extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ MapActivity c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, MapActivity mapActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = mapActivity;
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
                String strF0;
                String strX0;
                ResponseBody responseBodyBody;
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    Response response = (Response) this.b.getData();
                    String strString = (response == null || (responseBodyBody = response.body()) == null) ? null : responseBodyBody.string();
                    if (strString == null || (strX0 = a82.x0(strString, n72.a("VWitjx+CnVg=\n", "NgfJ6iKltn8=\n"), null, 2, null)) == null || (strF0 = a82.F0(strX0, n72.a("CQ==\n", "LlKavfpa828=\n"), null, 2, null)) == null) {
                        strF0 = "";
                    }
                    MapViewModel mapViewModelU = MapActivity.U(this.c);
                    String strD = di2.a.d(strF0);
                    this.a = 1;
                    if (MapViewModel.analysis2$default(mapViewModelU, strD, null, this, 2, null) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("dBHVhcnVv2YwAtyanMy1YTcS3I+G07VmMBnXn4bKtWE3B9CdgYGzKWUfzJ2Az7U=\n", "F3C56emh0EY=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        public h() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(MapActivity.this), q40.b(), null, new a(baseResponse, MapActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class i extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ MapActivity c;

            /* renamed from: com.cofbro.qian.mapsetting.MapActivity$i$a$a, reason: collision with other inner class name */
            public static final class C0064a extends u01 implements Function1 {
                public final /* synthetic */ MapActivity a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0064a(MapActivity mapActivity) {
                    super(1);
                    this.a = mapActivity;
                }

                public final void a(en1 en1Var) {
                    String strD;
                    TextView textView;
                    rt0.f(en1Var, n72.a("8adUg4Cy\n", "gdUx1OXQh+0=\n"));
                    if (en1Var.f() != null) {
                        MapActivity.U(this.a).setUseAddress(en1Var.f());
                    }
                    if (en1Var.g() != null && en1Var.h() != null) {
                        MapActivity.U(this.a).setUselatitude(en1Var.g().toString());
                        MapActivity.U(this.a).setUselongtude(en1Var.h().toString());
                    }
                    ActivityMapBinding activityMapBindingQ = MapActivity.Q(this.a);
                    if (activityMapBindingQ != null && (textView = activityMapBindingQ.mainKeywords) != null) {
                        String strC = en1Var.c();
                        textView.setHint((strC == null || strC.length() <= 0) ? n72.a("889rkio9usKxp0TJdQjyuqbCDco8mbTxrKhozncy57iL0w3DMA==\n", "G0/qd5K1XF4=\n") : en1Var.c());
                    }
                    String strB = en1Var.b();
                    if (strB != null && strB.length() != 0 && !rt0.a(en1Var.b(), n72.a("8n0=\n", "30wNObfTchY=\n")) && (strD = en1Var.d()) != null && strD.length() != 0 && !rt0.a(en1Var.d(), n72.a("+Xc=\n", "1EadXdK+dtw=\n"))) {
                        MapActivity.U(this.a).setCurrentTipPoint(new LatLng(Double.parseDouble(en1Var.b()), Double.parseDouble(en1Var.d())));
                        this.a.j0(new LatLng(MapActivity.U(this.a).getCurrentTipPoint().a, MapActivity.U(this.a).getCurrentTipPoint().b), true);
                        MapActivity.U(this.a).setDefault_Sign_Location(en1Var.c());
                        MapActivity.U(this.a).setStatuscontent(en1Var.e());
                        MapActivity.U(this.a).setDefault_Sign_Lating(new x3.a(Double.parseDouble(en1Var.b()), Double.parseDouble(en1Var.d())));
                        String strC2 = en1Var.c();
                        if (strC2 != null && strC2.length() == 0 && !rt0.a(en1Var.e(), n72.a("wdqO6wTPydK2krqR\n", "JncwDox/L1o=\n"))) {
                            ye2.a.a(this.a.getApplicationContext(), n72.a("Ee6tTiNwTfZThoIVfEUFjkTjyxY1FxfmENW0QzVcT9d0iZEFf0ARgn7EyRwqHBbnHtOC\n", "+W4sq5v4q2o=\n"));
                            MapActivity.U(this.a).setDefault_Sign_Lating(MapActivity.U(this.a).getDefault_My_Lating());
                        } else if (rt0.a(en1Var.e(), n72.a("lYS0M7ir18nizIBJ\n", "cikK1jAbMUE=\n"))) {
                            this.a.a = true;
                        }
                        hh hhVar = hh.a;
                        hhVar.d().put(n72.a("G1AuxHXPBmQsXC/LX88TTxZBPcFl\n", "fzVIpQCjcjs=\n"), en1Var.b());
                        hhVar.d().put(n72.a("2b81E10m9HzuszQcdybvTdqzJwdMLw==\n", "vdpTcihKgCM=\n"), en1Var.d());
                        return;
                    }
                    Element elementById = en1Var.a().getElementById(n72.a("c1q7KtoQv1o=\n", "HzvPQ65l2z8=\n"));
                    String strVal = elementById != null ? elementById.val() : null;
                    if (strVal == null) {
                        strVal = "";
                    }
                    Element elementById2 = en1Var.a().getElementById(n72.a("qLZuzJAir8yh\n", "xNkAq/lW2qg=\n"));
                    String strVal2 = elementById2 != null ? elementById2.val() : null;
                    String str = strVal2 != null ? strVal2 : "";
                    if (rt0.a(strVal, n72.a("4Y0=\n", "zLw76NzrtkI=\n")) || rt0.a(str, n72.a("BN4=\n", "Ke/n4OUgPSs=\n"))) {
                        return;
                    }
                    MapActivity.U(this.a).setCurrentTipPoint(new LatLng(Double.parseDouble(strVal), Double.parseDouble(strVal)));
                    this.a.j0(new LatLng(Double.parseDouble(strVal), Double.parseDouble(str)), true);
                    MapActivity.U(this.a).setDefault_Sign_Lating(new x3.a(Double.parseDouble(strVal), Double.parseDouble(strVal)));
                    MapActivity.U(this.a).setDefault_Sign_Location(en1Var.c());
                    MapActivity.U(this.a).setStatuscontent(en1Var.e());
                    String strC3 = en1Var.c();
                    if (strC3 != null && strC3.length() == 0 && !rt0.a(en1Var.e(), n72.a("Gq1rlHYHGV1t5V/u\n", "/QDVcf63/9U=\n"))) {
                        ye2.a.a(this.a.getApplicationContext(), n72.a("4qXH2JDETBCgzeiDz/EEaLeooYCGoxYA457e1YboTjGHwvuTzPQQZI2Po4qZqBcB7Zjo\n", "CiVGPShMqow=\n"));
                        MapActivity.U(this.a).setDefault_Sign_Lating(MapActivity.U(this.a).getDefault_My_Lating());
                    } else if (rt0.a(en1Var.e(), n72.a("LDvDEYNPpNhbc/dr\n", "y5Z99Av/QlA=\n"))) {
                        this.a.a = true;
                    }
                    hh hhVar2 = hh.a;
                    hhVar2.d().put(n72.a("CcfZDYi7uow+y9gCoruvpwTWygiY\n", "baK/bP3XztM=\n"), strVal);
                    hhVar2.d().put(n72.a("umHRTP9QnJmNbdBD1VCHqLltw1juWQ==\n", "3gS3LYo86MY=\n"), str);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((en1) obj);
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, MapActivity mapActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = mapActivity;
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
                String strString;
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("dAzXa7tQAWUwH9507kkLYjcP3mH0VgtlMATVcfRPC2I3GtJz8wQNKmUCznPySgs=\n", "F227B5skbkU=\n"));
                }
                oy1.b(obj);
                Response response = (Response) this.b.getData();
                if (response != null && (responseBodyBody = response.body()) != null && (strString = responseBodyBody.string()) != null) {
                    MapActivity mapActivity = this.c;
                    if (!mapActivity.i) {
                        MapActivity.U(mapActivity).preSignWebGet(strString, new C0064a(mapActivity));
                        mapActivity.i = false;
                    }
                }
                return pi2.a;
            }
        }

        public i() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(MapActivity.this), q40.b(), null, new a(baseResponse, MapActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class j extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ Response b;
            public final /* synthetic */ MapActivity c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Response response, MapActivity mapActivity, fx fxVar) {
                super(2, fxVar);
                this.b = response;
                this.c = mapActivity;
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
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    ResponseBody responseBodyBody = this.b.body();
                    su0 su0VarI = (responseBodyBody == null || (strString = responseBodyBody.string()) == null) ? null : bb0.i(strString);
                    this.c.b = this.b.headers().values(n72.a("oM+1K4vuOuKazw==\n", "86rBBsiBVYk=\n")).toString();
                    if (su0VarI != null && rt0.a(su0VarI.y(n72.a("qgtzg3Qh\n", "2X8S9wFSz5I=\n")), of.a(true))) {
                        MapActivity mapActivity = this.c;
                        String aid = MapActivity.U(mapActivity).getAid();
                        String str = this.c.b;
                        this.a = 1;
                        if (mapActivity.K0(aid, str, this) == objC) {
                            return objC;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("0M3MLPk1iPGU3sUzrCyC9pPOxSa2M4LxlMXONrYqgvaT28k0sWGEvsHD1TSwL4I=\n", "s6ygQNlB59E=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        public j() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            Response response = (Response) baseResponse.getData();
            if (response == null) {
                return;
            }
            eg.b(LifecycleOwnerKt.getLifecycleScope(MapActivity.this), q40.b(), null, new a(response, MapActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class k extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ Response b;
            public final /* synthetic */ MapActivity c;

            /* renamed from: com.cofbro.qian.mapsetting.MapActivity$k$a$a, reason: collision with other inner class name */
            public static final class C0065a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ MapActivity b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0065a(MapActivity mapActivity, fx fxVar) {
                    super(2, fxVar);
                    this.b = mapActivity;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0065a(this.b, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0065a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("6WhPNykWSmute0YofA9AbKprRj1mEEBrrWBNLWYJQGyqfkovYUJGJPhmVi9gDEA=\n", "igkjWwliJUs=\n"));
                    }
                    oy1.b(obj);
                    af2.g(n72.a("/FfGIh5DkNOICe9a\n", "GOxlxbP9dls=\n"));
                    this.b.s0();
                    this.b.finish();
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Response response, MapActivity mapActivity, fx fxVar) {
                super(2, fxVar);
                this.b = response;
                this.c = mapActivity;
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
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    ResponseBody responseBodyBody = this.b.body();
                    if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
                        strString = "";
                    }
                    MapActivity mapActivity = this.c;
                    mapActivity.H0(strString, mapActivity.b);
                    int i2 = this.c.f;
                    ku0 ku0Var = this.c.e;
                    if (i2 < (ku0Var != null ? ku0Var.size() : 0)) {
                        ku0 ku0Var2 = this.c.e;
                        Object objD = ku0Var2 != null ? vt.D(ku0Var2, this.c.f) : null;
                        su0 su0Var = objD instanceof su0 ? (su0) objD : null;
                        if (su0Var == null) {
                            su0Var = new su0();
                        }
                        this.c.c = bb0.g(su0Var, n72.a("OlmaFJAH\n", "SDz3deJs0Ss=\n"), null, 2, null);
                        this.c.N0(su0Var);
                        this.c.f++;
                    } else {
                        a71 a71VarC = q40.c();
                        C0065a c0065a = new C0065a(this.c, null);
                        this.a = 1;
                        if (cg.e(a71VarC, c0065a, this) == objC) {
                            return objC;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("auNusGSMSVIu8GevMZVDVSngZ7orikNSLutsqiuTQ1Up9WuoLNhFHXvtd6gtlkM=\n", "CYIC3ET4JnI=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        public k() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            Response response = (Response) baseResponse.getData();
            if (response == null) {
                return;
            }
            eg.b(LifecycleOwnerKt.getLifecycleScope(MapActivity.this), q40.b(), null, new a(response, MapActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class l implements g01.a {
        public final /* synthetic */ ViewGroup.MarginLayoutParams a;
        public final /* synthetic */ MapActivity b;

        public l(ViewGroup.MarginLayoutParams marginLayoutParams, MapActivity mapActivity) {
            this.a = marginLayoutParams;
            this.b = mapActivity;
        }

        @Override // g01.a
        public void a(int i) {
            ViewGroup.MarginLayoutParams marginLayoutParams = this.a;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i;
            }
            ActivityMapBinding activityMapBindingQ = MapActivity.Q(this.b);
            ConstraintLayout root = activityMapBindingQ != null ? activityMapBindingQ.getRoot() : null;
            if (root == null) {
                return;
            }
            root.setLayoutParams(this.a);
        }
    }

    public static final class m implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public m(Function1 function1) {
            rt0.f(function1, n72.a("DokKmi8OOAM=\n", "aPxk+VtnV20=\n"));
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

    public static final class n extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return MapActivity.this.new n(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((n) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                MapViewModel mapViewModelU = MapActivity.U(MapActivity.this);
                String str = this.c;
                this.a = 1;
                if (mapViewModelU.sign(str, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("933UDRJo0DOzbt0SR3HaNLR+3Qddbtozs3XWF1132jS0a9EVWjzcfOZzzRVbcto=\n", "lBy4YTIcvxM=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class o extends u01 implements Function1 {
        public final /* synthetic */ String b;

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ Response b;
            public final /* synthetic */ MapActivity c;
            public final /* synthetic */ String d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Response response, MapActivity mapActivity, String str, fx fxVar) {
                super(2, fxVar);
                this.b = response;
                this.c = mapActivity;
                this.d = str;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new a(this.b, this.c, this.d, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x00bb A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00c8 A[RETURN] */
            @Override // defpackage.fc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
                /*
                    r10 = this;
                    java.lang.Object r0 = defpackage.st0.c()
                    int r1 = r10.a
                    r2 = 4
                    r3 = 3
                    r4 = 1
                    r5 = 2
                    if (r1 == 0) goto L34
                    if (r1 == r4) goto L30
                    if (r1 == r5) goto L2c
                    if (r1 == r3) goto L27
                    if (r1 != r2) goto L19
                    defpackage.oy1.b(r11)
                    goto Lc9
                L19:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "rtFLPHda8O3qwkIjIkP66u3SQjY4XPrt6tlJJjhF+urtx04kPw78or/fUiQ+QPo=\n"
                    java.lang.String r1 = "zbAnUFcun80=\n"
                    java.lang.String r0 = defpackage.n72.a(r0, r1)
                    r11.<init>(r0)
                    throw r11
                L27:
                    defpackage.oy1.b(r11)
                    goto Lbc
                L2c:
                    defpackage.oy1.b(r11)
                    goto L88
                L30:
                    defpackage.oy1.b(r11)
                    goto L7d
                L34:
                    defpackage.oy1.b(r11)
                    okhttp3.Response r11 = r10.b
                    okhttp3.ResponseBody r11 = r11.body()
                    r1 = 0
                    if (r11 == 0) goto L45
                    java.lang.String r11 = r11.string()
                    goto L46
                L45:
                    r11 = r1
                L46:
                    if (r11 == 0) goto L64
                    java.lang.String r6 = "Nl99XTArD7E=\n"
                    java.lang.String r7 = "VTAZOA0MJJY=\n"
                    java.lang.String r6 = defpackage.n72.a(r6, r7)
                    java.lang.String r11 = defpackage.q72.x0(r11, r6, r1, r5, r1)
                    if (r11 == 0) goto L64
                    java.lang.String r6 = "oA==\n"
                    java.lang.String r7 = "h7EjDxjRiJA=\n"
                    java.lang.String r6 = defpackage.n72.a(r6, r7)
                    java.lang.String r11 = defpackage.q72.F0(r11, r6, r1, r5, r1)
                    if (r11 != 0) goto L66
                L64:
                    java.lang.String r11 = ""
                L66:
                    com.cofbro.qian.mapsetting.MapActivity r1 = r10.c
                    com.cofbro.qian.mapsetting.viewmodel.MapViewModel r1 = com.cofbro.qian.mapsetting.MapActivity.U(r1)
                    di2 r6 = defpackage.di2.a
                    java.lang.String r11 = r6.d(r11)
                    java.lang.String r6 = r10.d
                    r10.a = r4
                    java.lang.Object r11 = r1.analysis2(r11, r6, r10)
                    if (r11 != r0) goto L7d
                    return r0
                L7d:
                    r10.a = r5
                    r4 = 200(0xc8, double:9.9E-322)
                    java.lang.Object r11 = defpackage.y10.a(r4, r10)
                    if (r11 != r0) goto L88
                    return r0
                L88:
                    com.cofbro.qian.mapsetting.MapActivity r11 = r10.c
                    java.lang.String r1 = r10.d
                    java.lang.String r6 = com.cofbro.qian.mapsetting.MapActivity.O(r11, r1)
                    com.cofbro.qian.mapsetting.MapActivity r11 = r10.c
                    com.cofbro.qian.mapsetting.viewmodel.MapViewModel r11 = com.cofbro.qian.mapsetting.MapActivity.U(r11)
                    java.lang.String r4 = r11.getPreUrl()
                    com.cofbro.qian.mapsetting.MapActivity r11 = r10.c
                    com.cofbro.qian.mapsetting.viewmodel.MapViewModel r11 = com.cofbro.qian.mapsetting.MapActivity.U(r11)
                    java.lang.String r5 = r11.getUid()
                    r7 = 0
                    r8 = 4
                    r9 = 0
                    java.lang.String r11 = defpackage.q72.x(r4, r5, r6, r7, r8, r9)
                    com.cofbro.qian.mapsetting.MapActivity r1 = r10.c
                    com.cofbro.qian.mapsetting.viewmodel.MapViewModel r1 = com.cofbro.qian.mapsetting.MapActivity.U(r1)
                    java.lang.String r4 = r10.d
                    r10.a = r3
                    java.lang.Object r11 = r1.preSign(r11, r4, r10)
                    if (r11 != r0) goto Lbc
                    return r0
                Lbc:
                    com.cofbro.qian.mapsetting.MapActivity r11 = r10.c
                    java.lang.String r1 = r10.d
                    r10.a = r2
                    java.lang.Object r11 = com.cofbro.qian.mapsetting.MapActivity.f0(r11, r1, r10)
                    if (r11 != r0) goto Lc9
                    return r0
                Lc9:
                    pi2 r11 = defpackage.pi2.a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: com.cofbro.qian.mapsetting.MapActivity.o.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str) {
            super(1);
            this.b = str;
        }

        public final void a(Response response) {
            rt0.f(response, n72.a("CCs=\n", "YV/xeTfh02I=\n"));
            eg.b(LifecycleOwnerKt.getLifecycleScope(MapActivity.this), q40.b(), null, new a(response, MapActivity.this, this.b, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Response) obj);
            return pi2.a;
        }
    }

    public static final class p extends u01 implements Function1 {
        public static final p a = new p();

        public p() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("3N8I\n", "saxvCyjU5X0=\n"));
            af2.g(str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class q extends fa2 implements Function2 {
        public int a;

        public q(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return MapActivity.this.new q(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((q) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("jCUIBNtWUzfINgEbjk9ZMM8mAQ6UUFk3yC0KHpRJWTDPMw0ckwJfeJ0rERySTFk=\n", "70RkaPsiPBc=\n"));
            }
            oy1.b(obj);
            t1 t1Var = t1.a;
            Context applicationContext = MapActivity.this.getApplicationContext();
            rt0.e(applicationContext, n72.a("OOPN/lKW4zQ8583WTYjMMjHy3MdWzqFzca8=\n", "X4a5vyLmj10=\n"));
            su0 su0VarF = t1.f(t1Var, applicationContext, null, 2, null);
            if (su0VarF.size() == 0) {
                MapActivity.this.finish();
                MapActivity.this.s0();
            }
            MapActivity.this.e = su0VarF.A(n72.a("xtpfKPY=\n", "s6k6WoWV7Qw=\n"));
            ku0 ku0Var = MapActivity.this.e;
            Object objD = ku0Var != null ? vt.D(ku0Var, 0) : null;
            su0 su0Var = objD instanceof su0 ? (su0) objD : null;
            if (su0Var != null) {
                MapActivity.this.f++;
                MapActivity.this.c = bb0.g(su0Var, n72.a("Vk5eKpsx\n", "JCszS+laUeI=\n"), null, 2, null);
                MapActivity.this.N0(su0Var);
            }
            return pi2.a;
        }
    }

    public static final class r extends hx {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public r(fx fxVar) {
            super(fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return MapActivity.this.M0(null, this);
        }
    }

    public static final void A0(MapActivity mapActivity, View view) {
        rt0.f(mapActivity, n72.a("BOoBLRcE\n", "cIJoXjM0CAU=\n"));
        Intent intent = new Intent(mapActivity, (Class<?>) InputTipsActivity.class);
        intent.putExtra(n72.a("g4d4RQ==\n", "4OgcIJMhewU=\n"), 100);
        intent.putExtra(n72.a("f9mU\n", "HrDwgY2aJl0=\n"), mapActivity.getViewModel().getAid());
        mapActivity.startActivityForResult(intent, 100);
    }

    private final void C0() {
        ConstraintLayout root;
        ActivityMapBinding binding = getBinding();
        ViewGroup.LayoutParams layoutParams = (binding == null || (root = binding.getRoot()) == null) ? null : root.getLayoutParams();
        g01.a.n(this, new l(layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E0() {
        if (this.g == null) {
            this.g = new ii0(this);
        }
        Dialog dialog = this.g;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = this.g;
        if (dialog2 != null) {
            dialog2.show();
        }
    }

    public static /* synthetic */ void I0(MapActivity mapActivity, String str, String str2, int i2, Object obj) throws IOException {
        if ((i2 & 1) != 0) {
            str = "";
        }
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        mapActivity.H0(str, str2);
    }

    public static final /* synthetic */ ActivityMapBinding Q(MapActivity mapActivity) {
        return mapActivity.getBinding();
    }

    public static final /* synthetic */ MapViewModel U(MapActivity mapActivity) {
        return mapActivity.getViewModel();
    }

    private final void o0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new d(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0() {
        Dialog dialog = this.g;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.g = null;
    }

    private final void t0() {
        MapViewModel viewModel = getViewModel();
        String stringExtra = getIntent().getStringExtra(n72.a("tumm\n", "14DCYwmLdXc=\n"));
        if (stringExtra == null) {
            stringExtra = "";
        }
        viewModel.setAid(stringExtra);
        MapViewModel viewModel2 = getViewModel();
        String stringExtra2 = getIntent().getStringExtra(n72.a("mPSKH4lL\n", "6IbvSvsnrU4=\n"));
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        viewModel2.setPreUrl(stringExtra2);
        MapViewModel viewModel3 = getViewModel();
        String str = (String) hh.a.d().get(n72.a("3MHp\n", "qaiN4a2AK04=\n"));
        if (str == null) {
            str = "";
        }
        viewModel3.setUid(str);
        MapViewModel viewModel4 = getViewModel();
        String stringExtra3 = getIntent().getStringExtra(n72.a("c64/ElORTZh9pA==\n", "EMFKYCD0A/k=\n"));
        viewModel4.setCourseName(stringExtra3 != null ? stringExtra3 : "");
    }

    public static final void w0(MapActivity mapActivity, LatLng latLng) {
        MapView mapView;
        defpackage.a map;
        rt0.f(mapActivity, n72.a("FCMeHlAh\n", "YEt3bXQRpNM=\n"));
        ActivityMapBinding binding = mapActivity.getBinding();
        if (binding != null && (mapView = binding.maps) != null && (map = mapView.getMap()) != null) {
            map.c();
        }
        mapActivity.j0(latLng, true);
        mapActivity.getViewModel().setCurrentTipPoint(new LatLng(latLng.a, latLng.b));
        x3 x3Var = x3.a;
        x3.a default_Sign_Lating = mapActivity.getViewModel().getDefault_Sign_Lating();
        rt0.c(default_Sign_Lating);
        double dB = default_Sign_Lating.b();
        x3.a default_Sign_Lating2 = mapActivity.getViewModel().getDefault_Sign_Lating();
        rt0.c(default_Sign_Lating2);
        mapActivity.k0(x3Var.d(dB, default_Sign_Lating2.a()));
    }

    private final void x0() {
        getViewModel().getSignLiveData().observe(this, new m(new g()));
        getViewModel().getAnalysisLiveData().observe(this, new m(new h()));
        getViewModel().getPreSignLiveData().observe(this, new m(new i()));
        getViewModel().getLoginLiveData().observe(this, new m(new j()));
        getViewModel().getSignTogetherLiveData().observe(this, new m(new k()));
    }

    private final void y0() {
        TextView textView;
        Button button;
        ActivityMapBinding binding = getBinding();
        if (binding != null && (button = binding.selectButton) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: a81
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws UnsupportedEncodingException {
                    MapActivity.z0(this.a, view);
                }
            });
        }
        ActivityMapBinding binding2 = getBinding();
        if (binding2 == null || (textView = binding2.mainKeywords) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: b81
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapActivity.A0(this.a, view);
            }
        });
    }

    public static final void z0(MapActivity mapActivity, View view) throws UnsupportedEncodingException {
        b bVar;
        EditText editText;
        EditText editText2;
        EditText editText3;
        EditText editText4;
        rt0.f(mapActivity, n72.a("x0MHq0UQ\n", "sytu2GEg5UQ=\n"));
        b bVar2 = b.a;
        if (rt0.a(mapActivity.getViewModel().getStatuscontent(), n72.a("UsS1YSf2BmoljIEb\n", "tWkLhK9G4OI=\n"))) {
            ye2.a.a(mapActivity.getApplicationContext(), n72.a("Qt4Q2RCzDPARgxyDQ7hXmi7W\n", "pmarMaQV6X8=\n"));
            Context applicationContext = mapActivity.getApplicationContext();
            rt0.e(applicationContext, n72.a("p2pElJQXDjWjbkS8iwkhM657Va2QT0xy7iY=\n", "wA8w1eRnYlw=\n"));
            String bySp = UtilsKt.getBySp(applicationContext, n72.a("CpPtqRmm8yo=\n", "efqKx07Ph0I=\n"));
            if (bySp == null || !Boolean.parseBoolean(bySp)) {
                mapActivity.finish();
                return;
            }
            bVar = b.e;
        } else if (mapActivity.getViewModel().getTip_address() == null || mapActivity.getViewModel().getTip_name() == null) {
            ActivityMapBinding binding = mapActivity.getBinding();
            bVar = String.valueOf((binding == null || (editText = binding.etLocationName) == null) ? null : editText.getText()).length() == 0 ? b.c : b.d;
        } else {
            ActivityMapBinding binding2 = mapActivity.getBinding();
            bVar = String.valueOf((binding2 == null || (editText2 = binding2.etLocationName) == null) ? null : editText2.getText()).length() == 0 ? b.a : b.b;
        }
        int i2 = c.a[bVar.ordinal()];
        if (i2 == 1) {
            String strO0 = mapActivity.O0(mapActivity.getViewModel().getTip_City() + ' ' + mapActivity.getViewModel().getTip_name());
            if (mapActivity.getViewModel().getCurrentTipPoint().a == 0.0d || mapActivity.getViewModel().getCurrentTipPoint().b == 0.0d) {
                return;
            }
            x3.a aVarE = x3.a.e(mapActivity.getViewModel().getCurrentTipPoint().b, mapActivity.getViewModel().getCurrentTipPoint().a);
            mapActivity.getViewModel().setSignUrl(di2.a.o(strO0, mapActivity.getViewModel().getAid(), mapActivity.getViewModel().getUid(), String.valueOf(aVarE.a()), String.valueOf(aVarE.b())));
            mapActivity.G0(mapActivity.getViewModel().getSignUrl());
            return;
        }
        if (i2 == 2) {
            if (mapActivity.getViewModel().getCurrentTipPoint().a == 0.0d || mapActivity.getViewModel().getCurrentTipPoint().b == 0.0d) {
                return;
            }
            x3.a aVarE2 = x3.a.e(mapActivity.getViewModel().getCurrentTipPoint().b, mapActivity.getViewModel().getCurrentTipPoint().a);
            MapViewModel viewModel = mapActivity.getViewModel();
            di2 di2Var = di2.a;
            ActivityMapBinding binding3 = mapActivity.getBinding();
            if (binding3 != null && (editText3 = binding3.etLocationName) != null) {
                text = editText3.getText();
            }
            viewModel.setSignUrl(di2Var.o(String.valueOf(text), mapActivity.getViewModel().getAid(), mapActivity.getViewModel().getUid(), String.valueOf(aVarE2.a()), String.valueOf(aVarE2.b())));
            mapActivity.G0(mapActivity.getViewModel().getSignUrl());
            return;
        }
        if (i2 == 3) {
            di2 di2Var2 = di2.a;
            String default_Sign_Location = mapActivity.getViewModel().getDefault_Sign_Location();
            String aid = mapActivity.getViewModel().getAid();
            String uid = mapActivity.getViewModel().getUid();
            x3.a default_Sign_Lating = mapActivity.getViewModel().getDefault_Sign_Lating();
            String strValueOf = String.valueOf(default_Sign_Lating != null ? Double.valueOf(default_Sign_Lating.a()) : null);
            x3.a default_Sign_Lating2 = mapActivity.getViewModel().getDefault_Sign_Lating();
            String strO = di2Var2.o(default_Sign_Location, aid, uid, strValueOf, String.valueOf(default_Sign_Lating2 != null ? Double.valueOf(default_Sign_Lating2.b()) : null));
            mapActivity.getViewModel().setSignUrl(strO);
            mapActivity.G0(strO);
            return;
        }
        if (i2 != 4) {
            if (i2 == 5 && !rt0.a(mapActivity.getViewModel().getUseAddress(), "")) {
                String strO2 = di2.a.o(mapActivity.getViewModel().getUseAddress(), mapActivity.getViewModel().getAid(), mapActivity.getViewModel().getUid(), mapActivity.getViewModel().getUselatitude(), mapActivity.getViewModel().getUselongtude());
                mapActivity.getViewModel().setSignUrl(strO2);
                mapActivity.G0(strO2);
                return;
            }
            return;
        }
        di2 di2Var3 = di2.a;
        ActivityMapBinding binding4 = mapActivity.getBinding();
        String strValueOf2 = String.valueOf((binding4 == null || (editText4 = binding4.etLocationName) == null) ? null : editText4.getText());
        String aid2 = mapActivity.getViewModel().getAid();
        String uid2 = mapActivity.getViewModel().getUid();
        x3.a default_Sign_Lating3 = mapActivity.getViewModel().getDefault_Sign_Lating();
        String strValueOf3 = String.valueOf(default_Sign_Lating3 != null ? Double.valueOf(default_Sign_Lating3.a()) : null);
        x3.a default_Sign_Lating4 = mapActivity.getViewModel().getDefault_Sign_Lating();
        String strO3 = di2Var3.o(strValueOf2, aid2, uid2, strValueOf3, String.valueOf(default_Sign_Lating4 != null ? Double.valueOf(default_Sign_Lating4.b()) : null));
        mapActivity.getViewModel().setSignUrl(strO3);
        mapActivity.G0(strO3);
    }

    public final void B0(String str, boolean z) throws IOException {
        String str2;
        String str3;
        String courseName = getViewModel().getCourseName();
        if (z) {
            str2 = "uCOIgzIO\n";
            str3 = "XqsYZriRbvw=\n";
        } else {
            str2 = "MyXv7luv\n";
            str3 = "1oFeBu8K2Y4=\n";
        }
        String strA = n72.a(str2, str3);
        if (this.c.length() > 0) {
            str = str + n72.a("YKpSHw==\n", "QIdyN0T3+bc=\n") + this.c + ')';
        }
        a42 a42Var = a42.a;
        Context applicationContext = getApplicationContext();
        rt0.e(applicationContext, n72.a("qU8ijqIqhXqtSyKmvTSqfKBeM7emcsc94AM=\n", "zipWz9Ja6RM=\n"));
        rt0.c(courseName);
        a42Var.f(applicationContext, str, courseName, strA);
    }

    public final void D0() {
        MapView mapView;
        defpackage.a map;
        MapView mapView2;
        defpackage.a map2;
        MapView mapView3;
        defpackage.a map3;
        ActivityMapBinding binding = getBinding();
        if (binding != null && (mapView3 = binding.maps) != null && (map3 = mapView3.getMap()) != null) {
            map3.setOnMarkerClickListener(this);
        }
        ActivityMapBinding binding2 = getBinding();
        if (binding2 != null && (mapView2 = binding2.maps) != null && (map2 = mapView2.getMap()) != null) {
            map2.h(this);
        }
        ActivityMapBinding binding3 = getBinding();
        gi2 gi2VarD = (binding3 == null || (mapView = binding3.maps) == null || (map = mapView.getMap()) == null) ? null : map.d();
        if (gi2VarD == null) {
            return;
        }
        gi2VarD.d(false);
    }

    public final void F0() {
        if (getViewModel().getProgressDialog() == null) {
            getViewModel().setProgressDialog(new Dialog(this));
        }
        Dialog progressDialog = getViewModel().getProgressDialog();
        if (progressDialog != null) {
            progressDialog.setCancelable(false);
        }
        Dialog progressDialog2 = getViewModel().getProgressDialog();
        if (progressDialog2 != null) {
            progressDialog2.show();
        }
    }

    public final void G0(String str) {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new n(str, null), 2, null);
    }

    public final void H0(String str, String str2) throws IOException {
        if (this.a) {
            return;
        }
        String strQ0 = "";
        if (str.length() <= 0) {
            if (str2.length() == 0) {
                String str3 = (String) hh.a.d().get(n72.a("cmW+\n", "BwzahEgztOU=\n"));
                if (str3 != null) {
                    strQ0 = str3;
                }
            } else {
                strQ0 = q0(str2);
            }
            rt0.c(strQ0);
            B0(strQ0, this.d);
            return;
        }
        boolean z = a82.G(str, n72.a("4mOmMaFW\n", "BOs21CvJUqs=\n"), false, 2, null) || a82.G(str, n72.a("rT5GobwH+g==\n", "3kslwtl0ieA=\n"), false, 2, null);
        if (str2.length() == 0) {
            String str4 = (String) hh.a.d().get(n72.a("yfir\n", "vJHP+KYADbE=\n"));
            if (str4 != null) {
                strQ0 = str4;
            }
        } else {
            strQ0 = q0(str2);
        }
        rt0.c(strQ0);
        B0(strQ0, z);
    }

    public final Object J0(String str, fx fxVar) {
        Object objSignTogether = getViewModel().signTogether(z72.x(getViewModel().getSignUrl(), getViewModel().getUid(), q0(str), false, 4, null), str, fxVar);
        return objSignTogether == ut0.c() ? objSignTogether : pi2.a;
    }

    public final Object K0(String str, String str2, fx fxVar) {
        getViewModel().analysisForSignTogether(di2.a.e(str), str2, new o(str2), p.a);
        return pi2.a;
    }

    public final Object L0(fx fxVar) {
        Object objE = cg.e(q40.b(), new q(null), fxVar);
        return objE == ut0.c() ? objE : pi2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object M0(java.lang.String r8, defpackage.fx r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.cofbro.qian.mapsetting.MapActivity.r
            if (r0 == 0) goto L13
            r0 = r9
            com.cofbro.qian.mapsetting.MapActivity$r r0 = (com.cofbro.qian.mapsetting.MapActivity.r) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            com.cofbro.qian.mapsetting.MapActivity$r r0 = new com.cofbro.qian.mapsetting.MapActivity$r
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.b
            java.lang.Object r1 = defpackage.st0.c()
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L2d
            java.lang.Object r8 = r0.a
            com.cofbro.qian.mapsetting.MapActivity r8 = (com.cofbro.qian.mapsetting.MapActivity) r8
            defpackage.oy1.b(r9)
            goto L9a
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "935Nlw+NjQ2zbUSIWpSHCrR9RJ1Ai4cNs3ZPjUCShwq0aEiPR9mBQuZwVI9Gl4c=\n"
            java.lang.String r0 = "lB8h+y/54i0=\n"
            java.lang.String r9 = defpackage.n72.a(r9, r0)
            r8.<init>(r9)
            throw r8
        L3b:
            defpackage.oy1.b(r9)
            android.content.Context r9 = r7.getApplicationContext()
            java.lang.String r2 = "mpGoJI4GFoKelagMkRg5hJOAuR2KXlTF090=\n"
            java.lang.String r4 = "/fTcZf52eus=\n"
            java.lang.String r2 = defpackage.n72.a(r2, r4)
            defpackage.rt0.e(r9, r2)
            java.lang.String r2 = "Nzdnw5S1Fb0=\n"
            java.lang.String r4 = "RF4ArcPcYdU=\n"
            java.lang.String r2 = defpackage.n72.a(r2, r4)
            java.lang.String r9 = com.cofbro.hymvvmutils.base.UtilsKt.getBySp(r9, r2)
            r2 = 0
            r4 = 2
            r5 = 0
            if (r9 == 0) goto L80
            boolean r9 = java.lang.Boolean.parseBoolean(r9)
            if (r9 == 0) goto L80
            java.lang.String r9 = "B8TIdeSFiQ==\n"
            java.lang.String r6 = "dLGrFoH2+p0=\n"
            java.lang.String r9 = defpackage.n72.a(r9, r6)
            boolean r9 = defpackage.q72.G(r8, r9, r5, r4, r2)
            if (r9 != 0) goto L8e
            java.lang.String r9 = "R1Go1ekqUfgwGZyv\n"
            java.lang.String r6 = "oPwWMGGat3A=\n"
            java.lang.String r9 = defpackage.n72.a(r9, r6)
            boolean r9 = defpackage.q72.G(r8, r9, r5, r4, r2)
            if (r9 != 0) goto L8e
        L80:
            java.lang.String r9 = "EBYMTtr7245w\n"
            java.lang.String r6 = "97uyq1JLMzE=\n"
            java.lang.String r9 = defpackage.n72.a(r9, r6)
            boolean r8 = defpackage.q72.G(r8, r9, r5, r4, r2)
            if (r8 == 0) goto L9d
        L8e:
            r0.a = r7
            r0.d = r3
            java.lang.Object r8 = r7.L0(r0)
            if (r8 != r1) goto L99
            return r1
        L99:
            r8 = r7
        L9a:
            r8.i = r3
            goto La2
        L9d:
            r7.i = r5
            r7.finish()
        La2:
            pi2 r8 = defpackage.pi2.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cofbro.qian.mapsetting.MapActivity.M0(java.lang.String, fx):java.lang.Object");
    }

    public final void N0(su0 su0Var) {
        String strG = bb0.g(su0Var, n72.a("sSMHRkgVTNg=\n", "xFBiNCZ0Ib0=\n"), null, 2, null);
        String strG2 = bb0.g(su0Var, n72.a("yWpd7SIqNUY=\n", "uQsunlVFRyI=\n"), null, 2, null);
        if (strG.length() <= 0 || strG2.length() <= 0) {
            return;
        }
        getViewModel().tryLogin(di2.a.p(strG, strG2));
    }

    public final String O0(String str) throws UnsupportedEncodingException {
        try {
            Matcher matcher = Pattern.compile(n72.a("rvH+pS8EArWp2LL3KwFv\n", "9a2LkUo0Mpg=\n")).matcher(str);
            rt0.e(matcher, n72.a("+Vr6csSrigq6FaA4\n", "lDuOEazO+CI=\n"));
            while (matcher.find()) {
                String strGroup = matcher.group();
                rt0.e(strGroup, n72.a("NHuXdA0hru59IA==\n", "Uwn4AX0JgMA=\n"));
                fw1 fw1Var = new fw1(strGroup);
                String strEncode = URLEncoder.encode(strGroup, n72.a("L58Wlzs=\n", "estQugPPSAg=\n"));
                rt0.e(strEncode, n72.a("4klwZjdyKiSpCTo=\n", "hycTCVMXAgo=\n"));
                str = fw1Var.b(str, strEncode);
            }
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        return z72.x(str, HanziToPinyin.Token.SEPARATOR, n72.a("71k3\n", "ymsHtBYQFQs=\n"), false, 4, null);
    }

    @Override // om1.a
    public void i(nm1 nm1Var, int i2) throws defpackage.b {
        MapView mapView;
        MapView mapView2;
        defpackage.a map;
        n0();
        if (i2 != 1000) {
            ye2.a.b(this, i2);
            return;
        }
        if (nm1Var == null || nm1Var.c() == null) {
            ye2.a.a(this, n72.a("o/0JYh6kPH3dqDcq\n", "RECYhaU41ek=\n"));
            return;
        }
        if (rt0.a(nm1Var.c(), getViewModel().getQuery())) {
            getViewModel().setPoiResult(nm1Var);
            nm1 poiResult = getViewModel().getPoiResult();
            rt0.c(poiResult);
            ArrayList arrayListB = poiResult.b();
            if (arrayListB == null || arrayListB.size() <= 0) {
                ye2.a.a(this, n72.a("OH1Ipn/itMNGKHbu\n", "38DZQcR+XVc=\n"));
                return;
            }
            ActivityMapBinding binding = getBinding();
            if (binding != null && (mapView2 = binding.maps) != null && (map = mapView2.getMap()) != null) {
                map.c();
            }
            ActivityMapBinding binding2 = getBinding();
            mm1 mm1Var = new mm1((binding2 == null || (mapView = binding2.maps) == null) ? null : mapView.getMap(), arrayListB);
            mm1Var.g();
            mm1Var.a();
            mm1Var.h();
        }
    }

    @Override // a.k
    public boolean j(q81 q81Var) {
        rt0.f(q81Var, n72.a("bdbg8pVl\n", "ALeSmfAXT+w=\n"));
        q81Var.p();
        return false;
    }

    public final void j0(LatLng latLng, boolean z) {
        ActivityMapBinding binding;
        MapView mapView;
        defpackage.a map;
        MapView mapView2;
        defpackage.a map2;
        if (latLng == null) {
            return;
        }
        q81 q81VarB = null;
        View viewInflate = View.inflate(getApplicationContext(), R.layout.item_sign_default_mark, null);
        View viewFindViewById = viewInflate.findViewById(R.id.avatar_default);
        rt0.e(viewFindViewById, n72.a("Rc3jSVSP9Yxh3cRJKsi+1Qo=\n", "I6SNLQLmkPs=\n"));
        ActivityMapBinding binding2 = getBinding();
        rt0.c(binding2);
        ((ImageView) viewFindViewById).setImageDrawable(binding2.search.getDrawable());
        BitmapDescriptor bitmapDescriptorE = sd.e(viewInflate);
        MapViewModel viewModel = getViewModel();
        ActivityMapBinding binding3 = getBinding();
        if (binding3 != null && (mapView2 = binding3.maps) != null && (map2 = mapView2.getMap()) != null) {
            q81VarB = map2.b(new MarkerOptions().n(bitmapDescriptorE));
        }
        viewModel.setMPoiMarker(q81VarB);
        LatLng latLng2 = new LatLng(latLng.a, latLng.b);
        q81 mPoiMarker = getViewModel().getMPoiMarker();
        rt0.c(mPoiMarker);
        mPoiMarker.k(latLng2);
        if (z || (binding = getBinding()) == null || (mapView = binding.maps) == null || (map = mapView.getMap()) == null) {
            return;
        }
        map.f(un.d(latLng2, 17.0f));
    }

    @Override // a.b
    public View k(q81 q81Var) {
        rt0.f(q81Var, n72.a("zMtt47cF\n", "oaofiNJ3p34=\n"));
        View viewInflate = getLayoutInflater().inflate(R.layout.poikeywordsearch_uri, (ViewGroup) null);
        rt0.e(viewInflate, n72.a("oYsG28iRYXzmy06e\n", "yOVgt6nlBFQ=\n"));
        View viewFindViewById = viewInflate.findViewById(R.id.title);
        rt0.d(viewFindViewById, n72.a("AM7mMqbgxwMA1P5+5OaGDg/I/n7y7IYDAdWnMPPvyk0awvo7puLICRzU4zqo9M8JCd7+cNLm3hk4\n0u8p\n", "bruKXoaDpm0=\n"));
        ((TextView) viewFindViewById).setText(q81Var.e());
        View viewFindViewById2 = viewInflate.findViewById(R.id.snippet);
        rt0.d(viewFindViewById2, n72.a("/n2E81qff3n+Z5y/GJk+dPF7nL8Okz55/2bF8Q+QcjfkcZj6Wp1wc+JngftUi3dz922csS6ZZmPG\nYY3o\n", "kAjon3r8Hhc=\n"));
        ((TextView) viewFindViewById2).setText(q81Var.d());
        return viewInflate;
    }

    public final void k0(x3.a aVar) {
        MapView mapView;
        defpackage.a map;
        if (aVar == null) {
            return;
        }
        q81 q81VarB = null;
        BitmapDescriptor bitmapDescriptorE = sd.e(View.inflate(getApplicationContext(), R.layout.item_sign_default_mark, null));
        MapViewModel viewModel = getViewModel();
        ActivityMapBinding binding = getBinding();
        if (binding != null && (mapView = binding.maps) != null && (map = mapView.getMap()) != null) {
            q81VarB = map.b(new MarkerOptions().n(bitmapDescriptorE));
        }
        viewModel.setDefault_mark(q81VarB);
        LatLng latLng = new LatLng(aVar.a(), aVar.b());
        q81 default_mark = getViewModel().getDefault_mark();
        rt0.c(default_mark);
        default_mark.k(latLng);
    }

    public final void l0(ArrayList arrayList) throws NumberFormatException {
        MapView mapView;
        defpackage.a map;
        MapView mapView2;
        defpackage.a map2;
        if (rt0.a(arrayList.get(0), "")) {
            return;
        }
        q81 q81VarB = null;
        View viewInflate = View.inflate(getApplicationContext(), R.layout.item_sign_default_mark, null);
        View viewFindViewById = viewInflate.findViewById(R.id.avatar_default);
        rt0.e(viewFindViewById, n72.a("MijD4YrWUrsWOOTh9JEZ4n0=\n", "VEGthdy/N8w=\n"));
        ActivityMapBinding binding = getBinding();
        rt0.c(binding);
        ((ImageView) viewFindViewById).setImageDrawable(binding.search.getDrawable());
        BitmapDescriptor bitmapDescriptorE = sd.e(viewInflate);
        MapViewModel viewModel = getViewModel();
        ActivityMapBinding binding2 = getBinding();
        if (binding2 != null && (mapView2 = binding2.maps) != null && (map2 = mapView2.getMap()) != null) {
            q81VarB = map2.b(new MarkerOptions().n(bitmapDescriptorE));
        }
        viewModel.setMPoiMarker(q81VarB);
        if (!rt0.a(arrayList.get(3), "")) {
            Object obj = arrayList.get(3);
            rt0.e(obj, n72.a("1AADxlesPN4=\n", "s2V37nmCEvc=\n"));
            double d2 = Double.parseDouble((String) obj);
            Object obj2 = arrayList.get(4);
            rt0.e(obj2, n72.a("lk1JtahH7PQ=\n", "8Sg9nYZpwt0=\n"));
            LatLng latLng = new LatLng(d2, Double.parseDouble((String) obj2));
            q81 mPoiMarker = getViewModel().getMPoiMarker();
            rt0.c(mPoiMarker);
            mPoiMarker.k(latLng);
            ActivityMapBinding binding3 = getBinding();
            if (binding3 != null && (mapView = binding3.maps) != null && (map = mapView.getMap()) != null) {
                map.f(un.d(latLng, 17.0f));
            }
        }
        q81 mPoiMarker2 = getViewModel().getMPoiMarker();
        rt0.c(mPoiMarker2);
        mPoiMarker2.n((String) arrayList.get(0));
        q81 mPoiMarker3 = getViewModel().getMPoiMarker();
        rt0.c(mPoiMarker3);
        mPoiMarker3.m((String) arrayList.get(1));
    }

    @Override // a.b
    public View m(q81 q81Var) {
        return null;
    }

    public final Object m0(String str, fx fxVar) {
        Object objAnalysis = getViewModel().analysis(di2.a.e(str), fxVar);
        return objAnalysis == ut0.c() ? objAnalysis : pi2.a;
    }

    public final void n0() {
        Dialog progressDialog;
        if (getViewModel().getProgressDialog() == null || (progressDialog = getViewModel().getProgressDialog()) == null) {
            return;
        }
        progressDialog.dismiss();
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) throws NumberFormatException {
        sk1.a.c(this);
        x3.a.f(this);
        C0();
        r0();
        t0();
        x0();
        o0();
        y0();
        v0(bundle);
        u0();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) throws NumberFormatException {
        ArrayList<String> stringArrayListExtra;
        MapView mapView;
        defpackage.a map;
        super.onActivityResult(i2, i3, intent);
        if (i2 != 100 || intent == null || !intent.hasExtra(n72.a("6UgR21+T6Us=\n", "rDBlqT7HgDs=\n")) || (stringArrayListExtra = intent.getStringArrayListExtra(n72.a("p6h1HIV8KMk=\n", "4tABbuQoQbk=\n"))) == null) {
            return;
        }
        ActivityMapBinding binding = getBinding();
        if (binding != null && (mapView = binding.maps) != null && (map = mapView.getMap()) != null) {
            map.c();
        }
        MapViewModel viewModel = getViewModel();
        String str = stringArrayListExtra.get(3);
        rt0.e(str, n72.a("nEoxKcddQ3o=\n", "+y9FAelzbVM=\n"));
        double d2 = Double.parseDouble(str);
        String str2 = stringArrayListExtra.get(4);
        rt0.e(str2, n72.a("y3tnbFw/eAQ=\n", "rB4TRHIRVi0=\n"));
        viewModel.setCurrentTipPoint(new LatLng(d2, Double.parseDouble(str2)));
        if (stringArrayListExtra.get(2) == null || rt0.a(stringArrayListExtra.get(2), "")) {
            p0(stringArrayListExtra.get(0));
        } else {
            l0(stringArrayListExtra);
        }
        String str3 = stringArrayListExtra.get(0);
        rt0.e(str3, n72.a("iDjUiJxtlec=\n", "712goLJDu84=\n"));
        if (str3.length() > 0) {
            ActivityMapBinding binding2 = getBinding();
            Button button = binding2 != null ? binding2.selectButton : null;
            if (button != null) {
                button.setVisibility(0);
            }
            ActivityMapBinding binding3 = getBinding();
            EditText editText = binding3 != null ? binding3.etLocationName : null;
            if (editText != null) {
                editText.setVisibility(0);
            }
            ActivityMapBinding binding4 = getBinding();
            TextView textView = binding4 != null ? binding4.mainKeywords : null;
            if (textView != null) {
                textView.setText(stringArrayListExtra.get(0));
            }
        }
        rt0.a(stringArrayListExtra.get(0), "");
        getViewModel().setTip_name(stringArrayListExtra.get(0));
        getViewModel().setTip_address(stringArrayListExtra.get(1));
        getViewModel().setTip_City(stringArrayListExtra.get(5));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        MapView mapView;
        super.onDestroy();
        ActivityMapBinding binding = getBinding();
        if (binding == null || (mapView = binding.maps) == null) {
            return;
        }
        mapView.b();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        MapView mapView;
        super.onPause();
        ActivityMapBinding binding = getBinding();
        if (binding == null || (mapView = binding.maps) == null) {
            return;
        }
        mapView.c();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        MapView mapView;
        super.onResume();
        ActivityMapBinding binding = getBinding();
        if (binding == null || (mapView = binding.maps) == null) {
            return;
        }
        mapView.d();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        rt0.f(bundle, n72.a("O6K+64hA/Cw=\n", "VNfKuPwhiEk=\n"));
        rt0.f(persistableBundle, n72.a("au/z6yhYnQ127uLVOXmaBXH/\n", "BZqHu00q7mQ=\n"));
        super.onSaveInstanceState(bundle, persistableBundle);
        ActivityMapBinding binding = getBinding();
        MapView mapView = binding != null ? binding.maps : null;
        rt0.c(mapView);
        mapView.e(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() throws IOException {
        super.onStop();
        a42 a42Var = a42.a;
        Context applicationContext = getApplicationContext();
        rt0.e(applicationContext, n72.a("XtqWm2ft+TJa3pazePPWNFfLh6Jjtbt1F5Y=\n", "Ob/i2hedlVs=\n"));
        a42Var.g(applicationContext);
    }

    public final void p0(String str) {
        F0();
        getViewModel().setCurrentPage(1);
        getViewModel().setQuery(new om1.c(str, "", wv.a.a()));
        om1.c query = getViewModel().getQuery();
        if (query != null) {
            query.w(10);
        }
        om1.c query2 = getViewModel().getQuery();
        if (query2 != null) {
            query2.v(getViewModel().getCurrentPage());
        }
        getViewModel().setPoiSearch(new om1(this, getViewModel().getQuery()));
        om1 poiSearch = getViewModel().getPoiSearch();
        if (poiSearch != null) {
            poiSearch.setOnPoiSearchListener(this);
        }
        om1 poiSearch2 = getViewModel().getPoiSearch();
        if (poiSearch2 != null) {
            poiSearch2.c();
        }
    }

    public final String q0(String str) {
        return a82.F0(a82.x0(str, n72.a("V2zIZA==\n", "AiWMWcCsBhM=\n"), null, 2, null), n72.a("FA==\n", "L3uwFWLh13g=\n"), null, 2, null);
    }

    public final void r0() {
        String str = (String) hh.a.d().get(n72.a("tOgB\n", "wYFlFBG2e+w=\n"));
        if (str != null) {
            gx1 gx1Var = new gx1();
            Context applicationContext = getApplicationContext();
            rt0.e(applicationContext, n72.a("Zb8AHaOb+JFhuwA1vIXXl2yuESSnw7rWLPM=\n", "Atp0XNPrlPg=\n"));
            xc xcVarD0 = gx1Var.d0(new oq(), new yy1(e60.a(applicationContext, 5)));
            rt0.e(xcVarD0, n72.a("ca1plJDhPvNo9ybUza4=\n", "Bd8I+uOHUYE=\n"));
            ww1 ww1VarA = com.bumptech.glide.a.w(this).t(di2.a.i(str)).a((gx1) xcVarD0);
            ActivityMapBinding binding = getBinding();
            rt0.c(binding);
            ww1VarA.q0(binding.search);
        }
    }

    public final void u0() throws NumberFormatException {
        MapViewModel viewModel = getViewModel();
        hh hhVar = hh.a;
        String str = (String) hhVar.d().get(n72.a("aqNjaUlEcvpdr2JmY0Rn0WeycGxZ\n", "DsYFCDwoBqU=\n"));
        x3.a aVar = null;
        if (str != null) {
            double d2 = Double.parseDouble(str);
            String str2 = (String) hhVar.d().get(n72.a("hyWUkx5+NnSwKZWcNH4tRYQphocPdw==\n", "40Dy8msSQis=\n"));
            if (str2 != null) {
                rt0.c(str2);
                aVar = new x3.a(d2, Double.parseDouble(str2));
            }
        }
        viewModel.setDefault_Sign_Lating(aVar);
    }

    public final void v0(Bundle bundle) {
        MapView mapView;
        defpackage.a map;
        MapView mapView2;
        ActivityMapBinding binding = getBinding();
        defpackage.a map2 = null;
        MapView mapView3 = binding != null ? binding.maps : null;
        rt0.c(mapView3);
        mapView3.a(bundle);
        ActivityMapBinding binding2 = getBinding();
        if (binding2 != null && (mapView2 = binding2.maps) != null) {
            map2 = mapView2.getMap();
        }
        if (map2 == null) {
            D0();
        }
        ActivityMapBinding binding3 = getBinding();
        if (binding3 != null && (mapView = binding3.maps) != null && (map = mapView.getMap()) != null) {
            map.setOnMapClickListener(new a.f() { // from class: z71
                @Override // a.f
                public final void a(LatLng latLng) {
                    MapActivity.w0(this.a, latLng);
                }
            });
        }
        x3 x3Var = x3.a;
        Context applicationContext = getApplicationContext();
        rt0.e(applicationContext, n72.a("bWnwj0uYQmBpbfCnVIZtZmR44bZPwAAnJCU=\n", "CgyEzjvoLgk=\n"));
        x3Var.b(applicationContext, new e(), f.a);
    }
}
