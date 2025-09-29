package com.cofbro.plugin.rnmodule;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import defpackage.cg;
import defpackage.dg;
import defpackage.ei2;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.ut0;
import defpackage.yx;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes.dex */
public final class SignModule extends ReactContextBaseJavaModule {
    private final ReactApplicationContext context;

    public static final class a extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ Function1 d;

        /* renamed from: com.cofbro.plugin.rnmodule.SignModule$a$a, reason: collision with other inner class name */
        public static final class C0051a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ Function1 d;

            /* renamed from: com.cofbro.plugin.rnmodule.SignModule$a$a$a, reason: collision with other inner class name */
            public static final class C0052a implements Callback {
                public final /* synthetic */ Function1 a;

                public C0052a(Function1 function1) {
                    this.a = function1;
                }

                @Override // okhttp3.Callback
                public void onFailure(Call call, IOException iOException) {
                    rt0.f(call, n72.a("SETyzg==\n", "KyWeolR8jeQ=\n"));
                    rt0.f(iOException, n72.a("/w==\n", "mmIhJliZYsQ=\n"));
                    this.a.invoke(iOException.toString());
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call, Response response) {
                    rt0.f(call, n72.a("1DcDpg==\n", "t1ZvyuGM7a4=\n"));
                    rt0.f(response, n72.a("WLquEoSXO0Y=\n", "Kt/dYuv5SCM=\n"));
                    if (response.isSuccessful()) {
                        this.a.invoke(String.valueOf(response.body()));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0051a(String str, String str2, Function1 function1, fx fxVar) {
                super(2, fxVar);
                this.b = str;
                this.c = str2;
                this.d = function1;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new C0051a(this.b, this.c, this.d, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((C0051a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("RC4wi+QJZ6YAPTmUsRBtoQctOYGrD22mACYykasWbaEHODWTrF1r6VUgKZOtE20=\n", "J09c58R9CIY=\n"));
                }
                oy1.b(obj);
                new OkHttpClient().newCall(new Request.Builder().url(ei2.a.a(this.b, this.c)).method(n72.a("jey/vQ==\n", "3aPs6bpbsWk=\n"), null).build()).enqueue(new C0052a(this.d));
                return pi2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, Function1 function1, fx fxVar) {
            super(2, fxVar);
            this.b = str;
            this.c = str2;
            this.d = function1;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return new a(this.b, this.c, this.d, fxVar);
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
                yx yxVarB = q40.b();
                C0051a c0051a = new C0051a(this.b, this.c, this.d, null);
                this.a = 1;
                if (cg.e(yxVarB, c0051a, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("ZaN++QqKLQQhsHfmX5MnAyagd/NFjCcEIat840WVJwMmtXvhQt4hS3StZ+FDkCc=\n", "BsISlSr+QiQ=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public SignModule(ReactApplicationContext reactApplicationContext) {
        rt0.f(reactApplicationContext, n72.a("beJgWDIs8g==\n", "Do0OLFdUhtE=\n"));
        this.context = reactApplicationContext;
    }

    public final ReactApplicationContext getContext() {
        return this.context;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return n72.a("YWBhqGYRPcxebA==\n", "MgkGxit+Wbk=\n");
    }

    @ReactMethod
    public final void loginWithAccount(String str, String str2, Function1<? super String, pi2> function1) {
        rt0.f(str, n72.a("VdSnMOM=\n", "JbXVUY7bawg=\n"));
        rt0.f(str2, n72.a("Obu/6Buglw==\n", "WNjch27O47A=\n"));
        rt0.f(function1, n72.a("VWZshzs2o7I=\n", "NgcA61lXwNk=\n"));
        dg.b(null, new a(n72.a("3bc+7gYClNresjw=\n", "7IAJ2TQxouo=\n"), n72.a("20XeHizKqB2a\n", "rCC3dk2lnis=\n"), function1, null), 1, null);
    }
}
