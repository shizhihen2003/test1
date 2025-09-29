package com.cofbro.qian.photo;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.hymvvmutils.base.BaseResponse;
import com.cofbro.qian.databinding.ActivityPhotoSignBinding;
import com.cofbro.qian.photo.PhotoSignActivity;
import com.luck.picture.lib.entity.LocalMedia;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.a42;
import defpackage.a71;
import defpackage.a82;
import defpackage.bb0;
import defpackage.cg;
import defpackage.da;
import defpackage.di2;
import defpackage.dw1;
import defpackage.e60;
import defpackage.eg;
import defpackage.ey;
import defpackage.f12;
import defpackage.fa2;
import defpackage.fx;
import defpackage.gj2;
import defpackage.hh;
import defpackage.ii0;
import defpackage.ik2;
import defpackage.ji0;
import defpackage.ju0;
import defpackage.ki0;
import defpackage.ku0;
import defpackage.n72;
import defpackage.of;
import defpackage.oh1;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.qe2;
import defpackage.qh1;
import defpackage.qj0;
import defpackage.rt0;
import defpackage.su0;
import defpackage.sz1;
import defpackage.tl1;
import defpackage.u01;
import defpackage.ut0;
import defpackage.vt;
import defpackage.w50;
import defpackage.wg1;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class PhotoSignActivity extends BaseActivity<PhotoSignViewModel, ActivityPhotoSignBinding> {
    public int b;
    public int c;
    public da d;
    public Dialog e;
    public File f;
    public String a = "";
    public String g = "";
    public String i = "";
    public String j = "";
    public String m = "";
    public String n = "";

    public static final class a extends u01 implements Function1 {
        public a() {
            super(1);
        }

        public final void a(boolean z) {
            LottieAnimationView lottieAnimationView;
            if (z) {
                ActivityPhotoSignBinding activityPhotoSignBindingQ = PhotoSignActivity.Q(PhotoSignActivity.this);
                lottieAnimationView = activityPhotoSignBindingQ != null ? activityPhotoSignBindingQ.lottieView : null;
                if (lottieAnimationView == null) {
                    return;
                }
                lottieAnimationView.setVisibility(0);
                return;
            }
            ActivityPhotoSignBinding activityPhotoSignBindingQ2 = PhotoSignActivity.Q(PhotoSignActivity.this);
            lottieAnimationView = activityPhotoSignBindingQ2 != null ? activityPhotoSignBindingQ2.lottieView : null;
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setVisibility(8);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) obj).booleanValue());
            return pi2.a;
        }
    }

    public static final class b extends u01 implements Function1 {
        public b() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            ResponseBody responseBodyBody;
            Response response = (Response) baseResponse.getData();
            String strString = (response == null || (responseBodyBody = response.body()) == null) ? null : responseBodyBody.string();
            PhotoSignActivity photoSignActivity = PhotoSignActivity.this;
            su0 su0VarL = ju0.l(strString);
            rt0.e(su0VarL, n72.a("IvaomVRs5wQ39K7CHw2rRw==\n", "Upfa6jEjhW4=\n"));
            photoSignActivity.m = bb0.g(su0VarL, n72.a("Gp5K8Y5I\n", "ReolmusmdAs=\n"), null, 2, null);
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
            public final /* synthetic */ PhotoSignActivity c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, PhotoSignActivity photoSignActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = photoSignActivity;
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
                    throw new IllegalStateException(n72.a("UzAKuhPFAlQXIwOlRtwIUxAzA7BcwwhUFzgIoFzaCFMQJg+iW5EOG0I+E6Ja3wg=\n", "MFFm1jOxbXQ=\n"));
                }
                oy1.b(obj);
                Response response = (Response) this.b.getData();
                su0 su0VarL = ju0.l((response == null || (responseBodyBody = response.body()) == null) ? null : responseBodyBody.string());
                PhotoSignActivity photoSignActivity = this.c;
                rt0.c(su0VarL);
                photoSignActivity.n = bb0.g(su0VarL, n72.a("cRXiNMVUCpA=\n", "HneIUaYgQ/Q=\n"), null, 2, null);
                this.c.G0();
                return pi2.a;
            }
        }

        public c() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(PhotoSignActivity.this), q40.b(), null, new a(baseResponse, PhotoSignActivity.this, null), 2, null);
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
            public final /* synthetic */ PhotoSignActivity c;

            /* renamed from: com.cofbro.qian.photo.PhotoSignActivity$d$a$a, reason: collision with other inner class name */
            public static final class C0068a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ PhotoSignActivity b;
                public final /* synthetic */ String c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0068a(PhotoSignActivity photoSignActivity, String str, fx fxVar) {
                    super(2, fxVar);
                    this.b = photoSignActivity;
                    this.c = str;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0068a(this.b, this.c, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0068a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("c8UuwIlJQ/831iff3FBJ+DDGJ8rGT0n/N80s2sZWSfgw0yvYwR1PsGLLN9jAU0k=\n", "EKRCrKk9LN8=\n"));
                    }
                    oy1.b(obj);
                    this.b.n0();
                    this.b.H0(this.c);
                    ik2.c(this.c);
                    File file = this.b.f;
                    if (file != null) {
                        of.a(file.delete());
                    }
                    this.b.finish();
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, PhotoSignActivity photoSignActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = photoSignActivity;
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
                    a71 a71VarC = q40.c();
                    C0068a c0068a = new C0068a(this.c, strString, null);
                    this.a = 1;
                    if (cg.e(a71VarC, c0068a, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("myLo/2/uCAvfMeHgOvcCDNgh4fUg6AIL3yrq5SDxAgzYNO3nJ7oERIos8ecm9AI=\n", "+EOEk0+aZys=\n"));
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
            eg.b(LifecycleOwnerKt.getLifecycleScope(PhotoSignActivity.this), q40.b(), null, new a(baseResponse, PhotoSignActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class e extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ PhotoSignActivity c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, PhotoSignActivity photoSignActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = photoSignActivity;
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
                    if (strString == null || (strX0 = a82.x0(strString, n72.a("0Dfh8PIpX6I=\n", "s1iFlc8OdIU=\n"), null, 2, null)) == null || (strF0 = a82.F0(strX0, n72.a("WA==\n", "f+OYtoKqDKI=\n"), null, 2, null)) == null) {
                        strF0 = "";
                    }
                    PhotoSignViewModel photoSignViewModelY = PhotoSignActivity.Y(this.c);
                    String strD = di2.a.d(strF0);
                    this.a = 1;
                    if (PhotoSignViewModel.analysis2$default(photoSignViewModelY, strD, null, this, 2, null) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("Scksn/4Pyq4N2iWAqxbAqQrKJZWxCcCuDcEuhbEQwKkK3ymHtlvG4VjHNYe3FcA=\n", "KqhA8957pY4=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        public e() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(PhotoSignActivity.this), q40.b(), null, new a(baseResponse, PhotoSignActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class f extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ PhotoSignActivity c;

            /* renamed from: com.cofbro.qian.photo.PhotoSignActivity$f$a$a, reason: collision with other inner class name */
            public static final class C0069a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ PhotoSignActivity b;
                public final /* synthetic */ List c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0069a(PhotoSignActivity photoSignActivity, List list, fx fxVar) {
                    super(2, fxVar);
                    this.b = photoSignActivity;
                    this.c = list;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0069a(this.b, this.c, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0069a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("5hthxn0g7UCiCGjZKDnnR6UYaMwyJudAohNj3DI/50elDWTeNXThD/cVeN40Ouc=\n", "hXoNql1UgmA=\n"));
                    }
                    oy1.b(obj);
                    this.b.m0();
                    da daVar = this.b.d;
                    if (daVar != null) {
                        daVar.c(this.c);
                    }
                    ActivityPhotoSignBinding activityPhotoSignBindingQ = PhotoSignActivity.Q(this.b);
                    TextView textView = activityPhotoSignBindingQ != null ? activityPhotoSignBindingQ.tvWorkTitle : null;
                    if (textView != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.b.b);
                        sb.append('/');
                        sb.append(this.b.c + this.b.b);
                        textView.setText(sb.toString());
                    }
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, PhotoSignActivity photoSignActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = photoSignActivity;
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
                    List listK0 = this.c.k0(strString != null ? bb0.i(strString) : null);
                    a71 a71VarC = q40.c();
                    C0069a c0069a = new C0069a(this.c, listK0, null);
                    this.a = 1;
                    if (cg.e(a71VarC, c0069a, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("B6U+h+/1Si5DtjeYuuxAKUSmN42g80AuQ608naDqQClEszufp6FGYRarJ5+m70A=\n", "ZMRS68+BJQ4=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        public f() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(PhotoSignActivity.this), q40.b(), null, new a(baseResponse, PhotoSignActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class g extends u01 implements Function1 {
        public g() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("ZDU=\n", "DUEnL4aFt3Y=\n"));
            PhotoSignActivity.this.F0(str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class h extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return PhotoSignActivity.this.new h(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((h) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                PhotoSignViewModel photoSignViewModelY = PhotoSignActivity.Y(PhotoSignActivity.this);
                String strF = di2.a.f(PhotoSignActivity.this.g, PhotoSignActivity.this.i);
                String str = this.c;
                this.a = 1;
                if (photoSignViewModelY.getAttendanceList(strF, str, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("t34/+llITSHzbTblDFFHJvR9NvAWTkch83Y94BZXRyb0aDriERxBbqZwJuIQUkc=\n", "1B9Tlnk8IgE=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class i extends fa2 implements Function2 {
        public int a;

        public i(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return PhotoSignActivity.this.new i(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((i) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                PhotoSignViewModel photoSignViewModelY = PhotoSignActivity.Y(PhotoSignActivity.this);
                String strZ = di2.a.z();
                this.a = 1;
                if (photoSignViewModelY.requestToken(strZ, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException(n72.a("uIQNND6STa/8lwQra4tHqPuHBD5xlEev/IwPLnGNR6j7kggsdsZB4KmKFCx3iEc=\n", "2+VhWB7mIo8=\n"));
                    }
                    oy1.b(obj);
                    return pi2.a;
                }
                oy1.b(obj);
            }
            PhotoSignActivity photoSignActivity = PhotoSignActivity.this;
            String str = photoSignActivity.g;
            this.a = 2;
            if (photoSignActivity.j0(str, this) == objC) {
                return objC;
            }
            return pi2.a;
        }
    }

    public static final class j implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public j(Function1 function1) {
            rt0.f(function1, n72.a("W0t5fgFGywI=\n", "PT4XHXUvpGw=\n"));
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

    public static final class k implements qh1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ PhotoSignActivity b;
            public final /* synthetic */ LocalMedia c;

            /* renamed from: com.cofbro.qian.photo.PhotoSignActivity$k$a$a, reason: collision with other inner class name */
            public static final class C0070a extends u01 implements Function2 {
                public final /* synthetic */ PhotoSignActivity a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0070a(PhotoSignActivity photoSignActivity) {
                    super(2);
                    this.a = photoSignActivity;
                }

                public final void a(boolean z, String str) {
                    rt0.f(str, n72.a("8HQ22sP7fJs=\n", "lh1av7OaCPM=\n"));
                    if (z) {
                        this.a.E0();
                        this.a.f = new File(str);
                        File file = this.a.f;
                        if (file != null) {
                            PhotoSignActivity photoSignActivity = this.a;
                            PhotoSignActivity.Y(photoSignActivity).uploadImage(di2.a.y(photoSignActivity.m), file);
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a(((Boolean) obj).booleanValue(), (String) obj2);
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PhotoSignActivity photoSignActivity, LocalMedia localMedia, fx fxVar) {
                super(2, fxVar);
                this.b = photoSignActivity;
                this.c = localMedia;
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
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("reBmSa2d7bnp829W+ITnvu7jb0Pim+e56ehkU+KC577u9mNR5cnh9rzuf1Hkh+c=\n", "zoEKJY3pgpk=\n"));
                }
                oy1.b(obj);
                w50 w50Var = w50.a;
                PhotoSignActivity photoSignActivity = this.b;
                String strV = this.c.v();
                rt0.e(strV, n72.a("4rf4sw+D3Aqr/KLK\n", "hdKM4273tCI=\n"));
                w50Var.f(photoSignActivity, strV, new C0070a(this.b));
                return pi2.a;
            }
        }

        public k() {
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
            PhotoSignActivity photoSignActivity = PhotoSignActivity.this;
            eg.b(LifecycleOwnerKt.getLifecycleScope(photoSignActivity), q40.b(), null, new a(photoSignActivity, localMedia, null), 2, null);
        }
    }

    public static final class l extends fa2 implements Function2 {
        public int a;

        public l(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return PhotoSignActivity.this.new l(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((l) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("KoWNY6u+GUVuloR8/qcTQmmGhGnkuBNFbo2PeeShE0Jpk4h74+oVCjuLlHvipBM=\n", "SeThD4vKdmU=\n"));
            }
            oy1.b(obj);
            PhotoSignActivity.this.e = new ii0(PhotoSignActivity.this);
            Dialog dialog = PhotoSignActivity.this.e;
            if (dialog != null) {
                dialog.setCancelable(false);
            }
            Dialog dialog2 = PhotoSignActivity.this.e;
            if (dialog2 != null) {
                dialog2.show();
            }
            return pi2.a;
        }
    }

    public static final class m extends u01 implements Function1 {
        public final /* synthetic */ qe2 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(qe2 qe2Var) {
            super(1);
            this.a = qe2Var;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("heM=\n", "7JdWv5qIg7I=\n"));
            this.a.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class n extends u01 implements Function1 {
        public final /* synthetic */ qe2 a;
        public final /* synthetic */ PhotoSignActivity b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(qe2 qe2Var, PhotoSignActivity photoSignActivity, String str) {
            super(1);
            this.a = qe2Var;
            this.b = photoSignActivity;
            this.c = str;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("BAo=\n", "bX7jcq5ivq8=\n"));
            this.a.dismiss();
            this.b.I0(di2.a.h(this.c));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class o extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return PhotoSignActivity.this.new o(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((o) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("n/vHe2VeIajb6M5kMEcrr9z4znEqWCuo2/PFYSpBK6/c7cJjLQot54713mMsRCs=\n", "/JqrF0UqTog=\n"));
            }
            oy1.b(obj);
            PhotoSignActivity.Y(PhotoSignActivity.this).uploadImage(di2.a.y(PhotoSignActivity.this.m), PhotoSignActivity.Y(PhotoSignActivity.this).getImageFile(PhotoSignActivity.this, this.c));
            return pi2.a;
        }
    }

    public static final void D0(Context context, String str, String str2, wg1 wg1Var) {
        if (wg1Var != null) {
            wg1Var.a(str, sz1.a(context, str, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.c(), null, new l(null), 2, null);
    }

    public static final /* synthetic */ ActivityPhotoSignBinding Q(PhotoSignActivity photoSignActivity) {
        return photoSignActivity.getBinding();
    }

    public static final /* synthetic */ PhotoSignViewModel Y(PhotoSignActivity photoSignActivity) {
        return photoSignActivity.getViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object j0(String str, fx fxVar) {
        Object objAnalysis = getViewModel().analysis(di2.a.e(str), fxVar);
        return objAnalysis == ut0.c() ? objAnalysis : pi2.a;
    }

    private final void l0() {
        B0();
        A0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0() {
        SmartRefreshLayout smartRefreshLayout;
        ActivityPhotoSignBinding binding = getBinding();
        if (binding == null || (smartRefreshLayout = binding.refreshLayout) == null) {
            return;
        }
        smartRefreshLayout.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0() {
        Dialog dialog = this.e;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.e = null;
    }

    private final void o0() {
        String stringExtra = getIntent().getStringExtra(n72.a("nCci\n", "/U5GipNi7m4=\n"));
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.g = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(n72.a("0RfDV4jadQ==\n", "snuiJPuTEY4=\n"));
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.i = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra(n72.a("JtasOqYZ/00o3A==\n", "RbnZSNV8sSw=\n"));
        this.j = stringExtra3 != null ? stringExtra3 : "";
    }

    private final void p0() {
        ImageView imageView;
        ImageView imageView2;
        ActivityPhotoSignBinding binding = getBinding();
        if (binding != null && (imageView2 = binding.ivPhotoGallery) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: yk1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhotoSignActivity.q0(this.a, view);
                }
            });
        }
        ActivityPhotoSignBinding binding2 = getBinding();
        if (binding2 == null || (imageView = binding2.ivBack) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: zk1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoSignActivity.r0(this.a, view);
            }
        });
    }

    public static final void q0(PhotoSignActivity photoSignActivity, View view) {
        rt0.f(photoSignActivity, n72.a("FkiF74+S\n", "YiDsnKuinFs=\n"));
        photoSignActivity.C0();
    }

    public static final void r0(PhotoSignActivity photoSignActivity, View view) {
        rt0.f(photoSignActivity, n72.a("F2tZ/Ut+\n", "YwMwjm9Omgc=\n"));
        photoSignActivity.finish();
    }

    private final void t0() {
        getViewModel().getTokenLiveData().observe(this, new j(new b()));
        getViewModel().getUploadImageLiveData().observe(this, new j(new c()));
        getViewModel().getSignLiveData().observe(this, new j(new d()));
        getViewModel().getAnalysisLiveData().observe(this, new j(new e()));
        getViewModel().getAttendanceLiveData().observe(this, new j(new f()));
    }

    private final void u0() {
        RecyclerView recyclerView;
        da daVar = new da();
        daVar.g(new g());
        this.d = daVar;
        ActivityPhotoSignBinding binding = getBinding();
        if (binding == null || (recyclerView = binding.rvAttendance) == null) {
            return;
        }
        recyclerView.setAdapter(this.d);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
    }

    private final void v0() {
        final SmartRefreshLayout smartRefreshLayout;
        ActivityPhotoSignBinding binding = getBinding();
        if (binding == null || (smartRefreshLayout = binding.refreshLayout) == null) {
            return;
        }
        smartRefreshLayout.A(new oh1() { // from class: xk1
            @Override // defpackage.oh1
            public final void a(dw1 dw1Var) {
                PhotoSignActivity.w0(smartRefreshLayout, this, dw1Var);
            }
        });
    }

    public static final void w0(SmartRefreshLayout smartRefreshLayout, PhotoSignActivity photoSignActivity, dw1 dw1Var) {
        rt0.f(smartRefreshLayout, n72.a("ZHIYxVwuSQ4wagk=\n", "QAZwrC9xKH4=\n"));
        rt0.f(photoSignActivity, n72.a("aHnaH6z7\n", "HBGzbIjLZxw=\n"));
        rt0.f(dw1Var, n72.a("bi0=\n", "B1kdTSeNMNI=\n"));
        smartRefreshLayout.j();
        photoSignActivity.A0();
    }

    private final void x0() {
        ConstraintLayout constraintLayout;
        ActivityPhotoSignBinding binding = getBinding();
        if (binding == null || (constraintLayout = binding.appToolBar) == null) {
            return;
        }
        int iA = ik2.a(this) + e60.a(this, 45);
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        layoutParams.height = iA;
        constraintLayout.setLayoutParams(layoutParams);
    }

    private final void y0() {
        x0();
        u0();
        v0();
        s0();
    }

    private final void z0(String str, boolean z) throws IOException {
        String str2;
        String str3;
        if (z) {
            str2 = "t4sU/lj/\n";
            str3 = "UQOEG9JgZ0I=\n";
        } else {
            str2 = "tH1DoWWn\n";
            str3 = "UdnySdECokA=\n";
        }
        a42.a.f(this, str, this.j, n72.a(str2, str3));
    }

    public final void A0() {
        String str = (String) hh.a.d().get(n72.a("zF/s88J+8A==\n", "rzCDmKsbgzw=\n"));
        if (str == null) {
            str = "";
        }
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new h(str, null), 2, null);
    }

    public final void B0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new i(null), 2, null);
    }

    public final void C0() {
        tl1.b(this).e(f12.c()).e(new gj2() { // from class: al1
            @Override // defpackage.gj2
            public final void a(Context context, String str, String str2, wg1 wg1Var) {
                PhotoSignActivity.D0(context, str, str2, wg1Var);
            }
        }).b(qj0.a.a()).c(1).forResult(new k());
    }

    public final void F0(String str) {
        qe2 qe2Var = new qe2(this);
        qe2Var.show();
        qe2Var.i(n72.a("b1dDPU5x9Jc3EXlwlIr3sAwTdmYHYpfPGGECZH8=\n", "iPbt2ODrECo=\n"));
        qe2Var.f(n72.a("GnSY2DyvSWFzOoq8d7sqFUFP0ogY7xBRibTRqhbuN08aXLHUKrFEdlcwgYF6tDcZXFnTqyzsJXYa\neIjVGrtDTXw=\n", "/dU2MJILrPE=\n"));
        qe2Var.g(new m(qe2Var));
        qe2Var.h(new n(qe2Var, this, str));
        qe2Var.setCancelable(false);
    }

    public final void G0() {
        String str = (String) hh.a.d().get(n72.a("ADgg\n", "dVFEQl4NI8Q=\n"));
        if (str == null) {
            str = "";
        }
        getViewModel().sign(di2.a.x(this.g, str, this.n));
    }

    public final void H0(String str) throws IOException {
        String str2 = (String) hh.a.d().get(n72.a("mOAI\n", "7Yls5rZNF+k=\n"));
        if (str2 == null) {
            str2 = "";
        }
        z0(str2, a82.G(str, n72.a("iU9RpxG6\n", "b8fBQpslPJE=\n"), false, 2, null) || a82.G(str, n72.a("AI2Taxqq5Q==\n", "c/jwCH/Zlks=\n"), false, 2, null));
    }

    public final void I0(String str) {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new o(str, null), 2, null);
    }

    public final List k0(su0 su0Var) {
        ArrayList arrayList = new ArrayList();
        su0 su0VarB = su0Var != null ? su0Var.B(n72.a("STR8pw==\n", "LVUIxt5fT7w=\n")) : null;
        if (su0VarB != null) {
            this.b = bb0.c(su0VarB, n72.a("/EDWLgmU\n", "hSmnR2j6Iyc=\n"));
            this.c = bb0.c(su0VarB, n72.a("Gv0rcFSeuA==\n", "bZhCAT3/1gA=\n"));
            ku0 ku0VarA = su0VarB.A(n72.a("JohsRniIFxwslQ==\n", "X+EdLxnmW3U=\n"));
            rt0.e(ku0VarA, n72.a("jKXJDmVfyjKZstw9Hj6qXcI=\n", "68C9RDYQhHM=\n"));
            Object objD = vt.D(ku0VarA, 0);
            su0 su0Var2 = objD instanceof su0 ? (su0) objD : null;
            if (su0Var2 == null) {
                su0Var2 = new su0();
            }
            String strG = bb0.g(su0Var2, n72.a("7hk=\n", "h306p56+YhU=\n"), null, 2, null);
            if (!rt0.a(strG, this.a)) {
                ku0 ku0VarA2 = su0VarB.A(n72.a("leW/C10XsF2f+A==\n", "7IzOYjx5/DQ=\n"));
                rt0.e(ku0VarA2, n72.a("vH+11Ypr+ySpaKDm8QqbS/I=\n", "2xrBn9kktWU=\n"));
                for (Object obj : ku0VarA2) {
                    su0 su0Var3 = new su0();
                    su0 su0Var4 = obj instanceof su0 ? (su0) obj : null;
                    if (su0Var4 == null) {
                        su0Var4 = new su0();
                    }
                    String strG2 = bb0.g(su0Var4, n72.a("jWHzfg==\n", "4wCeG4eiux4=\n"), null, 2, null);
                    String strG3 = bb0.g(su0Var4, n72.a("Cyn8dfPlyy8VOQ==\n", "eFyeGJqRv0Y=\n"), null, 2, null);
                    String strG4 = bb0.g(su0Var4, n72.a("6fH2\n", "nJiSh4NrEMs=\n"), null, 2, null);
                    String strG5 = bb0.g(su0Var4, n72.a("8e3IohE=\n", "hYS8znR63VQ=\n"), null, 2, null);
                    di2 di2Var = di2.a;
                    String strI = di2Var.i(strG4);
                    String strG6 = di2Var.g(strG5);
                    su0Var3.put(n72.a("ZIisAQ==\n", "CunBZGg0TEg=\n"), strG2);
                    su0Var3.put(n72.a("a/3aOxua/9l17Q==\n", "GIi4VnLui7A=\n"), strG3);
                    su0Var3.put(n72.a("zhT67JW/JIjD\n", "r2KbmPTNcfo=\n"), strI);
                    su0Var3.put(n72.a("yDK9rI/hSfvaF6Ov\n", "vULRw+6FAJY=\n"), strG6);
                    su0Var3.put(n72.a("GePP0Yk=\n", "bYq7veymaXk=\n"), strG5);
                    arrayList.add(su0Var3);
                }
                this.a = strG;
            }
        }
        return arrayList;
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        o0();
        y0();
        p0();
        t0();
        l0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() throws IOException {
        a42.a.g(this);
        super.onStop();
    }

    public final void s0() {
        da daVar = this.d;
        if (daVar != null) {
            daVar.d(new a());
        }
    }
}
