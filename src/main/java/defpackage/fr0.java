package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class fr0 {
    public zm2 a(ImageView imageView, Class cls) {
        if (Bitmap.class.equals(cls)) {
            return new ae(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new k60(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
