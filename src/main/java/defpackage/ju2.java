package defpackage;

import android.content.Context;
import android.text.TextUtils;
import cn.leancloud.command.ConversationControlPacket;
import com.amap.api.col.p0002sl.b;
import defpackage.mu2;
import defpackage.om1;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ju2 extends gu2 {
    public int s;
    public boolean t;

    public ju2(Context context, ku2 ku2Var) {
        super(context, ku2Var);
        this.s = 0;
        this.t = false;
    }

    public static String Z(boolean z) {
        return z ? "distance" : "weight";
    }

    public static ou2 b0() {
        nu2 nu2VarC = mu2.b().c("regeo");
        if (nu2VarC == null) {
            return null;
        }
        return (ou2) nu2VarC;
    }

    @Override // defpackage.wt2
    public final mu2.b P() {
        mu2.b bVar = new mu2.b();
        if (!this.t) {
            bVar.a = t() + T() + "language=" + h22.b().c();
            return bVar;
        }
        ou2 ou2VarB0 = b0();
        if (ou2VarB0 != null) {
            ou2VarB0.l();
        }
        bVar.a = t() + Y(false) + "language=" + h22.b().c();
        ((ku2) this.m).getClass();
        throw null;
    }

    @Override // com.amap.api.col.p0002sl.b
    public final String T() {
        return Y(true);
    }

    public final String Y(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("output=json");
        ((ku2) this.m).getClass();
        String strF = ((ku2) this.m).a.f();
        if (!gu2.X(strF)) {
            String strK = b.k(strF);
            sb.append("&region=");
            sb.append(strK);
        }
        String strK2 = b.k(((ku2) this.m).a.l());
        if (!gu2.X(strK2)) {
            sb.append("&keywords=");
            sb.append(strK2);
        }
        sb.append("&page_size=");
        sb.append(((ku2) this.m).a.j());
        sb.append("&page_num=");
        sb.append(((ku2) this.m).a.i());
        String strC = ((ku2) this.m).a.c();
        if (strC != null && strC.trim().length() > 0) {
            sb.append("&building=");
            sb.append(((ku2) this.m).a.c());
        }
        String strK3 = b.k(((ku2) this.m).a.d());
        if (!gu2.X(strK3)) {
            sb.append("&types=");
            sb.append(strK3);
        }
        String strW = gu2.W(((ku2) this.m).a.m());
        if (strW != null) {
            sb.append("&show_fields=");
            sb.append(strW);
        }
        sb.append("&key=");
        sb.append(yu2.j(this.p));
        if (((ku2) this.m).a.g()) {
            sb.append("&citylimit=true");
        } else {
            sb.append("&citylimit=false");
        }
        if (this.t) {
            if (((ku2) this.m).a.o()) {
                sb.append("&special=1");
            } else {
                sb.append("&special=0");
            }
        }
        String strE = ((ku2) this.m).a.e();
        if (!TextUtils.isEmpty(strE)) {
            sb.append("&channel=");
            sb.append(strE);
        }
        String strK4 = ((ku2) this.m).a.k();
        if (!TextUtils.isEmpty(strK4)) {
            sb.append("&permium=");
            sb.append(strK4);
        }
        ((ku2) this.m).getClass();
        if (((ku2) this.m).a.h() != null) {
            sb.append("&sortrule=");
            sb.append(Z(((ku2) this.m).a.n()));
            double dA = au2.a(((ku2) this.m).a.h().c());
            double dA2 = au2.a(((ku2) this.m).a.h().b());
            sb.append("&location=");
            sb.append(dA + "," + dA2);
        }
        return sb.toString();
    }

    @Override // defpackage.wt2
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public final nm1 J(String str) {
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            Object obj = this.m;
            om1.c cVar = ((ku2) obj).a;
            ((ku2) obj).getClass();
            return nm1.a(cVar, null, this.s, arrayList);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.s = jSONObject.optInt(ConversationControlPacket.ConversationControlOp.COUNT);
            arrayList = cu2.e(jSONObject);
        } catch (JSONException e) {
            au2.d(e, "PoiSearchKeywordHandler", "paseJSONJSONException");
        } catch (Exception e2) {
            au2.d(e2, "PoiSearchKeywordHandler", "paseJSONException");
        }
        Object obj2 = this.m;
        om1.c cVar2 = ((ku2) obj2).a;
        ((ku2) obj2).getClass();
        return nm1.a(cVar2, null, this.s, arrayList);
    }

    @Override // defpackage.lx2
    public final String t() {
        String str = zt2.c() + "/place";
        ((ku2) this.m).getClass();
        return str + "/text?";
    }
}
