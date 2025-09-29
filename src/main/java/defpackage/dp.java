package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class dp {
    public static CameraCaptureSession.CaptureCallback a(ok okVar) {
        if (okVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        b(okVar, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList.get(0) : lj.a(arrayList);
    }

    public static void b(ok okVar, List list) {
        if (okVar instanceof cp) {
            list.add(((cp) okVar).e());
        } else {
            list.add(new bp(okVar));
        }
    }
}
