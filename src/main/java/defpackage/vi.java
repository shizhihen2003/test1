package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import com.alibaba.idst.nui.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class vi implements sm {
    public final qn a;
    public final bn c;
    public final List d;
    public final t40 e;
    public final Map f = new HashMap();
    public final pn b = new pn(1);

    public vi(Context context, qn qnVar, ln lnVar) {
        this.a = qnVar;
        this.c = bn.b(context, qnVar.c());
        this.e = t40.b(context);
        this.d = d(kn.b(this, lnVar));
    }

    @Override // defpackage.sm
    public Set a() {
        return new LinkedHashSet(this.d);
    }

    @Override // defpackage.sm
    public wm b(String str) {
        if (this.d.contains(str)) {
            return new gj(this.c, str, e(str), this.b, this.a.b(), this.a.c(), this.e);
        }
        throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
    }

    public final List d(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.equals(Constants.ModeFullMix) || str.equals(Constants.ModeFullCloud)) {
                arrayList.add(str);
            } else if (g(str)) {
                arrayList.add(str);
            } else {
                b41.a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    public kj e(String str) throws rn {
        try {
            kj kjVar = (kj) this.f.get(str);
            if (kjVar != null) {
                return kjVar;
            }
            kj kjVar2 = new kj(str, this.c);
            this.f.put(str, kjVar2);
            return kjVar2;
        } catch (mk e) {
            throw sn.a(e);
        }
    }

    @Override // defpackage.sm
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public bn c() {
        return this.c;
    }

    public final boolean g(String str) throws bs0 {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        try {
            int[] iArr = (int[]) this.c.c(str).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i : iArr) {
                    if (i == 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (mk e) {
            throw new bs0(sn.a(e));
        }
    }
}
