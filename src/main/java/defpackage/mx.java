package defpackage;

import java.util.List;
import org.opencv.core.Mat;

/* loaded from: classes3.dex */
public abstract class mx {
    public static void a(Mat mat, List list) {
        if (list == null) {
            throw new IllegalArgumentException("mats == null");
        }
        int iK = mat.k();
        if (ez.r != mat.n() || mat.b() != 1) {
            throw new IllegalArgumentException("CvType.CV_32SC2 != m.type() ||  m.cols()!=1\n" + mat);
        }
        list.clear();
        mat.f(0, 0, new int[iK * 2]);
        for (int i = 0; i < iK; i++) {
            int i2 = i * 2;
            list.add(new Mat((r1[i2] << 32) | (r1[i2 + 1] & 4294967295L)));
        }
    }
}
