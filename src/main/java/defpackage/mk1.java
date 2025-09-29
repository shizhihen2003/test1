package defpackage;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class mk1 {
    public static mk1 a;

    public static boolean a(Context context, String[] strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                if (yw.a(context.getApplicationContext(), str) != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public static mk1 b() {
        if (a == null) {
            synchronized (mk1.class) {
                try {
                    if (a == null) {
                        a = new mk1();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public static boolean c(Context context) {
        return a(context, new String[]{"android.permission.CAMERA"});
    }

    public static boolean d(Context context) {
        return a(context, new String[]{"android.permission.READ_MEDIA_AUDIO"});
    }

    public static boolean e(Context context) {
        return a(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
    }

    public static boolean f(Context context) {
        return a(context, new String[]{"android.permission.READ_MEDIA_IMAGES"});
    }

    public static boolean g(int i, Context context) {
        return k02.h() ? i == f12.c() ? f(context) : i == f12.d() ? h(context) : i == f12.b() ? d(context) : f(context) && h(context) : e(context);
    }

    public static boolean h(Context context) {
        return a(context, new String[]{"android.permission.READ_MEDIA_VIDEO"});
    }

    public static boolean i(Context context, String[] strArr) {
        return a(context, strArr);
    }

    public static boolean j(Context context) {
        return a(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
    }

    public void k(int[] iArr, pk1 pk1Var) {
        if (tk1.b(iArr)) {
            pk1Var.a();
        } else {
            pk1Var.b();
        }
    }

    public final void l(Fragment fragment, List list, int i, pk1 pk1Var) {
        if (!m2.c(fragment.getActivity()) && (fragment instanceof fl1)) {
            FragmentActivity activity = fragment.getActivity();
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
                if (pk1Var != null) {
                    pk1Var.a();
                }
            } else {
                ((fl1) fragment).J0(pk1Var);
                String[] strArr = new String[arrayList.size()];
                arrayList.toArray(strArr);
                fragment.requestPermissions(strArr, i);
                l2.q(activity, strArr, i);
            }
        }
    }

    public void m(Fragment fragment, String[] strArr, pk1 pk1Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(strArr);
        l(fragment, arrayList, 10086, pk1Var);
    }
}
