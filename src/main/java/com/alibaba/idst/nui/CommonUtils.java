package com.alibaba.idst.nui;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Environment;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.uimanager.ViewProps;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class CommonUtils {
    private static final String TAG = "CommonUtils";
    private static String targetDataDir = "asr_my";

    public static int[] bytesToInts(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    public static float clamp(float f, float f2, float f3) {
        return f < f3 ? f > f2 ? f : f2 : f3;
    }

    public static boolean copyAsset(Context context, String str, String str2) {
        return copyAsset(context.getApplicationContext().getAssets(), str, str2);
    }

    public static synchronized boolean copyAssetsData(Context context) {
        String modelPath = getModelPath(context);
        String assetsVersion = getAssetsVersion(context);
        AssetManager assets = context.getApplicationContext().getAssets();
        SharedPreferences sharedPreferences = context.getSharedPreferences(Constants.ALISR_PREFS, 0);
        if (shouldUpdateAssetsData(sharedPreferences, assetsVersion, context)) {
            if (!copyList(assets, getCopyList(assets), modelPath)) {
                return false;
            }
            sharedPreferences.edit().putString(Constants.PREF_VERSION, assetsVersion).apply();
        }
        return true;
    }

    public static synchronized boolean copyAssetsToExplicitPath(Context context, String str) {
        AssetManager assets = context.getApplicationContext().getAssets();
        return copyList(assets, getCopyList(assets), str);
    }

    private static void copyFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    private static boolean copyFileOrDir(AssetManager assetManager, String str, String str2) throws IOException {
        try {
            String[] list = assetManager.list(str);
            boolean zCopyFileOrDir = true;
            if (list.length == 0) {
                return copyAsset(assetManager, str, str2) & true;
            }
            File file = new File(str2);
            if (!file.exists()) {
                StringBuilder sb = new StringBuilder();
                sb.append("create folder ");
                sb.append(str2);
                file.mkdirs();
            }
            for (int i = 0; i < list.length; i++) {
                if (!list[i].equals("") && list[i] != null) {
                    zCopyFileOrDir = copyFileOrDir(assetManager, str + "/" + list[i], str2 + "/" + list[i]);
                    if (!zCopyFileOrDir) {
                        return zCopyFileOrDir;
                    }
                }
            }
            return zCopyFileOrDir;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean copyList(AssetManager assetManager, List<String> list, String str) throws IOException {
        boolean zCopyFileOrDir = true;
        for (String str2 : list) {
            StringBuilder sb = new StringBuilder();
            sb.append("coping ");
            sb.append(str2);
            zCopyFileOrDir = copyFileOrDir(assetManager, str2, str + "/" + str2);
            if (!zCopyFileOrDir) {
                break;
            }
        }
        return zCopyFileOrDir;
    }

    public static synchronized boolean copyTtsAssetsData(Context context) {
        String modelPath = getModelPath(context);
        AssetManager assets = context.getApplicationContext().getAssets();
        return copyList(assets, getCopyList(assets), modelPath);
    }

    public static String fillHardwareInfo(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("manufacturer", Build.MANUFACTURER);
            jSONObject2.put("brand", Build.BRAND);
            jSONObject2.put("model", Build.MODEL);
            jSONObject2.put("product", Build.PRODUCT);
            jSONObject2.put("hardware", Build.HARDWARE);
            jSONObject2.put("board", Build.BOARD);
            jSONObject2.put("device", Build.DEVICE);
            jSONObject2.put(ViewProps.DISPLAY, Build.DISPLAY);
            jSONObject.put("hardware_info", jSONObject2.toString());
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    private static String getAssetsVersion(Context context) throws JSONException, IOException {
        try {
            InputStream inputStreamOpen = context.getAssets().open("nui.json");
            byte[] bArr = new byte[4096];
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i <= 0) {
                    inputStreamOpen.close();
                    StringBuilder sb = new StringBuilder();
                    sb.append("read nui.json==>");
                    sb.append(stringBuffer.toString());
                    String string = new JSONObject(stringBuffer.toString()).getString("assets_version");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("assets version is ");
                    sb2.append(string.toString());
                    return string;
                }
                stringBuffer.append(new String(bArr, 0, i, "utf-8"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] getBytes(short[] sArr) {
        int length;
        if (sArr == null || (length = sArr.length) == 0) {
            return null;
        }
        byte[] bArr = new byte[length + length];
        int i = 0;
        for (short s : sArr) {
            int i2 = i + 1;
            bArr[i] = (byte) (s & 255);
            i += 2;
            bArr[i2] = (byte) ((s >> 8) & JfifUtil.MARKER_FIRST_BYTE);
        }
        return bArr;
    }

    public static List<String> getCopyList(AssetManager assetManager) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        String str = "ali_copylist.txt";
        ArrayList arrayList = new ArrayList();
        String str2 = "copylist.txt";
        try {
            String[] list = assetManager.list("");
            int i = 0;
            while (true) {
                if (i >= list.length) {
                    str = "copylist.txt";
                    break;
                }
                if (list[i].equals("ali_copylist.txt")) {
                    break;
                }
                i++;
            }
            str2 = str;
        } catch (IOException unused) {
        }
        BufferedReader bufferedReader2 = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("ready to open ");
                sb.append(str2);
                bufferedReader = new BufferedReader(new InputStreamReader(assetManager.open(str2)));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (!line.trim().startsWith("#") && !line.trim().isEmpty()) {
                            arrayList.add(line);
                        }
                    } catch (IOException unused2) {
                        bufferedReader2 = bufferedReader;
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                        }
                        return arrayList;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader.close();
            } catch (IOException unused4) {
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (IOException unused5) {
        }
        return arrayList;
    }

    private static String[] getFileNames(Context context, String str) {
        try {
            return context.getAssets().list(str);
        } catch (IOException unused) {
            return null;
        }
    }

    public static String getModelPath(Context context) {
        return context.getApplicationContext().getFilesDir().toString() + "/" + targetDataDir;
    }

    public static int getVoiceVolume(short[] sArr) {
        short s = 0;
        for (short s2 : sArr) {
            int i = s2;
            if (s2 < 0) {
                i = -s2;
            }
            short s3 = (short) i;
            if (s3 > s) {
                s = s3;
            }
        }
        short s4 = (short) (s >> 7);
        if (s4 > 100) {
            return 100;
        }
        return s4;
    }

    private static boolean isFile(String str) {
        return !str.endsWith("/");
    }

    public static String readContent(Context context, String str) throws IOException {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i = inputStreamOpen.read();
                if (i == -1) {
                    return byteArrayOutputStream.toString();
                }
                byteArrayOutputStream.write(i);
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("read asset file error , ");
            sb.append(str);
            sb.append(" , ");
            sb.append(e.toString());
            return null;
        }
    }

    public static synchronized boolean setExternalAssetFile(Context context, String str) {
        String modelPath;
        modelPath = getModelPath(context);
        return copyFileOrDir(context.getApplicationContext().getAssets(), str, modelPath + "/" + str);
    }

    public static boolean setTargetDataDir(String str) {
        if (str.length() == 0) {
            return false;
        }
        targetDataDir = str;
        return true;
    }

    public static boolean shouldDebug() {
        return new File(Environment.getExternalStorageDirectory().getPath() + "/AliSROpenDebugMode").exists();
    }

    private static boolean shouldUpdateAssetsData(SharedPreferences sharedPreferences, String str, Context context) {
        String modelPath = getModelPath(context);
        StringBuilder sb = new StringBuilder();
        sb.append(modelPath);
        sb.append("/nui.json");
        return (new File(sb.toString()).exists() && sharedPreferences.getString(Constants.PREF_VERSION, com.facebook.hermes.intl.Constants.COLLATION_DEFAULT).equals(str)) ? false : true;
    }

    public static int clamp(int i, int i2, int i3) {
        return i < i3 ? i > i2 ? i : i2 : i3;
    }

    public static int getVoiceVolume(byte[] bArr, int i) {
        int[] iArrBytesToInts = bytesToInts(bArr);
        int length = iArrBytesToInts.length / i;
        long j = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i != 1 ? iArrBytesToInts[(i2 * i) + 5] : iArrBytesToInts[i2 * i];
            j += i3 * i3;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("energy=");
        sb.append(j);
        return (int) (Math.log10(j / (length * 1.0d)) * 10.0d);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean copyAsset(android.content.res.AssetManager r8, java.lang.String r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "]"
            java.lang.String r1 = "] to ["
            java.lang.String r2 = ""
            int r3 = r9.length()
            r4 = 1
            r5 = 0
            if (r3 <= 0) goto L1a
            char r3 = r9.charAt(r5)
            r6 = 47
            if (r3 != r6) goto L1a
            java.lang.String r9 = r9.substring(r4)
        L1a:
            r3 = 0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r6.<init>()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            java.lang.String r7 = "copying asset files from ["
            r6.append(r7)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r6.append(r9)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r6.append(r1)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r6.append(r10)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r6.append(r0)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            java.io.InputStream r8 = r8.open(r9)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            r6.<init>(r10)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            r6.createNewFile()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            r6.<init>(r10)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            copyFile(r8, r6)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r6.flush()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r8 == 0) goto L5a
            r8.close()     // Catch: java.io.IOException -> L4e
            goto L5a
        L4e:
            r8 = move-exception
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r2)
            r9.append(r8)
        L5a:
            r6.close()     // Catch: java.io.IOException -> L5d
        L5d:
            return r4
        L5e:
            r9 = move-exception
        L5f:
            r3 = r8
            goto L9b
        L61:
            r3 = r8
            goto L6c
        L63:
            r9 = move-exception
            r6 = r3
            goto L5f
        L66:
            r6 = r3
            goto L61
        L68:
            r9 = move-exception
            r6 = r3
            goto L9b
        L6b:
            r6 = r3
        L6c:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9a
            r8.<init>()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r4 = "Abort copying asset files from ["
            r8.append(r4)     // Catch: java.lang.Throwable -> L9a
            r8.append(r9)     // Catch: java.lang.Throwable -> L9a
            r8.append(r1)     // Catch: java.lang.Throwable -> L9a
            r8.append(r10)     // Catch: java.lang.Throwable -> L9a
            r8.append(r0)     // Catch: java.lang.Throwable -> L9a
            if (r3 == 0) goto L94
            r3.close()     // Catch: java.io.IOException -> L88
            goto L94
        L88:
            r8 = move-exception
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r2)
            r9.append(r8)
        L94:
            if (r6 == 0) goto L99
            r6.close()     // Catch: java.io.IOException -> L99
        L99:
            return r5
        L9a:
            r9 = move-exception
        L9b:
            if (r3 == 0) goto Lad
            r3.close()     // Catch: java.io.IOException -> La1
            goto Lad
        La1:
            r8 = move-exception
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r2)
            r10.append(r8)
        Lad:
            if (r6 == 0) goto Lb2
            r6.close()     // Catch: java.io.IOException -> Lb2
        Lb2:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.idst.nui.CommonUtils.copyAsset(android.content.res.AssetManager, java.lang.String, java.lang.String):boolean");
    }
}
