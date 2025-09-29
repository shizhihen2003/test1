package com.hyphenate.util;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes2.dex */
public class EasyUtils {
    public static final String TAG = "EasyUtils";
    private static Hashtable<String, String> resourceTable = new Hashtable<>();

    public static String convertByteArrayToString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("0x%02X", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0043 A[EXC_TOP_SPLITTER, PHI: r0 r4
      0x0043: PHI (r0v1 boolean) = (r0v0 boolean), (r0v3 boolean) binds: [B:36:0x0057, B:26:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0043: PHI (r4v5 java.io.FileOutputStream) = (r4v4 java.io.FileOutputStream), (r4v7 java.io.FileOutputStream) binds: [B:36:0x0057, B:26:0x0041] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean copyFile(java.lang.String r4, java.lang.String r5) throws java.lang.Throwable {
        /*
            r0 = 0
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            boolean r2 = r2.exists()     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            if (r2 == 0) goto L3b
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L34
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L34
            r5 = 1024(0x400, float:1.435E-42)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
        L1b:
            int r1 = r2.read(r5)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            r3 = -1
            if (r1 == r3) goto L2b
            r4.write(r5, r0, r1)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            goto L1b
        L26:
            r5 = move-exception
        L27:
            r1 = r2
            goto L47
        L29:
            r1 = r2
            goto L52
        L2b:
            r4.flush()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            r0 = 1
            r1 = r2
            goto L3c
        L31:
            r5 = move-exception
            r4 = r1
            goto L27
        L34:
            r4 = r1
            goto L29
        L36:
            r5 = move-exception
            r4 = r1
            goto L47
        L39:
            r4 = r1
            goto L52
        L3b:
            r4 = r1
        L3c:
            if (r1 == 0) goto L41
            r1.close()     // Catch: java.lang.Exception -> L41
        L41:
            if (r4 == 0) goto L5a
        L43:
            r4.close()     // Catch: java.lang.Exception -> L5a
            goto L5a
        L47:
            if (r1 == 0) goto L4c
            r1.close()     // Catch: java.lang.Exception -> L4c
        L4c:
            if (r4 == 0) goto L51
            r4.close()     // Catch: java.lang.Exception -> L51
        L51:
            throw r5
        L52:
            if (r1 == 0) goto L57
            r1.close()     // Catch: java.lang.Exception -> L57
        L57:
            if (r4 == 0) goto L5a
            goto L43
        L5a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyphenate.util.EasyUtils.copyFile(java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3 A[Catch: Exception -> 0x00df, TRY_LEAVE, TryCatch #4 {Exception -> 0x00df, blocks: (B:3:0x0001, B:5:0x0019, B:7:0x0023, B:9:0x0045, B:35:0x00a1, B:41:0x00ad, B:43:0x00b3, B:8:0x0033), top: B:62:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean copyFolder(java.lang.String r13, java.lang.String r14) throws java.lang.Throwable {
        /*
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> Ldf
            r1.<init>(r14)     // Catch: java.lang.Exception -> Ldf
            r1.mkdirs()     // Catch: java.lang.Exception -> Ldf
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> Ldf
            r1.<init>(r13)     // Catch: java.lang.Exception -> Ldf
            java.lang.String[] r1 = r1.list()     // Catch: java.lang.Exception -> Ldf
            int r2 = r1.length     // Catch: java.lang.Exception -> Ldf
            r3 = 1
            r4 = 0
            r6 = r0
            r5 = r4
        L17:
            if (r6 >= r2) goto Lde
            r7 = r1[r6]     // Catch: java.lang.Exception -> Ldf
            java.lang.String r8 = java.io.File.separator     // Catch: java.lang.Exception -> Ldf
            boolean r9 = r13.endsWith(r8)     // Catch: java.lang.Exception -> Ldf
            if (r9 == 0) goto L33
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ldf
            r8.<init>()     // Catch: java.lang.Exception -> Ldf
            r8.append(r13)     // Catch: java.lang.Exception -> Ldf
            r8.append(r7)     // Catch: java.lang.Exception -> Ldf
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Exception -> Ldf
            goto L45
        L33:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ldf
            r9.<init>()     // Catch: java.lang.Exception -> Ldf
            r9.append(r13)     // Catch: java.lang.Exception -> Ldf
            r9.append(r8)     // Catch: java.lang.Exception -> Ldf
            r9.append(r7)     // Catch: java.lang.Exception -> Ldf
            java.lang.String r8 = r9.toString()     // Catch: java.lang.Exception -> Ldf
        L45:
            java.io.File r9 = new java.io.File     // Catch: java.lang.Exception -> Ldf
            r9.<init>(r8)     // Catch: java.lang.Exception -> Ldf
            boolean r8 = r9.isFile()     // Catch: java.lang.Exception -> Ldf
            java.lang.String r10 = "/"
            if (r8 == 0) goto Lad
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> La2
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> La2
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L94
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L94
            r11.<init>()     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L94
            r11.append(r14)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L94
            r11.append(r10)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L94
            java.lang.String r12 = r9.getName()     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L94
            r11.append(r12)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L94
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L94
            r4.<init>(r11)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L94
            r5 = 5120(0x1400, float:7.175E-42)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L85
        L76:
            int r11 = r8.read(r5)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L85
            r12 = -1
            if (r11 == r12) goto L88
            r4.write(r5, r0, r11)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L85
            goto L76
        L81:
            r13 = move-exception
            r5 = r4
        L83:
            r4 = r8
            goto L97
        L85:
            r5 = r4
        L86:
            r4 = r8
            goto La2
        L88:
            r4.flush()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L85
            r8.close()     // Catch: java.lang.Exception -> L8e
        L8e:
            r4.close()     // Catch: java.lang.Exception -> L91
        L91:
            r5 = r4
            r4 = r8
            goto Lad
        L94:
            r13 = move-exception
            goto L83
        L96:
            r13 = move-exception
        L97:
            if (r4 == 0) goto L9c
            r4.close()     // Catch: java.lang.Exception -> L9c
        L9c:
            if (r5 == 0) goto La1
            r5.close()     // Catch: java.lang.Exception -> La1
        La1:
            throw r13     // Catch: java.lang.Exception -> Ldf
        La2:
            if (r4 == 0) goto La7
            r4.close()     // Catch: java.lang.Exception -> La7
        La7:
            if (r5 == 0) goto Lac
            r5.close()     // Catch: java.lang.Exception -> Lac
        Lac:
            r3 = r0
        Lad:
            boolean r8 = r9.isDirectory()     // Catch: java.lang.Exception -> Ldf
            if (r8 == 0) goto Lda
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ldf
            r8.<init>()     // Catch: java.lang.Exception -> Ldf
            r8.append(r13)     // Catch: java.lang.Exception -> Ldf
            r8.append(r10)     // Catch: java.lang.Exception -> Ldf
            r8.append(r7)     // Catch: java.lang.Exception -> Ldf
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Exception -> Ldf
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ldf
            r9.<init>()     // Catch: java.lang.Exception -> Ldf
            r9.append(r14)     // Catch: java.lang.Exception -> Ldf
            r9.append(r10)     // Catch: java.lang.Exception -> Ldf
            r9.append(r7)     // Catch: java.lang.Exception -> Ldf
            java.lang.String r7 = r9.toString()     // Catch: java.lang.Exception -> Ldf
            copyFolder(r8, r7)     // Catch: java.lang.Exception -> Ldf
        Lda:
            int r6 = r6 + 1
            goto L17
        Lde:
            r0 = r3
        Ldf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyphenate.util.EasyUtils.copyFolder(java.lang.String, java.lang.String):boolean");
    }

    public static String getAppResourceString(Context context, String str) {
        String str2 = resourceTable.get(str);
        if (str2 != null) {
            return str2;
        }
        String string = context.getString(context.getResources().getIdentifier(str, "string", context.getPackageName()));
        if (string != null) {
            resourceTable.put(str, string);
        }
        return string;
    }

    public static String getMediaRequestUid(String str, String str2) {
        return str + "_" + str2;
    }

    public static List<String> getRunningApps(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ArrayList arrayList = new ArrayList();
        try {
            runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (runningAppProcesses == null) {
            return arrayList;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (it.hasNext()) {
            String strSubstring = it.next().processName;
            if (strSubstring.contains(":")) {
                strSubstring = strSubstring.substring(0, strSubstring.indexOf(":"));
            }
            if (!arrayList.contains(strSubstring)) {
                arrayList.add(strSubstring);
            }
        }
        return arrayList;
    }

    @SuppressLint({"SimpleDateFormat"})
    public static String getTimeStamp() {
        return new SimpleDateFormat("yyyyMMddHHmmss").format(new Date(System.currentTimeMillis()));
    }

    public static String getTopActivityName(Context context) throws SecurityException {
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1);
            if (runningTasks != null && runningTasks.size() >= 1) {
                return runningTasks.get(0).topActivity.getClassName();
            }
            return "";
        } catch (SecurityException e) {
            EMLog.d(TAG, "Apk doesn't hold GET_TASKS permission");
            e.printStackTrace();
            return "";
        }
    }

    public static boolean isAppRunningForeground(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = context.getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(packageName)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isSDCardExist() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public static boolean isSingleActivity(Context context) throws SecurityException {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        try {
            runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1);
        } catch (SecurityException e) {
            e.printStackTrace();
            runningTasks = null;
        }
        return runningTasks != null && runningTasks.size() >= 1 && runningTasks.get(0).numRunning == 1;
    }

    public static String useridFromJid(String str) {
        return (str.contains("_") && str.contains("@easemob.com")) ? str.substring(str.indexOf("_") + 1, str.indexOf("@")) : str.contains("_") ? str.substring(str.indexOf("_") + 1) : str;
    }

    public static boolean writeToZipFile(byte[] bArr, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        GZIPOutputStream gZIPOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(str);
            try {
                try {
                    GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new BufferedOutputStream(fileOutputStream));
                    try {
                        gZIPOutputStream2.write(bArr);
                        try {
                            gZIPOutputStream2.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        if (!EMLog.debugMode) {
                            return true;
                        }
                        File file = new File(str);
                        EMLog.d("zip", "data size:" + bArr.length + " zip file size:" + file.length() + "zip file ratio%: " + Double.valueOf(new DecimalFormat("#.##").format((file.length() / bArr.length) * 100.0d)).doubleValue());
                        return true;
                    } catch (Exception e3) {
                        e = e3;
                        gZIPOutputStream = gZIPOutputStream2;
                        e.printStackTrace();
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        if (fileOutputStream == null) {
                            return false;
                        }
                        try {
                            fileOutputStream.close();
                            return false;
                        } catch (IOException e5) {
                            e5.printStackTrace();
                            return false;
                        }
                    } catch (Throwable th) {
                        th = th;
                        gZIPOutputStream = gZIPOutputStream2;
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        if (fileOutputStream == null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e7) {
                            e7.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e8) {
                e = e8;
            }
        } catch (Exception e9) {
            e = e9;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }
}
