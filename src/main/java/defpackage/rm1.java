package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.PointerIcon;

/* loaded from: classes.dex */
public final class rm1 {
    public final PointerIcon a;

    public static class a {
        public static PointerIcon a(Bitmap bitmap, float f, float f2) {
            return PointerIcon.create(bitmap, f, f2);
        }

        public static PointerIcon b(Context context, int i) {
            return PointerIcon.getSystemIcon(context, i);
        }

        public static PointerIcon c(Resources resources, int i) {
            return PointerIcon.load(resources, i);
        }
    }

    public rm1(PointerIcon pointerIcon) {
        this.a = pointerIcon;
    }

    public static rm1 b(Context context, int i) {
        return new rm1(a.b(context, i));
    }

    public Object a() {
        return this.a;
    }
}
