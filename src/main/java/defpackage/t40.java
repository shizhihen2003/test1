package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
import com.facebook.react.uimanager.ViewProps;

/* loaded from: classes.dex */
public class t40 {
    public static final Size d = new Size(1920, 1080);
    public static final Object e = new Object();
    public static volatile t40 f;
    public final DisplayManager a;
    public volatile Size b = null;
    public final q91 c = new q91();

    public t40(Context context) {
        this.a = (DisplayManager) context.getSystemService(ViewProps.DISPLAY);
    }

    public static t40 b(Context context) {
        if (f == null) {
            synchronized (e) {
                try {
                    if (f == null) {
                        f = new t40(context);
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public final Size a() {
        Point point = new Point();
        c().getRealSize(point);
        Size size = point.x > point.y ? new Size(point.x, point.y) : new Size(point.y, point.x);
        int width = size.getWidth() * size.getHeight();
        Size size2 = d;
        if (width > size2.getWidth() * size2.getHeight()) {
            size = size2;
        }
        return this.c.a(size);
    }

    public Display c() {
        Display[] displays = this.a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display display = null;
        int i = -1;
        for (Display display2 : displays) {
            if (display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i2 = point.x;
                int i3 = point.y;
                if (i2 * i3 > i) {
                    display = display2;
                    i = i2 * i3;
                }
            }
        }
        if (display != null) {
            return display;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    public Size d() {
        if (this.b != null) {
            return this.b;
        }
        this.b = a();
        return this.b;
    }

    public void e() {
        this.b = a();
    }
}
