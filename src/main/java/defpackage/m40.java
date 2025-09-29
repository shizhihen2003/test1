package defpackage;

import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class m40 {
    public static final ha2 a = new ha2("UNDEFINED");
    public static final ha2 b = new ha2("REUSABLE_CLAIMED");

    /* JADX WARN: Removed duplicated region for block: B:27:0x008f A[Catch: all -> 0x0068, DONT_GENERATE, TryCatch #0 {all -> 0x0068, blocks: (B:11:0x003f, B:13:0x004d, B:15:0x0053, B:28:0x0092, B:18:0x006a, B:20:0x007a, B:25:0x0089, B:27:0x008f, B:33:0x009f, B:36:0x00a8, B:35:0x00a5, B:23:0x0080), top: B:44:0x003f, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(defpackage.fx r6, java.lang.Object r7, kotlin.jvm.functions.Function1 r8) {
        /*
            boolean r0 = r6 instanceof defpackage.l40
            if (r0 == 0) goto Lb2
            l40 r6 = (defpackage.l40) r6
            java.lang.Object r8 = defpackage.vu.c(r7, r8)
            yx r0 = r6.d
            wx r1 = r6.getContext()
            boolean r0 = r0.isDispatchNeeded(r1)
            r1 = 1
            if (r0 == 0) goto L26
            r6.f = r8
            r6.c = r1
            yx r7 = r6.d
            wx r8 = r6.getContext()
            r7.dispatch(r8, r6)
            goto Lb5
        L26:
            vd2 r0 = defpackage.vd2.a
            u90 r0 = r0.b()
            boolean r2 = r0.u()
            if (r2 == 0) goto L3b
            r6.f = r8
            r6.c = r1
            r0.l(r6)
            goto Lb5
        L3b:
            r0.s(r1)
            r2 = 0
            wx r3 = r6.getContext()     // Catch: java.lang.Throwable -> L68
            dy0$b r4 = defpackage.dy0.o     // Catch: java.lang.Throwable -> L68
            wx$b r3 = r3.get(r4)     // Catch: java.lang.Throwable -> L68
            dy0 r3 = (defpackage.dy0) r3     // Catch: java.lang.Throwable -> L68
            if (r3 == 0) goto L6a
            boolean r4 = r3.a()     // Catch: java.lang.Throwable -> L68
            if (r4 != 0) goto L6a
            java.util.concurrent.CancellationException r7 = r3.h()     // Catch: java.lang.Throwable -> L68
            r6.a(r8, r7)     // Catch: java.lang.Throwable -> L68
            my1$a r8 = defpackage.my1.a     // Catch: java.lang.Throwable -> L68
            java.lang.Object r7 = defpackage.oy1.a(r7)     // Catch: java.lang.Throwable -> L68
            java.lang.Object r7 = defpackage.my1.a(r7)     // Catch: java.lang.Throwable -> L68
            r6.resumeWith(r7)     // Catch: java.lang.Throwable -> L68
            goto L92
        L68:
            r7 = move-exception
            goto La9
        L6a:
            fx r8 = r6.e     // Catch: java.lang.Throwable -> L68
            java.lang.Object r3 = r6.g     // Catch: java.lang.Throwable -> L68
            wx r4 = r8.getContext()     // Catch: java.lang.Throwable -> L68
            java.lang.Object r3 = defpackage.ud2.c(r4, r3)     // Catch: java.lang.Throwable -> L68
            ha2 r5 = defpackage.ud2.a     // Catch: java.lang.Throwable -> L68
            if (r3 == r5) goto L7f
            li2 r8 = defpackage.xx.g(r8, r4, r3)     // Catch: java.lang.Throwable -> L68
            goto L80
        L7f:
            r8 = r2
        L80:
            fx r5 = r6.e     // Catch: java.lang.Throwable -> L9c
            r5.resumeWith(r7)     // Catch: java.lang.Throwable -> L9c
            pi2 r7 = defpackage.pi2.a     // Catch: java.lang.Throwable -> L9c
            if (r8 == 0) goto L8f
            boolean r7 = r8.B0()     // Catch: java.lang.Throwable -> L68
            if (r7 == 0) goto L92
        L8f:
            defpackage.ud2.a(r4, r3)     // Catch: java.lang.Throwable -> L68
        L92:
            boolean r7 = r0.z()     // Catch: java.lang.Throwable -> L68
            if (r7 != 0) goto L92
        L98:
            r0.g(r1)
            goto Lb5
        L9c:
            r7 = move-exception
            if (r8 == 0) goto La5
            boolean r8 = r8.B0()     // Catch: java.lang.Throwable -> L68
            if (r8 == 0) goto La8
        La5:
            defpackage.ud2.a(r4, r3)     // Catch: java.lang.Throwable -> L68
        La8:
            throw r7     // Catch: java.lang.Throwable -> L68
        La9:
            r6.f(r7, r2)     // Catch: java.lang.Throwable -> Lad
            goto L98
        Lad:
            r6 = move-exception
            r0.g(r1)
            throw r6
        Lb2:
            r6.resumeWith(r7)
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m40.b(fx, java.lang.Object, kotlin.jvm.functions.Function1):void");
    }

    public static /* synthetic */ void c(fx fxVar, Object obj, Function1 function1, int i, Object obj2) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        b(fxVar, obj, function1);
    }
}
