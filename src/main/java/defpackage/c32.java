package defpackage;

import android.graphics.PointF;
import cn.leancloud.im.v2.Conversation;
import com.facebook.common.callercontext.ContextChain;
import defpackage.zy0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class c32 implements mk2 {
    public static final c32 a = new c32();
    public static final zy0.a b = zy0.a.a(Conversation.CREATOR, "v", ContextChain.TAG_INFRA, "o");

    @Override // defpackage.mk2
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b32 a(zy0 zy0Var, float f) {
        if (zy0Var.p() == zy0.b.BEGIN_ARRAY) {
            zy0Var.b();
        }
        zy0Var.d();
        List listF = null;
        List listF2 = null;
        List listF3 = null;
        boolean zI = false;
        while (zy0Var.h()) {
            int iR = zy0Var.r(b);
            if (iR == 0) {
                zI = zy0Var.i();
            } else if (iR == 1) {
                listF = cz0.f(zy0Var, f);
            } else if (iR == 2) {
                listF2 = cz0.f(zy0Var, f);
            } else if (iR != 3) {
                zy0Var.s();
                zy0Var.t();
            } else {
                listF3 = cz0.f(zy0Var, f);
            }
        }
        zy0Var.f();
        if (zy0Var.p() == zy0.b.END_ARRAY) {
            zy0Var.e();
        }
        if (listF == null || listF2 == null || listF3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listF.isEmpty()) {
            return new b32(new PointF(), false, Collections.emptyList());
        }
        int size = listF.size();
        PointF pointF = (PointF) listF.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = (PointF) listF.get(i);
            int i2 = i - 1;
            arrayList.add(new ry(nb1.a((PointF) listF.get(i2), (PointF) listF3.get(i2)), nb1.a(pointF2, (PointF) listF2.get(i)), pointF2));
        }
        if (zI) {
            PointF pointF3 = (PointF) listF.get(0);
            int i3 = size - 1;
            arrayList.add(new ry(nb1.a((PointF) listF.get(i3), (PointF) listF3.get(i3)), nb1.a(pointF3, (PointF) listF2.get(0)), pointF3));
        }
        return new b32(pointF, zI, arrayList);
    }
}
