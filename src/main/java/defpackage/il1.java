package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import cn.leancloud.LCStatus;
import com.facebook.common.util.UriUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Locale;
import java.util.Objects;
import okhttp3.internal.ws.RealWebSocket;

/* loaded from: classes2.dex */
public abstract class il1 {
    public static void a(Closeable closeable) throws IOException {
        if (closeable instanceof Closeable) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static File b(Context context, int i, String str, String str2, String str3) {
        return d(context, i, str, str2, str3);
    }

    public static String c(Context context, String str, String str2) {
        File fileJ;
        String str3;
        String strA = ol1.a(str);
        if (ol1.j(str)) {
            fileJ = j(context, 2);
            str3 = "VID_";
        } else if (ol1.e(str)) {
            fileJ = j(context, 3);
            str3 = "AUD_";
        } else {
            fileJ = j(context, 1);
            str3 = "IMG_";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(fileJ.getPath());
        sb.append(File.separator);
        if (TextUtils.isEmpty(str2)) {
            str2 = qz.c(str3) + strA;
        }
        sb.append(str2);
        return sb.toString();
    }

    public static File d(Context context, int i, String str, String str2, String str3) {
        return e(context, i, str, str2, str3);
    }

    public static File e(Context context, int i, String str, String str2, String str3) {
        File file;
        File fileJ;
        Context applicationContext = context.getApplicationContext();
        if (TextUtils.isEmpty(str3)) {
            if (TextUtils.equals("mounted", Environment.getExternalStorageState())) {
                fileJ = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
                StringBuilder sb = new StringBuilder();
                sb.append(fileJ.getAbsolutePath());
                String str4 = File.separator;
                sb.append(str4);
                sb.append("Camera");
                sb.append(str4);
                file = new File(sb.toString());
            } else {
                fileJ = j(applicationContext, i);
                file = new File(fileJ.getAbsolutePath() + File.separator);
            }
            if (!fileJ.exists()) {
                fileJ.mkdirs();
            }
        } else {
            File file2 = new File(str3);
            File parentFile = file2.getParentFile();
            Objects.requireNonNull(parentFile);
            if (!parentFile.exists()) {
                file2.getParentFile().mkdirs();
            }
            file = file2;
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (i == 2) {
            if (zIsEmpty) {
                str = qz.c("VID_") + ".mp4";
            }
            return new File(file, str);
        }
        if (i == 3) {
            if (zIsEmpty) {
                str = qz.c("AUD_") + ".amr";
            }
            return new File(file, str);
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = ".jpg";
        }
        if (zIsEmpty) {
            str = qz.c("IMG_") + str2;
        }
        return new File(file, str);
    }

    public static String f(long j) {
        double d;
        String str;
        if (j < 0) {
            throw new IllegalArgumentException("byteSize shouldn't be less than zero!");
        }
        if (j < 1000) {
            d = j;
            str = "";
        } else if (j < 1000000) {
            d = j / 1000.0d;
            str = "KB";
        } else if (j < 1000000000) {
            d = j / 1000000.0d;
            str = "MB";
        } else {
            d = j / 1.0E9d;
            str = "GB";
        }
        Object objValueOf = String.format(new Locale("zh"), "%.2f", Double.valueOf(d));
        StringBuilder sb = new StringBuilder();
        if (Math.round(lk2.a(objValueOf)) - lk2.a(objValueOf) == 0.0d) {
            objValueOf = Long.valueOf(Math.round(lk2.a(objValueOf)));
        }
        sb.append(objValueOf);
        sb.append(str);
        return sb.toString();
    }

    public static String g(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("byteSize shouldn't be less than zero!");
        }
        if (j < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            Object objValueOf = String.format("%.2f", Double.valueOf(j));
            double dA = lk2.a(objValueOf);
            long jRound = Math.round(dA);
            StringBuilder sb = new StringBuilder();
            if (jRound - dA == 0.0d) {
                objValueOf = Long.valueOf(jRound);
            }
            sb.append(objValueOf);
            sb.append("B");
            return sb.toString();
        }
        if (j < 1048576) {
            Object objValueOf2 = String.format("%.2f", Double.valueOf(j / 1024.0d));
            double dA2 = lk2.a(objValueOf2);
            long jRound2 = Math.round(dA2);
            StringBuilder sb2 = new StringBuilder();
            if (jRound2 - dA2 == 0.0d) {
                objValueOf2 = Long.valueOf(jRound2);
            }
            sb2.append(objValueOf2);
            sb2.append("KB");
            return sb2.toString();
        }
        if (j < 1073741824) {
            Object objValueOf3 = String.format("%.2f", Double.valueOf(j / 1048576.0d));
            double dA3 = lk2.a(objValueOf3);
            long jRound3 = Math.round(dA3);
            StringBuilder sb3 = new StringBuilder();
            if (jRound3 - dA3 == 0.0d) {
                objValueOf3 = Long.valueOf(jRound3);
            }
            sb3.append(objValueOf3);
            sb3.append("MB");
            return sb3.toString();
        }
        Object objValueOf4 = String.format("%.2f", Double.valueOf(j / 1.073741824E9d));
        double dA4 = lk2.a(objValueOf4);
        long jRound4 = Math.round(dA4);
        StringBuilder sb4 = new StringBuilder();
        if (jRound4 - dA4 == 0.0d) {
            objValueOf4 = Long.valueOf(jRound4);
        }
        sb4.append(objValueOf4);
        sb4.append("GB");
        return sb4.toString();
    }

    public static String h(Context context, Uri uri, String str, String[] strArr) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            } catch (IllegalArgumentException e) {
                String.format(Locale.getDefault(), "getDataColumn: _data - [%s]", e.getMessage());
                if (cursorQuery == null) {
                    return "";
                }
            }
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                cursorQuery.close();
                return string;
            }
            if (cursorQuery == null) {
                return "";
            }
            cursorQuery.close();
            return "";
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public static String i(Context context, Uri uri) {
        Context applicationContext = context.getApplicationContext();
        Uri uri2 = null;
        if (!DocumentsContract.isDocumentUri(applicationContext, uri)) {
            return UriUtil.LOCAL_CONTENT_SCHEME.equalsIgnoreCase(uri.getScheme()) ? n(uri) ? uri.getLastPathSegment() : h(applicationContext, uri, null, null) : "file".equalsIgnoreCase(uri.getScheme()) ? uri.getPath() : "";
        }
        if (!l(uri)) {
            if (k(uri)) {
                return h(applicationContext, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), lk2.e(DocumentsContract.getDocumentId(uri))), null, null);
            }
            if (!p(uri)) {
                return "";
            }
            String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
            String str = strArrSplit[0];
            if (LCStatus.ATTR_IMAGE.equals(str)) {
                uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            } else if ("video".equals(str)) {
                uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            } else if ("audio".equals(str)) {
                uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            }
            return h(applicationContext, uri2, "_id=?", new String[]{strArrSplit[1]});
        }
        String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(":");
        if (!"primary".equalsIgnoreCase(strArrSplit2[0])) {
            return "";
        }
        if (k02.f()) {
            return applicationContext.getExternalFilesDir(Environment.DIRECTORY_PICTURES) + "/" + strArrSplit2[1];
        }
        return Environment.getExternalStorageDirectory() + "/" + strArrSplit2[1];
    }

    public static File j(Context context, int i) {
        return new File(wc0.b(context, i));
    }

    public static boolean k(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean l(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean m(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }

    public static boolean n(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    public static boolean o(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 2;
        BitmapFactory.decodeFile(str, options);
        return options.outWidth > 0 && options.outHeight > 0;
    }

    public static boolean p(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static Uri q(Context context, File file) {
        return FileProvider.f(context, context.getPackageName() + ".luckProvider", file);
    }

    public static boolean r(InputStream inputStream, OutputStream outputStream) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            try {
                bufferedOutputStream = new BufferedOutputStream(outputStream);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = bufferedInputStream2.read(bArr);
                        if (i == -1) {
                            outputStream.flush();
                            a(bufferedInputStream2);
                            a(bufferedOutputStream);
                            return true;
                        }
                        outputStream.write(bArr, 0, i);
                    }
                } catch (Exception e) {
                    e = e;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        e.printStackTrace();
                        a(bufferedInputStream);
                        a(bufferedOutputStream);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        a(bufferedInputStream);
                        a(bufferedOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    a(bufferedInputStream);
                    a(bufferedOutputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                bufferedOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            bufferedOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedOutputStream = null;
        }
    }
}
