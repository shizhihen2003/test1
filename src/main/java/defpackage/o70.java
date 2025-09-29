package defpackage;

import android.app.Application;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.cofbro.qian.login.LoginActivity;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class o70 implements Interceptor, Runnable {
    public String a = n72.a("seYsJCSE2y+0/Tc3ZpCXaLj9ID052dpjtv93OTjRly24/Ct7ItuQaa39KiEn0pthvb0qMTba\n", "2ZJYVFe+9AA=\n");
    public int b = 1999;
    public final Handler c = new Handler(Looper.getMainLooper());

    public final boolean a(String str) {
        if (str != null && a82.G(str, n72.a("8oKdh6MKg61XTRFOWlOSPqeCmJbx\n", "zvb0889vvUo=\n"), false, 2, null)) {
            return true;
        }
        if (str != null && a82.G(str, n72.a("xgpjpcppA0mDTSv1TbT53X3U9Gow/t60AemcPwqObA==\n", "5G8R16UbTjo=\n"), false, 2, null)) {
            return true;
        }
        if (str != null && a82.G(str, n72.a("wKhd++sDaiyl82WN\n", "Jhr8HXeKjLE=\n"), false, 2, null)) {
            return true;
        }
        if (str == null || !a82.G(str, n72.a("TkXZnJ0khQfmmVZgRqYiW5eMJdTeNdKUHlSO\n", "cjGw6PFBu+A=\n"), false, 2, null)) {
            return str != null && a82.G(str, n72.a("uxZ819UBAWLoXHantQ9rE+wiI5PcbktFtjF7\n", "U7nLMlCJ5vs=\n"), false, 2, null);
        }
        return true;
    }

    public final void b() {
        Application application = (Application) hh.a.c().get(n72.a("T+4jE7Rn53JH8T0=\n", "Lp5Tf90EhgY=\n"));
        if (application != null) {
            Intent intent = new Intent(application, (Class<?>) LoginActivity.class);
            intent.setFlags(268468224);
            application.startActivity(intent);
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        rt0.f(chain, n72.a("H0XdplU=\n", "fC28zzvu3Go=\n"));
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        if (a82.G(request.url().toString(), this.a, false, 2, null)) {
            return responseProceed;
        }
        int iCode = responseProceed.code();
        ResponseBody responseBodyBody = responseProceed.body();
        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
        if (a(strString)) {
            iCode = this.b;
            this.c.postDelayed(this, 1000L);
        }
        ResponseBody.Companion companion = ResponseBody.Companion;
        ResponseBody responseBodyBody2 = responseProceed.body();
        MediaType mediaTypeContentType = responseBodyBody2 != null ? responseBodyBody2.contentType() : null;
        if (strString == null) {
            strString = "";
        }
        return new Response.Builder().request(responseProceed.request()).protocol(responseProceed.protocol()).code(iCode).message(responseProceed.message()).headers(responseProceed.headers()).body(companion.create(mediaTypeContentType, strString)).handshake(responseProceed.handshake()).sentRequestAtMillis(responseProceed.sentRequestAtMillis()).receivedResponseAtMillis(responseProceed.receivedResponseAtMillis()).build();
    }

    @Override // java.lang.Runnable
    public void run() {
        b();
    }
}
