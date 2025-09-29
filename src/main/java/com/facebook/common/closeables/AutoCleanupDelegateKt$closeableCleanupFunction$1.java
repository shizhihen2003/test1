package com.facebook.common.closeables;

import defpackage.pi2;
import defpackage.rt0;
import defpackage.u01;
import java.io.Closeable;
import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class AutoCleanupDelegateKt$closeableCleanupFunction$1 extends u01 implements Function1<Closeable, pi2> {
    public static final AutoCleanupDelegateKt$closeableCleanupFunction$1 INSTANCE = new AutoCleanupDelegateKt$closeableCleanupFunction$1();

    public AutoCleanupDelegateKt$closeableCleanupFunction$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ pi2 invoke(Closeable closeable) throws IOException {
        invoke2(closeable);
        return pi2.a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Closeable closeable) throws IOException {
        rt0.f(closeable, "it");
        closeable.close();
    }
}
