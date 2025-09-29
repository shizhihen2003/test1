package com.hyphenate.util;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import cn.leancloud.LCStatus;
import cn.leancloud.utils.FileUtil;
import com.facebook.common.util.UriUtil;
import defpackage.g50;
import java.io.File;

/* loaded from: classes2.dex */
public class UriUtils {
    private static final String TAG = "UriUtils";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4 A[Catch: IOException -> 0x00b0, TRY_LEAVE, TryCatch #4 {IOException -> 0x00b0, blocks: (B:42:0x00ac, B:46:0x00b4), top: B:52:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String copyFileProviderUri(android.content.Context r6, android.net.Uri r7) throws java.lang.Throwable {
        /*
            java.lang.String r0 = r7.toString()
            java.lang.String r1 = "/"
            java.lang.String[] r0 = r0.split(r1)
            int r1 = r0.length
            java.lang.String r2 = ""
            if (r1 <= 0) goto Lbc
            int r1 = r0.length
            int r1 = r1 + (-1)
            r0 = r0[r1]
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.hyphenate.util.PathUtil r3 = com.hyphenate.util.PathUtil.getInstance()
            java.io.File r3 = r3.getFilePath()
            r1.append(r3)
            java.lang.String r3 = java.io.File.separator
            r1.append(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            boolean r1 = r1.exists()
            if (r1 == 0) goto L3c
            return r0
        L3c:
            r1 = 0
            android.content.ContentResolver r6 = r6.getContentResolver()     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8c
            java.io.InputStream r6 = r6.openInputStream(r7)     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8c
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L81 java.io.IOException -> L84
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L81 java.io.IOException -> L84
            r1 = 2048(0x800, float:2.87E-42)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
        L4e:
            int r3 = r6.read(r1)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            r4 = -1
            if (r3 == r4) goto L5f
            r4 = 0
            r7.write(r1, r4, r3)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            goto L4e
        L5a:
            r0 = move-exception
        L5b:
            r1 = r6
            goto Laa
        L5d:
            r1 = move-exception
            goto L90
        L5f:
            java.lang.String r1 = com.hyphenate.util.UriUtils.TAG     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            r3.<init>()     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            java.lang.String r4 = "other fileProvider file path = "
            r3.append(r4)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            r3.append(r0)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            com.hyphenate.util.EMLog.d(r1, r3)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            r6.close()     // Catch: java.io.IOException -> L7c
            r7.close()     // Catch: java.io.IOException -> L7c
            goto L9d
        L7c:
            r6 = move-exception
            r6.printStackTrace()
            goto L9d
        L81:
            r0 = move-exception
            r7 = r1
            goto L5b
        L84:
            r7 = move-exception
            r5 = r1
            r1 = r7
            r7 = r5
            goto L90
        L89:
            r0 = move-exception
            r7 = r1
            goto Laa
        L8c:
            r6 = move-exception
            r7 = r1
            r1 = r6
            r6 = r7
        L90:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L5a
            if (r6 == 0) goto L98
            r6.close()     // Catch: java.io.IOException -> L7c
        L98:
            if (r7 == 0) goto L9d
            r7.close()     // Catch: java.io.IOException -> L7c
        L9d:
            java.io.File r6 = new java.io.File
            r6.<init>(r0)
            boolean r6 = r6.exists()
            if (r6 == 0) goto La9
            r2 = r0
        La9:
            return r2
        Laa:
            if (r1 == 0) goto Lb2
            r1.close()     // Catch: java.io.IOException -> Lb0
            goto Lb2
        Lb0:
            r6 = move-exception
            goto Lb8
        Lb2:
            if (r7 == 0) goto Lbb
            r7.close()     // Catch: java.io.IOException -> Lb0
            goto Lbb
        Lb8:
            r6.printStackTrace()
        Lbb:
            throw r0
        Lbc:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyphenate.util.UriUtils.copyFileProviderUri(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static String getDataColumn(Context context, Uri uri, String str, String[] strArr) throws Throwable {
        Cursor cursor = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static g50 getDocumentFile(Context context, Uri uri) {
        String str;
        String str2;
        if (uri == null) {
            str = TAG;
            str2 = "uri is null";
        } else {
            g50 g50VarB = g50.b(context, uri);
            if (g50VarB != null) {
                return g50VarB;
            }
            str = TAG;
            str2 = "DocumentFile is null";
        }
        EMLog.e(str, str2);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        if (r8.name.equalsIgnoreCase(r3) == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        r4 = androidx.core.content.FileProvider.class.getDeclaredMethod("getPathStrategy", android.content.Context.class, java.lang.String.class);
        r4.setAccessible(true);
        r4 = r4.invoke(null, r11, r12.getAuthority());
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
    
        if (r4 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
    
        r5 = java.lang.Class.forName(androidx.core.content.FileProvider.class.getName() + "$PathStrategy").getDeclaredMethod("getFileForUri", android.net.Uri.class);
        r5.setAccessible(true);
        r4 = r5.invoke(r4, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0099, code lost:
    
        if ((r4 instanceof java.io.File) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a1, code lost:
    
        return ((java.io.File) r4).getAbsolutePath();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a6, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ab, code lost:
    
        r4.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0017, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0017, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0017, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0017, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String getFPUriToPath(android.content.Context r11, android.net.Uri r12) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            java.lang.Class<androidx.core.content.FileProvider> r0 = androidx.core.content.FileProvider.class
            r1 = 0
            android.content.pm.PackageManager r2 = r11.getPackageManager()     // Catch: java.lang.Exception -> La2
            r3 = 8
            java.util.List r2 = r2.getInstalledPackages(r3)     // Catch: java.lang.Exception -> La2
            if (r2 == 0) goto Lb7
            java.lang.String r3 = r0.getName()     // Catch: java.lang.Exception -> La2
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> La2
        L17:
            boolean r4 = r2.hasNext()     // Catch: java.lang.Exception -> La2
            if (r4 == 0) goto Lb7
            java.lang.Object r4 = r2.next()     // Catch: java.lang.Exception -> La2
            android.content.pm.PackageInfo r4 = (android.content.pm.PackageInfo) r4     // Catch: java.lang.Exception -> La2
            android.content.pm.ProviderInfo[] r4 = r4.providers     // Catch: java.lang.Exception -> La2
            if (r4 == 0) goto L17
            int r5 = r4.length     // Catch: java.lang.Exception -> La2
            r6 = 0
            r7 = r6
        L2a:
            if (r7 >= r5) goto L17
            r8 = r4[r7]     // Catch: java.lang.Exception -> La2
            java.lang.String r9 = r12.getAuthority()     // Catch: java.lang.Exception -> La2
            java.lang.String r10 = r8.authority     // Catch: java.lang.Exception -> La2
            boolean r9 = r9.equals(r10)     // Catch: java.lang.Exception -> La2
            if (r9 == 0) goto Lb0
            java.lang.String r4 = r8.name     // Catch: java.lang.Exception -> La2
            boolean r4 = r4.equalsIgnoreCase(r3)     // Catch: java.lang.Exception -> La2
            if (r4 == 0) goto L17
            java.lang.String r4 = "getPathStrategy"
            r5 = 2
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.Class<android.content.Context> r8 = android.content.Context.class
            r7[r6] = r8     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            r9 = 1
            r7[r9] = r8     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.reflect.Method r4 = r0.getDeclaredMethod(r4, r7)     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            r4.setAccessible(r9)     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            r5[r6] = r11     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.String r7 = r12.getAuthority()     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            r5[r9] = r7     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.Object r4 = r4.invoke(r1, r5)     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            if (r4 == 0) goto L17
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            r5.<init>()     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.String r7 = r0.getName()     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            r5.append(r7)     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.String r7 = "$PathStrategy"
            r5.append(r7)     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.String r7 = "getFileForUri"
            java.lang.Class[] r8 = new java.lang.Class[r9]     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.Class<android.net.Uri> r10 = android.net.Uri.class
            r8[r6] = r10     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.reflect.Method r5 = r5.getDeclaredMethod(r7, r8)     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            r5.setAccessible(r9)     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.Object[] r6 = new java.lang.Object[]{r12}     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.Object r4 = r5.invoke(r4, r6)     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            boolean r5 = r4 instanceof java.io.File     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            if (r5 == 0) goto L17
            java.io.File r4 = (java.io.File) r4     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            java.lang.String r11 = r4.getAbsolutePath()     // Catch: java.lang.Exception -> La2 java.lang.ClassNotFoundException -> La4 java.lang.IllegalAccessException -> La6 java.lang.reflect.InvocationTargetException -> La8 java.lang.NoSuchMethodException -> Laa
            return r11
        La2:
            r11 = move-exception
            goto Lb4
        La4:
            r4 = move-exception
            goto Lab
        La6:
            r4 = move-exception
            goto Lab
        La8:
            r4 = move-exception
            goto Lab
        Laa:
            r4 = move-exception
        Lab:
            r4.printStackTrace()     // Catch: java.lang.Exception -> La2
            goto L17
        Lb0:
            int r7 = r7 + 1
            goto L2a
        Lb4:
            r11.printStackTrace()
        Lb7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyphenate.util.UriUtils.getFPUriToPath(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static long getFileLength(Context context, Uri uri) {
        if (uri == null) {
            return 0L;
        }
        if (!VersionUtils.isTargetQ(context)) {
            String filePath = getFilePath(context, uri);
            if (TextUtils.isEmpty(filePath) || !new File(filePath).exists()) {
                return 0L;
            }
            return new File(filePath).length();
        }
        if (uriStartWithFile(uri) && new File(uri.getPath()).exists()) {
            return new File(uri.getPath()).length();
        }
        if (!uriStartWithContent(uri) && uri.toString().startsWith("/") && new File(uri.toString()).exists()) {
            return new File(uri.toString()).length();
        }
        g50 documentFile = getDocumentFile(context, uri);
        if (documentFile == null) {
            return 0L;
        }
        return documentFile.e();
    }

    public static String getFileMimeType(Context context, Uri uri) {
        if (uri == null) {
            return null;
        }
        if (!VersionUtils.isTargetQ(context)) {
            String filePath = getFilePath(context, uri);
            if (TextUtils.isEmpty(filePath)) {
                return null;
            }
            return FileUtils.getMIMEType(new File(filePath));
        }
        if (uriStartWithFile(uri)) {
            return FileUtils.getMIMEType(new File(uri.getPath()));
        }
        if (uriStartWithContent(uri)) {
            g50 documentFile = getDocumentFile(context, uri);
            if (documentFile == null) {
                return null;
            }
            return documentFile.d();
        }
        if (uri.toString().startsWith("/") && new File(uri.toString()).exists()) {
            return FileUtils.getMIMEType(new File(uri.toString()));
        }
        return null;
    }

    public static String getFileNameByUri(Context context, Uri uri) {
        if (uri == null) {
            return "";
        }
        if (!VersionUtils.isTargetQ(context)) {
            String filePath = getFilePath(context, uri);
            return (TextUtils.isEmpty(filePath) || !new File(filePath).exists()) ? "" : new File(filePath).getName();
        }
        if (!uriStartWithFile(uri)) {
            return !uriStartWithContent(uri) ? (uri.toString().startsWith("/") && new File(uri.toString()).exists()) ? new File(uri.toString()).getName() : "" : getFilenameByDocument(context, uri);
        }
        File file = new File(uri.getPath());
        return file.exists() ? file.getName() : "";
    }

    public static String getFilePath(Context context, Uri uri) {
        if (uri == null) {
            return "";
        }
        if (!VersionUtils.isTargetQ(context)) {
            Uri uri2 = null;
            if (DocumentsContract.isDocumentUri(context, uri)) {
                if (isExternalStorageDocument(uri)) {
                    String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
                    if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                        return Environment.getExternalStorageDirectory() + "/" + strArrSplit[1];
                    }
                } else {
                    if (isDownloadsDocument(uri)) {
                        String documentId = DocumentsContract.getDocumentId(uri);
                        return documentId.startsWith("raw:") ? documentId.replaceFirst("raw:", "") : getDataColumn(context, ContentUris.withAppendedId(Uri.parse(new String[]{"content://downloads/public_downloads", "content://downloads/my_downloads", "content://downloads/all_downloads"}[0]), Long.valueOf(documentId).longValue()), null, null);
                    }
                    if (isMediaDocument(uri)) {
                        String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(":");
                        String str = strArrSplit2[0];
                        if (LCStatus.ATTR_IMAGE.equals(str)) {
                            uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        } else if ("video".equals(str)) {
                            uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                        } else if ("audio".equals(str)) {
                            uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                        }
                        return getDataColumn(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
                    }
                }
            } else if (uriStartWithContent(uri)) {
                return getDataColumn(context, uri, null, null);
            }
        }
        return isFileProvider(context, uri) ? getFPUriToPath(context, uri) : isOtherFileProvider(context, uri) ? copyFileProviderUri(context, uri) : uriStartWithFile(uri) ? uri.getPath() : uri.toString().startsWith("/") ? uri.toString() : "";
    }

    public static String getFilenameByDocument(Context context, Uri uri) {
        g50 documentFile = getDocumentFile(context, uri);
        return documentFile == null ? "" : documentFile.c();
    }

    public static Uri getLocalUriFromString(String str) {
        File file;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(UriUtil.LOCAL_CONTENT_SCHEME)) {
            return Uri.parse(str);
        }
        if (str.startsWith("file") && str.length() > 7) {
            file = new File(Uri.parse(str).getPath());
        } else {
            if (!str.startsWith("/")) {
                return null;
            }
            file = new File(str);
        }
        return Uri.fromFile(file);
    }

    public static String getMimeType(Context context, Uri uri) {
        String filePath = getFilePath(context, uri);
        return (TextUtils.isEmpty(filePath) || !new File(filePath).exists()) ? context.getContentResolver().getType(uri) : getMimeType(new File(filePath));
    }

    public static String getUriString(Uri uri) {
        if (uri == null) {
            return null;
        }
        return uri.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005d A[PHI: r0
      0x005d: PHI (r0v7 android.media.MediaMetadataRetriever) = (r0v6 android.media.MediaMetadataRetriever), (r0v8 android.media.MediaMetadataRetriever) binds: [B:27:0x005b, B:30:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int getVideoOrAudioDuration(android.content.Context r7, android.net.Uri r8) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "duration"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            android.content.ContentResolver r1 = r7.getContentResolver()
            r4 = 0
            r5 = 0
            r6 = 0
            r2 = r8
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6)
            r2 = 0
            if (r1 == 0) goto L28
            boolean r4 = r1.moveToFirst()
            if (r4 == 0) goto L28
            int r0 = r1.getColumnIndex(r0)
            long r4 = r1.getLong(r0)
            r1.close()
            goto L29
        L28:
            r4 = r2
        L29:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 > 0) goto L6d
            r0 = 0
            android.media.MediaMetadataRetriever r1 = new android.media.MediaMetadataRetriever     // Catch: java.lang.Throwable -> L52 java.lang.SecurityException -> L54 java.lang.IllegalArgumentException -> L56
            r1.<init>()     // Catch: java.lang.Throwable -> L52 java.lang.SecurityException -> L54 java.lang.IllegalArgumentException -> L56
            r1.setDataSource(r7, r8)     // Catch: java.lang.Throwable -> L49 java.lang.SecurityException -> L4c java.lang.IllegalArgumentException -> L4f
            r7 = 9
            java.lang.String r7 = r1.extractMetadata(r7)     // Catch: java.lang.Throwable -> L49 java.lang.SecurityException -> L4c java.lang.IllegalArgumentException -> L4f
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L49 java.lang.SecurityException -> L4c java.lang.IllegalArgumentException -> L4f
            int r7 = r7.intValue()     // Catch: java.lang.Throwable -> L49 java.lang.SecurityException -> L4c java.lang.IllegalArgumentException -> L4f
            long r4 = (long) r7
            r1.release()
            goto L6d
        L49:
            r7 = move-exception
            r0 = r1
            goto L67
        L4c:
            r7 = move-exception
            r0 = r1
            goto L58
        L4f:
            r7 = move-exception
            r0 = r1
            goto L61
        L52:
            r7 = move-exception
            goto L67
        L54:
            r7 = move-exception
            goto L58
        L56:
            r7 = move-exception
            goto L61
        L58:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L6d
        L5d:
            r0.release()
            goto L6d
        L61:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L6d
            goto L5d
        L67:
            if (r0 == 0) goto L6c
            r0.release()
        L6c:
            throw r7
        L6d:
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 > 0) goto L72
            goto L73
        L72:
            r2 = r4
        L73:
            java.lang.String r7 = com.hyphenate.util.UriUtils.TAG
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "duration:"
            r8.append(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            com.hyphenate.util.EMLog.d(r7, r8)
            int r7 = (int) r2
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyphenate.util.UriUtils.getVideoOrAudioDuration(android.content.Context, android.net.Uri):int");
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isFileExistByUri(Context context, Uri uri) {
        if (uri == null) {
            return false;
        }
        if (!VersionUtils.isTargetQ(context)) {
            String filePath = getFilePath(context, uri);
            if (TextUtils.isEmpty(filePath)) {
                return false;
            }
            return new File(filePath).exists();
        }
        if (!uriStartWithFile(uri)) {
            if (!uriStartWithContent(uri)) {
                return uri.toString().startsWith("/") && new File(uri.toString()).exists();
            }
            g50 g50VarB = g50.b(context, uri);
            return g50VarB != null && g50VarB.a();
        }
        String path = uri.getPath();
        boolean zExists = new File(path).exists();
        long length = new File(path).length();
        EMLog.d(TAG, "file uri exist = " + zExists + " file length = " + length);
        return zExists;
    }

    public static boolean isFileProvider(Context context, Uri uri) {
        return (context.getApplicationInfo().packageName + ".fileProvider").equalsIgnoreCase(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static boolean isOtherFileProvider(Context context, Uri uri) {
        String scheme = uri.getScheme();
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(scheme) || TextUtils.isEmpty(authority)) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(context.getApplicationInfo().packageName);
        sb.append(".fileProvider");
        return !sb.toString().equalsIgnoreCase(uri.getAuthority()) && UriUtil.LOCAL_CONTENT_SCHEME.equalsIgnoreCase(uri.getScheme()) && authority.contains(".fileProvider".toLowerCase());
    }

    public static boolean uriStartWithContent(Uri uri) {
        return UriUtil.LOCAL_CONTENT_SCHEME.equalsIgnoreCase(uri.getScheme());
    }

    public static boolean uriStartWithFile(Uri uri) {
        return "file".equalsIgnoreCase(uri.getScheme()) && uri.toString().length() > 7;
    }

    public static String getFilePath(Context context, String str) {
        return TextUtils.isEmpty(str) ? str : getFilePath(context, Uri.parse(str));
    }

    public static String getMimeType(File file) {
        return FileUtils.getMIMEType(file);
    }

    public static String getMimeType(String str) {
        return (str.endsWith(".3gp") || str.endsWith(".amr")) ? "audio/3gp" : (str.endsWith(".jpe") || str.endsWith(".jpeg") || str.endsWith(".jpg")) ? "image/jpeg" : str.endsWith(".amr") ? "audio/amr" : str.endsWith(".mp4") ? "video/mp4" : str.endsWith(".mp3") ? "audio/mpeg" : FileUtil.DEFAULT_MIME_TYPE;
    }
}
