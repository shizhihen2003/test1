package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.widget.TextView;

/* loaded from: classes2.dex */
public class ui1 implements LeadingMarginSpan {
    public final b91 a;
    public final String b;
    public final Paint c = bg1.a();
    public int d;

    public ui1(b91 b91Var, String str) {
        this.a = b91Var;
        this.b = str;
    }

    public static void a(TextView textView, CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            ui1[] ui1VarArr = (ui1[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ui1.class);
            if (ui1VarArr != null) {
                TextPaint paint = textView.getPaint();
                for (ui1 ui1Var : ui1VarArr) {
                    ui1Var.d = (int) (paint.measureText(ui1Var.b) + 0.5f);
                }
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        if (z && j11.b(i6, charSequence, this)) {
            this.c.set(paint);
            this.a.g(this.c);
            int iMeasureText = (int) (this.c.measureText(this.b) + 0.5f);
            int iJ = this.a.j();
            if (iMeasureText > iJ) {
                this.d = iMeasureText;
                iJ = iMeasureText;
            } else {
                this.d = 0;
            }
            canvas.drawText(this.b, i2 > 0 ? (i + (iJ * i2)) - iMeasureText : i + (i2 * iJ) + (iJ - iMeasureText), i4, this.c);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return Math.max(this.d, this.a.j());
    }
}
