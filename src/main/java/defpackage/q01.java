package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import com.facebook.imageutils.JfifUtil;

/* loaded from: classes.dex */
public class q01 extends Paint {
    public q01() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.setAlpha(nb1.c(i, 0, JfifUtil.MARKER_FIRST_BYTE));
        } else {
            setColor((nb1.c(i, 0, JfifUtil.MARKER_FIRST_BYTE) << 24) | (getColor() & 16777215));
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }

    public q01(int i) {
        super(i);
    }

    public q01(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public q01(int i, PorterDuff.Mode mode) {
        super(i);
        setXfermode(new PorterDuffXfermode(mode));
    }
}
