package defpackage;

import android.graphics.Path;
import java.util.List;

/* loaded from: classes.dex */
public class h32 extends mc {
    public final b32 i;
    public final Path j;
    public List k;

    public h32(List list) {
        super(list);
        this.i = new b32();
        this.j = new Path();
    }

    @Override // defpackage.mc
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Path i(h01 h01Var, float f) {
        this.i.c((b32) h01Var.b, (b32) h01Var.c, f);
        b32 b32VarD = this.i;
        List list = this.k;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                b32VarD = ((j32) this.k.get(size)).d(b32VarD);
            }
        }
        nb1.h(b32VarD, this.j);
        return this.j;
    }

    public void q(List list) {
        this.k = list;
    }
}
