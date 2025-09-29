package defpackage;

import android.view.View;
import androidx.activity.R$id;

/* loaded from: classes.dex */
public abstract class cn2 {
    public static final void a(View view, og1 og1Var) {
        rt0.f(view, "<this>");
        rt0.f(og1Var, "onBackPressedDispatcherOwner");
        view.setTag(R$id.view_tree_on_back_pressed_dispatcher_owner, og1Var);
    }
}
