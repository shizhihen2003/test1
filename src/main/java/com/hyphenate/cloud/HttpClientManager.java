package com.hyphenate.cloud;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.chaquo.python.internal.Common;
import com.facebook.common.util.UriUtil;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.adapter.EMARHttpCallback;
import com.hyphenate.cloud.HttpClientController;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.EMPrivateConstant;
import com.hyphenate.util.NetUtils;
import com.hyphenate.util.UriUtils;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class HttpClientManager {
    private static int HIGH_SPEED_DOWNLOAD_BUF_SIZE = 30720;
    public static String Method_DELETE = "DELETE";
    public static String Method_GET = "GET";
    public static String Method_POST = "POST";
    public static String Method_PUT = "PUT";
    private static final int REQUEST_FAILED_CODE = 408;
    private static final String TAG = "HttpClientManager";
    private static volatile boolean isRetring = false;
    public static final int max_retries_times_on_connection_refused = 3;
    private static final int max_retry_times_on_connection_refused = 20;
    private static final int retriveInterval = 120000;
    private static volatile long retrivedTokenTime;

    public static class Builder {
        private final HttpClientController.HttpParams p;

        public Builder() {
            this(EMClient.getInstance().getContext());
        }

        private void asyncExecuteFile(final HttpCallback httpCallback) {
            new Thread() { // from class: com.hyphenate.cloud.HttpClientManager.Builder.3
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws NumberFormatException {
                    Builder.this.executeFile(httpCallback);
                }
            }.start();
        }

        private void asyncExecuteNormal(final HttpCallback httpCallback) {
            new Thread() { // from class: com.hyphenate.cloud.HttpClientManager.Builder.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws NumberFormatException {
                    Builder.this.executeNormal(httpCallback);
                }
            }.start();
        }

        private HttpResponse download(HttpResponse httpResponse, HttpCallback httpCallback) throws IllegalStateException, IOException {
            HttpClientController.HttpParams httpParams = this.p;
            String filePath = UriUtils.getFilePath(httpParams.mContext, httpParams.mDownloadPath);
            if (!TextUtils.isEmpty(filePath)) {
                File file = new File(filePath);
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
            }
            if ((this.p.mDownloadPath.startsWith(UriUtil.LOCAL_CONTENT_SCHEME) ? HttpClientManager.onDownloadCompleted(httpResponse, UriUtils.getLocalUriFromString(this.p.mLocalFileUri), httpCallback) : HttpClientManager.onDownloadCompleted(httpResponse, filePath, httpCallback)) > 0) {
                if (httpCallback != null) {
                    EMLog.e(HttpClientManager.TAG, "download successfully");
                    httpCallback.onSuccess("download successfully");
                }
                return httpResponse;
            }
            if (httpCallback != null) {
                httpCallback.onError(HttpClientManager.REQUEST_FAILED_CODE, "downloaded content size is zero!");
            }
            httpResponse.code = HttpClientManager.REQUEST_FAILED_CODE;
            httpResponse.content = "downloaded content size is zero!";
            return httpResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public HttpResponse executeFile(HttpCallback httpCallback) throws NumberFormatException {
            HttpResponse httpResponse;
            try {
                httpResponse = executePrivate(httpCallback);
                try {
                    int i = httpResponse.code;
                    if (i != 401) {
                        return httpResponse;
                    }
                    if (System.currentTimeMillis() - EMHttpClient.getInstance().chatConfig().o() <= 600000) {
                        if (httpCallback != null) {
                            httpCallback.onError(i, "unauthorized file");
                        }
                        httpResponse.content = "unauthorized file";
                    }
                    HttpClientController.HttpParams httpParams = this.p;
                    if (!httpParams.canRetry || httpParams.mRetryTimes <= 0) {
                        return httpResponse;
                    }
                    String strM = EMHttpClient.getInstance().chatConfig().m();
                    HttpClientController.HttpParams httpParams2 = this.p;
                    httpParams2.mUrl = HttpClientManager.getNewHost(httpParams2.mUrl, strM);
                    this.p.mRetryTimes--;
                    return executeFile(httpCallback);
                } catch (IOException e) {
                    e = e;
                    String message = e.getMessage() != null ? e.getMessage() : this.p.isUploadFile ? "failed to upload the file" : "failed to download file";
                    EMLog.e(HttpClientManager.TAG, "error execute:" + message);
                    if (message.toLowerCase().contains(EMPrivateConstant.CONNECTION_REFUSED) && NetUtils.hasNetwork(this.p.mContext)) {
                        HttpClientController.HttpParams httpParams3 = this.p;
                        if (!httpParams3.isDefaultRetry) {
                            httpParams3.isDefaultRetry = true;
                            httpParams3.mRetryTimes = 20;
                            httpParams3.canRetry = true;
                            String strM2 = EMHttpClient.getInstance().chatConfig().m();
                            HttpClientController.HttpParams httpParams4 = this.p;
                            httpParams4.mUrl = HttpClientManager.getNewHost(httpParams4.mUrl, strM2);
                        } else if (httpParams3.canRetry && httpParams3.mRetryTimes > 0) {
                            String strM3 = EMHttpClient.getInstance().chatConfig().m();
                            HttpClientController.HttpParams httpParams5 = this.p;
                            httpParams5.mUrl = HttpClientManager.getNewHost(httpParams5.mUrl, strM3);
                            this.p.mRetryTimes--;
                        }
                        return executeFile(httpCallback);
                    }
                    if (httpResponse == null) {
                        httpResponse = new HttpResponse();
                    }
                    if (httpResponse.code == 0) {
                        httpResponse.code = HttpClientManager.REQUEST_FAILED_CODE;
                    }
                    httpResponse.content = message;
                    if (httpCallback != null) {
                        httpCallback.onError(httpResponse.code, message);
                    }
                    return httpResponse;
                }
            } catch (IOException e2) {
                e = e2;
                httpResponse = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public HttpResponse executeNormal(HttpCallback httpCallback) throws NumberFormatException {
            HttpResponse httpResponse;
            int i;
            int i2;
            try {
                httpResponse = executePrivate(httpCallback);
                try {
                    if (httpResponse.code != 200) {
                        HttpClientController.HttpParams httpParams = this.p;
                        if (httpParams.canRetry && (i2 = httpParams.mRetryTimes) > 0) {
                            httpParams.mRetryTimes = i2 - 1;
                            return executeNormal(httpCallback);
                        }
                    }
                    return httpResponse;
                } catch (IOException e) {
                    e = e;
                    String message = e.getMessage() != null ? e.getMessage() : "failed to request";
                    EMLog.e(HttpClientManager.TAG, "error execute:" + message);
                    HttpClientController.HttpParams httpParams2 = this.p;
                    if (httpParams2.canRetry && (i = httpParams2.mRetryTimes) > 0) {
                        httpParams2.mRetryTimes = i - 1;
                        return executeNormal(httpCallback);
                    }
                    if (httpResponse == null) {
                        httpResponse = new HttpResponse();
                    }
                    if (httpResponse.code == 0) {
                        httpResponse.code = HttpClientManager.REQUEST_FAILED_CODE;
                    }
                    httpResponse.content = message;
                    if (httpCallback != null) {
                        httpCallback.onError(httpResponse.code, message);
                    }
                    return httpResponse;
                }
            } catch (IOException e2) {
                e = e2;
                httpResponse = null;
            }
        }

        private HttpResponse executePrivate(HttpCallback httpCallback) throws NumberFormatException, IOException {
            boolean z;
            int i;
            try {
                HttpClientController httpClientControllerBuild = build();
                HttpURLConnection httpURLConnectionH = httpClientControllerBuild.h();
                if (httpURLConnectionH.getDoOutput()) {
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnectionH.getOutputStream());
                    httpClientControllerBuild.a(this.p.mParamsString, dataOutputStream);
                    httpClientControllerBuild.a(this.p.mParams, dataOutputStream);
                    try {
                        this.p.addFile(httpClientControllerBuild, dataOutputStream, httpCallback);
                        z = false;
                    } catch (IOException e) {
                        if (TextUtils.isEmpty(e.getMessage()) || !e.getMessage().contains("Connection reset")) {
                            throw e;
                        }
                        z = true;
                    } finally {
                        dataOutputStream.close();
                    }
                } else {
                    z = false;
                }
                HttpResponse response = this.p.getResponse(httpClientControllerBuild);
                if (z && (i = response.code) != 413) {
                    if (httpCallback != null) {
                        httpCallback.onError(i, "Connection reset but not 413");
                    }
                    response.content = "Connection reset but not 413";
                }
                int i2 = response.code;
                if (i2 == 200) {
                    if (httpCallback != null) {
                        httpCallback.onSuccess(response.content);
                    }
                    if (this.p.isDownloadFile) {
                        return download(response, httpCallback);
                    }
                } else if (httpCallback != null) {
                    httpCallback.onError(i2, response.content);
                }
                return response;
            } catch (IOException e2) {
                e2.printStackTrace();
                EMLog.e(HttpClientManager.TAG, "error message = " + e2.getMessage());
                throw e2;
            } catch (IllegalStateException e3) {
                e3.printStackTrace();
                EMLog.e(HttpClientManager.TAG, "error message = " + e3.getMessage());
                throw e3;
            }
        }

        public void asyncExecute(HttpCallback httpCallback) {
            HttpClientController.HttpParams httpParams = this.p;
            if (httpParams.isUploadFile || httpParams.isDownloadFile) {
                asyncExecuteFile(httpCallback);
            } else {
                asyncExecuteNormal(httpCallback);
            }
        }

        public HttpClientController build() throws NumberFormatException, IOException {
            HttpClientController httpClientController = new HttpClientController(this.p.mContext);
            this.p.apply(httpClientController);
            return httpClientController;
        }

        public Builder checkAndProcessSSL(boolean z) {
            this.p.isCheckSSL = z;
            return this;
        }

        public Builder delete() {
            this.p.mRequestMethod = "DELETE";
            return this;
        }

        public Builder downloadFile(String str) {
            HttpClientController.HttpParams httpParams = this.p;
            httpParams.mRequestMethod = "GET";
            httpParams.mDownloadPath = str;
            httpParams.isDownloadFile = true;
            return this;
        }

        public int execute(StringBuilder sb, final EMARHttpCallback eMARHttpCallback) throws NumberFormatException {
            HttpResponse httpResponseExecutePrivate = null;
            try {
                httpResponseExecutePrivate = executePrivate(new HttpCallback() { // from class: com.hyphenate.cloud.HttpClientManager.Builder.1
                    @Override // com.hyphenate.cloud.HttpCallback
                    public void onError(int i, String str) {
                    }

                    @Override // com.hyphenate.cloud.HttpCallback
                    public void onProgress(long j, long j2) {
                        EMARHttpCallback eMARHttpCallback2 = eMARHttpCallback;
                        if (eMARHttpCallback2 != null) {
                            eMARHttpCallback2.onProgress(j, j2);
                        }
                    }

                    @Override // com.hyphenate.cloud.HttpCallback
                    public void onSuccess(String str) {
                    }
                });
                int i = httpResponseExecutePrivate.code;
                if (sb != null) {
                    try {
                        sb.append(httpResponseExecutePrivate.content);
                    } catch (Exception unused) {
                        EMLog.e(HttpClientManager.TAG, "json parse exception remotefilepath:" + this.p.mUrl);
                    }
                }
                return i;
            } catch (IOException e) {
                String message = e.getMessage() != null ? e.getMessage() : "failed to upload the files";
                EMLog.e(HttpClientManager.TAG, "error asyncExecute:" + message);
                if (message.toLowerCase().contains(EMPrivateConstant.CONNECTION_REFUSED) && NetUtils.hasNetwork(this.p.mContext)) {
                    HttpClientController.HttpParams httpParams = this.p;
                    if (httpParams.canRetry && httpParams.mRetryTimes > 0) {
                        String strM = EMHttpClient.getInstance().chatConfig().m();
                        HttpClientController.HttpParams httpParams2 = this.p;
                        httpParams2.mUrl = HttpClientManager.getNewHost(httpParams2.mUrl, strM);
                        HttpClientController.HttpParams httpParams3 = this.p;
                        httpParams3.mRetryTimes--;
                        EMLog.d(HttpClientManager.TAG, "重试中。。。");
                        return execute(sb, eMARHttpCallback);
                    }
                }
                if (sb != null) {
                    try {
                        sb.append(message);
                    } catch (Exception unused2) {
                    }
                }
                if (httpResponseExecutePrivate != null) {
                    return httpResponseExecutePrivate.code;
                }
                EMLog.e(HttpClientManager.TAG, e.getMessage());
                return HttpClientManager.REQUEST_FAILED_CODE;
            }
        }

        public Builder followRedirect(boolean z) {
            this.p.followRedirect = z;
            return this;
        }

        public Builder get() {
            this.p.mRequestMethod = "GET";
            return this;
        }

        public Builder isCanRetry(boolean z) {
            this.p.canRetry = z;
            return this;
        }

        public Builder post() {
            this.p.mRequestMethod = "POST";
            return this;
        }

        public Builder put() {
            this.p.mRequestMethod = "PUT";
            return this;
        }

        public Builder setConnectTimeout(int i) {
            this.p.mConnectTimeout = i;
            return this;
        }

        public Builder setDownloadPath(String str) {
            this.p.mDownloadPath = str;
            return this;
        }

        public Builder setFileKey(String str) {
            this.p.mFileKey = str;
            return this;
        }

        public Builder setFilename(String str) {
            this.p.mFilename = str;
            return this;
        }

        public Builder setHeader(String str, String str2) {
            this.p.mHeaders.put(str, str2);
            return this;
        }

        public Builder setHeaders(Map<String, String> map) {
            this.p.mHeaders.putAll(map);
            return this;
        }

        public Builder setLocalFilePath(String str) {
            this.p.mLocalFileUri = str;
            return this;
        }

        public Builder setParam(String str, String str2) {
            this.p.mParams.put(str, str2);
            return this;
        }

        public Builder setParams(String str) {
            this.p.mParamsString = str;
            return this;
        }

        public Builder setReadTimeout(int i) {
            this.p.mReadTimeout = i;
            return this;
        }

        public Builder setRequestMethod(String str) {
            this.p.mRequestMethod = str;
            return this;
        }

        public Builder setRetryTimes(int i) {
            HttpClientController.HttpParams httpParams = this.p;
            httpParams.canRetry = true;
            httpParams.mRetryTimes = i;
            return this;
        }

        public Builder setUrl(String str) {
            this.p.mUrl = str;
            return this;
        }

        public Builder uploadFile(String str) {
            HttpClientController.HttpParams httpParams = this.p;
            httpParams.mRequestMethod = "POST";
            httpParams.mLocalFileUri = str;
            httpParams.isUploadFile = true;
            return this;
        }

        public Builder withToken(boolean z) {
            this.p.isNotUseToken = !z;
            return this;
        }

        public Builder(Context context) {
            this.p = new HttpClientController.HttpParams(context);
        }

        public HttpResponse execute() {
            return execute(null);
        }

        public Builder setParams(Map<String, String> map) {
            this.p.mParams.putAll(map);
            return this;
        }

        public Builder setUrl(String str, int i) {
            HttpClientController.HttpParams httpParams = this.p;
            httpParams.mUrl = str;
            httpParams.mPort = i;
            return this;
        }

        public Builder uploadFile(String str, String str2, String str3) {
            HttpClientController.HttpParams httpParams = this.p;
            httpParams.mRequestMethod = "POST";
            httpParams.mLocalFileUri = str;
            httpParams.mFilename = str2;
            httpParams.mFileKey = str3;
            httpParams.isUploadFile = true;
            return this;
        }

        public HttpResponse execute(HttpCallback httpCallback) {
            HttpClientController.HttpParams httpParams = this.p;
            return (httpParams.isUploadFile || httpParams.isDownloadFile) ? executeFile(httpCallback) : executeNormal(httpCallback);
        }
    }

    public static int downloadFile(String str, String str2, Map<String, String> map, EMARHttpCallback eMARHttpCallback) {
        return new Builder(EMClient.getInstance().getContext()).downloadFile(str2).setConnectTimeout(HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT).setUrl(str).setHeaders(map).execute(null, eMARHttpCallback);
    }

    public static String getNewHost(String str, String str2) {
        return HttpClientConfig.getNewHost(str, str2);
    }

    public static HttpResponse httpExecute(String str, Map<String, String> map, String str2, String str3) throws IOException {
        return httpExecute(str, map, str2, str3, HttpClientConfig.getTimeout(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long onDownloadCompleted(HttpResponse httpResponse, Uri uri, HttpCallback httpCallback) throws Exception {
        long j = httpResponse.contentLength;
        InputStream inputStream = httpResponse.inputStream;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(EMClient.getInstance().getContext().getContentResolver().openFileDescriptor(uri, "w").getFileDescriptor());
            byte[] bArr = new byte[HIGH_SPEED_DOWNLOAD_BUF_SIZE];
            long j2 = 0;
            int i = 0;
            while (true) {
                try {
                    try {
                        int i2 = inputStream.read(bArr);
                        if (i2 == -1) {
                            EMLog.d(TAG, "download by uri fileExistByUri = " + UriUtils.isFileExistByUri(EMClient.getInstance().getContext(), uri));
                            long jAvailable = inputStream.available();
                            fileOutputStream.close();
                            inputStream.close();
                            return jAvailable;
                        }
                        j2 += i2;
                        int i3 = (int) ((100 * j2) / j);
                        EMLog.d(TAG, i3 + "");
                        if (i3 == 100 || i3 > i + 5) {
                            if (httpCallback != null) {
                                httpCallback.onProgress(j, j2);
                            }
                            i = i3;
                        }
                        fileOutputStream.write(bArr, 0, i2);
                        EMLog.d(TAG, "执行写入操作 count = " + i2);
                    } catch (IOException e) {
                        e.printStackTrace();
                        throw e;
                    }
                } catch (Throwable th) {
                    fileOutputStream.close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            inputStream.close();
            throw e2;
        }
    }

    public static Pair<Integer, String> sendDeleteRequest(String str, Map<String, String> map) throws HyphenateException {
        return sendRequestWithToken(str, null, map, Method_DELETE);
    }

    public static Pair<Integer, String> sendGetRequest(String str, Map<String, String> map) throws HyphenateException {
        return sendRequestWithToken(str, null, map, Method_GET);
    }

    public static Pair<Integer, String> sendHttpRequestWithRetryToken(String str, Map<String, String> map, String str2, String str3) throws HyphenateException, IOException {
        return sendRequest(str, map, str2, str3);
    }

    public static Pair<Integer, String> sendPostRequest(String str, String str2, Map<String, String> map) throws HyphenateException {
        return sendRequestWithToken(str, str2, map, Method_POST);
    }

    public static Pair<Integer, String> sendPutRequest(String str, String str2, Map<String, String> map) throws HyphenateException {
        return sendRequestWithToken(str, str2, map, Method_PUT);
    }

    public static Pair<Integer, String> sendRequest(String str, Map<String, String> map, String str2, String str3) throws HyphenateException, IOException {
        HttpResponse httpResponseExecute = new Builder(EMClient.getInstance().getContext()).setRequestMethod(str3).setUrl(str).setHeaders(map).setParams(str2).execute();
        if (httpResponseExecute != null) {
            return new Pair<>(Integer.valueOf(httpResponseExecute.code), httpResponseExecute.content);
        }
        return null;
    }

    public static Pair<Integer, String> sendRequestWithToken(String str, String str2, String str3) throws HyphenateException {
        HashMap map = new HashMap();
        map.put("Authorization", "Bearer " + EMClient.getInstance().getOptions().getAccessToken());
        try {
            return sendHttpRequestWithRetryToken(str, map, str2, str3);
        } catch (IOException e) {
            String string = " send request : " + str + " failed!";
            if (e.toString() != null) {
                string = e.toString();
            }
            EMLog.d(TAG, string);
            throw new HyphenateException(1, string);
        }
    }

    public static int uploadFile(String str, String str2, String str3, Map<String, String> map, StringBuilder sb, EMARHttpCallback eMARHttpCallback) throws NumberFormatException {
        int iExecute = new Builder(EMClient.getInstance().getContext()).uploadFile(str).setUrl(str2).setFilename(str3).setConnectTimeout(HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT).setHeaders(map).setHeader(Common.ASSET_APP, EMClient.getInstance().getOptions().getAppKey()).setHeader("id", EMClient.getInstance().getCurrentUser()).execute(sb, eMARHttpCallback);
        EMLog.d(TAG, "upload code = " + iExecute);
        return iExecute;
    }

    public static HttpResponse httpExecute(String str, Map<String, String> map, String str2, String str3, int i) throws IOException {
        return new Builder(EMClient.getInstance().getContext()).setRequestMethod(str3).setUrl(str).setConnectTimeout(i).setHeaders(map).withToken(false).setParams(str2).execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long onDownloadCompleted(HttpResponse httpResponse, String str, HttpCallback httpCallback) throws IllegalStateException, IOException {
        long j = httpResponse.contentLength;
        InputStream inputStream = httpResponse.inputStream;
        EMLog.d(TAG, "inputStream length = " + inputStream.available());
        File file = new File(str);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            byte[] bArr = new byte[HIGH_SPEED_DOWNLOAD_BUF_SIZE];
            long j2 = 0;
            int i = 0;
            while (true) {
                try {
                    try {
                        int i2 = inputStream.read(bArr);
                        if (i2 == -1) {
                            long length = file.length();
                            fileOutputStream.close();
                            inputStream.close();
                            return length;
                        }
                        j2 += i2;
                        int i3 = (int) ((100 * j2) / j);
                        EMLog.d(TAG, i3 + "");
                        if (i3 == 100 || i3 > i + 5) {
                            if (httpCallback != null) {
                                httpCallback.onProgress(j, j2);
                            }
                            i = i3;
                        }
                        fileOutputStream.write(bArr, 0, i2);
                    } catch (IOException e) {
                        e.printStackTrace();
                        throw e;
                    }
                } catch (Throwable th) {
                    fileOutputStream.close();
                    inputStream.close();
                    throw th;
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            inputStream.close();
            throw e2;
        }
    }

    public static Pair<Integer, String> sendRequestWithToken(String str, String str2, Map<String, String> map, String str3) throws HyphenateException {
        if (map == null) {
            map = new HashMap<>();
        }
        if (TextUtils.isEmpty(map.get("Authorization"))) {
            map.put("Authorization", "Bearer " + EMClient.getInstance().getOptions().getAccessToken());
        }
        try {
            return sendHttpRequestWithRetryToken(str, map, str2, str3);
        } catch (IOException e) {
            String string = " send request : " + str + " failed!";
            if (e.toString() != null) {
                string = e.toString();
            }
            EMLog.d(TAG, string);
            throw new HyphenateException(1, string);
        }
    }
}
