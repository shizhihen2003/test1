package defpackage;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class mh extends yq {
    public final Function2 e;

    public static final class a extends hx {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public a(fx fxVar) {
            super(fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return mh.this.d(null, this);
        }
    }

    public /* synthetic */ mh(Function2 function2, wx wxVar, int i, qf qfVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i2 & 2) != 0 ? p80.a : wxVar, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? qf.SUSPEND : qfVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.yq, defpackage.xq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(defpackage.rp1 r5, defpackage.fx r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof mh.a
            if (r0 == 0) goto L13
            r0 = r6
            mh$a r0 = (mh.a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            mh$a r0 = new mh$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.b
            java.lang.Object r1 = defpackage.st0.c()
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.a
            rp1 r5 = (defpackage.rp1) r5
            defpackage.oy1.b(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            defpackage.oy1.b(r6)
            r0.a = r5
            r0.d = r3
            java.lang.Object r6 = super.d(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            boolean r5 = r5.s()
            if (r5 == 0) goto L4c
            pi2 r5 = defpackage.pi2.a
            return r5
        L4c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh.d(rp1, fx):java.lang.Object");
    }

    public mh(Function2 function2, wx wxVar, int i, qf qfVar) {
        super(function2, wxVar, i, qfVar);
        this.e = function2;
    }
}
