package defpackage;

import android.R;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.luck.picture.lib.R$id;

/* loaded from: classes2.dex */
public abstract class ah0 {
    public static void a(FragmentActivity fragmentActivity, String str, Fragment fragment) {
        if (m2.b(fragmentActivity, str)) {
            fragmentActivity.getSupportFragmentManager().o().b(R$id.fragment_container, fragment, str).f(str).h();
        }
    }

    public static void b(FragmentManager fragmentManager, String str, Fragment fragment) {
        fragmentManager.o().b(R.id.content, fragment, str).f(str).h();
    }
}
