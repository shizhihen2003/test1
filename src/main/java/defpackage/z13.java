package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.leancloud.im.v2.Conversation;
import com.alibaba.idst.nui.Constants;
import com.amap.api.col.p0002sl.kz;
import com.amap.api.col.p0002sl.lf;
import com.amap.api.location.AMapLocationClientOption;
import com.hyphenate.util.HanziToPinyin;
import java.util.List;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class z13 {
    public StringBuilder a = new StringBuilder();
    public AMapLocationClientOption b = new AMapLocationClientOption();

    public static void e(lf lfVar, short s) {
        if ("-1".equals(lfVar.O0())) {
            if (s == 101) {
                s = 100;
            }
            lfVar.g0(s);
        } else {
            if (s == -1) {
                s = 0;
            } else if (s == 0) {
                s = -1;
            }
            lfVar.g0(s);
        }
    }

    public static String i(String str) {
        return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str) ? "" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0291 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x029d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.amap.api.col.p0002sl.lf a(com.amap.api.col.p0002sl.lf r21, byte[] r22, com.amap.api.col.p0002sl.kz r23) {
        /*
            Method dump skipped, instructions count: 687
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z13.a(com.amap.api.col.2sl.lf, byte[], com.amap.api.col.2sl.kz):com.amap.api.col.2sl.lf");
    }

    public final lf b(String str) {
        String str2;
        try {
            lf lfVar = new lf("");
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("regeocode");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("addressComponent");
            lfVar.i0(i(jSONObjectOptJSONObject2.optString("country")));
            String strI = i(jSONObjectOptJSONObject2.optString("province"));
            lfVar.w0(strI);
            String strI2 = i(jSONObjectOptJSONObject2.optString("citycode"));
            lfVar.f0(strI2);
            String strOptString = jSONObjectOptJSONObject2.optString("city");
            if (!strI2.endsWith("010") && !strI2.endsWith("021") && !strI2.endsWith("022") && !strI2.endsWith("023")) {
                strOptString = i(strOptString);
                lfVar.e0(strOptString);
            } else if (strI != null && strI.length() > 0) {
                lfVar.e0(strI);
                strOptString = strI;
            }
            if (TextUtils.isEmpty(strOptString)) {
                lfVar.e0(strI);
                strOptString = strI;
            }
            String strI3 = i(jSONObjectOptJSONObject2.optString("district"));
            lfVar.k0(strI3);
            String strI4 = i(jSONObjectOptJSONObject2.optString("adcode"));
            lfVar.a0(strI4);
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("streetNumber");
            String strI5 = i(jSONObjectOptJSONObject3.optString("street"));
            lfVar.z0(strI5);
            lfVar.x0(strI5);
            String strI6 = i(jSONObjectOptJSONObject3.optString("number"));
            lfVar.t0(strI6);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("pois");
            if (jSONArrayOptJSONArray.length() > 0) {
                String strI7 = i(jSONArrayOptJSONArray.getJSONObject(0).optString(Conversation.NAME));
                lfVar.v0(strI7);
                str2 = strI7;
            } else {
                str2 = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("aois");
            if (jSONArrayOptJSONArray2.length() > 0) {
                lfVar.c0(i(jSONArrayOptJSONArray2.getJSONObject(0).optString(Conversation.NAME)));
            }
            d(lfVar, strI, strOptString, strI3, strI5, strI6, str2, strI4);
            return lfVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final lf c(String str, Context context, mx2 mx2Var, kz kzVar) {
        lf lfVar = new lf("");
        lfVar.l0(7);
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append("#SHA1AndPackage#");
            stringBuffer.append(yu2.i(context));
            String str2 = (String) ((List) mx2Var.b.get("gsid")).get(0);
            if (!TextUtils.isEmpty(str2)) {
                stringBuffer.append("#gsid#");
                stringBuffer.append(str2);
            }
            String str3 = mx2Var.c;
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("#csid#".concat(String.valueOf(str3)));
            }
        } catch (Throwable unused) {
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status") || !jSONObject.has("info")) {
                kzVar.q("#0702");
                StringBuilder sb = this.a;
                sb.append("json is error:");
                sb.append(str);
                sb.append(stringBuffer);
                sb.append("#0702");
            }
            String string = jSONObject.getString("status");
            String string2 = jSONObject.getString("info");
            String string3 = jSONObject.getString("infocode");
            if (Constants.ModeFullMix.equals(string)) {
                kzVar.q("#0701");
                StringBuilder sb2 = this.a;
                sb2.append("auth fail:");
                sb2.append(string2);
                sb2.append(stringBuffer);
                sb2.append("#0701");
                j23.r(mx2Var.d, string3, string2);
            }
        } catch (Throwable th) {
            kzVar.q("#0703");
            StringBuilder sb3 = this.a;
            sb3.append("json exception error:");
            sb3.append(th.getMessage());
            sb3.append(stringBuffer);
            sb3.append("#0703");
            d23.h(th, "parser", "paseAuthFailurJson");
        }
        lfVar.q0(this.a.toString());
        if (this.a.length() > 0) {
            StringBuilder sb4 = this.a;
            sb4.delete(0, sb4.length());
        }
        return lfVar;
    }

    public final void d(lf lfVar, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(HanziToPinyin.Token.SEPARATOR);
        }
        if (!TextUtils.isEmpty(str2)) {
            g(str, str2, sb);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(str3);
            sb.append(HanziToPinyin.Token.SEPARATOR);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append(str4);
            sb.append(HanziToPinyin.Token.SEPARATOR);
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append(str5);
            sb.append(HanziToPinyin.Token.SEPARATOR);
        }
        if (!TextUtils.isEmpty(str6)) {
            h(str7, str6, sb, lfVar);
        }
        Bundle bundle = new Bundle();
        bundle.putString("citycode", lfVar.z());
        bundle.putString("desc", sb.toString());
        bundle.putString("adcode", lfVar.u());
        lfVar.setExtras(bundle);
        lfVar.V0(sb.toString());
        String strU = lfVar.u();
        if (strU == null || strU.trim().length() <= 0 || this.b.i() == AMapLocationClientOption.e.EN) {
            lfVar.b0(sb.toString());
        } else {
            lfVar.b0(sb.toString().replace(HanziToPinyin.Token.SEPARATOR, ""));
        }
    }

    public final void f(AMapLocationClientOption aMapLocationClientOption) {
        if (aMapLocationClientOption == null) {
            this.b = new AMapLocationClientOption();
        } else {
            this.b = aMapLocationClientOption;
        }
    }

    public final void g(String str, String str2, StringBuilder sb) {
        if (this.b.i() == AMapLocationClientOption.e.EN) {
            if (str2.equals(str)) {
                return;
            }
            sb.append(str2);
            sb.append(HanziToPinyin.Token.SEPARATOR);
            return;
        }
        if (str.contains("市") && str.equals(str2)) {
            return;
        }
        sb.append(str2);
        sb.append(HanziToPinyin.Token.SEPARATOR);
    }

    public final void h(String str, String str2, StringBuilder sb, lf lfVar) {
        if (TextUtils.isEmpty(str) || this.b.i() == AMapLocationClientOption.e.EN) {
            sb.append("Near ".concat(String.valueOf(str2)));
            lfVar.j0("Near ".concat(String.valueOf(str2)));
            return;
        }
        sb.append("靠近");
        sb.append(str2);
        sb.append(HanziToPinyin.Token.SEPARATOR);
        lfVar.j0("在" + str2 + "附近");
    }
}
