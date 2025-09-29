package defpackage;

import android.content.Context;
import android.text.TextUtils;
import defpackage.bv2;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class aw2 {
    public static final String b = mv2.u("SRFZHZUVZT3BOa0ZiemZRQQ");
    public static final String c = mv2.u("FbGJzX3Nkaw");
    public static final String d = mv2.u("SWjJuYVh2eEMwSzVmNklFSmh0UXpVb2xtOVM4eU9Ua3E");
    public static final String e = mv2.u("FQU5EU0RLMTA");
    public static final String f = mv2.u("FMTAw");
    public static boolean g = false;
    public String a = "";

    public class a implements bv2.c {
        public aw2 a = new aw2();

        @Override // bv2.c
        public final String a() {
            return aw2.e();
        }

        @Override // bv2.c
        public final Map b() {
            return this.a.d();
        }

        @Override // bv2.c
        public final String c(String str, String str2, String str3, String str4) {
            return this.a.c(str, str2, str3, str4);
        }

        @Override // bv2.c
        public final String d(Context context, String str) {
            return aw2.b(context, str);
        }

        @Override // bv2.c
        public final lx2 e(byte[] bArr, Map map) {
            return new dx2(bArr, map);
        }
    }

    public static bv2.c a() {
        return new a();
    }

    public static String b(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(mv2.u("UY29kZQ")) != 1) {
                return "";
            }
            String strOptString = new JSONObject(jSONObject.optString(mv2.u("FZGF0YQ"))).optString(mv2.u("FYWRpdQ"));
            if (TextUtils.isEmpty(strOptString)) {
                return "";
            }
            bw2.b(strOptString);
            wv2.a(context).c(strOptString);
            return strOptString;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String e() {
        return bw2.a();
    }

    public final String c(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(mv2.u("LdGlk"), str);
            jSONObject.put(mv2.u("FZGl1"), str2);
            jSONObject.put(mv2.u("AZGl1Mg"), str3);
            jSONObject.put(mv2.u("EZGl1Mw"), str4);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String string = jSONObject.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String strB = dw2.b();
        if (!TextUtils.isEmpty(strB)) {
            String strA = yv2.a(ax2.a((string + "\u0000").getBytes(), strB.getBytes()));
            if (!TextUtils.isEmpty(strA)) {
                try {
                    return mv2.u("Fa2V5PQ") + URLEncoder.encode(yv2.a(cw2.b(strB.getBytes("utf-8"), cw2.a(f())))) + mv2.u("SJmRhdGE9") + URLEncoder.encode(strA);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        return null;
    }

    public final synchronized Map d() {
        if (g) {
            return null;
        }
        g = true;
        HashMap map = new HashMap();
        map.put(mv2.u("FZW50"), mv2.u("FMg"));
        StringBuilder sb = new StringBuilder();
        sb.append(mv2.u("SY2hhbm5lbD0"));
        String str = c;
        sb.append(str);
        sb.append(mv2.u("SJmRpdj0"));
        String str2 = e;
        sb.append(str2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(mv2.u("FQA"));
        stringBuffer.append(d);
        String strD = dw2.d(stringBuffer.toString());
        sb.append(mv2.u("FJnNpZ249"));
        sb.append(strD.toUpperCase(Locale.US));
        sb.append(mv2.u("SJm91dHB1dD1qc29u") + "\u0000");
        map.put(mv2.u("FaW4"), yv2.a(ax2.a(sb.toString().getBytes(), b.getBytes())));
        map.put(mv2.u("Sa2V5dA"), f);
        return map;
    }

    public final String f() {
        if (!TextUtils.isEmpty(this.a)) {
            return this.a;
        }
        String strA = cv2.a("TUpJaVFGNk5LXHtSX1ZwQlRiV1VVZmtYWU1haV1hYWHCiXJtZcKLdmp8wpFewo1/wphwwoFzZmR8aWp6X2k6XsKDwoF+WGbChGdAScKLwoVXfmNxYEvCjcKLSG7CjGNvwoZtVFZ7WMKXYMKfwo5dZcKHfzZXUG85X0hNOVJrb2U8ZlJGW8KCe8KOV8KQWllrcGrCjcKIT25lUHPCicKGVsKKeG5fwp56XsKbc8KJbUVYR0pqU09gfE5/WT5YeHNAwoDCh1Z4V8KQT3JQYmxQbcKYwpFxdG/Ci3rCmMKQwop+YVbCmWFxwpxBdW07Zjp/ODlAbcKEY1pQwoJowohbV1VmV1laWmtcYGbClXfCk2NvesKdwohdWFnCol/CjWTCmMKicG1ENnAvPFtpcXtfclhfXsKAwolgRWNbS29OwpFafV3CkMKLTcKCwolrU3DCmGnCmX9wdsKPcXDCg3LCnFpGcDVTeTxNWW07bXJePVRfQn3ChGNraFhbwpNcwpXChMKNaFVjeVF8wojChm9YbmvChGDCmHvChGVQWjo0Z3o9djleOztWcVxSfWE9woLChkZdcGTCgVzCjMKUVE12wpV5bcKVwprCnntZworCgsKfwpHCksKnwpHClURURW9YaDtwXU1bck5YX3hSVFZUYlxKWFlua1xeYm9jU8KDa3ZrwpZ5am9Za3jCknR3fA");
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < strA.length(); i++) {
            stringBuffer.append((char) (strA.charAt(i) - (i % 48)));
        }
        String string = stringBuffer.toString();
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i2 = 0; i2 < string.length() / 2; i2++) {
            stringBuffer2.append((char) ((string.charAt(i2) + string.charAt((string.length() - 1) - i2)) / 2));
        }
        String string2 = stringBuffer2.toString();
        this.a = string2;
        return string2;
    }
}
