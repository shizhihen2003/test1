package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.Comparator;

/* loaded from: classes.dex */
public class w82 {
    public static final Size b = new Size(320, 240);
    public static final Comparator c = new hu();
    public final tw1 a = (tw1) q30.a(tw1.class);

    public Size[] a(Size[] sizeArr) {
        if (this.a == null || !tw1.a()) {
            return sizeArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            if (c.compare(size, b) >= 0) {
                arrayList.add(size);
            }
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
