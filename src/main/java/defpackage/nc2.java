package defpackage;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public abstract class nc2 {
    public static final byte[] a(Context context, String str) throws IOException {
        rt0.f(context, n72.a("UWZ+73eZWQ==\n", "MgkQmxLhLVI=\n"));
        rt0.f(str, n72.a("Dc2ulFhA4AA=\n", "a6TC8RYhjWU=\n"));
        InputStream inputStreamOpen = context.getAssets().open(str);
        rt0.e(inputStreamOpen, n72.a("d4PB67Zxpd4x\n", "GPOkhZ5fi/A=\n"));
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStreamOpen);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = bufferedInputStream.read(bArr);
            if (i == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                rt0.e(byteArray, n72.a("X6DUadcWrcNZru84jV3CmA==\n", "K8+WEKNz7LE=\n"));
                return byteArray;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }
}
