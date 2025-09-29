package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class px2 {
    public Context a;
    public lv2 b;
    public String c;

    public px2(Context context, lv2 lv2Var, String str) {
        this.a = context.getApplicationContext();
        this.b = lv2Var;
        this.c = str;
    }

    public static String a(Context context, lv2 lv2Var, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("\"sdkversion\":\"");
            sb.append(lv2Var.f());
            sb.append("\",\"product\":\"");
            sb.append(lv2Var.a());
            sb.append("\",\"nt\":\"");
            sb.append(bv2.x(context));
            sb.append("\",\"details\":");
            sb.append(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    public final byte[] b() {
        return mv2.o(a(this.a, this.b, this.c));
    }
}
