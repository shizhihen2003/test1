package defpackage;

import android.media.ImageWriter;
import android.view.Surface;

/* loaded from: classes.dex */
public abstract class jr0 {
    public static ImageWriter a(Surface surface, int i, int i2) {
        return ImageWriter.newInstance(surface, i, i2);
    }
}
