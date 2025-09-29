package kotlin.jvm.functions;

import defpackage.ji0;
import kotlin.jvm.internal.FunctionBase;

/* loaded from: classes2.dex */
public interface FunctionN<R> extends ji0, FunctionBase<R> {
    @Override // kotlin.jvm.internal.FunctionBase
    int getArity();

    R invoke(Object... objArr);
}
