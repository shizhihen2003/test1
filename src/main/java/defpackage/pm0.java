package defpackage;

import android.text.TextUtils;
import android.util.Log;
import defpackage.jz;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* loaded from: classes.dex */
public class pm0 implements jz {
    public static final b g = new a();
    public final wj0 a;
    public final int b;
    public final b c;
    public HttpURLConnection d;
    public InputStream e;
    public volatile boolean f;

    public static class a implements b {
        @Override // pm0.b
        public HttpURLConnection a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    public interface b {
        HttpURLConnection a(URL url);
    }

    public pm0(wj0 wj0Var, int i) {
        this(wj0Var, i, g);
    }

    public static int f(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException unused) {
            return -1;
        }
    }

    public static boolean h(int i) {
        return i / 100 == 2;
    }

    public static boolean i(int i) {
        return i / 100 == 3;
    }

    @Override // defpackage.jz
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.jz
    public void b() throws IOException {
        InputStream inputStream = this.e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jz
    public void c(po1 po1Var, jz.a aVar) {
        StringBuilder sb;
        String str = "HttpUrlFetcher";
        long jB = v31.b();
        try {
            try {
                aVar.f(j(this.a.h(), 0, null, this.a.e()));
                str = str;
            } catch (IOException e) {
                aVar.d(e);
                str = str;
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    sb = new StringBuilder();
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                double dA = v31.a(jB);
                sb.append(dA);
                str = dA;
            }
        } catch (Throwable th) {
            if (Log.isLoggable(str, 2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Finished http url fetcher fetch in ");
                sb2.append(v31.a(jB));
            }
            throw th;
        }
    }

    @Override // defpackage.jz
    public void cancel() {
        this.f = true;
    }

    public final HttpURLConnection d(URL url, Map map) throws nm0 {
        try {
            HttpURLConnection httpURLConnectionA = this.c.a(url);
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnectionA.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnectionA.setConnectTimeout(this.b);
            httpURLConnectionA.setReadTimeout(this.b);
            httpURLConnectionA.setUseCaches(false);
            httpURLConnectionA.setDoInput(true);
            httpURLConnectionA.setInstanceFollowRedirects(false);
            return httpURLConnectionA;
        } catch (IOException e) {
            throw new nm0("URL.openConnection threw", 0, e);
        }
    }

    @Override // defpackage.jz
    public mz e() {
        return mz.REMOTE;
    }

    public final InputStream g(HttpURLConnection httpURLConnection) throws nm0 {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.e = rw.b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Got non empty content encoding: ");
                    sb.append(httpURLConnection.getContentEncoding());
                }
                this.e = httpURLConnection.getInputStream();
            }
            return this.e;
        } catch (IOException e) {
            throw new nm0("Failed to obtain InputStream", f(httpURLConnection), e);
        }
    }

    public final InputStream j(URL url, int i, URL url2, Map map) throws IOException {
        if (i >= 5) {
            throw new nm0("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new nm0("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionD = d(url, map);
        this.d = httpURLConnectionD;
        try {
            httpURLConnectionD.connect();
            this.e = this.d.getInputStream();
            if (this.f) {
                return null;
            }
            int iF = f(this.d);
            if (h(iF)) {
                return g(this.d);
            }
            if (!i(iF)) {
                if (iF == -1) {
                    throw new nm0(iF);
                }
                try {
                    throw new nm0(this.d.getResponseMessage(), iF);
                } catch (IOException e) {
                    throw new nm0("Failed to get a response message", iF, e);
                }
            }
            String headerField = this.d.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new nm0("Received empty or null redirect url", iF);
            }
            try {
                URL url3 = new URL(url, headerField);
                b();
                return j(url3, i + 1, url, map);
            } catch (MalformedURLException e2) {
                throw new nm0("Bad redirect url: " + headerField, iF, e2);
            }
        } catch (IOException e3) {
            throw new nm0("Failed to connect or obtain data", f(this.d), e3);
        }
    }

    public pm0(wj0 wj0Var, int i, b bVar) {
        this.a = wj0Var;
        this.b = i;
        this.c = bVar;
    }
}
