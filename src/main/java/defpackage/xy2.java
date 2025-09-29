package defpackage;

import android.util.Base64;
import cn.leancloud.utils.FileUtil;
import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public abstract class xy2 {
    public static boolean a(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        try {
            g03 g03Var = new g03();
            g03Var.b.put("Content-Type", FileUtil.DEFAULT_MIME_TYPE);
            g03Var.b.put("aps_c_src", Base64.encodeToString(g03.a().getBytes(), 2));
            g03Var.b.put("aps_c_key", Base64.encodeToString(g03.b().getBytes(), 2));
            g03Var.d = bArr;
            if (oy2.a) {
                g03Var.a = "http://cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&";
            } else {
                g03Var.a = (oy2.b ? "https://" : "http://") + "cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&";
            }
            h03 h03VarA = uz2.c().a(g03Var);
            byte[] bArr2 = (h03VarA == null || h03VarA.a != 200) ? null : h03VarA.c;
            if (bArr2 != null) {
                return "true".equals(new String(bArr2, StandardCharsets.UTF_8));
            }
            return false;
        } catch (Exception e) {
            f03.a(e);
            return false;
        }
    }
}
