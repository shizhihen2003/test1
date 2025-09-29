package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* loaded from: classes2.dex */
public class gg implements LeadingMarginSpan {
    public static final boolean f;
    public b91 a;
    public final Paint b = bg1.a();
    public final RectF c = bg1.c();
    public final Rect d = bg1.b();
    public final int e;

    static {
        int i = Build.VERSION.SDK_INT;
        f = 24 == i || 25 == i;
    }

    public gg(b91 b91Var, int i) {
        this.a = b91Var;
        this.e = i;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int iMin;
        int iMax;
        if (z && j11.b(i6, charSequence, this)) {
            this.b.set(paint);
            this.a.g(this.b);
            int iSave = canvas.save();
            try {
                int iJ = this.a.j();
                int iL = this.a.l((int) ((this.b.descent() - this.b.ascent()) + 0.5f));
                int i8 = (iJ - iL) / 2;
                if (f) {
                    int width = i2 < 0 ? i - (layout.getWidth() - (iJ * this.e)) : (iJ * this.e) - i;
                    int i9 = i + (i8 * i2);
                    int i10 = (i2 * iL) + i9;
                    int i11 = i2 * width;
                    iMin = Math.min(i9, i10) + i11;
                    iMax = Math.max(i9, i10) + i11;
                } else {
                    if (i2 <= 0) {
                        i -= iJ;
                    }
                    iMin = i + i8;
                    iMax = iMin + iL;
                }
                int iDescent = (i4 + ((int) (((this.b.descent() + this.b.ascent()) / 2.0f) + 0.5f))) - (iL / 2);
                int i12 = iL + iDescent;
                int i13 = this.e;
                if (i13 == 0 || i13 == 1) {
                    this.c.set(iMin, iDescent, iMax, i12);
                    this.b.setStyle(this.e == 0 ? Paint.Style.FILL : Paint.Style.STROKE);
                    canvas.drawOval(this.c, this.b);
                } else {
                    this.d.set(iMin, iDescent, iMax, i12);
                    this.b.setStyle(Paint.Style.FILL);
                    canvas.drawRect(this.d, this.b);
                }
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return this.a.j();
    }
}
