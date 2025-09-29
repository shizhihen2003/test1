package defpackage;

import android.util.Size;
import com.hyphenate.util.ImageUtils;

/* loaded from: classes.dex */
public abstract class y42 {
    public static final Size a = new Size(0, 0);
    public static final Size b = new Size(ImageUtils.SCALE_IMAGE_WIDTH, 480);
    public static final Size c = new Size(720, 480);
    public static final Size d = new Size(1920, 1080);

    public static int a(Size size) {
        return size.getWidth() * size.getHeight();
    }
}
