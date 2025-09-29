package defpackage;

import android.content.Context;
import defpackage.ep;
import defpackage.i22;
import defpackage.oj2;

/* loaded from: classes.dex */
public final class kk implements oj2 {
    public final t40 b;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[oj2.b.values().length];
            a = iArr;
            try {
                iArr[oj2.b.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[oj2.b.PREVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[oj2.b.IMAGE_ANALYSIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[oj2.b.VIDEO_CAPTURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public kk(Context context) {
        this.b = t40.b(context);
    }

    @Override // defpackage.oj2
    public ov a(oj2.b bVar, int i) {
        nc1 nc1VarP = nc1.P();
        i22.b bVar2 = new i22.b();
        int[] iArr = a.a;
        int i2 = iArr[bVar.ordinal()];
        if (i2 == 1) {
            bVar2.s(i == 2 ? 5 : 1);
        } else if (i2 == 2 || i2 == 3) {
            bVar2.s(1);
        } else if (i2 == 4) {
            bVar2.s(3);
        }
        oj2.b bVar3 = oj2.b.PREVIEW;
        if (bVar == bVar3) {
            co1.a(bVar2);
        }
        nc1VarP.o(nj2.r, bVar2.m());
        nc1VarP.o(nj2.t, jk.a);
        ep.a aVar = new ep.a();
        int i3 = iArr[bVar.ordinal()];
        if (i3 == 1) {
            aVar.p(i != 2 ? 2 : 5);
        } else if (i3 == 2 || i3 == 3) {
            aVar.p(1);
        } else if (i3 == 4) {
            aVar.p(3);
        }
        nc1VarP.o(nj2.s, aVar.h());
        nc1VarP.o(nj2.u, bVar == oj2.b.IMAGE_CAPTURE ? pp0.c : mj.a);
        if (bVar == bVar3) {
            nc1VarP.o(fq0.l, this.b.d());
        }
        nc1VarP.o(fq0.h, Integer.valueOf(this.b.c().getRotation()));
        if (bVar == oj2.b.VIDEO_CAPTURE) {
            nc1VarP.o(nj2.y, Boolean.TRUE);
        }
        return si1.N(nc1VarP);
    }
}
