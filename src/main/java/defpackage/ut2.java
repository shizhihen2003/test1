package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.websocket.OKWebSocketClient;
import com.amap.api.maps2d.model.LatLng;
import defpackage.lv2;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class ut2 {
    public static double[] a = {7453.642d, 3742.9905d, 1873.333d, 936.89026d, 468.472d, 234.239d, 117.12d, 58.56d, 29.28d, 14.64d, 7.32d, 3.66d, 1.829d, 0.915d, 0.4575d, 0.228d, 0.1144d};

    public static float a(float f) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = 45.0f;
            if (f <= 45.0f) {
                return f;
            }
        }
        return f2;
    }

    public static int b(Object[] objArr) {
        return Arrays.hashCode(objArr);
    }

    public static sr2 c(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return new sr2((int) (latLng.a * 1000000.0d), (int) (latLng.b * 1000000.0d));
    }

    public static Bitmap d(Bitmap bitmap, float f) {
        if (bitmap == null) {
            return null;
        }
        return Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * f), (int) (bitmap.getHeight() * f), true);
    }

    public static Bitmap e(String str) {
        try {
            if (is2.c != null) {
                InputStream inputStreamOpen = is2.c.getAssets().open(str);
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                inputStreamOpen.close();
                return bitmapDecodeStream;
            }
            InputStream resourceAsStream = sd.class.getResourceAsStream("/assets/".concat(String.valueOf(str)));
            Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(resourceAsStream);
            resourceAsStream.close();
            return bitmapDecodeStream2;
        } catch (Throwable th) {
            j(th, "Util", "fromAsset");
            return null;
        }
    }

    public static lv2 f() {
        try {
            return z33.p == null ? new lv2.a("2dmap", "6.0.0", "AMAP_SDK_Android_2DMap_6.0.0").c(new String[]{"com.amap.api.maps2d", "com.amap.api.mapcore2d"}).a("6.0.0").d() : z33.p;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String g(int i) {
        if (i < 1000) {
            return i + Conversation.MEMBERS;
        }
        return (i / OKWebSocketClient.CODE.NORMAL_CLOSE) + "km";
    }

    public static String h(String str, Object obj) {
        return str + "=" + String.valueOf(obj);
    }

    public static String i(String... strArr) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str : strArr) {
            sb.append(str);
            if (i != strArr.length - 1) {
                sb.append(",");
            }
            i++;
        }
        return sb.toString();
    }

    public static void j(Throwable th, String str, String str2) {
        try {
            mw2 mw2VarP = mw2.p();
            if (mw2VarP != null) {
                mw2VarP.m(th, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean k(int i, int i2) {
        return i > 0 && i2 > 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0028, code lost:
    
        if (r3 == android.net.NetworkInfo.State.DISCONNECTING) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized boolean l(android.content.Context r3) {
        /*
            java.lang.Class<ut2> r0 = defpackage.ut2.class
            monitor-enter(r0)
            r1 = 0
            if (r3 != 0) goto L8
            monitor-exit(r0)
            return r1
        L8:
            java.lang.String r2 = "connectivity"
            java.lang.Object r3 = r3.getSystemService(r2)     // Catch: java.lang.Throwable -> L2c
            android.net.ConnectivityManager r3 = (android.net.ConnectivityManager) r3     // Catch: java.lang.Throwable -> L2c
            if (r3 != 0) goto L14
            monitor-exit(r0)
            return r1
        L14:
            android.net.NetworkInfo r3 = r3.getActiveNetworkInfo()     // Catch: java.lang.Throwable -> L2c
            if (r3 != 0) goto L1c
            monitor-exit(r0)
            return r1
        L1c:
            android.net.NetworkInfo$State r3 = r3.getState()     // Catch: java.lang.Throwable -> L2c
            if (r3 == 0) goto L2a
            android.net.NetworkInfo$State r2 = android.net.NetworkInfo.State.DISCONNECTED     // Catch: java.lang.Throwable -> L2c
            if (r3 == r2) goto L2a
            android.net.NetworkInfo$State r2 = android.net.NetworkInfo.State.DISCONNECTING     // Catch: java.lang.Throwable -> L2c
            if (r3 != r2) goto L2c
        L2a:
            monitor-exit(r0)
            return r1
        L2c:
            monitor-exit(r0)
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut2.l(android.content.Context):boolean");
    }

    public static boolean m(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return true;
        }
        for (int i = 0; i < fileArrListFiles.length; i++) {
            if (fileArrListFiles[i].isFile()) {
                if (!fileArrListFiles[i].delete()) {
                    return false;
                }
            } else {
                if (!m(fileArrListFiles[i])) {
                    return false;
                }
                fileArrListFiles[i].delete();
            }
        }
        return true;
    }

    public static float n(float f) {
        int i = z33.c;
        if (f <= i) {
            i = z33.d;
            if (f >= i) {
                return f;
            }
        }
        return i;
    }

    public static String o(Context context) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return context.getFilesDir().getPath();
        }
        String str = h81.a;
        if (str == null || str.equals("")) {
            File file = new File(Environment.getExternalStorageDirectory(), "AMap");
            if (!file.exists()) {
                file.mkdir();
            }
            return file.toString() + "/";
        }
        File file2 = new File(h81.a);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(file2, "Amap");
        if (!file3.exists()) {
            file3.mkdir();
        }
        return file3.toString() + "/";
    }
}
