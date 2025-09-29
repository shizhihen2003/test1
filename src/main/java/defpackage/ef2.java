package defpackage;

import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public abstract class ef2 {

    public static class a {
        public static void a(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            a.a(view, charSequence);
        } else {
            hf2.h(view, charSequence);
        }
    }
}
