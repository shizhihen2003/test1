package com.facebook.common.closeables;

import defpackage.pi2;
import java.io.Closeable;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class AutoCleanupDelegateKt {
    private static final Function1<Closeable, pi2> closeableCleanupFunction = AutoCleanupDelegateKt$closeableCleanupFunction$1.INSTANCE;
}
