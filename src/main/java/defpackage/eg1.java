package defpackage;

import okhttp3.OkHttpClient;

/* loaded from: classes2.dex */
public class eg1 {
    public static final eg1 b = new eg1();
    public OkHttpClient a;

    public OkHttpClient a() {
        if (this.a == null) {
            this.a = new OkHttpClient();
        }
        return this.a;
    }
}
