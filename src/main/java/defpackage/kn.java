package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import com.alibaba.idst.nui.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class kn {
    public static String a(bn bnVar, Integer num, List list) {
        if (num == null || !list.contains(Constants.ModeFullMix) || !list.contains(Constants.ModeFullCloud)) {
            return null;
        }
        if (num.intValue() == 1) {
            if (((Integer) bnVar.c(Constants.ModeFullMix).a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                return Constants.ModeFullCloud;
            }
            return null;
        }
        if (num.intValue() == 0 && ((Integer) bnVar.c(Constants.ModeFullCloud).a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return Constants.ModeFullMix;
        }
        return null;
    }

    public static List b(vi viVar, ln lnVar) throws bs0 {
        String strA;
        try {
            ArrayList arrayList = new ArrayList();
            List<String> listAsList = Arrays.asList(viVar.c().d());
            if (lnVar == null) {
                Iterator it = listAsList.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
                return arrayList;
            }
            try {
                strA = a(viVar.c(), lnVar.d(), listAsList);
            } catch (IllegalStateException unused) {
                strA = null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : listAsList) {
                if (!str.equals(strA)) {
                    arrayList2.add(viVar.e(str));
                }
            }
            Iterator it2 = lnVar.b(arrayList2).iterator();
            while (it2.hasNext()) {
                arrayList.add(((vm) ((um) it2.next())).a());
            }
            return arrayList;
        } catch (mk e) {
            throw new bs0(sn.a(e));
        } catch (rn e2) {
            throw new bs0(e2);
        }
    }
}
