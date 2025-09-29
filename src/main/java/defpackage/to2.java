package defpackage;

import android.view.View;
import android.view.WindowId;

/* loaded from: classes.dex */
public class to2 implements uo2 {
    public final WindowId a;

    public to2(View view) {
        this.a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof to2) && ((to2) obj).a.equals(this.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
