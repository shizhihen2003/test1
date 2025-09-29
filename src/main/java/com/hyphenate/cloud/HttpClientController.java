package com.hyphenate.cloud;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import cn.leancloud.utils.FileUtil;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.hyphenate.chat.EMClient;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.UriUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes2.dex */
class HttpClientController {
    private static final String a = "HttpClientController";
    private static final String[] f = {"GET", "POST", "HEAD", "OPTIONS", "PUT", "DELETE", "TRACE"};
    private static int g = 60000;
    private static int h = 60000;
    private static final String i = UUID.randomUUID().toString();
    private static final String j = "--";
    private static final String k = "\r\n";
    private static final String l = "Android";
    private final Context b;
    private URL c;
    private HttpURLConnection d;
    private boolean e;

    public static class HttpParams {
        public boolean canRetry;
        public boolean isCheckSSL;
        public boolean isDefaultRetry;
        public boolean isDownloadFile;
        public boolean isNotUseToken;
        public boolean isTokenExceeded;
        public boolean isUploadFile;
        public int mConnectTimeout;
        public final Context mContext;
        public String mDownloadPath;
        public String mFileKey;
        public String mFilename;
        public String mLocalFileUri;
        public String mParamsString;
        public int mReadTimeout;
        public String mRequestMethod;
        public int mRetryTimes;
        public String mUrl;
        public int mPort = -1;
        public boolean followRedirect = true;
        public Map<String, String> mHeaders = new HashMap();
        public Map<String, String> mParams = new HashMap();

        public HttpParams(Context context) {
            this.mContext = context;
        }

        public void addFile(HttpClientController httpClientController, OutputStream outputStream, HttpCallback httpCallback) throws IOException {
            if (this.isUploadFile) {
                httpClientController.a(this.mFileKey, UriUtils.getLocalUriFromString(this.mLocalFileUri), this.mFilename, outputStream, httpCallback);
            }
        }

        public void apply(HttpClientController httpClientController) throws NumberFormatException, IOException {
            int i = this.mPort;
            if (i != -1) {
                httpClientController.a(this.mUrl, i);
            } else {
                httpClientController.a(this.mUrl);
            }
            httpClientController.b(this.mRequestMethod);
            if ("GET".equalsIgnoreCase(this.mRequestMethod) || "DELETE".equalsIgnoreCase(this.mRequestMethod)) {
                httpClientController.e();
            } else {
                httpClientController.f();
            }
            httpClientController.a(this.mConnectTimeout);
            httpClientController.b(this.mReadTimeout);
            httpClientController.b();
            if (!this.isNotUseToken) {
                httpClientController.a();
            }
            httpClientController.a(this.followRedirect);
            if (this.isUploadFile) {
                httpClientController.c();
                httpClientController.d();
            }
            if (this.isDownloadFile) {
                if (TextUtils.isEmpty(this.mDownloadPath)) {
                    throw new FileNotFoundException("file download path is empty");
                }
                checkDownloadProperty();
            }
            httpClientController.c(this.mUrl);
            checkToken();
            httpClientController.a(this.mHeaders);
        }

        public void checkDownloadProperty() {
            if (this.isDownloadFile) {
                this.mHeaders.put("Authorization", "Bearer " + EMClient.getInstance().getOptions().getAccessToken());
                this.mHeaders.put("Accept", FileUtil.DEFAULT_MIME_TYPE);
            }
        }

        public void checkToken() {
            if (this.mHeaders.keySet().contains("Authorization") && TextUtils.isEmpty(this.mHeaders.get("Authorization"))) {
                this.mHeaders.put("Authorization", "Bearer " + EMClient.getInstance().getOptions().getAccessToken());
            }
        }

        public HttpResponse getExceptionResponse(HttpClientController httpClientController, IOException iOException) throws IOException {
            if (httpClientController != null) {
                return httpClientController.a(iOException);
            }
            return null;
        }

