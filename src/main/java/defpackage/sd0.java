package defpackage;

import defpackage.dd0;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

/* loaded from: classes2.dex */
public class sd0 implements yc0 {
    public URLConnection a;

    public static class a {
    }

    public static class b implements dd0.b {
        public b() {
            this(null);
        }

        @Override // dd0.b
        public yc0 a(String str) {
            return new sd0(str, (a) null);
        }

        public b(a aVar) {
        }
    }

    public sd0(String str, a aVar) {
        this(new URL(str), aVar);
    }

    @Override // defpackage.yc0
    public InputStream a() {
        return this.a.getInputStream();
    }

    @Override // defpackage.yc0
    public Map b() {
        return this.a.getHeaderFields();
    }

    @Override // defpackage.yc0
    public boolean c(String str, long j) {
        return false;
    }

    @Override // defpackage.yc0
    public int d() {
        URLConnection uRLConnection = this.a;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    @Override // defpackage.yc0
    public void e(String str, String str2) {
        this.a.addRequestProperty(str, str2);
    }

    @Override // defpackage.yc0
    public void execute() throws IOException {
        this.a.connect();
    }

    @Override // defpackage.yc0
    public String f(String str) {
        return this.a.getHeaderField(str);
    }

    @Override // defpackage.yc0
    public void g() throws IOException {
        try {
            this.a.getInputStream().close();
        } catch (IOException unused) {
        }
    }

    @Override // defpackage.yc0
    public boolean h(String str) throws ProtocolException {
        URLConnection uRLConnection = this.a;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        return true;
    }

    @Override // defpackage.yc0
    public Map i() {
        return this.a.getRequestProperties();
    }

    public sd0(URL url, a aVar) {
        this.a = url.openConnection();
    }
}
