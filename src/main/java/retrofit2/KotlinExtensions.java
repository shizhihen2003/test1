package retrofit2;

import cn.leancloud.Messages;
import cn.leancloud.ops.BaseOperation;
import defpackage.fx;
import defpackage.hx;
import defpackage.m01;
import defpackage.mo;
import defpackage.my1;
import defpackage.no;
import defpackage.oy1;
import defpackage.rt0;
import defpackage.tt0;
import defpackage.ut0;
import defpackage.vz;
import defpackage.xz;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public final class KotlinExtensions {

    @vz(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {Messages.GenericCommand.REPORTMESSAGE_FIELD_NUMBER}, m = "suspendAndThrow")
    /* renamed from: retrofit2.KotlinExtensions$suspendAndThrow$1, reason: invalid class name */
    public static final class AnonymousClass1 extends hx {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(fx fxVar) {
            super(fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinExtensions.suspendAndThrow(null, this);
        }
    }

    public static final <T> Object await(Call<T> call, fx fxVar) {
        final no noVar = new no(tt0.b(fxVar), 1);
        noVar.j(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$2$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable th) {
                rt0.g(call2, "call");
                rt0.g(th, "t");
                mo moVar = noVar;
                my1.a aVar = my1.a;
                moVar.resumeWith(my1.a(oy1.a(th)));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                rt0.g(call2, "call");
                rt0.g(response, "response");
                if (!response.isSuccessful()) {
                    mo moVar = noVar;
                    HttpException httpException = new HttpException(response);
                    my1.a aVar = my1.a;
                    moVar.resumeWith(my1.a(oy1.a(httpException)));
                    return;
                }
                T tBody = response.body();
                if (tBody != null) {
                    noVar.resumeWith(my1.a(tBody));
                    return;
                }
                Object objTag = call2.request().tag(Invocation.class);
                if (objTag == null) {
                    rt0.p();
                }
                rt0.b(objTag, "call.request().tag(Invocation::class.java)!!");
                Method method = ((Invocation) objTag).method();
                StringBuilder sb = new StringBuilder();
                sb.append("Response from ");
                rt0.b(method, BaseOperation.KEY_HTTP_METHOD);
                Class<?> declaringClass = method.getDeclaringClass();
                rt0.b(declaringClass, "method.declaringClass");
                sb.append(declaringClass.getName());
                sb.append('.');
                sb.append(method.getName());
                sb.append(" was null but response body type was declared as non-null");
                m01 m01Var = new m01(sb.toString());
                mo moVar2 = noVar;
                my1.a aVar2 = my1.a;
                moVar2.resumeWith(my1.a(oy1.a(m01Var)));
            }
        });
        Object objW = noVar.w();
        if (objW == ut0.c()) {
            xz.c(fxVar);
        }
        return objW;
    }

    public static final <T> Object awaitNullable(Call<T> call, fx fxVar) {
        final no noVar = new no(tt0.b(fxVar), 1);
        noVar.j(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$4$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable th) {
                rt0.g(call2, "call");
                rt0.g(th, "t");
                mo moVar = noVar;
                my1.a aVar = my1.a;
                moVar.resumeWith(my1.a(oy1.a(th)));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                rt0.g(call2, "call");
                rt0.g(response, "response");
                if (response.isSuccessful()) {
                    noVar.resumeWith(my1.a(response.body()));
                    return;
                }
                mo moVar = noVar;
                HttpException httpException = new HttpException(response);
                my1.a aVar = my1.a;
                moVar.resumeWith(my1.a(oy1.a(httpException)));
            }
        });
        Object objW = noVar.w();
        if (objW == ut0.c()) {
            xz.c(fxVar);
        }
        return objW;
    }

    public static final <T> Object awaitResponse(Call<T> call, fx fxVar) {
        final no noVar = new no(tt0.b(fxVar), 1);
        noVar.j(new KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable th) {
                rt0.g(call2, "call");
                rt0.g(th, "t");
                mo moVar = noVar;
                my1.a aVar = my1.a;
                moVar.resumeWith(my1.a(oy1.a(th)));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                rt0.g(call2, "call");
                rt0.g(response, "response");
                noVar.resumeWith(my1.a(response));
            }
        });
        Object objW = noVar.w();
        if (objW == ut0.c()) {
            xz.c(fxVar);
        }
        return objW;
    }

    public static final /* synthetic */ <T> T create(Retrofit retrofit) {
        rt0.g(retrofit, "$this$create");
        rt0.j(4, "T");
        return (T) retrofit.create(Object.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object suspendAndThrow(final java.lang.Exception r4, defpackage.fx r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof retrofit2.KotlinExtensions.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = (retrofit2.KotlinExtensions.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = new retrofit2.KotlinExtensions$suspendAndThrow$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = defpackage.st0.c()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            java.lang.Exception r4 = (java.lang.Exception) r4
            defpackage.oy1.b(r5)
            goto L5c
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            defpackage.oy1.b(r5)
            r0.L$0 = r4
            r0.label = r3
            yx r5 = defpackage.q40.a()
            wx r2 = r0.getContext()
            retrofit2.KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1 r3 = new retrofit2.KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1
            r3.<init>()
            r5.dispatch(r2, r3)
            java.lang.Object r4 = defpackage.st0.c()
            java.lang.Object r5 = defpackage.st0.c()
            if (r4 != r5) goto L59
            defpackage.xz.c(r0)
        L59:
            if (r4 != r1) goto L5c
            return r1
        L5c:
            pi2 r4 = defpackage.pi2.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.KotlinExtensions.suspendAndThrow(java.lang.Exception, fx):java.lang.Object");
    }
}
