package defpackage;

import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public final class ih0 extends tn2 {
    public final String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih0(Fragment fragment, String str) {
        super(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + str);
        rt0.f(fragment, "fragment");
        rt0.f(str, "previousFragmentId");
        this.b = str;
    }
}
