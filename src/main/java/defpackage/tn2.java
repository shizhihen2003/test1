package defpackage;

import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public abstract class tn2 extends RuntimeException {
    public final Fragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn2(Fragment fragment, String str) {
        super(str);
        rt0.f(fragment, "fragment");
        this.a = fragment;
    }

    public final Fragment a() {
        return this.a;
    }
}
