package androidx.lifecycle;

import android.view.View;
import defpackage.rt0;

/* loaded from: classes.dex */
public final class ViewTreeViewModelKt {
    public static final /* synthetic */ ViewModelStoreOwner findViewTreeViewModelStoreOwner(View view) {
        rt0.f(view, "view");
        return ViewTreeViewModelStoreOwner.get(view);
    }
}
