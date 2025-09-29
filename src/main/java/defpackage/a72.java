package defpackage;

import android.hardware.camera2.CaptureRequest;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class a72 {
    public final boolean a;

    public a72() {
        this.a = ((z62) q30.a(z62.class)) != null;
    }

    public boolean a(List list, boolean z) {
        if (this.a && z) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) ((CaptureRequest) it.next()).get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (iIntValue == 2 || iIntValue == 3) {
                    return true;
                }
            }
        }
        return false;
    }
}
