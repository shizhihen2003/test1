package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0002sl.b;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class bu2 extends b {
    public bu2(Context context, dt0 dt0Var) {
        super(context, dt0Var);
    }

    public static ArrayList W(String str) {
        try {
            return cu2.k(new JSONObject(str));
        } catch (JSONException e) {
            au2.d(e, "InputtipsHandler", "paseJSON");
            return null;
        }
    }

    @Override // defpackage.wt2
    public final /* synthetic */ Object J(String str) {
        return W(str);
    }

    @Override // com.amap.api.col.p0002sl.b
    public final String T() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("output=json");
        String strK = b.k(((dt0) this.m).c());
        if (!TextUtils.isEmpty(strK)) {
            stringBuffer.append("&keywords=");
            stringBuffer.append(strK);
        }
        String strA = ((dt0) this.m).a();
        if (!cu2.j(strA)) {
            String strK2 = b.k(strA);
            stringBuffer.append("&city=");
            stringBuffer.append(strK2);
        }
        String strE = ((dt0) this.m).e();
        if (!cu2.j(strE)) {
            String strK3 = b.k(strE);
            stringBuffer.append("&type=");
            stringBuffer.append(strK3);
        }
        if (((dt0) this.m).b()) {
            stringBuffer.append("&citylimit=true");
        } else {
            stringBuffer.append("&citylimit=false");
        }
        LatLonPoint latLonPointD = ((dt0) this.m).d();
        if (latLonPointD != null) {
            stringBuffer.append("&location=");
            stringBuffer.append(latLonPointD.c());
            stringBuffer.append(",");
            stringBuffer.append(latLonPointD.b());
        }
        stringBuffer.append("&key=");
        stringBuffer.append(yu2.j(this.p));
        return stringBuffer.toString();
    }

    @Override // defpackage.lx2
    public final String t() {
        return zt2.b() + "/assistant/inputtips?";
    }
}
