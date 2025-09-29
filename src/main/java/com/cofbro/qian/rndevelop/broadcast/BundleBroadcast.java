package com.cofbro.qian.rndevelop.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.cofbro.qian.rndevelop.data.Subscription;
import defpackage.a71;
import defpackage.cg;
import defpackage.dg;
import defpackage.ee0;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.kg;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.ut0;
import java.util.LinkedList;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class BundleBroadcast extends BroadcastReceiver {

    public static final class a extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ Subscription b;
        public final /* synthetic */ Context c;

        /* renamed from: com.cofbro.qian.rndevelop.broadcast.BundleBroadcast$a$a, reason: collision with other inner class name */
        public static final class C0071a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ Subscription b;
            public final /* synthetic */ Context c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0071a(Subscription subscription, Context context, fx fxVar) {
                super(2, fxVar);
                this.b = subscription;
                this.c = context;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new C0071a(this.b, this.c, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((C0071a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("6touA2Syyl6uySccMavAWanZJwkrtMBertIsGSutwFmpzCsbLObGEfvUNxstqMA=\n", "ibtCb0TGpX4=\n"));
                }
                oy1.b(obj);
                ee0 ee0Var = ee0.a;
                Subscription subscription = this.b;
                ee0Var.j(subscription != null ? subscription.d() : null, n72.a("CU0VHQ==\n", "Jzd8bUzUlsE=\n"), this.c);
                return pi2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Subscription subscription, Context context, fx fxVar) {
            super(2, fxVar);
            this.b = subscription;
            this.c = context;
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
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                a71 a71VarC = q40.c();
                C0071a c0071a = new C0071a(this.b, this.c, null);
                this.a = 1;
                if (cg.e(a71VarC, c0071a, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("yr82a0dt47aOrD90EnTpsYm8P2EIa+m2jrc0cQhy6bGJqTNzDznv+duxL3MOd+k=\n", "qd5aB2cZjJY=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        kg kgVar = kg.a;
        LinkedList linkedListF = kgVar.f();
        Subscription subscription = intent != null ? (Subscription) intent.getParcelableExtra(kgVar.a()) : null;
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra(kgVar.b(), -1)) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            linkedListF.addFirst(subscription);
            if (linkedListF.size() > kgVar.e()) {
                Subscription subscription2 = (Subscription) linkedListF.getLast();
                String strC = kgVar.c(subscription2.d(), context);
                String strD = kgVar.d(subscription2.d(), context);
                ee0 ee0Var = ee0.a;
                ee0Var.c(strC);
                ee0Var.c(strD);
            }
            dg.b(null, new a(subscription, context, null), 1, null);
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != 2) {
            if (numValueOf == null) {
                return;
            }
            numValueOf.intValue();
        } else {
            Integer numValueOf2 = subscription != null ? Integer.valueOf(subscription.b()) : null;
            rt0.c(numValueOf2);
            if (numValueOf2.intValue() > 1) {
                linkedListF.add(subscription.b(), subscription);
            }
        }
    }
}
