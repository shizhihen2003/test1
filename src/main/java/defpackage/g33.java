package defpackage;

import android.content.Context;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.utils.FileUtil;
import com.alibaba.idst.nui.Constants;
import io.reactivex.annotations.SchedulerSupport;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes.dex */
public final class g33 {
    public static g33 g;
    public ex2 a;
    public Context b;
    public int c = 0;
    public int d = k33.f;
    public boolean e = false;
    public int f = 0;

    public g33(Context context) {
        this.a = null;
        this.b = null;
        try {
            dv2.a().c(context);
        } catch (Throwable unused) {
        }
        this.b = context;
        this.a = ex2.b();
    }

    public static g33 b(Context context) {
        if (g == null) {
            g = new g33(context);
        }
        return g;
    }

    public final mx2 a(h33 h33Var) throws xu2 {
        long jO = o33.o();
        mx2 mx2VarD = ex2.d(h33Var, this.e || o33.D(this.b));
        this.c = Long.valueOf(o33.o() - jO).intValue();
        return mx2VarD;
    }

    public final h33 c(Context context, byte[] bArr, String str) {
        String str2;
        try {
            HashMap map = new HashMap(16);
            h33 h33Var = new h33(context, k33.d());
            try {
                map.put("Content-Type", FileUtil.DEFAULT_MIME_TYPE);
                map.put("Accept-Encoding", "gzip");
                map.put("gzipped", Constants.ModeFullCloud);
                map.put("Connection", "Keep-Alive");
                map.put("User-Agent", "AMAP_Location_SDK_Android 4.7.0");
                map.put("KEY", yu2.j(context));
                map.put("enginever", "5.1");
                String strA = av2.a();
                String strC = av2.c(context, strA, "key=" + yu2.j(context));
                map.put(Conversation.PARAM_MESSAGE_QUERY_TIMESTAMP, strA);
                map.put("scode", strC);
                map.put("encr", Constants.ModeFullCloud);
                h33Var.Z(map);
                h33Var.V();
                h33Var.W(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "4.7.0", "loc", 3));
                h33Var.U();
                h33Var.Y(str);
                h33Var.a0(o33.l(bArr));
                h33Var.i(kv2.a(context));
                HashMap map2 = new HashMap(16);
                map2.put("output", "bin");
                map2.put("policy", "3103");
                int i = this.f;
                if (i == 0) {
                    map2.remove(SchedulerSupport.CUSTOM);
                } else {
                    if (i != 1) {
                        str2 = i == 2 ? "language:en" : "language:cn";
                        map2.remove(SchedulerSupport.CUSTOM);
                    }
                    map2.put(SchedulerSupport.CUSTOM, str2);
                }
                h33Var.X(map2);
                h33Var.e(this.d);
                h33Var.l(this.d);
                if ((!this.e && !o33.D(context)) || !str.startsWith("http:")) {
                    return h33Var;
                }
                h33Var.Y(h33Var.t().replace("https:", "https:"));
                return h33Var;
            } catch (Throwable unused) {
                return h33Var;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final void d(long j, boolean z) {
        try {
            this.e = z;
            try {
                dv2.a().e(z);
            } catch (Throwable unused) {
            }
            this.d = Long.valueOf(j).intValue();
            this.f = 0;
        } catch (Throwable th) {
            k33.b(th, "LocNetManager", "setOption");
        }
    }
}
