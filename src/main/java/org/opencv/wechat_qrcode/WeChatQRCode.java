package org.opencv.wechat_qrcode;

import defpackage.mx;
import java.util.List;
import org.opencv.core.Mat;

/* loaded from: classes3.dex */
public class WeChatQRCode {
    public final long a;

    public WeChatQRCode(String str, String str2, String str3, String str4) {
        this.a = WeChatQRCode_0(str, str2, str3, str4);
    }

    private static native long WeChatQRCode_0(String str, String str2, String str3, String str4);

    private static native long WeChatQRCode_1(String str, String str2, String str3);

    private static native long WeChatQRCode_2(String str, String str2);

    private static native long WeChatQRCode_3(String str);

    private static native long WeChatQRCode_4();

    private static native void delete(long j);

    private static native List<String> detectAndDecode_0(long j, long j2, long j3);

    private static native List<String> detectAndDecode_1(long j, long j2);

    public List a(Mat mat) {
        return detectAndDecode_1(this.a, mat.a);
    }

    public List b(Mat mat, List list) {
        Mat mat2 = new Mat();
        List<String> listDetectAndDecode_0 = detectAndDecode_0(this.a, mat.a, mat2.a);
        mx.a(mat2, list);
        mat2.j();
        return listDetectAndDecode_0;
    }

    public void finalize() {
        delete(this.a);
    }
}