        public String getRedirectionUrl(HttpClientController httpClientController) {
            return httpClientController.k();
        }

        public HttpResponse getResponse(HttpClientController httpClientController) throws IOException {
            return this.isDownloadFile ? httpClientController.j() : httpClientController.i();
        }
    }

    public static class SSLCustomSocketFactory extends SSLSocketFactory {
        private static final String KEY_PASS = "";
        private static final String TAG = "SSLCustomSocketFactory";
        private static final String[] TLS_SUPPORT_VERSION = {"TLSv1.1", "TLSv1.2"};
        static SSLSocketFactory mSocketFactory;
        static SSLContext sslContext;
        final SSLSocketFactory delegate;

        public SSLCustomSocketFactory(SSLSocketFactory sSLSocketFactory) {
            this.delegate = sSLSocketFactory;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x007d A[Catch: all -> 0x0081, PHI: r7
          0x007d: PHI (r7v4 java.io.InputStream) = (r7v3 java.io.InputStream), (r7v6 java.io.InputStream) binds: [B:26:0x008f, B:12:0x007b] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0081, blocks: (B:6:0x0007, B:7:0x002c, B:9:0x002f, B:13:0x007d, B:30:0x0097, B:31:0x009a, B:32:0x009b), top: B:42:0x0007, outer: #3 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static synchronized javax.net.ssl.SSLSocketFactory getSocketFactory() {
            /*
                Method dump skipped, instructions count: 239
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.hyphenate.cloud.HttpClientController.SSLCustomSocketFactory.getSocketFactory():javax.net.ssl.SSLSocketFactory");
        }

        private Socket patch(Socket socket) {
            if (socket instanceof SSLSocket) {
                ((SSLSocket) socket).setEnabledProtocols(TLS_SUPPORT_VERSION);
            }
            return socket;
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i) throws IOException {
            return patch(this.delegate.createSocket(str, i));
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getDefaultCipherSuites() {
            return this.delegate.getDefaultCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getSupportedCipherSuites() {
            return this.delegate.getSupportedCipherSuites();
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
            return patch(this.delegate.createSocket(str, i, inetAddress, i2));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i) throws IOException {
            return patch(this.delegate.createSocket(inetAddress, i));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
            return patch(this.delegate.createSocket(inetAddress, i, inetAddress2, i2));
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
            return patch(this.delegate.createSocket(socket, str, i, z));
        }
    }

    public HttpClientController(Context context) {
        this.b = context;
    }

    private String b(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : map.keySet()) {
            stringBuffer.append(j);
            stringBuffer.append(i);
            stringBuffer.append(k);
            stringBuffer.append("Content-Disposition: form-data; name=\"" + str + "\"");
            stringBuffer.append(k);
            stringBuffer.append("Content-Type: text/plain");
            stringBuffer.append(k);
            stringBuffer.append("Content-Length: " + map.get(str).length());
            stringBuffer.append(k);
            stringBuffer.append(k);
            stringBuffer.append(map.get(str));
            stringBuffer.append(k);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String k() {
        return this.d.getHeaderField("Location");
    }

    private String l() {
        return "\r\n--" + i + j + k;
    }

    public HttpResponse a(Exception exc) throws IOException {
        HttpResponse httpResponse = new HttpResponse();
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            httpResponse.code = httpURLConnection.getResponseCode();
            httpResponse.contentLength = this.d.getContentLength();
            httpResponse.errorStream = this.d.getErrorStream();
            this.d.disconnect();
        }
        httpResponse.exception = exc;
        return httpResponse;
    }

    public void c() {
        this.d.setRequestProperty("Charset", "UTF-8");
        this.d.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + i);
    }

    public void d() {
        this.d.setChunkedStreamingMode(0);
    }

    public void e() {
        this.d.setDoInput(true);
    }

    public void f() {
        this.d.setDoOutput(true);
        this.d.setDoInput(true);
        this.d.setUseCaches(false);
    }

    public HttpURLConnection g() {
        return this.d;
    }

    public HttpURLConnection h() throws IllegalStateException, IOException {
        b(false);
        this.d.connect();
        return this.d;
    }

    public HttpResponse i() throws IOException {
        InputStream errorStream;
        HttpResponse httpResponse = new HttpResponse();
        int responseCode = this.d.getResponseCode();
        httpResponse.code = responseCode;
        if (responseCode == 200) {
            httpResponse.contentLength = this.d.getContentLength();
            errorStream = this.d.getInputStream();
            httpResponse.inputStream = errorStream;
        } else {
            errorStream = this.d.getErrorStream();
            httpResponse.errorStream = errorStream;
        }
        httpResponse.content = a(errorStream);
        a(false, httpResponse);
        return httpResponse;
    }

    public HttpResponse j() throws IOException {
        HttpResponse httpResponse = new HttpResponse();
        httpResponse.code = this.d.getResponseCode();
        httpResponse.contentLength = this.d.getContentLength();
        httpResponse.inputStream = this.d.getInputStream();
        InputStream errorStream = this.d.getErrorStream();
        httpResponse.errorStream = errorStream;
        if (httpResponse.code != 200) {
            httpResponse.content = a(errorStream);
        }
        a(false, httpResponse);
        return httpResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        HttpClientConfig.checkAndProcessSSL(str, this.d);
    }

    public void b() {
        this.d.setRequestProperty("User-agent", HttpClientConfig.getDefaultUserAgent());
        this.d.setRequestProperty("Connection", "Keep-Alive");
    }

    private String a(InputStream inputStream) throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return sb.toString();
                }
                sb.append(line + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public void b(int i2) {
        if (i2 <= 0) {
            i2 = h;
        }
        this.d.setReadTimeout(i2);
    }

    private String a(String str, String str2, String str3, long j2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(k);
        stringBuffer.append(j);
        stringBuffer.append(i);
        stringBuffer.append(k);
        stringBuffer.append("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + str2 + "\"");
        stringBuffer.append(k);
        StringBuilder sb = new StringBuilder();
        sb.append("Content-Type: ");
        sb.append(str3);
        stringBuffer.append(sb.toString());
        stringBuffer.append(k);
        stringBuffer.append("Content-Length: " + j2);
        stringBuffer.append(k);
        stringBuffer.append(k);
        return stringBuffer.toString();
    }

    public void b(String str) throws ProtocolException {
        this.d.setRequestMethod(str);
    }

    private void b(boolean z) throws IllegalStateException {
    }

    public void a() {
        this.d.setRequestProperty("Authorization", "Bearer " + EMClient.getInstance().getOptions().getAccessToken());
    }

    public void a(int i2) {
        if (i2 <= 0) {
            i2 = g;
        }
        this.d.setConnectTimeout(i2);
    }

    public void a(Uri uri, OutputStream outputStream, HttpCallback httpCallback) throws IOException {
        a("file", uri, null, outputStream, httpCallback);
    }

    public void a(String str) throws NumberFormatException, IOException {
        a(str, -1);
    }

    public void a(String str, int i2) throws NumberFormatException, IOException {
        String strProcessUrl = HttpClientConfig.processUrl(HttpClientConfig.getFileRemoteUrl(str));
        URL url = new URL(strProcessUrl);
        String protocol = url.getProtocol();
        int port = url.getPort();
        if (port != -1) {
            i2 = port;
        }
        boolean z = false;
        if (strProcessUrl != null && strProcessUrl.toLowerCase().startsWith("https://")) {
            this.e = true;
            String[] strArrSplit = strProcessUrl.substring(8).split("\\.");
            if (strArrSplit.length > 3) {
                try {
                    int i3 = Integer.parseInt(strArrSplit[0]);
                    if (i3 < 0 || i3 > 255) {
                        throw new NumberFormatException();
                    }
                    int i4 = Integer.parseInt(strArrSplit[1]);
                    if (i4 < 0 || i4 > 255) {
                        throw new NumberFormatException();
                    }
                    int i5 = Integer.parseInt(strArrSplit[2]);
                    if (i5 < 0 || i5 > 255) {
                        throw new NumberFormatException();
                    }
                    if (strArrSplit[3].indexOf(58) != -1) {
                        String str2 = strArrSplit[3];
                        int i6 = Integer.parseInt(str2.substring(0, str2.indexOf(58)));
                        if (i6 < 0 || i6 > 255) {
                            throw new NumberFormatException();
                        }
                        String str3 = strArrSplit[3];
                        String strSubstring = str3.substring(str3.indexOf(58) + 1);
                        if (strSubstring.indexOf(47) != -1) {
                            strSubstring = strSubstring.substring(0, strSubstring.indexOf(47));
                        }
                        try {
                            i2 = Integer.parseInt(strSubstring);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                    z = true;
                } catch (NumberFormatException e2) {
                    e2.printStackTrace();
                }
            }
        }
        URL url2 = new URL(protocol, url.getHost(), i2, url.getFile());
        this.c = url2;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url2.openConnection();
        this.d = httpURLConnection;
        if (httpURLConnection instanceof HttpsURLConnection) {
            ((HttpsURLConnection) this.d).setSSLSocketFactory(new SSLCustomSocketFactory(z ? SSLCustomSocketFactory.getSocketFactory() : (SSLSocketFactory) SSLSocketFactory.getDefault()));
        }
    }

    public void a(String str, Uri uri, String str2, OutputStream outputStream, HttpCallback httpCallback) throws IOException {
        if (TextUtils.isEmpty(str)) {
            str = "file";
        }
        String str3 = str;
        if (!UriUtils.isFileExistByUri(this.b, uri)) {
            throw new FileNotFoundException("file not exist");
        }
        String fileNameByUri = UriUtils.getFileNameByUri(this.b, uri);
        String mimeType = UriUtils.getMimeType(this.b, uri);
        long fileLength = UriUtils.getFileLength(this.b, uri);
        outputStream.write(a(str3, !TextUtils.isEmpty(str2) ? str2 : fileNameByUri, mimeType, fileLength).getBytes());
        String filePath = UriUtils.getFilePath(this.b, uri);
        InputStream inputStreamOpenInputStream = null;
        try {
            inputStreamOpenInputStream = (TextUtils.isEmpty(filePath) || !new File(filePath).exists()) ? this.b.getContentResolver().openInputStream(uri) : new FileInputStream(new File(filePath));
            byte[] bArr = new byte[2048];
            long j2 = 0;
            while (true) {
                int i2 = inputStreamOpenInputStream.read(bArr);
                if (i2 == -1) {
                    inputStreamOpenInputStream.close();
                    outputStream.write(l().getBytes());
                    outputStream.flush();
                    return;
                } else {
                    outputStream.write(bArr, 0, i2);
                    j2 += i2;
                    if (httpCallback != null) {
                        httpCallback.onProgress(fileLength, j2);
                    }
                }
            }
        } catch (Throwable th) {
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            throw th;
        }
    }

    public void a(String str, OutputStream outputStream) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        outputStream.write(str.getBytes());
        outputStream.flush();
    }

    public void a(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.d.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public void a(Map<String, String> map, OutputStream outputStream) throws IOException {
        if (map == null || map.size() <= 0) {
            return;
        }
        String strB = b(map);
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        outputStream.write(strB.getBytes());
        outputStream.flush();
    }

    public void a(boolean z) {
        this.d.setInstanceFollowRedirects(z);
    }

    private void a(boolean z, HttpResponse httpResponse) {
        if (this.d == null || httpResponse == null || z) {
            return;
        }
        String str = a;
        EMLog.d(str, "response code: " + httpResponse.code);
        if (httpResponse.code != 200) {
            EMLog.d(str, "error message: " + httpResponse.content);
        }
    }
}
