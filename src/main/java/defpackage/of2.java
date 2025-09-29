package defpackage;

import android.hardware.camera2.CaptureRequest;
import defpackage.ep;
import defpackage.hk;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class of2 {
    public final boolean a;

    public of2() {
        this.a = q30.a(nf2.class) != null;
    }

    public ep a(ep epVar) {
        ep.a aVar = new ep.a();
        aVar.p(epVar.g());
        Iterator it = epVar.e().iterator();
        while (it.hasNext()) {
            aVar.f((r10) it.next());
        }
        aVar.e(epVar.d());
        hk.a aVar2 = new hk.a();
        aVar2.d(CaptureRequest.FLASH_MODE, 0);
        aVar.e(aVar2.a());
        return aVar.h();
    }

    public boolean b(List list, boolean z) {
        if (!this.a || !z) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ((CaptureRequest) it.next()).get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }
}
