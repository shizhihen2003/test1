package defpackage;

import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public final class n22 extends tn2 {
    public final boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n22(Fragment fragment, boolean z) {
        super(fragment, "Attempting to set user visible hint to " + z + " for fragment " + fragment);
        rt0.f(fragment, "fragment");
        this.b = z;
    }
}
