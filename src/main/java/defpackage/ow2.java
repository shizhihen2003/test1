package defpackage;

import android.content.Context;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ow2 extends ev2 {
    public JSONObject l = null;
    public Context m = null;

    @Override // defpackage.lx2
    public final String n() {
        return "core";
    }

    @Override // defpackage.lx2
    public final Map q() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put("User-Agent", "AMAP SDK Android core 4.3.6");
        map.put("X-INFO", av2.i(this.m));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.3.6", "core"));
        map.put("logversion", "2.1");
        return map;
    }

    @Override // defpackage.lx2
    public final Map s() {
        return null;
    }

    @Override // defpackage.lx2
    public final String t() {
        return dv2.a().h() ? "https://restsdk.amap.com/sdk/compliance/params" : "http://restsdk.amap.com/sdk/compliance/params";
    }

    @Override // defpackage.lx2
    public final byte[] u() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            JSONObject jSONObject = this.l;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    stringBuffer.append(next + "=" + URLEncoder.encode(this.l.get(next).toString(), "utf-8") + "&");
                }
            }
            stringBuffer.append("output=json");
            String strJ = yu2.j(this.m);
            stringBuffer.append("&key=".concat(String.valueOf(strJ)));
            String strA = av2.a();
            stringBuffer.append("&ts=".concat(String.valueOf(strA)));
            stringBuffer.append("&scode=" + av2.c(this.m, strA, "key=".concat(String.valueOf(strJ))));
            return stringBuffer.toString().getBytes("utf-8");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
