package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import cn.leancloud.websocket.OKWebSocketClient;

/* loaded from: classes.dex */
public class f3 implements qr1 {
    public final Range a;

    public f3(sl slVar) {
        this.a = d((Range[]) slVar.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES));
    }

    public static boolean c(sl slVar) {
        Integer num = (Integer) slVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    public final Range a(Range range) {
        int iIntValue = ((Integer) range.getUpper()).intValue();
        int iIntValue2 = ((Integer) range.getLower()).intValue();
        if (((Integer) range.getUpper()).intValue() >= 1000) {
            iIntValue = ((Integer) range.getUpper()).intValue() / OKWebSocketClient.CODE.NORMAL_CLOSE;
        }
        if (((Integer) range.getLower()).intValue() >= 1000) {
            iIntValue2 = ((Integer) range.getLower()).intValue() / OKWebSocketClient.CODE.NORMAL_CLOSE;
        }
        return new Range(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
    }

    public Range b() {
        return this.a;
    }

    public final Range d(Range[] rangeArr) {
        Range range = null;
        if (rangeArr != null && rangeArr.length != 0) {
            for (Range range2 : rangeArr) {
                Range rangeA = a(range2);
                if (((Integer) rangeA.getUpper()).intValue() == 30 && (range == null || ((Integer) rangeA.getLower()).intValue() < ((Integer) range.getLower()).intValue())) {
                    range = rangeA;
                }
            }
        }
        return range;
    }
}
