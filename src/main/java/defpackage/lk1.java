package defpackage;

import android.app.Activity;
import android.content.Context;
import com.luck.lib.camerax.PictureCameraActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class lk1 {
    public static lk1 a;

    public static boolean a(Context context, String[] strArr) {
        for (String str : strArr) {
            if (yw.a(context.getApplicationContext(), str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static lk1 b() {
        if (a == null) {
            synchronized (lk1.class) {
                try {
                    if (a == null) {
                        a = new lk1();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public void c(int[] iArr, qk1 qk1Var) {
        if (k42.b(iArr)) {
            qk1Var.a();
        } else {
            qk1Var.b();
        }
    }

    public final void d(Activity activity, List list, int i, qk1 qk1Var) {
        if (activity instanceof PictureCameraActivity) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                for (String str : (String[]) it.next()) {
                    if (yw.a(activity, str) != 0) {
                        arrayList.add(str);
                    }
                }
            }
            if (arrayList.size() <= 0) {
                if (qk1Var != null) {
                    qk1Var.a();
                }
            } else {
                ((PictureCameraActivity) activity).L(qk1Var);
                String[] strArr = new String[arrayList.size()];
                arrayList.toArray(strArr);
                l2.q(activity, strArr, i);
            }
        }
    }

    public void e(Activity activity, String[] strArr, qk1 qk1Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(strArr);
        d(activity, arrayList, 10086, qk1Var);
    }
}
