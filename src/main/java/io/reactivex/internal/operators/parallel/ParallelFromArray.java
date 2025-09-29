package io.reactivex.internal.operators.parallel;

import defpackage.ar1;
import defpackage.i82;
import io.reactivex.parallel.ParallelFlowable;

/* loaded from: classes2.dex */
public final class ParallelFromArray<T> extends ParallelFlowable<T> {
    final ar1[] sources;

    public ParallelFromArray(ar1[] ar1VarArr) {
        this.sources = ar1VarArr;
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public int parallelism() {
        return this.sources.length;
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public void subscribe(i82[] i82VarArr) {
        if (validate(i82VarArr)) {
            int length = i82VarArr.length;
            for (int i = 0; i < length; i++) {
                this.sources[i].subscribe(i82VarArr[i]);
            }
        }
    }
}
