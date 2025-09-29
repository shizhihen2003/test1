package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* loaded from: classes.dex */
public abstract class zv2 {
    public static final String a = mv2.u("SYmFja3Vwcw");
    public static final String b = mv2.u("SLmFkaXU");
    public static final String c = mv2.u("JIw");

    public static String a(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || (context.getApplicationInfo().targetSdkVersion >= 30 && i >= 30)) {
            return context.getApplicationContext().getExternalFilesDir("").getAbsolutePath();
        }
        StorageManager storageManager = (StorageManager) context.getSystemService("storage");
        try {
            Class<?> cls = Class.forName(mv2.u("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
            Method method = storageManager.getClass().getMethod(mv2.u("FZ2V0Vm9sdW1lTGlzdA"), new Class[0]);
            Method method2 = cls.getMethod(mv2.u("ZZ2V0UGF0aA"), new Class[0]);
            Method method3 = cls.getMethod(mv2.u("AaXNSZW1vdmFibGUK"), new Class[0]);
            Object objInvoke = method.invoke(storageManager, new Object[0]);
            int length = Array.getLength(objInvoke);
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = Array.get(objInvoke, i2);
                String str = (String) method2.invoke(obj, new Object[0]);
                if (!((Boolean) method3.invoke(obj, new Object[0])).booleanValue()) {
                    return str;
                }
            }
            return null;
        } catch (Throwable unused) {
            return Environment.getExternalStorageDirectory().getAbsolutePath();
        }
    }

    public static synchronized void b(Context context, String str, String str2) {
        FileChannel channel;
        RandomAccessFile randomAccessFile;
        if (context != null) {
            if (context.checkCallingOrSelfPermission(mv2.u("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX0VYVEVSTkFMX1NUT1JBR0U=")) == 0 && context.checkCallingOrSelfPermission(mv2.u("EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfRVhURVJOQUxfU1RPUkFHRQ==")) == 0) {
                String strA = a(context);
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                String str3 = str + c + str2;
                File file = new File(strA + File.separator + a);
                File file2 = new File(file, b);
                FileLock fileLockTryLock = null;
                try {
                    if (!file.exists() || file.isDirectory()) {
                        file.mkdirs();
                    }
                    file2.createNewFile();
                    randomAccessFile = new RandomAccessFile(file2, "rws");
                    try {
                        channel = randomAccessFile.getChannel();
                        try {
                            fileLockTryLock = channel.tryLock();
                            if (fileLockTryLock != null) {
                                channel.write(ByteBuffer.wrap(str3.getBytes("UTF-8")));
                            }
                            if (fileLockTryLock != null) {
                                try {
                                    fileLockTryLock.release();
                                } catch (IOException unused) {
                                }
                            }
                            try {
                                channel.close();
                            } catch (IOException unused2) {
                            }
                            c(randomAccessFile);
                        } catch (Throwable unused3) {
                            if (fileLockTryLock != null) {
                                try {
                                    fileLockTryLock.release();
                                } catch (IOException unused4) {
                                }
                            }
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (IOException unused5) {
                                }
                            }
                            c(randomAccessFile);
                        }
                    } catch (Throwable unused6) {
                        channel = null;
                    }
                } catch (Throwable unused7) {
                    channel = null;
                    randomAccessFile = null;
                }
            }
        }
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
