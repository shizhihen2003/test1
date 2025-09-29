package defpackage;

import android.graphics.Color;
import android.graphics.Rect;
import cn.leancloud.command.SessionControlPacket;
import cn.leancloud.im.v2.Conversation;
import defpackage.v01;
import defpackage.zy0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public abstract class w01 {
    public static final zy0.a a = zy0.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", Conversation.PARAM_MESSAGE_QUERY_TO_TIMESTAMP, "masksProperties", "shapes", "t", "ef", "sr", SessionControlPacket.SessionControlOp.SESSION_TOKEN, "w", "h", "ip", "op", "tm", "cl", "hd");
    public static final zy0.a b = zy0.a.a("d", "a");
    public static final zy0.a c = zy0.a.a("ty", "nm");

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[v01.b.values().length];
            a = iArr;
            try {
                iArr[v01.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[v01.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static v01 a(zy0 zy0Var, w41 w41Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        float f;
        v01.b bVar = v01.b.NONE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        zy0Var.d();
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        v01.b bVar2 = bVar;
        v01.a aVar = null;
        String strN = null;
        f5 f5VarG = null;
        c5 c5VarD = null;
        d5 d5VarA = null;
        t4 t4VarF = null;
        ef efVarB = null;
        z60 z60VarB = null;
        long jL = 0;
        int iL = 0;
        int iL2 = 0;
        int color = 0;
        boolean zI = false;
        float fK = 0.0f;
        float fK2 = 0.0f;
        float fK3 = 0.0f;
        float f2 = 0.0f;
        long jL2 = -1;
        float fK4 = 1.0f;
        String strN2 = "UNSET";
        String strN3 = null;
        float fK5 = 0.0f;
        while (zy0Var.h()) {
            switch (zy0Var.r(a)) {
                case 0:
                    strN2 = zy0Var.n();
                    break;
                case 1:
                    jL = zy0Var.l();
                    break;
                case 2:
                    strN = zy0Var.n();
                    break;
                case 3:
                    int iL3 = zy0Var.l();
                    aVar = v01.a.UNKNOWN;
                    if (iL3 >= aVar.ordinal()) {
                        break;
                    } else {
                        aVar = v01.a.values()[iL3];
                        break;
                    }
                case 4:
                    jL2 = zy0Var.l();
                    break;
                case 5:
                    iL = (int) (zy0Var.l() * gk2.e());
                    break;
                case 6:
                    iL2 = (int) (zy0Var.l() * gk2.e());
                    break;
                case 7:
                    color = Color.parseColor(zy0Var.n());
                    break;
                case 8:
                    f5VarG = g5.g(zy0Var, w41Var);
                    break;
                case 9:
                    int iL4 = zy0Var.l();
                    if (iL4 < v01.b.values().length) {
                        bVar2 = v01.b.values()[iL4];
                        int i = a.a[bVar2.ordinal()];
                        if (i == 1) {
                            w41Var.a("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            w41Var.a("Unsupported matte type: Luma Inverted");
                        }
                        w41Var.r(1);
                        break;
                    } else {
                        w41Var.a("Unsupported matte type: " + iL4);
                        break;
                    }
                case 10:
                    zy0Var.b();
                    while (zy0Var.h()) {
                        arrayList3.add(h91.a(zy0Var, w41Var));
                    }
                    w41Var.r(arrayList3.size());
                    zy0Var.e();
                    break;
                case 11:
                    zy0Var.b();
                    while (zy0Var.h()) {
                        uw uwVarA = vw.a(zy0Var, w41Var);
                        if (uwVarA != null) {
                            arrayList4.add(uwVarA);
                        }
                    }
                    zy0Var.e();
                    break;
                case 12:
                    zy0Var.d();
                    while (zy0Var.h()) {
                        int iR = zy0Var.r(b);
                        if (iR == 0) {
                            c5VarD = i5.d(zy0Var, w41Var);
                        } else if (iR != 1) {
                            zy0Var.s();
                            zy0Var.t();
                        } else {
                            zy0Var.b();
                            if (zy0Var.h()) {
                                d5VarA = e5.a(zy0Var, w41Var);
                            }
                            while (zy0Var.h()) {
                                zy0Var.t();
                            }
                            zy0Var.e();
                        }
                    }
                    zy0Var.f();
                    break;
                case 13:
                    zy0Var.b();
                    ArrayList arrayList5 = new ArrayList();
                    while (zy0Var.h()) {
                        zy0Var.d();
                        while (zy0Var.h()) {
                            int iR2 = zy0Var.r(c);
                            if (iR2 == 0) {
                                int iL5 = zy0Var.l();
                                if (iL5 == 29) {
                                    efVarB = ff.b(zy0Var, w41Var);
                                } else if (iL5 == 25) {
                                    z60VarB = new a70().b(zy0Var, w41Var);
                                }
                            } else if (iR2 != 1) {
                                zy0Var.s();
                                zy0Var.t();
                            } else {
                                arrayList5.add(zy0Var.n());
                            }
                        }
                        zy0Var.f();
                    }
                    zy0Var.e();
                    w41Var.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList5);
                    break;
                case 14:
                    fK4 = (float) zy0Var.k();
                    break;
                case 15:
                    fK = (float) zy0Var.k();
                    break;
                case 16:
                    fK2 = (float) (zy0Var.k() * gk2.e());
                    break;
                case 17:
                    fK3 = (float) (zy0Var.k() * gk2.e());
                    break;
                case 18:
                    fK5 = (float) zy0Var.k();
                    break;
                case 19:
                    f2 = (float) zy0Var.k();
                    break;
                case 20:
                    t4VarF = i5.f(zy0Var, w41Var, false);
                    break;
                case 21:
                    strN3 = zy0Var.n();
                    break;
                case 22:
                    zI = zy0Var.i();
                    break;
                default:
                    zy0Var.s();
                    zy0Var.t();
                    break;
            }
        }
        zy0Var.f();
        ArrayList arrayList6 = new ArrayList();
        if (fK5 > 0.0f) {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            arrayList2.add(new h01(w41Var, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fK5)));
            f = 0.0f;
        } else {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            f = 0.0f;
        }
        if (f2 <= f) {
            f2 = w41Var.f();
        }
        arrayList2.add(new h01(w41Var, fValueOf2, fValueOf2, null, fK5, Float.valueOf(f2)));
        arrayList2.add(new h01(w41Var, fValueOf, fValueOf, null, f2, Float.valueOf(Float.MAX_VALUE)));
        if (strN2.endsWith(".ai") || "ai".equals(strN3)) {
            w41Var.a("Convert your Illustrator layers to shape layers.");
        }
        return new v01(arrayList4, w41Var, strN2, jL, aVar, jL2, strN, arrayList, f5VarG, iL, iL2, color, fK4, fK, fK2, fK3, c5VarD, d5VarA, arrayList2, bVar2, t4VarF, zI, efVarB, z60VarB);
    }

    public static v01 b(w41 w41Var) {
        Rect rectB = w41Var.b();
        return new v01(Collections.emptyList(), w41Var, "__container", -1L, v01.a.PRE_COMP, -1L, null, Collections.emptyList(), new f5(), 0, 0, 0, 0.0f, 0.0f, rectB.width(), rectB.height(), null, null, Collections.emptyList(), v01.b.NONE, null, false, null, null);
    }
}
