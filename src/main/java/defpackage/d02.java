package defpackage;

import android.view.ViewGroup;
import androidx.transition.R$id;

/* loaded from: classes.dex */
public abstract class d02 {
    public static d02 a(ViewGroup viewGroup) {
        df2.a(viewGroup.getTag(R$id.transition_current_scene));
        return null;
    }

    public static void b(ViewGroup viewGroup, d02 d02Var) {
        viewGroup.setTag(R$id.transition_current_scene, d02Var);
    }
}
