package defpackage;

import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes.dex */
public abstract class ev2 extends lx2 {
    @Override // defpackage.lx2
    public String m() {
        if (TextUtils.isEmpty(t())) {
            return t();
        }
        String strT = t();
        Uri uri = Uri.parse(strT);
        if (uri.getAuthority().startsWith("dualstack-")) {
            return strT;
        }
        if (uri.getAuthority().startsWith("restsdk.amap.com")) {
            return uri.buildUpon().authority("dualstack-arestapi.amap.com").build().toString();
        }
        return uri.buildUpon().authority("dualstack-" + uri.getAuthority()).build().toString();
    }
}
