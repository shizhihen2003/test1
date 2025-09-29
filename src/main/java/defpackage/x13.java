package defpackage;

import android.content.Context;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.utils.FileUtil;
import com.alibaba.idst.nui.Constants;
import defpackage.lx2;
import io.reactivex.annotations.SchedulerSupport;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes.dex */
public final class x13 {
    public static x13 f;
    public ex2 a;
    public Context b;
    public int c = d23.j;
    public boolean d = false;
    public int e = 0;

    public x13(Context context) {
        this.a = null;
        this.b = null;
        try {
            dv2.a().c(context);
        } catch (Throwable unused) {
        }
        this.b = context;
        this.a = ex2.b();
    }

    public static x13 c(Context context) {
        if (f == null) {
            f = new x13(context);
        }
        return f;
    }

    public final mx2 a(y13 y13Var) {
        if (this.d) {
            y13Var.h(lx2.c.HTTPS);
        }
        return ex2.h(y13Var);
    }

    public final String b(Context context, double d, double d2) {
        try {
            HashMap map = new HashMap(16);
            y13 y13Var = new y13(context, d23.m());
            map.clear();
            map.put("Content-Type", "application/x-www-form-urlencoded");
            map.put("Connection", "Keep-Alive");
            map.put("User-Agent", "AMAP_Location_SDK_Android 6.4.0");
            HashMap map2 = new HashMap(16);
            map2.put(SchedulerSupport.CUSTOM, "26260A1F00020002");
            map2.put("key", yu2.j(context));
            int i = this.e;
            if (i == 0) {
                map2.remove("language");
            } else if (i == 1) {
                map2.put("language", "zh-CN");
            } else if (i != 2) {
                map2.remove("language");
            } else {
                map2.put("language", "en");
            }
            map2.put("curLocationType", l23.e0(this.b) ? "coarseLoc" : "fineLoc");
            String strA = av2.a();
            String strC = av2.c(context, strA, mv2.r(map2));
            map2.put(Conversation.PARAM_MESSAGE_QUERY_TIMESTAMP, strA);
            map2.put("scode", strC);
            y13Var.Z(("output=json&radius=1000&extensions=all&location=" + d2 + "," + d).getBytes("UTF-8"));
            y13Var.b0(false);
            y13Var.Y(true);
            y13Var.U(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.4.0", "loc", 3));
            y13Var.V(map2);
            y13Var.X(map);
            y13Var.i(kv2.a(context));
            y13Var.e(d23.j);
            y13Var.l(d23.j);
            try {
                y13Var.a0("http://dualstack-arestapi.amap.com/v3/geocode/regeo");
                y13Var.W("http://restsdk.amap.com/v3/geocode/regeo");
                if (this.d) {
                    y13Var.h(lx2.c.HTTPS);
                }
                return new String(ex2.h(y13Var).a, "utf-8");
            } catch (Throwable th) {
                d23.h(th, "LocNetManager", "post");
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public final y13 d(Context context, byte[] bArr, String str, String str2, boolean z) {
        try {
            HashMap map = new HashMap(16);
            y13 y13Var = new y13(context, d23.m());
            try {
                map.put("Content-Type", FileUtil.DEFAULT_MIME_TYPE);
                map.put("Accept-Encoding", "gzip");
                map.put("gzipped", Constants.ModeFullCloud);
                map.put("Connection", "Keep-Alive");
                map.put("User-Agent", "AMAP_Location_SDK_Android 6.4.0");
                map.put("KEY", yu2.j(context));
                map.put("enginever", d23.a);
                String strA = av2.a();
                String strC = av2.c(context, strA, "key=" + yu2.j(context));
                map.put(Conversation.PARAM_MESSAGE_QUERY_TIMESTAMP, strA);
                map.put("scode", strC);
                if (Double.valueOf(d23.a).doubleValue() >= 5.3d) {
                    map.put("aps_s_src", "openapi");
                }
                map.put("encr", Constants.ModeFullCloud);
                y13Var.X(map);
                String str3 = z ? "loc" : "locf";
                y13Var.b0(true);
                y13Var.U(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.4.0", str3, 3));
                y13Var.Y(z);
                y13Var.W(str);
                y13Var.a0(str2);
                y13Var.c0(l23.w(bArr));
                y13Var.i(kv2.a(context));
                HashMap map2 = new HashMap(16);
                map2.put("output", "bin");
                map2.put("policy", "3103");
                int i = this.e;
                if (i == 0) {
                    map2.remove(SchedulerSupport.CUSTOM);
                } else if (i == 1) {
                    map2.put(SchedulerSupport.CUSTOM, "language:cn");
                } else if (i != 2) {
                    map2.remove(SchedulerSupport.CUSTOM);
                } else {
                    map2.put(SchedulerSupport.CUSTOM, "language:en");
                }
                y13Var.V(map2);
                y13Var.e(this.c);
                y13Var.l(this.c);
                if (!this.d) {
                    return y13Var;
                }
                y13Var.h(lx2.c.HTTPS);
                return y13Var;
            } catch (Throwable unused) {
                return y13Var;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final void e(long j, boolean z, int i) {
        try {
            this.d = z;
            this.c = Long.valueOf(j).intValue();
            this.e = i;
        } catch (Throwable th) {
            d23.h(th, "LocNetManager", "setOption");
        }
    }
}
