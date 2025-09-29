package defpackage;

import android.content.Context;
import com.amap.api.col.p0002sl.b;
import defpackage.om1;
import okhttp3.HttpUrl;

/* loaded from: classes.dex */
public abstract class gu2 extends b {
    public gu2(Context context, Object obj) {
        super(context, obj);
    }

    public static String W(om1.e eVar) {
        if (eVar == null || eVar.a() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if ((eVar.a() & 1) != 0) {
            sb.append("children,");
        }
        if ((eVar.a() & 2) != 0) {
            sb.append("business,");
        }
        if ((eVar.a() & 4) != 0) {
            sb.append("indoor,");
        }
        if ((eVar.a() & 8) != 0) {
            sb.append("navi,");
        }
        if ((eVar.a() & 16) != 0) {
            sb.append("photos,");
        }
        if (sb.length() <= 0) {
            return null;
        }
        sb.replace(sb.length() - 1, sb.length(), "");
        return sb.toString();
    }

    public static boolean X(String str) {
        return str == null || str.equals("") || str.equals(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
    }
}
