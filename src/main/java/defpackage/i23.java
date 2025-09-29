package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.idst.nui.Constants;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i23 {
    public static i23 h;
    public static long i;
    public File b;
    public String c;
    public Context d;
    public boolean e;
    public LinkedHashMap a = new LinkedHashMap();
    public String f = "";
    public String g = null;

    public i23(Context context) {
        this.c = null;
        Context applicationContext = context.getApplicationContext();
        this.d = applicationContext;
        String path = applicationContext.getFilesDir().getPath();
        if (this.c == null) {
            this.c = l23.d0(this.d);
        }
        try {
            this.b = new File(path, "reportRecorder");
        } catch (Throwable th) {
            f03.a(th);
        }
        f();
    }

    public static synchronized i23 a(Context context) {
        try {
            if (h == null) {
                h = new i23(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return h;
    }

    public final synchronized void b() {
        if (this.e) {
            g();
            this.e = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:3:0x0001, B:5:0x000b, B:14:0x002d, B:15:0x003c, B:17:0x0042, B:23:0x005f, B:24:0x0063, B:25:0x0067, B:27:0x006d, B:28:0x0079, B:32:0x0081, B:34:0x0088, B:37:0x0090, B:39:0x009c, B:41:0x00c6, B:43:0x00ce, B:45:0x00d5, B:46:0x00d8, B:40:0x00b9, B:10:0x0019, B:12:0x0023, B:18:0x0048), top: B:59:0x0001, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void c(com.amap.api.location.AMapLocation r7) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i23.c(com.amap.api.location.AMapLocation):void");
    }

    public final synchronized void d() {
        try {
            if (e(this.d)) {
                for (Map.Entry entry : this.a.entrySet()) {
                    try {
                        if (!this.f.equals(entry.getKey())) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("param_long_first", entry.getKey());
                            jSONObject.put("param_long_second", entry.getValue());
                            j23.n(this.d, "O023", jSONObject);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final boolean e(Context context) {
        if (this.g == null) {
            this.g = k23.e(context, "pref", "lastavedate", Constants.ModeFullMix);
        }
        if (this.g.equals(this.f)) {
            return false;
        }
        SharedPreferences.Editor editorC = k23.c(context, "pref");
        k23.j(editorC, "lastavedate", this.f);
        k23.f(editorC);
        this.g = this.f;
        return true;
    }

    public final synchronized void f() {
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            try {
                this.f = new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
                Iterator it = l23.k(this.b).iterator();
                while (it.hasNext()) {
                    try {
                        try {
                            String[] strArrSplit = new String(r13.h(cv2.g((String) it.next()), this.c), "UTF-8").split(",");
                            if (strArrSplit != null && strArrSplit.length > 1) {
                                this.a.put(strArrSplit[0], Long.valueOf(Long.parseLong(strArrSplit[1])));
                            }
                        } catch (UnsupportedEncodingException e) {
                            e.printStackTrace();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public final void g() {
        try {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : this.a.entrySet()) {
                try {
                    sb.append(cv2.f(r13.e((((String) entry.getKey()) + "," + entry.getValue()).getBytes("UTF-8"), this.c)) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
            String string = sb.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            l23.l(this.b, string);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
