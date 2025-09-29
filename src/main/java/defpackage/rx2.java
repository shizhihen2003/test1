package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.imageutils.JfifUtil;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public final class rx2 {
    public Context a;
    public String b;
    public String c;
    public String d;
    public String e;

    public rx2(Context context, String str, String str2, String str3) throws xu2 {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new xu2("无效的参数 - IllegalArgumentException");
        }
        this.a = context.getApplicationContext();
        this.c = str;
        this.d = str2;
        this.b = str3;
    }

    public static byte[] c(int i) {
        return new byte[]{(byte) ((i >> 24) & JfifUtil.MARKER_FIRST_BYTE), (byte) ((i >> 16) & JfifUtil.MARKER_FIRST_BYTE), (byte) ((i >> 8) & JfifUtil.MARKER_FIRST_BYTE), (byte) (i & JfifUtil.MARKER_FIRST_BYTE)};
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str) || str.length() > 65536) {
            throw new xu2("无效的参数 - IllegalArgumentException");
        }
        this.e = str;
    }

    public final byte[] b() {
        ByteArrayOutputStream byteArrayOutputStream;
        int iCurrentTimeMillis = 0;
        byte[] byteArray = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            mv2.k(byteArrayOutputStream, this.c);
            mv2.k(byteArrayOutputStream, this.d);
            mv2.k(byteArrayOutputStream, this.b);
            mv2.k(byteArrayOutputStream, String.valueOf(bv2.L(this.a)));
            try {
                iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            } catch (Throwable unused) {
            }
            byteArrayOutputStream.write(c(iCurrentTimeMillis));
            byteArrayOutputStream.write(d(this.e));
            byteArrayOutputStream.write(mv2.o(this.e));
            byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream2 = byteArrayOutputStream;
            try {
                mw2.o(th, "se", "tds");
                if (byteArrayOutputStream2 != null) {
                    byteArrayOutputStream2.close();
                }
                return byteArray;
            } catch (Throwable th4) {
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                }
                throw th4;
            }
        }
        return byteArray;
    }

    public final byte[] d(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[]{0, 0};
        }
        byte[] bArrO = mv2.o(this.e);
        return bArrO == null ? new byte[]{0, 0} : mv2.n(bArrO.length);
    }
}
