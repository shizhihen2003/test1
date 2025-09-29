package com.amap.api.col.p0002sl;

import android.content.Context;
import defpackage.au2;
import defpackage.av2;
import defpackage.h22;
import defpackage.wt2;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class b extends wt2 {
    public b(Context context, Object obj) {
        super(context, obj);
    }

    public static String U(String str) {
        String[] strArrSplit = str.split("&");
        Arrays.sort(strArrSplit);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : strArrSplit) {
            stringBuffer.append(V(str2));
            stringBuffer.append("&");
        }
        String string = stringBuffer.toString();
        return string.length() > 1 ? (String) string.subSequence(0, string.length() - 1) : str;
    }

    public static String V(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            au2.d(e, "ProtocalHandler", "strReEncoder");
            return "";
        } catch (Exception e2) {
            au2.d(e2, "ProtocalHandler", "strReEncoderException");
            return "";
        }
    }

    public static String k(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            au2.d(e, "ProtocalHandler", "strEncoderUnsupportedEncodingException");
            return "";
        } catch (Exception e2) {
            au2.d(e2, "ProtocalHandler", "strEncoderException");
            return "";
        }
    }

    public abstract String T();

    @Override // defpackage.lx2
    public Map q() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put("User-Agent", "AMAP SDK Android Search 9.7.0");
        map.put("X-INFO", av2.i(this.p));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "9.7.0", "sea"));
        map.put("logversion", "2.1");
        return map;
    }

    @Override // defpackage.lx2
    public Map s() {
        return null;
    }

    @Override // defpackage.lx2
    public byte[] u() {
        try {
            String strT = T();
            StringBuffer stringBuffer = new StringBuffer();
            if (strT != null) {
                stringBuffer.append(strT);
                stringBuffer.append("&");
            }
            stringBuffer.append("language=");
            stringBuffer.append(h22.b().c());
            String string = stringBuffer.toString();
            String strU = U(string);
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(string);
            String strA = av2.a();
            stringBuffer2.append("&ts=".concat(String.valueOf(strA)));
            stringBuffer2.append("&scode=" + av2.c(this.p, strA, strU));
            return stringBuffer2.toString().getBytes("utf-8");
        } catch (Throwable th) {
            au2.d(th, "ProtocalHandler", "getEntity");
            return null;
        }
    }
}
