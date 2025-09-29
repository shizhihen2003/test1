package com.cofbro.qian.scan;

import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import cn.leancloud.utils.NotificationCompat;
import com.cofbro.qian.R;
import com.cofbro.qian.scan.ScanActivity;
import com.king.wechat.qrcode.scanning.WeChatCameraScanActivity;
import com.luck.picture.lib.entity.LocalMedia;
import defpackage.e60;
import defpackage.eg;
import defpackage.eo2;
import defpackage.ey;
import defpackage.f12;
import defpackage.fa2;
import defpackage.fx;
import defpackage.gj2;
import defpackage.ik2;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.qh1;
import defpackage.qj0;
import defpackage.rt0;
import defpackage.sk1;
import defpackage.sz1;
import defpackage.tl1;
import defpackage.u01;
import defpackage.ut0;
import defpackage.vt;
import defpackage.w50;
import defpackage.wg1;
import defpackage.x3;
import defpackage.z3;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class ScanActivity extends WeChatCameraScanActivity {
    public String e = "";
    public View f;
    public View g;

    public static final class a extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* renamed from: com.cofbro.qian.scan.ScanActivity$a$a, reason: collision with other inner class name */
        public static final class C0072a extends u01 implements Function2 {
            public final /* synthetic */ ScanActivity a;

            /* renamed from: com.cofbro.qian.scan.ScanActivity$a$a$a, reason: collision with other inner class name */
            public static final class C0073a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ ScanActivity b;
                public final /* synthetic */ String c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0073a(ScanActivity scanActivity, String str, fx fxVar) {
                    super(2, fxVar);
                    this.b = scanActivity;
                    this.c = str;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0073a(this.b, this.c, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0073a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("THsJmDadetYIaACHY4Rw0Q94AJJ5m3DWCHMLgnmCcNEPbQyAfsl2mV11EIB/h3A=\n", "Lxpl9BbpFfY=\n"));
                    }
                    oy1.b(obj);
                    this.b.k0(this.c);
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0072a(ScanActivity scanActivity) {
                super(2);
                this.a = scanActivity;
            }

            public final void a(boolean z, String str) {
                rt0.f(str, n72.a("tM/+gKUzPe0=\n", "0qaS5dVSSYU=\n"));
                if (z) {
                    this.a.e = str;
                    List listA = eo2.a(BitmapFactory.decodeFile(this.a.e));
                    rt0.e(listA, n72.a("hpsZ82Fyo2KGugj1bWKHJMzQQ78=\n", "4v5tlgIG4gw=\n"));
                    String str2 = (String) vt.D(listA, 0);
                    if (str2 == null) {
                        str2 = "";
                    }
                    eg.b(LifecycleOwnerKt.getLifecycleScope(this.a), q40.c(), null, new C0073a(this.a, str2, null), 2, null);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a(((Boolean) obj).booleanValue(), (String) obj2);
                return pi2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return ScanActivity.this.new a(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("q8pz/6Rkjjbv2Xrg8X2EMejJevXrYoQ278Jx5et7hDHo3Hbn7DCCebrEauftfoQ=\n", "yKsfk4QQ4RY=\n"));
            }
            oy1.b(obj);
            w50 w50Var = w50.a;
            ScanActivity scanActivity = ScanActivity.this;
            w50Var.f(scanActivity, this.c, new C0072a(scanActivity));
            return pi2.a;
        }
    }

    public static final class b implements qh1 {
        public b() {
        }

        @Override // defpackage.qh1
        public void a() {
        }

        @Override // defpackage.qh1
        public void b(ArrayList arrayList) {
            LocalMedia localMedia;
            if (arrayList == null || (localMedia = (LocalMedia) arrayList.get(0)) == null) {
                return;
            }
            ScanActivity scanActivity = ScanActivity.this;
            String strV = localMedia.v();
            rt0.e(strV, n72.a("hpABA7xa8/LP21t6\n", "4fV1U90um9o=\n"));
            scanActivity.f0(strV);
        }
    }

    private final void g0() {
        View view = this.g;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: a02
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ScanActivity.h0(this.a, view2);
                }
            });
        }
        View view2 = this.f;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: b02
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ScanActivity.i0(this.a, view3);
                }
            });
        }
    }

    public static final void h0(ScanActivity scanActivity, View view) {
        rt0.f(scanActivity, n72.a("Xyl6vTQd\n", "K0ETzhAtVWQ=\n"));
        scanActivity.l0();
    }

    public static final void i0(ScanActivity scanActivity, View view) {
        rt0.f(scanActivity, n72.a("khSuhZVJ\n", "5nzH9rF5jY4=\n"));
        scanActivity.finish();
    }

    private final void j0() {
        int iA = ik2.a(this) + e60.a(this, 6);
        View view = this.g;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = iA;
        }
        View view2 = this.g;
        if (view2 == null) {
            return;
        }
        view2.setLayoutParams(marginLayoutParams);
    }

    public static final void m0(Context context, String str, String str2, wg1 wg1Var) {
        if (wg1Var != null) {
            wg1Var.a(str, sz1.a(context, str, str2));
        }
    }

    private final void n0() {
        Object systemService = getSystemService(n72.a("X7Ecd/Msw24=\n", "Kdh+BZJYrBw=\n"));
        rt0.d(systemService, n72.a("BEFB0X7VG+0EW1mdPNNa4AtHWZ0q2VrtBVoA0yvaFqMeTV3YftcU5xhbRNlw2QmtPF1Pzz/CFfE=\n", "ajQtvV62eoM=\n"));
        ((Vibrator) systemService).vibrate(200L);
    }

    @Override // com.king.wechat.qrcode.scanning.WeChatCameraScanActivity, com.king.camera.scan.BaseCameraScanActivity
    public int L() {
        return R.layout.activity_scan;
    }

    @Override // com.king.wechat.qrcode.scanning.WeChatCameraScanActivity, com.king.camera.scan.BaseCameraScanActivity
    public void O() {
        super.O();
        getWindow().setFlags(NotificationCompat.FLAG_GROUP_SUMMARY, NotificationCompat.FLAG_GROUP_SUMMARY);
        sk1.a.c(this);
        x3.a.f(this);
        this.f = findViewById(R.id.iv_scan_back);
        this.g = findViewById(R.id.iv_to_photo);
        j0();
        g0();
    }

    public final void e0(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public final void f0(String str) {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new a(str, null), 2, null);
    }

    public final void k0(String str) {
        Intent intent = new Intent();
        intent.putExtra(n72.a("ziO8RYs8\n", "vEbPMOdI2gI=\n"), str);
        setResult(-1, intent);
        e0(this.e);
        finish();
    }

    @Override // com.king.camera.scan.b.a
    public void l(z3 z3Var) {
        rt0.f(z3Var, n72.a("hh+HUWib\n", "9Hr0JATv/oI=\n"));
        n0();
        Object objA = z3Var.a();
        rt0.e(objA, n72.a("bb5vmESffzd+8zXkD8U=\n", "CtsbyiHsCls=\n"));
        k0((String) vt.D((List) objA, 0));
    }

    public final void l0() {
        tl1.b(this).e(f12.c()).e(new gj2() { // from class: c02
            @Override // defpackage.gj2
            public final void a(Context context, String str, String str2, wg1 wg1Var) {
                ScanActivity.m0(context, str, str2, wg1Var);
            }
        }).b(qj0.a.a()).c(1).forResult(new b());
    }
}
