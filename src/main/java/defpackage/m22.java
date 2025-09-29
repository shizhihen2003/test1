package defpackage;

import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public final class m22 extends ub2 {
    public final Fragment b;
    public final int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m22(Fragment fragment, Fragment fragment2, int i) {
        super(fragment, "Attempting to set target fragment " + fragment2 + " with request code " + i + " for fragment " + fragment);
        rt0.f(fragment, "fragment");
        rt0.f(fragment2, "targetFragment");
        this.b = fragment2;
        this.c = i;
    }
}
