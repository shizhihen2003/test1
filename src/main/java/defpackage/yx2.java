package defpackage;

import android.content.Context;
import android.os.Build;
import com.alibaba.idst.nui.FileUtil;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public final class yx2 extends ay2 {
    public static int d = 13;
    public static int e = 6;
    public Context c;

    public yx2(Context context, ay2 ay2Var) {
        super(ay2Var);
        this.c = context;
    }

    public static byte[] d(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byteArray = new byte[0];
        try {
            try {
                mv2.k(byteArrayOutputStream, "1.2." + d + FileUtil.FILE_EXTENSION_SEPARATOR + e);
                mv2.k(byteArrayOutputStream, "Android");
                mv2.k(byteArrayOutputStream, bv2.O());
                mv2.k(byteArrayOutputStream, bv2.H());
                mv2.k(byteArrayOutputStream, bv2.E(context));
                mv2.k(byteArrayOutputStream, Build.MANUFACTURER);
                mv2.k(byteArrayOutputStream, Build.MODEL);
                mv2.k(byteArrayOutputStream, Build.DEVICE);
                mv2.k(byteArrayOutputStream, bv2.S());
                mv2.k(byteArrayOutputStream, yu2.f(context));
                mv2.k(byteArrayOutputStream, yu2.h(context));
                mv2.k(byteArrayOutputStream, yu2.j(context));
                byteArrayOutputStream.write(new byte[]{0});
                byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                try {
                    mw2.o(th, "sm", "gh");
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        return byteArray;
    }

    @Override // defpackage.ay2
    public final byte[] b(byte[] bArr) {
        byte[] bArrD = d(this.c);
        byte[] bArr2 = new byte[bArrD.length + bArr.length];
        System.arraycopy(bArrD, 0, bArr2, 0, bArrD.length);
        System.arraycopy(bArr, 0, bArr2, bArrD.length, bArr.length);
        return bArr2;
    }
}
