package defpackage;

/* loaded from: classes2.dex */
public final class pb1 extends a71 implements x10 {
    public final Throwable a;
    public final String b;

    public pb1(Throwable th, String str) {
        this.a = th;
        this.b = str;
    }

    @Override // defpackage.a71
    public a71 g() {
        return this;
    }

    @Override // defpackage.yx
    public boolean isDispatchNeeded(wx wxVar) {
        l();
        throw new l01();
    }

    @Override // defpackage.yx
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public Void dispatch(wx wxVar, Runnable runnable) {
        l();
        throw new l01();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Void l() {
        /*
            r4 = this;
            java.lang.Throwable r0 = r4.a
            if (r0 == 0) goto L36
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Module with the Main dispatcher had failed to initialize"
            r0.append(r1)
            java.lang.String r1 = r4.b
            if (r1 == 0) goto L25
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = ". "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            if (r1 != 0) goto L27
        L25:
            java.lang.String r1 = ""
        L27:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.Throwable r2 = r4.a
            r1.<init>(r0, r2)
            throw r1
        L36:
            defpackage.d71.d()
            l01 r0 = new l01
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb1.l():java.lang.Void");
    }

    @Override // defpackage.a71, defpackage.yx
    public yx limitedParallelism(int i) {
        l();
        throw new l01();
    }

    @Override // defpackage.x10
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Void d(long j, mo moVar) {
        l();
        throw new l01();
    }

    @Override // defpackage.yx
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Dispatchers.Main[missing");
        if (this.a != null) {
            str = ", cause=" + this.a;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(']');
        return sb.toString();
    }
}
