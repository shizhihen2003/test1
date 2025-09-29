package defpackage;

import android.media.MediaCodec;
import androidx.camera.core.m;
import androidx.camera.core.s;
import defpackage.i22;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public class y92 {
    public final boolean a;

    public y92() {
        this.a = o30.a(f92.class) != null;
    }

    public final int b(r10 r10Var) {
        if (r10Var.e() == MediaCodec.class || r10Var.e() == s.class) {
            return 2;
        }
        return r10Var.e() == m.class ? 0 : 1;
    }

    public final /* synthetic */ int c(i22.e eVar, i22.e eVar2) {
        return b(eVar.d()) - b(eVar2.d());
    }

    public void d(List list) {
        if (this.a) {
            Collections.sort(list, new Comparator() { // from class: x92
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return this.a.c((i22.e) obj, (i22.e) obj2);
                }
            });
        }
    }
}
