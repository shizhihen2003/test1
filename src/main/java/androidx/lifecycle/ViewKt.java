package androidx.lifecycle;

import android.view.View;
import defpackage.rt0;

/* loaded from: classes.dex */
public final class ViewKt {
    public static final /* synthetic */ LifecycleOwner findViewTreeLifecycleOwner(View view) {
        rt0.f(view, "<this>");
        return ViewTreeLifecycleOwner.get(view);
    }
}
