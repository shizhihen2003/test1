package defpackage;

import android.content.Context;
import cn.leancloud.im.v2.Conversation;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class uv2 extends ev2 {
    public Context l;

    public uv2(Context context) {
        this.l = context;
        e(5000);
        l(5000);
    }

    @Override // defpackage.lx2
    public final String n() {
        return "core";
    }

    @Override // defpackage.lx2
    public final Map q() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        map.put("User-Agent", "AMAP SDK Android core 4.3.6");
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.3.6", "core"));
        map.put("logversion", "2.1");
        return map;
    }

    @Override // defpackage.lx2
    public final Map s() {
        HashMap map = new HashMap();
        map.put("key", yu2.j(this.l));
        String strA = av2.a();
        String strC = av2.c(this.l, strA, mv2.r(map));
        map.put(Conversation.PARAM_MESSAGE_QUERY_TIMESTAMP, strA);
        map.put("scode", strC);
        return map;
    }

    @Override // defpackage.lx2
    public final String t() {
        return dv2.a().h() ? "https://restapi.amap.com/rest/aaid/get" : "http://restapi.amap.com/rest/aaid/get";
    }
}
