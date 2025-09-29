package defpackage;

import android.util.Size;
import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public final class lr0 extends r10 {
    public final Surface m;

    public lr0(Surface surface, Size size, int i) {
        super(size, i);
        this.m = surface;
    }

    @Override // defpackage.r10
    public ListenableFuture n() {
        return ri0.h(this.m);
    }

    public lr0(Surface surface) {
        this.m = surface;
    }
}
