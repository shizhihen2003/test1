package cn.leancloud.upload;

import cn.leancloud.LCException;
import cn.leancloud.LCLogger;
import cn.leancloud.cache.PersistenceUtil;
import cn.leancloud.utils.LogUtil;
import cn.leancloud.utils.StringUtil;
import defpackage.ud0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public class FileDownloader {
    private static final int READ_BUF_SIZE = 8192;
    private static final LCLogger gLogger = LogUtil.getLogger(FileDownloader.class);

    private OkHttpClient createHttpClient() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builder.connectTimeout(15L, timeUnit).readTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.concurrent.locks.Lock, java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.concurrent.locks.Lock] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    private LCException downloadFileFromNetwork(String str, File file) throws Throwable {
        Response responseExecute;
        InputStream inputStreamByteStream;
        LCException lCException;
        ?? WriteLock;
        Request.Builder builder = new Request.Builder();
        builder.url(str);
        Response response = null;
        lCException = null;
        LCException lCException2 = null;
        FileOutputStream fileOutputStream = null;
        ?? r1 = 0;
        response = null;
        try {
            try {
                responseExecute = createHttpClient().newCall(builder.build()).execute();
            } catch (IOException e) {
                e = e;
            }
            try {
                try {
                    int iCode = responseExecute.code();
                    ResponseBody responseBodyBody = responseExecute.body();
                    if (responseBodyBody == null) {
                        lCException = new LCException(iCode, "response body is invalid");
                        gLogger.w(lCException);
                        r1 = "response body is invalid";
                        inputStreamByteStream = responseBodyBody;
                    } else {
                        inputStreamByteStream = responseExecute.body().byteStream();
                        int i = iCode / 100;
                        if (i != 2 || inputStreamByteStream == null) {
                            lCException = new LCException(iCode, "status code is invalid");
                            gLogger.w(lCException);
                            r1 = "status code is invalid";
                            inputStreamByteStream = inputStreamByteStream;
                            WriteLock = i;
                        } else {
                            byte[] bArr = new byte[8192];
                            WriteLock = PersistenceUtil.sharedInstance().getLock(file.getAbsolutePath()).writeLock();
                            try {
                                if (WriteLock.tryLock()) {
                                    try {
                                        FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                                        try {
                                            for (int i2 = inputStreamByteStream.read(bArr); i2 > 0; i2 = inputStreamByteStream.read(bArr)) {
                                                fileOutputStream2.write(bArr, 0, i2);
                                            }
                                            try {
                                                inputStreamByteStream.close();
                                            } catch (IOException unused) {
                                            }
                                            try {
                                                fileOutputStream2.close();
                                            } catch (IOException unused2) {
                                            }
                                            WriteLock.unlock();
                                        } catch (Exception e2) {
                                            e = e2;
                                            fileOutputStream = fileOutputStream2;
                                            gLogger.w(e);
                                            LCException lCException3 = new LCException(e);
                                            try {
                                                inputStreamByteStream.close();
                                            } catch (IOException unused3) {
                                            }
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (IOException unused4) {
                                                }
                                            }
                                            WriteLock.unlock();
                                            lCException2 = lCException3;
                                            lCException = lCException2;
                                            r1 = lCException2;
                                            inputStreamByteStream = inputStreamByteStream;
                                            WriteLock = WriteLock;
                                            responseExecute.close();
                                            return lCException;
                                        } catch (Throwable th) {
                                            th = th;
                                            r1 = fileOutputStream2;
                                            try {
                                                inputStreamByteStream.close();
                                            } catch (IOException unused5) {
                                            }
                                            if (r1 != 0) {
                                                try {
                                                    r1.close();
                                                } catch (IOException unused6) {
                                                }
                                            }
                                            WriteLock.unlock();
                                            throw th;
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                    }
                                } else {
                                    gLogger.w("failed to lock writeLocker, skip to save network streaming to local cache.");
                                }
                                lCException = lCException2;
                                r1 = lCException2;
                                inputStreamByteStream = inputStreamByteStream;
                                WriteLock = WriteLock;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                    responseExecute.close();
                    return lCException;
                } catch (Throwable th3) {
                    th = th3;
                    response = responseExecute;
                    if (response != null) {
                        response.close();
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                response = responseExecute;
                LCException lCException4 = new LCException(e);
                if (response != null) {
                    response.close();
                }
                return lCException4;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public LCException execute(String str, File file) {
        return StringUtil.isEmpty(str) ? new LCException(new IllegalArgumentException("url is null")) : file.exists() ? new LCException(ud0.a("local file already existed.")) : downloadFileFromNetwork(str, file);
    }
}
