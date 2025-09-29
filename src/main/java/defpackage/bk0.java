package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public class bk0 extends i01 {
    public final zj0 i;

    public bk0(List list) {
        super(list);
        zj0 zj0Var = (zj0) ((h01) list.get(0)).b;
        int iE = zj0Var != null ? zj0Var.e() : 0;
        this.i = new zj0(new float[iE], new int[iE]);
    }

    @Override // defpackage.mc
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public zj0 i(h01 h01Var, float f) {
        this.i.f((zj0) h01Var.b, (zj0) h01Var.c, f);
        return this.i;
    }
}
